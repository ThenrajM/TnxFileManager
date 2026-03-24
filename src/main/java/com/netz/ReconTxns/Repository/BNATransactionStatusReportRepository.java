package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.BNATransactionStatusReport;

@Repository
public interface BNATransactionStatusReportRepository extends CrudRepository<BNATransactionStatusReport,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "delete from BNATransactionStatusReport where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void deleteTxnStat(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNATransactionStatusReport (UID1,txndate,txntime,iOrA,pan,creditAcc,debitAcc,refNo,"+
			"txnAmt,txnType,txnGroup,atmid, " + 
			"tranId,glBalance,originicid,desticid,lastStan,currStan,txndateJulian,curRecDate,byWhom) " + 
			"(select concat(entityId,substr(stan,2,length(stan)),round(cast(amount as unsigned)/100)), " + 
			"originalTxnDate,txntime,i_a,cardNum,creditAcc,debitAcc,stan,round(cast(amount as unsigned)/100),"+
			"originalTxnType,txnGroup,entityId,cbsTranId, " + 
			"atmRunningBal,originicid,desticid,:frmStan,:toStan,txndate,:curRecDate,:username from HostIT " + 
			"where (txnType='W' or txnType='D') and entityId=:entityId and substr(entityId,1,3)='KBN' " + 
			"and (substr(stan,2,6)>=:frmStan and substr(stan,2,6)<=:toStan) and (txndate>=:frmdate and txndate<=:todate))",
            nativeQuery=true
    )
	public void insertTxnStat1OLD1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan,@Param("curRecDate") String curRecDate
			,@Param("username") String username,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNATransactionStatusReport (UID1,txndate,txntime,iOrA,pan,creditAcc,debitAcc,refNo,"+
			"txnAmt,txnType,txnGroup,atmid, " + 
			"tranId,glBalance,originicid,desticid,lastStan,currStan,txndateJulian,curRecDate,byWhom) " + 
			"(select concat(entityId,substr(stan,2,length(stan)),round(cast(amount as unsigned)/100)), " + 
			"originalTxnDate,txntime,i_a,cardNum,creditAcc,debitAcc,stan,round(cast(amount as unsigned)/100),"+
			"originalTxnType,txnGroup,entityId,cbsTranId, " + 
			"atmRunningBal,originicid,desticid,:frmStan,:toStan,txndate,:curRecDate,:username from HostIT " + 
			"where (txnType='W' or txnType='D') and entityId=:entityId and substr(entityId,1,3)='KBN' and" + 
			"(concat(txndate,substr(stan,2,6)) between concat(:frmdate,:frmStan) and concat(:todate,:toStan)))",
            nativeQuery=true
    )
	public void insertTxnStat1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan,@Param("curRecDate") String curRecDate
			,@Param("username") String username,@Param("frmdate") String frmdate,@Param("todate") String todate);

	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport a,SwitchIT b set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode,a.oReconStatus=b.oReconStatus,a.dReconStatus2=b.dReconStatus2, " + 
			"a.dReconStatus=b.dReconStatus,a.ejReceivedStatus=b.fee,a.swRevEntries=b.correction " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and a.txntime=b.txntime and a.refNo=b.stan " + 
			"and a.atmid=b.entityId and (substr(b.entityId,1,3)='KBN') " + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat1(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set switchStatus='NA' where " + 
			"switchStatus is null and curRecDate=:curRecDate and iOrA='A'",
            nativeQuery=true
    )
	public void updateTxnStat2(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport a,EJIT b set a.ejStatus=b.respCode,a.dReconStatus=b.dum1,a.remarks=b.dum5 " + 
			"where a.originicid=b.originicid " + 
			"and a.txnDateJulian=b.txndate and substr(a.refNo,2,length(a.refNo))=substr(b.stan,2,length(b.stan)) "+
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBN') " + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat3(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set ejStatus='NA' " + 
			"where ejStatus is null and curRecDate=:curRecDate and iOrA='A'",
            nativeQuery=true
    )
	public void updateTxnStat4(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport a,VISAIT b set a.icStatus=b.originalRespCode "+ 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and substr(a.refNo,2,length(a.refNo))=substr(b.stan,length(b.stan)-5,length(b.stan)) " + 
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBN') " + 
			"and a.desticid='V01'and a.curRecDate=:curRecDate and b.i_a='A' ",
            nativeQuery=true
    )
	public void updateTxnStat5(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set icStatus='NA' " + 
			"where icStatus is null and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat6(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport a,NFSIT b set a.icStatus=b.originalRespCode " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and substr(a.refNo,2,length(a.refNo))=substr(b.stan,length(b.stan)-5,length(b.stan)) " + 
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBN') " + 
			"and a.desticid='NF1' and a.curRecDate=:curRecDate and b.i_a='A' ",
            nativeQuery=true
    )
	public void updateTxnStat7(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set icStatus='NA' " + 
			"where icStatus is null and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat8(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set txnChannel='NFS' where desticid='NF1' and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat9(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set txnChannel='OWN' where desticid='H01' and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat10(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set txnChannel='VISA' where desticid='V01' and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat11(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from BNATransactionStatusReport where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate", nativeQuery=true)
	public List<BNATransactionStatusReport> getBNATransactionStatusReport(@Param("frmdate") String frmdate);
	
	@Query(value = "select * from BNATransactionStatusReport where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate)", nativeQuery=true)
	public List<BNATransactionStatusReport> getBNATransactionStatusReport(@Param("frmdate") String frmdate
			,@Param("todate") String todate);
	
	@Query(value = "select * from BNATransactionStatusReport where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate and atmid=:bnaid", nativeQuery=true)
	public List<BNATransactionStatusReport> getBNATransactionStatusReportwithBNAID(@Param("frmdate") String frmdate,@Param("bnaid") String bnaid);
	
	@Query(value = "select * from BNATransactionStatusReport where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) and atmid=:bnaid", nativeQuery=true)
	public List<BNATransactionStatusReport> getBNATransactionStatusReportwithBNAID(@Param("frmdate") String frmdate
			,@Param("todate") String todate,@Param("bnaid") String bnaid);
	
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport " + 
			"where originicid='A02' " + 
			"and remarks like '%Receive T.O.%' "+
			"and curRecDate=:curRecDate and ejReceivedStatus='EJRD' "+
			"and txnType in ('CWDR','NFS-CWDR') and revEntries is null " + 
			"and atmid in (select bnaId from BNARecyclerReconReport where excessCash<>'0' "+
			"and eodPerformance='EOD' and txndate=:curRecDate) " + 
			"order by refNo",
            nativeQuery=true
    )
    public List<BNATransactionStatusReport> getOvgReport(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport " + 
			"where originicid='A02' " + 
			"and oReconStatus='0' and dReconStatus in (9,7,8) " + 
			"and ejStatus<>'0' "+
			"and curRecDate=:curRecDate "+
			"and txnType in ('CWDR','NFS-CWDR') and revEntries<>'R' " + 
			"and atmid in (select bnaId from BNARecyclerReconReport where excessCash<>'0' and eodPerformance='EOD' and txndate=:curRecDate) " + 
			"order by refNo",
            nativeQuery=true
    )
    public List<BNATransactionStatusReport> getOvgReportOLD(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Query(value = "select UID1 from BNATransactionStatusReport where curRecDate=:curRecDate and (txnType='CWRR' or txnType='NFS-CWRR')",
            nativeQuery=true
    )
	public List<String> getReversal(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport where curRecDate=:curRecDate and (txnType='CWDR' or txnType='NFS-CWDR')",
            nativeQuery=true
    )
	public List<BNATransactionStatusReport> getOriginal(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set revEntries='R' where curRecDate=:curRecDate "
			+ "and (txnType='CWDR' or txnType='NFS-CWDR') and UID1=:uid",
            nativeQuery=true
    )
	public void updateReversal(@Param("curRecDate") String curRecDate,@Param("uid") String uid);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set ejReceivedStatus='EJNR' where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat12(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNATransactionStatusReport set dReconStatus2=concat(atmid,'_ej',replace(txndate,'-',''),'.txt') "
			+ "where curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat13(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update KblReconTxns.BNATransactionStatusReport a join KblReconciliation.downloadstatistics b "
			+ "on a.dReconStatus2=b.filename " + 
			"set a.ejReceivedStatus='EJRD' where a.curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat14(@Param("curRecDate") String curRecDate);
	
	
	
	
	////////////////////BNA WITH OVG BOOLEAN
	
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport " + 
			"where originicid='A02' " + 
			"and remarks like '%Receive T.O.%' "+
			"and concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate and ejReceivedStatus='EJRD' "+
			"and txnType in ('CWDR','NFS-CWDR') and revEntries is null " + 
			"and atmid in (select bnaId from BNARecyclerReconReport where excessCash<>'0' "+
			"and eodPerformance='EOD' and concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate) " + 
			"order by refNo",
            nativeQuery=true
    )
    public List<BNATransactionStatusReport> getDetBNAWithdrawalOverage00(@Param("frmdate") String frmdate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport " + 
			"where originicid='A02' " + 
			"and remarks like '%Receive T.O.%' "+
			"and concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate and ejReceivedStatus='EJRD' "+
			"and txnType in ('CWDR','NFS-CWDR') and revEntries is null and atmid=:bnaId " + 
			"and atmid in (select bnaId from BNARecyclerReconReport where excessCash<>'0' "+
			"and eodPerformance='EOD' and concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate) " + 
			"order by refNo",
            nativeQuery=true
    )
    public List<BNATransactionStatusReport> getDetBNAWithdrawalOverage01(@Param("frmdate") String frmdate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport " + 
			"where originicid='A02' " + 
			"and remarks like '%Receive T.O.%' "+
			"and (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) and ejReceivedStatus='EJRD' "+
			"and txnType in ('CWDR','NFS-CWDR') and revEntries is null " + 
			"and atmid in (select bnaId from BNARecyclerReconReport where excessCash<>'0' "+
			"and eodPerformance='EOD' and (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate)) " + 
			"order by refNo",
            nativeQuery=true
    )
    public List<BNATransactionStatusReport> getDetBNAWithdrawalOverage10(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNATransactionStatusReport " + 
			"where originicid='A02' " + 
			"and remarks like '%Receive T.O.%' "+
			"and (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) and ejReceivedStatus='EJRD' "+
			"and txnType in ('CWDR','NFS-CWDR') and revEntries is null and atmid=:bnaId " + 
			"and atmid in (select bnaId from BNARecyclerReconReport where excessCash<>'0' "+
			"and eodPerformance='EOD' and (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate)) " + 
			"order by refNo",
            nativeQuery=true
    )
    public List<BNATransactionStatusReport> getDetBNAWithdrawalOverage11(@Param("frmdate") String frmdate,
			@Param("todate") String todate,@Param("bnaId") String bnaId);
	
	
}
