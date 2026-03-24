package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.GLSwitchTransactionStatusReport;

@Repository
public interface GLSwitchTransactionStatusReportRepository extends CrudRepository<GLSwitchTransactionStatusReport,Integer> 
{
	
	@Modifying
	@Transactional
	@Query(value = "delete from GLSwitchTransactionStatusReport where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void deleteTxnStat(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into GLSwitchTransactionStatusReport (UID1,txndate,txntime,iOrA,pan,accNo,refNo,txnAmt,txnType,txnGroup,atmid,revEntries, " + 
			"tranId,glBalance,originicid,desticid,txndateJulian,curRecDate) " + 
			"(select concat(entityId,substr(stan,2,length(stan)),round(cast(amount as unsigned)/100)), " + 
			"originalTxnDate,txntime,i_a,cardNum,debitAcc,stan,round(cast(amount as unsigned)/100),originalTxnType,txnGroup,entityId,fee,cbsTranId, " + 
			"atmRunningBal,originicid,desticid,txndate,:curRecDate from HostIT " + 
			"where receiveddate=:curRecDateConv and (originicid='A01') and (txntype='W') and (substr(entityId,1,3)='KBL'))",
            nativeQuery=true
    )
	public void insertTxnStat1(@Param("curRecDate") String curRecDate,@Param("curRecDateConv") String curRecDateConv);

	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport a,SwitchIT b set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode,a.oReconStatus=b.oReconStatus,a.dReconStatus2=b.dReconStatus2, " + 
			"a.dReconStatus=b.dReconStatus,a.ejReceivedStatus=b.fee,a.swRevEntries=b.correction " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and a.txntime=b.txntime and a.refNo=b.stan " + 
			"and a.atmid=b.entityId and (substr(b.entityId,1,3)='KBL') " + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat1(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set switchStatus='NA' where " + 
			"switchStatus is null and curRecDate=:curRecDate and iOrA='A'",
            nativeQuery=true
    )
	public void updateTxnStat2(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport a,EJIT b set a.ejStatus=b.respCode " + 
			"where a.originicid=b.originicid " + 
			"and a.txnDateJulian=b.txndate and substr(a.refNo,2,length(a.refNo))=substr(b.stan,2,length(b.stan)) "+
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBL') " + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat3(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set ejStatus='NA' " + 
			"where ejStatus is null and curRecDate=:curRecDate and iOrA='A'",
            nativeQuery=true
    )
	public void updateTxnStat4(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport a,VISAIT b set a.icStatus=b.originalRespCode "+ 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and substr(a.refNo,2,length(a.refNo))=substr(b.stan,length(b.stan)-5,length(b.stan)) " + 
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBL') " + 
			"and a.desticid='V01'and a.curRecDate=:curRecDate and b.i_a='A' ",
            nativeQuery=true
    )
	public void updateTxnStat5(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set icStatus='NA' " + 
			"where icStatus is null and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat6(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport a,NFSIT b set a.icStatus=b.originalRespCode " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and substr(a.refNo,2,length(a.refNo))=substr(b.stan,length(b.stan)-5,length(b.stan)) " + 
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBL') " + 
			"and a.desticid='NF1' and a.curRecDate=:curRecDate and b.i_a='A' ",
            nativeQuery=true
    )
	public void updateTxnStat7(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set icStatus='NA' " + 
			"where icStatus is null and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat8(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set txnChannel='NFS' where desticid='NF1' and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat9(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set txnChannel='OWN' where desticid='H01' and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat10(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set txnChannel='VISA' where desticid='V01' and curRecDate=:curRecDate and iOrA='A' ",
            nativeQuery=true
    )
	public void updateTxnStat11(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set ejReceivedStatus='EJNR' where curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat12(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set icStatus=concat(atmid,'_ej',replace(txndate,'-','')) where curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat13(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update KblReconTxns.GLSwitchTransactionStatusReport a join KblReconciliation.downloadstatistics b on a.icStatus=b.filename "+ 
			       "set a.ejReceivedStatus='EJRD' where a.curRecDate=:curRecDate and b.fileSize<>'0'",
            nativeQuery=true
    )
	public void updateTxnStat14(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLSwitchTransactionStatusReport set icStatus='NA' where curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat15(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from GLSwitchTransactionStatusReport where originicid='A01' "
			+ "and curRecDate=:curRecDateConv ", nativeQuery=true)
	public List<GLSwitchTransactionStatusReport> getTotalSwitchWithGL(@Param("curRecDateConv") String curRecDateConv);
	
	@Query(value = "select * from GLSwitchTransactionStatusReport where originicid='A01' "
			+ "and txndateJulian=:curRecDateConv ", nativeQuery=true)
	public List<GLSwitchTransactionStatusReport> getTotalSwitchWithGLTxndate(@Param("curRecDateConv") String curRecDateConv);
}
