package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.SwitchTransactionStatusReport;

@Repository
public interface SwitchTransactionStatusReportRepository extends CrudRepository<SwitchTransactionStatusReport,Integer>
{
	@Modifying
	@Transactional
	@Query(value = "delete from SwitchTransactionStatusReport where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void deleteTxnStat(@Param("curRecDate") String curRecDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "insert into SwitchTransactionStatusReport "+
			"(txndateJulian,txntime,iOrA,pan,refNo,txnAmt,txnType, " + 
			"atmid,switchStatus,switchStatusRev,oReconStatus,dReconStatus,rrn,"+
			"originicid,desticid,swRevEntries,curRecDate,dReconStatus2,originalTxnType,msgType,acqBin,issBin,pcode,reqAmt,recAmt,locationVal,networkVal,accnum) " + 
			"(select txndate,txntime,i_a,cardNum,substr(stan,2,6),amount*0.01,txntype, " + 
			"entityId,originalRespCode,originalRevCode,oReconStatus,dReconStatus,substr(rrn,2,12),originicid, " + 
			"desticid,correction,:curRecDate,msgType,originalTxnType,msgType,tSource,tDestination,pcode,amount*0.01,sourceAmount,destinationAmount,sourceCurr,dum5 from SwitchIT "+
			"where receiveddate=:curRecDateConv and (originicid='A01' or originicid='A02') and (txntype='W' or txntype='D'))",
            nativeQuery=true
    )
	public void insertTxnStat1(@Param("curRecDate") String curRecDate,@Param("curRecDateConv") String curRecDateConv);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType,a.creditacc=b.creditAcc,a.debitacc=b.debitAcc,a.txndate=b.originalTxnDate  " + 
			"where (b.originicid='A01' or b.originicid='A02')" + 
			"and (b.originalTxnType='CWDR' or b.originalTxnType='NFS-CWDR' or b.originalTxnType='CRTR') " + 
			"and a.refNo=substr(b.stan,2,6) " + 
			"and a.txndateJulian=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat2(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport a,HostIT b " + 
			"set a.glStatusRev=b.originalTxnType  " + 
			"where (b.originicid='A01' or b.originicid='A02')" + 
			"and (b.originalTxnType='CWRR' or b.originalTxnType='NFS-CWRR' or b.originalTxnType='CRRR') " + 
			"and a.refNo=substr(b.stan,2,6) " + 
			"and a.txndateJulian=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat3(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport a,EJIT b " + 
			"set a.ejStatus=b.originalRespCode  " + 
			"where (b.originicid='A01' or b.originicid='A02') " + 
			"and a.refNo=substr(b.stan,2,6) " + 
			"and a.txndateJulian=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat3a(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport set glStatus='NA' where glStatus is null and curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat4(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport set glStatusRev='NA' where glStatusRev is null and curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat5(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport set txnchannel='NFS' where desticid='NF1' and curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat6(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport set txnchannel='OWN' where desticid='H01' and curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat7(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchTransactionStatusReport set txnchannel='VISA' where desticid='V01' and curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void insertTxnStat8(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from SwitchTransactionStatusReport where originicid='A01' and txndateJulian=:curRecDateConv and glStatus='NA' and switchStatus='0' and switchStatusRev in (93,0)", nativeQuery=true)
	public List<SwitchTransactionStatusReport> getLoroDetailsForATM(@Param("curRecDateConv") String curRecDateConv);
	
	@Query(value = "select * from SwitchTransactionStatusReport where originicid='A01' "
			+ "and curRecDate=:curRecDateConv and glStatus='NA' and switchStatus='0' "
			+ "and switchStatusRev in (93,0)", nativeQuery=true)
	public List<SwitchTransactionStatusReport> getLoroDetailsDayWise(@Param("curRecDateConv") String curRecDateConv);
	
	@Query(value = "select * from SwitchTransactionStatusReport where originicid='A01' " + 
			"and (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) " + 
			"between :curRecDateConv and :todate) and glStatus='NA' and switchStatus='0' " + 
			"and switchStatusRev in (93,0)", nativeQuery=true)
	public List<SwitchTransactionStatusReport> getLoroDetailsDayWiseRANGED(@Param("curRecDateConv") String curRecDateConv,
			@Param("todate") String todate);
	
	@Query(value = "select * from SwitchTransactionStatusReport where originicid='A01' "
			+ "and curRecDate=:curRecDateConv ", nativeQuery=true)
	public List<SwitchTransactionStatusReport> getTotalSwitchWithGL(@Param("curRecDateConv") String curRecDateConv);

	@Query(value = "select sum(cast(txnAmt as signed)) from SwitchTransactionStatusReport where originicid='A01' and "
			+ "(refNo between :frmStan and :toStan) and atmid=:entityId and glStatus='NA' and switchStatus='0' "
			+ "and switchStatusRev in (93,0) and dReconStatus2='210' ", nativeQuery=true)
	public String getLoroDetailsForATM1(@Param("entityId") String entityId,
			@Param("frmStan") String frmStan,@Param("toStan") String toStan);

	@Query(value = "select * from SwitchTransactionStatusReport where originicid='A02' and txndateJulian=:curRecDateConv and glStatus='NA' and switchStatus='0' and switchStatusRev in (93,0)", nativeQuery=true)
	public List<SwitchTransactionStatusReport> getLoroDetailsForBNA(@Param("curRecDateConv") String curRecDateConv);
	
	@Query(value = "select sum(cast(txnAmt as signed)) from SwitchTransactionStatusReport where originicid='A02' and desticid='NF1' and "
			+ "(refNo between :frmStan and :toStan) and atmid=:entityId and glStatus='NA' and switchStatus='0' and switchStatusRev in (93,0) and txntype='W' and dReconStatus2='210'", nativeQuery=true)
	public String getLoroDetailsForBNANFS(@Param("entityId") String entityId,
			@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Query(value = "select sum(cast(txnAmt as signed)) from SwitchTransactionStatusReport where originicid='A02' and desticid='H01' and "
			+ "(refNo between :frmStan and :toStan) and atmid=:entityId and glStatus='NA' and switchStatus='0' and switchStatusRev in (93,0) and txntype='W' and dReconStatus2='210'", nativeQuery=true)
	public String getLoroDetailsForBNAOWN(@Param("entityId") String entityId,
			@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Query(value = "select sum(cast(txnAmt as signed)) from SwitchTransactionStatusReport where originicid='A02' and desticid='V01' and "
			+ "(refNo between :frmStan and :toStan) and atmid=:entityId and glStatus='NA' and switchStatus='0' and switchStatusRev in (93,0) and txntype='W' and dReconStatus2='210'", nativeQuery=true)
	public String getLoroDetailsForBNAVISA(@Param("entityId") String entityId,
			@Param("frmStan") String frmStan,@Param("toStan") String toStan);
}
