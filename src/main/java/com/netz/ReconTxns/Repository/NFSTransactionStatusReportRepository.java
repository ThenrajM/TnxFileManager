package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.NFSTransactionStatusReport;

@Repository
public interface NFSTransactionStatusReportRepository extends CrudRepository<NFSTransactionStatusReport,Integer>
{
	@Query(value = "select * from NFSTransactionStatusReport where curRecDate=:curRecDate", nativeQuery=true)
	public List<NFSTransactionStatusReport> getTransactionStatusReport
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from NFSTransactionStatusReport where curRecDate=:curRecDate and iOrA=:aori", nativeQuery=true)
	public List<NFSTransactionStatusReport> getTransactionStatusReportUsingAori
	(@Param("curRecDate") String curRecDate,@Param("aori") String aori);
	
	@Query(value = "SELECT * FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and nfsStatus='00' and glStatusRev like '%CWRR%' " + 
			"and curRecDate=:curRecDate and substr(refNo,2,length(refNo)) " + 
			"not in (select rrn from NFSVERIFREVERSALS_2 where acq='KTB' and txndate=:curRecDate)", nativeQuery=true)
	public List<NFSTransactionStatusReport> getNFSAcqOverage
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT * FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and glStatus like '%CWDR%' and glStatusRev is null " + 
			"and nfsStatus in ('E1',10,84,86,38,50,41,'PX',40,'E3',8,89,76,48,93,28,'M6') " + 
			"and curRecDate=:curRecDate", nativeQuery=true)
	public List<NFSTransactionStatusReport> getNFSAcqShortage
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT * FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and nfsStatus='00' and glStatus is null " + 
			"and curRecDate=:curRecDate", nativeQuery=true)
	public List<NFSTransactionStatusReport> getNFSAcqLORO
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT * FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and nfsStatus='00' and glStatus is null " + 
			"and (txndate between :fromdate and :todate) and originicid='A02'", nativeQuery=true)
	public List<NFSTransactionStatusReport> getNFSAcqLORORANGED
	(@Param("fromdate") String fromdate,@Param("todate") String todate);
	
	
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and nfsStatus='00' and glStatusRev like '%CWRR%' and substr(atmid,1,3)='KBL' " + 
			"and curRecDate=:curRecDate and substr(refNo,2,length(refNo)) " + 
			"not in (select rrn from NFSVERIFREVERSALS_2 where acq='KTB' and txndate=:curRecDate and substr(atmid,1,3)='KBL')", nativeQuery=true)
	public Double getNFSAcqOverageAmountKBL
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and glStatus like '%CWDR%' and glStatusRev is null and substr(atmid,1,3)='KBL' " + 
			"and nfsStatus in ('E1',10,84,86,38,50,41,'PX',40,'E3',8,89,76,48,93,28,'M6') " + 
			"and curRecDate=:curRecDate", nativeQuery=true)
	public Double getNFSAcqShortageAmountKBL
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' and substr(atmid,1,3)='KBL' " + 
			"and nfsStatus='00' and glStatus is null " + 
			"and curRecDate=:curRecDate", nativeQuery=true)
	public Double getNFSAcqLOROAmountKBL
	(@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' " + 
			"and nfsStatus='00' and glStatusRev like '%CWRR%' and substr(atmid,1,3)='KBN' " + 
			"and curRecDate=:curRecDate and substr(refNo,2,length(refNo)) " + 
			"not in (select rrn from NFSVERIFREVERSALS_2 where acq='KTB' and txndate=:curRecDate) and substr(atmid,1,3)='KBN' ", nativeQuery=true)
	public Double getNFSAcqOverageAmountKBNA
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' and substr(atmid,1,3)='KBN' " + 
			"and glStatus like '%CWDR%' and glStatusRev is null " + 
			"and nfsStatus in ('E1',10,84,86,38,50,41,'PX',40,'E3',8,89,76,48,93,28,'M6') " + 
			"and curRecDate=:curRecDate", nativeQuery=true)
	public Double getNFSAcqShortageAmountKBNA
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM KblReconTxns.NFSTransactionStatusReport " + 
			"where desticid='NF1' and substr(atmid,1,3)='KBN' " + 
			"and nfsStatus='00' and glStatus is null " + 
			"and curRecDate=:curRecDate", nativeQuery=true)
	public Double getNFSAcqLOROAmountKBNA
	(@Param("curRecDate") String curRecDate);
	
	
	
	@Query(value = "SELECT * FROM NFSTransactionStatusReport where nfsstatus<>'00' and (switchstatus='00' OR glstatus='00')"
			+ " and currecdate=:curRecDateNC", nativeQuery=true)
	public List<NFSTransactionStatusReport> getNFSIssOverage(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Query(value = "SELECT * FROM NFSTransactionStatusReport where nfsstatus='00' and (switchstatus='NA' OR glstatus='NA')"
			+ " and currecdate=:curRecDateNC", nativeQuery=true)
	public List<NFSTransactionStatusReport> getNFSIssShortage(@Param("curRecDateNC") String  curRecDateNC);
	
	
	
	@Modifying
	@Transactional
	@Query(value = "delete from NFSTransactionStatusReport where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void deleteTxnStat(@Param("curRecDate") String curRecDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "insert into NFSTransactionStatusReport (uid1,txndate,txntime,iOrA,pan,refNo,txnAmt,txnType,atmid,nfsStatus,"
			+ "glStatus,glStatusRev,switchStatus,switchStatusRev,ejStatus,oReconStatus,dReconStatus,originicid,desticid,txnDateJulian"
			+ ",curRecDate,dReconStatus2) (SELECT concat(cardNum,substr(rrn,2,12)),txndate,txntime,i_a,cardNum,substr(rrn,2,12),amount,"
			+ "originaltxntype,entityId,originalRespCode,'NA','NA','NA','NA','NA','NA','NA',originicid,desticid,txndate"
			+ ",:curRecDate,'NA' from NFSIT where txndate=:curRecDateConv and i_a='I')",nativeQuery=true)
	public void insertTxnStat1(@Param("curRecDate") String curRecDate,@Param("curRecDateConv") String curRecDateConv);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport t1 set (t1.switchstatus,t1.switchstatusrev)=(select '00','00' from ATMSwitchIT t2"
			+ " where t2.originicid='NF1' and t2.desticid='H01' and t1.originicid='NF1' and t1.desticid='H01' and t1.refNo=t2.rrn and "
			+ " t1.pan=t2.cardNum and t1.currecdate=:curRecDate) where exists(select 1 from ATMHostIT t2 where t2.originicid='NF1' and "
			+ " t2.desticid='H01' and t1.originicid='NF1'and t1.desticid='H01' and t1.refNo=t2.rrn and t1.pan=t2.cardNum and "
			+ " t1.currecdate=:curRecDate)",
            nativeQuery=true
    )
	public void insertTxnStat2(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport t1 set (t1.glstatus,t1.oReconStatus)=(select '00',t2.debitAcc from ATMHostIT t2 where t2.originicid='NF1' and"
			+ " t2.desticid='H01' and t1.originicid='NF1' and t1.desticid='H01' and t1.refNo=t2.rrn and t1.pan=t2.cardNum "
			+ " and t1.currecdate=:curRecDate) where exists(select 1 from ATMHostIT t2 where t2.originicid='NF1' and t2.desticid='H01' "
			+ "and t1.originicid='NF1'and t1.desticid='H01' and t1.refNo=t2.rrn and t1.pan=t2.cardNum and t1.currecdate=:curRecDate)",
            nativeQuery=true
    )
	public void insertTxnStat3(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,HostIT b " + 
			"set a.glStatusRev=b.originalTxnType,a.oReconStatus=b.creditAcc,a.dReconStatus=b.debitAcc " + 
			"where b.originicid='NF1' and b.desticid='H01' " + 
			"and a.originicid='NF1' " + 
			"and a.desticid='H01' " + 
			"and b.originalTxnType like '%CWRR%' " + 
			"and concat(substr(a.refNo,2,12))=substr(b.rrn,2,length(b.rrn)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat4(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,SwitchIT b " + 
			"set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode where b.originicid='A01' and b.desticid='NF1' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='NF1' and a.refNo=b.rrn " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat5(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType,a.oReconStatus=b.creditAcc,a.dReconStatus=b.debitAcc " + 
			"where b.originicid='A01' and b.desticid='NF1' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='NF1' " + 
			"and b.originalTxnType like '%CWDR%' " + 
			"and concat(substr(a.refNo,8,6))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat6(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,HostIT b " + 
			"set a.glStatusRev=b.originalTxnType,a.oReconStatus=b.creditAcc,a.dReconStatus=b.debitAcc " + 
			"where b.originicid='A01' and b.desticid='NF1' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='NF1' " + 
			"and b.originalTxnType like '%CWRR%' " + 
			"and concat(substr(a.refNo,8,6))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat7(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,SwitchIT b " + 
			"set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode where b.originicid='A02' and b.desticid='NF1' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='NF1' and a.refNo=b.rrn " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat8(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType,a.oReconStatus=b.creditAcc,a.dReconStatus=b.debitAcc " + 
			"where b.originicid='A02' and b.desticid='NF1' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='NF1' " + 
			"and b.originalTxnType like '%CWDR%' " + 
			"and concat(substr(a.refNo,8,6))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat9(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update NFSTransactionStatusReport a,HostIT b " + 
			"set a.glStatusRev=b.originalTxnType,a.oReconStatus=b.creditAcc,a.dReconStatus=b.debitAcc " + 
			"where b.originicid='A02' and b.desticid='NF1' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='NF1' " + 
			"and b.originalTxnType like '%CWRR%' " + 
			"and concat(substr(a.refNo,8,6))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat10(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM NFSTransactionStatusReport " + 
			"where desticid='H01' " + 
			"and glStatus like '%CWDR%' and glStatusRev like '%CWRR%' " + 
			"and nfsStatus='00' and curRecDate=:curRecDateNC " + 
			"and substr(refNo,2,length(refNo)) not in " + 
			"(select rrn from NFSVERIFREVERSALS_2 where iss='KTB' and txndate=:curRecDateNC) ",nativeQuery=true)
	public Integer getNFSLRCountCrdAdj(@Param("curRecDateNC") String  curRecDateNC);
	
	@Transactional
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM NFSTransactionStatusReport " + 
			"where desticid='H01' " + 
			"and glStatus like '%CWDR%' and glStatusRev like '%CWRR%' " + 
			"and nfsStatus='00' and curRecDate=:curRecDateNC " + 
			"and substr(refNo,2,length(refNo)) in " + 
			"(select rrn from NFSVERIFREVERSALS_2 where iss='KTB' and txndate=:curRecDateNC) ",nativeQuery=true)
	public Integer getNFSLRCount(@Param("curRecDateNC") String  curRecDateNC);
	
	
	@Transactional
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) FROM NFSTransactionStatusReport " + 
			"where desticid='H01' " + 
			"and glStatus like '%CWDR%' and glStatusRev is null " + 
			"and nfsStatus<>'00' and curRecDate=:curRecDate and substr(refNo,2,length(refNo)) " + 
			"not in (select rrn from NFSVERIFREVERSALS_2 where iss='KTB' and txndate=:curRecDate)", nativeQuery=true)
	public Integer getNFSIssOverageAmount(@Param("curRecDate") String curRecDate);
	
}
