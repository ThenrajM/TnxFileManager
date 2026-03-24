package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayGLTransactionStatusReport;

@Repository
public interface RupayGLTransactionStatusReportRepository extends CrudRepository<RupayGLTransactionStatusReport,Integer>
{
	
	@Query(value = "SELECT * FROM RupayGLTransactionStatusReport where rupayStatus='00' " + 
			"and glStatus='PRRR' and curRecDate=:curRecDate and " + 
			"debitAcc='0013510200005701' ",nativeQuery=true)
	public List<RupayGLTransactionStatusReport> getRPGLShgReport(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) FROM RupayGLTransactionStatusReport where rupayStatus='00' " + 
			"and glStatus='PRRR' and curRecDate=:curRecDate and " + 
			"debitAcc='0013510200005701' ",nativeQuery=true)
	public Integer getRupayGLShgCount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) FROM RupayGLTransactionStatusReport where rupayStatus='00' " + 
			"and glStatus='PRRR' and curRecDate=:curRecDate and " + 
			"debitAcc='0013510200005701'",nativeQuery=true)
	public Integer getRupayGLShgAmount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT * FROM RupayGLTransactionStatusReport where rupayStatus not in ('00','NA') " + 
			"and glStatus='PRCR' and curRecDate=:curRecDate " + 
			"and glStatusRev is null and creditAcc='0013510200005701'",nativeQuery=true)
	public List<RupayGLTransactionStatusReport> getRPGLOvgReport(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) FROM RupayGLTransactionStatusReport where rupayStatus not in ('00','NA') " + 
			"and glStatus='PRCR' and curRecDate=:curRecDate " + 
			"and glStatusRev is null and creditAcc='0013510200005701'",nativeQuery=true)
	public Integer getRupayGLOvgCount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) FROM RupayGLTransactionStatusReport where rupayStatus not in ('00','NA') " + 
			"and glStatus='PRCR' and curRecDate=:curRecDate " + 
			"and glStatusRev is null and creditAcc='0013510200005701'",nativeQuery=true)
	public Integer getRupayGLOvgAmount(@Param("curRecDate") String curRecDate);
	

	@Query(value="SELECT count(*) FROM RupayGLTransactionStatusReport where " + 
			"txndate<:nextDate and txntime<'230000' and originicid='RP1' and curRecDate=:curRecDate " + 
			"and rupayStatus='NA' and glStatus='PRCR' and substr(pan,1,6) not in ('652237','652329','817374') and glStatusRev is null",nativeQuery=true)
	public Integer getCarrFrwdRemCount(@Param("curRecDate") String curRecDate,@Param("nextDate") String nextDate);
	
	@Query(value="SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) FROM RupayGLTransactionStatusReport where " + 
			"txndate<:nextDate and txntime<'230000' and originicid='RP1' and curRecDate=:curRecDate " + 
			"and rupayStatus='NA' and glStatus='PRCR' and substr(pan,1,6) not in ('652237','652329','817374') and glStatusRev is null",nativeQuery=true)
	public Integer getCarrFrwdRemAmount(@Param("curRecDate") String curRecDate,@Param("nextDate") String nextDate);
	
	
	@Transactional
	@Modifying
	@Query(value="delete from RupayGLTransactionStatusReport where curRecDate=:curRecDate",nativeQuery=true)
	public void DeleteRupayGLTransactionReport(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="insert into RupayGLTransactionStatusReport " + 
			"(txndate,txntime,iOrA,pan,refNo,txnAmt,txnType, " + 
			"atmid,glStatus,originicid,debitAcc,creditAcc, " + 
			"desticid,txnDateJulian,ejStatus,curRecDate) " + 
			"(select txndate,txntime,i_a,cardNum,stan,amount,originalTxnType, " + 
			"entityId,dum1,originicid,debitAcc,creditAcc, " + 
			"desticid,txndate,cbsTranId,:curRecDate from HostIT where receiveddate=:receiveddate and originicid='RP1')",nativeQuery=true)
	public void InsertRupayGLTransactionReport(@Param("curRecDate") String curRecDate,
			@Param("receiveddate") String receiveddate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport set UID1=concat(txndate,atmid,substr(refNo,2,6),replace(txntime,':','')) " + 
			     "where curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport1(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport a join RUPAYIT b " + 
			"on a.UID1=b.dum3 " + 
			"set a.rupayStatus=b.originalRespCode " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " + 
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport2(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport set rupayStatus='NA' where rupayStatus is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport3(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport a join SwitchIT b " + 
			"on a.UID1=b.dum3 " + 
			"set " + 
			"a.switchStatus=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " +
			"and substr(b.msgType,1,1)='1' "+
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport4(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport a join SwitchIT b " + 
			"on a.UID1=b.dum3 " + 
			"set " + 
			"a.switchStatus=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " +
			"and substr(b.msgType,1,1)='2' "+
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport5(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport set switchStatus='NA' where switchStatus is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport5a(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport a join SwitchIT b " + 
			"on a.UID1=b.dum3 " + 
			"set " + 
			"a.switchStatusRev=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " +
			"and substr(b.msgType,1,1)='4' "+
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport5b(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport set switchStatusRev='NA' where switchStatusRev is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayGLTransactionReport5c(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport a join HostIT b " + 
			"on a.UID1=b.dum3 " + 
			"set a.glStatusRev='R' " + 
			"where b.receiveddate=:curRecDateCON and a.curRecDate=:curRecDate " + 
			"and b.dum1='PRRR' and a.glStatus='PRCR' ",nativeQuery=true)
	public void UpdateRupayGLTransactionReport6(@Param("curRecDate") String curRecDate,@Param("curRecDateCON") String curRecDateCON);
	
	@Transactional
	@Modifying
	@Query(value="update RupayGLTransactionStatusReport a join HostIT b " + 
			"on a.UID1=b.dum3 " + 
			"set a.glStatus='R' " + 
			"where b.receiveddate=:curRecDateCON and a.curRecDate=:curRecDate " + 
			"and b.dum1='PRRR' and a.glStatus='PRRR' ",nativeQuery=true)
	public void UpdateRupayGLTransactionReport7(@Param("curRecDate") String curRecDate,@Param("curRecDateCON") String curRecDateCON);
	
}
