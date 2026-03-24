package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayTransactionStatusReport;

@Repository
public interface RupayTransactionStatusReportRepository extends CrudRepository<RupayTransactionStatusReport,Integer>
{
	@Query(value = "select * from RupayTransactionStatusReport where curRecDate=:curRecDate",nativeQuery=true)
	public List<RupayTransactionStatusReport> getTransactionStatusReport(@Param("curRecDate") String curRecDate);

	@Query(value = "select * from RupayTransactionStatusReport where rupayStatus='00' " + 
			"and glStatusRev='PRRR' and curRecDate=:curRecDate and debitAcc='0013510200005701' " + 
			"and UID1 not in (select UID1 from RupayGLTransactionStatusReport where rupayStatus='00' " + 
			"and glStatus='PRRR' and curRecDate=:curRecDate " + 
			"and debitAcc='0013510200005701') ",nativeQuery=true)
	public List<RupayTransactionStatusReport> getShgReport(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select count(*) from RupayTransactionStatusReport where rupayStatus='00' " + 
			"and glStatusRev='PRRR' and curRecDate=:curRecDate and debitAcc='0013510200005701' " + 
			"and UID1 not in (select UID1 from RupayGLTransactionStatusReport where rupayStatus='00' " + 
			"and glStatus='PRRR' and curRecDate=:curRecDate " + 
			"and debitAcc='0013510200005701') ",nativeQuery=true)
	public Integer getRupayShgCount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) from RupayTransactionStatusReport where rupayStatus='00' " + 
			"and glStatusRev='PRRR' and curRecDate=:curRecDate and debitAcc='0013510200005701' " + 
			"and UID1 not in (select UID1 from RupayGLTransactionStatusReport where rupayStatus='00' " + 
			"and glStatus='PRRR' and curRecDate=:curRecDate " + 
			"and debitAcc='0013510200005701') ",nativeQuery=true)
	public Integer getRupayShgAmount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT * FROM RupayTransactionStatusReport where rupayStatus<>'00' " + 
			"and glStatus='PRCR' and glStatusRev='NA' and curRecDate=:curRecDate and creditAcc='0013510200005701' " + 
			"and UID1 not in " + 
			"(SELECT UID1 FROM RupayGLTransactionStatusReport where rupayStatus<>'00' " + 
			"and glStatus='PRCR' and curRecDate=:curRecDate " + 
			"and glStatusRev is null and creditAcc='0013510200005701')",nativeQuery=true)
	public List<RupayTransactionStatusReport> getOvgReport(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) FROM RupayTransactionStatusReport where rupayStatus<>'00' " + 
			"and glStatus='PRCR' and glStatusRev='NA' and curRecDate=:curRecDate and creditAcc='0013510200005701' " + 
			"and UID1 not in " + 
			"(SELECT UID1 FROM RupayGLTransactionStatusReport where rupayStatus<>'00' " + 
			"and glStatus='PRCR' and curRecDate=:curRecDate " + 
			"and glStatusRev is null and creditAcc='0013510200005701')",nativeQuery=true)
	public Integer getRupayOvgCount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) FROM RupayTransactionStatusReport where rupayStatus<>'00' " + 
			"and glStatus='PRCR' and glStatusRev='NA' and curRecDate=:curRecDate and creditAcc='0013510200005701' " + 
			"and UID1 not in " + 
			"(SELECT UID1 FROM RupayGLTransactionStatusReport where rupayStatus<>'00' " + 
			"and glStatus='PRCR' and curRecDate=:curRecDate " + 
			"and glStatusRev is null and creditAcc='0013510200005701')",nativeQuery=true)
	public Integer getRupayOvgAmount(@Param("curRecDate") String curRecDate);
		
	@Transactional
	@Modifying
	@Query(value="delete from RupayTransactionStatusReport where curRecDate=:curRecDate",nativeQuery=true)
	public void DeleteRupayTransactionReport(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="insert into RupayTransactionStatusReport " + 
			"(txndate,txntime,iOrA,pan,refNo,txnAmt,txnType," + 
			"atmid,rupayStatus,originicid," + 
			"desticid,txnDateJulian,curRecDate) " + 
			"(select txndate,txntime,i_a,cardNum,rrn,amount,originalTxnType," + 
			"entityId,originalRespCode,originicid," + 
			"desticid,txndate,:curRecDate from RUPAYIT where receiveddate=:receiveddate)",nativeQuery=true)
	public void InsertRupayTransactionReport(@Param("curRecDate") String curRecDate,
			@Param("receiveddate") String receiveddate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set UID1=concat(txndate,atmid,substr(refNo,8,6),replace(txntime,':','')) where curRecDate=:curRecDate ",nativeQuery=true)
	public void UpdateRupayTransactionReport1(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport a join HostIT b " + 
			"on a.UID1=b.dum3 " + 
			"set a.glStatus=b.dum1,a.debitAcc=b.debitAcc,a.creditAcc=b.creditAcc,a.ejStatus=b.cbsTranId " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " + 
			"and b.dum1='PRCR' " + 
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport2(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set glStatus='NA' where glStatus is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport3(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport a join HostIT b " + 
			"on a.UID1=b.dum3 " + 
			"set a.glStatusRev=b.dum1,a.debitAcc=b.debitAcc,a.creditAcc=b.creditAcc,a.ejStatus=b.cbsTranId " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " + 
			"and b.dum1='PRRR' " + 
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport4(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set glStatusRev='NA' where glStatusRev is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport5(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set debitAcc='NA' where debitAcc is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport6(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set creditAcc='NA' where creditAcc is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport6a(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport a join SwitchIT b " + 
			"on a.UID1=b.dum3 " + 
			"set " + 
			"a.switchStatus=b.originalRespCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " + 
			"and substr(b.msgType,1,1)='2' " + 
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport7(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport a join SwitchIT b " + 
			"on a.UID1=b.dum3 " + 
			"set " + 
			"a.switchStatus=b.originalRespCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " + 
			"and substr(b.msgType,1,1)='1' " + 
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport8(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set switchStatus='NA' where switchStatus is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport9(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport a join SwitchIT b " + 
			"on a.UID1=b.dum3 " + 
			"set " + 
			"a.switchStatusRev=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus " + 
			"where b.originicid='RP1' and b.desticid='H01' " + 
			"and a.originicid='RP1' " + 
			"and a.desticid='H01' " + 
			"and substr(b.msgType,1,1)='4' " + 
			"and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport10(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update RupayTransactionStatusReport set switchStatusRev='NA' where switchStatusRev is null " + 
			"and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateRupayTransactionReport11(@Param("curRecDate") String curRecDate);	
	
}
