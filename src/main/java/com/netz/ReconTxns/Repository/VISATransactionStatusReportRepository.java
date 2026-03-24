/*package com.netz.ReconTxns.Repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.netz.ReconTxns.Model.VISATransactionStatusReport;

@Repository
public interface VISATransactionStatusReportRepository extends CrudRepository<VISATransactionStatusReport,Integer>
{
	
	@Transactional
	@Modifying
	@Query(value="delete from VISATransactionStatusReport where curRecDate=:curRecDate",nativeQuery=true)
	public void DeleteVisaTransactionReport(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="insert into VISATransactionStatusReport (txndate,txntime,iOrA,pan,refNo,txnAmt,txnType, " + 
			"atmid,visaStatus,originicid,settlementCurrCode, " + 
			"desticid,curRecDate) " + 
			"(select txndate,txntime,i_a,cardNum,rrn,amount,msgType, " + 
			"entityId,originalRespCode,originicid,settlementCurrCode, " + 
			"desticid,:curRecDate from VISAIT where txndate=:curRecDateCon)",nativeQuery=true)
	public void InsertVisaTransactionReport(@Param("curRecDate") String curRecDate,@Param("curRecDateCon") String curRecDateCon);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,SwitchIT b " + 
			"set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and a.refNo=substr(b.rrn,2,length(b.rrn)) " + 
			"and a.txntime=b.txntime " + 
			"and a.txndate=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport1(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType, " + 
			"a.creditAcc=b.creditAcc, " + 
			"a.debitAcc=b.debitAcc " + 
			"where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and a.txntype='0200' " + 
			"and b.originalTxnType like '%CWDR%' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport2(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType, " + 
			"a.creditAcc=b.creditAcc, " + 
			"a.debitAcc=b.debitAcc " + 
			"where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and a.txntype='0420' " + 
			"and b.originalTxnType like '%CWRR%' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport3(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,EJIT b " + 
			"set a.ejStatus=b.respCode " + 
			"where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport4(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,SwitchIT b " + 
			"set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='V01' " + 
			"and a.refNo=substr(b.rrn,2,length(b.rrn)) " + 
			"and a.txntime=b.txntime " + 
			"and a.txndate=b.txndate " + 
			"and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport5(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType, " + 
			"a.creditAcc=b.creditAcc, " + 
			"a.debitAcc=b.debitAcc " + 
			"where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='V01' " + 
			"and a.txntype='0200' " + 
			"and b.originalTxnType like '%CWDR%' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport6(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport a,HostIT b " + 
			"set a.glStatus=b.originalTxnType, " + 
			"a.creditAcc=b.creditAcc, " + 
			"a.debitAcc=b.debitAcc " + 
			"where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='V01' " + 
			"and a.txntype='0420' " + 
			"and b.originalTxnType like '%CWRR%' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport7(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set glStatus='NA' where glStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport8(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set glStatusRev='NA' where glStatusRev is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport9(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set switchStatus='NA' where switchStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport10(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set switchStatusRev='NA' where switchStatusRev is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport11(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set ejStatus='NA' where ejStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport12(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set visaStatus='NA' where visaStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport13(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set debitAcc='NA' where debitAcc is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport14(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISATransactionStatusReport set creditAcc='NA' where creditAcc is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport15(@Param("curRecDate") String curRecDate);
	
	
	

	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT  " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	

	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBLCount
	(@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	///////QUERY FOR KBNA STARTS
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT  " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where visaStatus='00' and txntype='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	

	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBNCount
	(@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.1 end) " + 
			"FROM VISATransactionStatusReport " + 
			"where glStatus='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and curRecDate=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	
}*/
