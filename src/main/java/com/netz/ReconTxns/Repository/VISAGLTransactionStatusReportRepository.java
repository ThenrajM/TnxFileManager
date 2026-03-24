package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VISAGLTransactionStatusReport;

@Repository
public interface VISAGLTransactionStatusReportRepository extends CrudRepository<VISAGLTransactionStatusReport,Integer>
{
	
	@Transactional
	@Modifying
	@Query(value="delete from VISAGLTransactionStatusReport where curRecDate=:curRecDate",nativeQuery=true)
	public void DeleteVisaTransactionReport(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="insert into VISAGLTransactionStatusReport (txndate,txntime,iOrA,debitAcc,creditAcc,pan,refNo,txnAmt,txnType, " + 
			"atmid,settleStatus,txndateJulian,originicid,desticid,curRecDate) " + 
			"(select txndate,txntime,i_a,debitAcc,creditAcc,cardNum,concat(substr(txndate,2,length(txndate)),substr(txntime,1,2),substr(stan,2,length(stan))),amount,originalTxnType, " + 
			"entityId,'NA',originalTxnDate,originicid, " + 
			"desticid,:curRecDate from HostIT where receiveddate=:curRecDateCon and desticid='V01' and (originicid='A01' or originicid='A02'))",nativeQuery=true)
	public void InsertVisaTransactionReport(@Param("curRecDate") String curRecDate,@Param("curRecDateCon") String curRecDateCon);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,SwitchIT b " + 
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
	@Query(value="update VISAGLTransactionStatusReport a,VISAIT b " + 
			"set a.visaStatus=b.originalRespCode,a.msgType=b.msgType,a.settlementCurrCode=b.settlementCurrCode " + 
			"where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and b.msgType='0200' " + 
			"and a.txnType like '%CWDR%' " + 
			"and substr(a.refNo,7,length(a.refNo))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport2(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,VISAIT b " + 
			"set a.visaStatus=b.originalRespCode,a.msgType=b.msgType,a.settlementCurrCode=b.settlementCurrCode  " + 
			"where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and b.msgType='0420' " + 
			"and a.txnType like '%CWRR%' " + 
			"and substr(a.refNo,7,length(a.refNo))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport3(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,EJIT b " + 
			"set a.ejStatus=b.respCode " + 
			"where b.originicid='A01' and b.desticid='V01' " + 
			"and a.originicid='A01' " + 
			"and a.desticid='V01' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport4(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,SwitchIT b " + 
			"set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02 " + 
			"and a.desticid='V01' " + 
			"and a.refNo=substr(b.rrn,2,length(b.rrn)) " + 
			"and a.txntime=b.txntime " + 
			"and a.txndate=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport5(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,VISAIT b " + 
			"set a.visaStatus=b.originalRespCode,a.msgType=b.msgType,a.settlementCurrCode=b.settlementCurrCode " + 
			"where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='V01' " + 
			"and b.msgType='0200' " + 
			"and a.txnType like '%CWDR%' " + 
			"and substr(a.refNo,7,length(a.refNo))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport6(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,VISAIT b " + 
			"set a.visaStatus=b.originalRespCode,a.msgType=b.msgType,a.settlementCurrCode=b.settlementCurrCode " + 
			"where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='V01' " + 
			"and b.msgType='0420' " + 
			"and a.txnType like '%CWRR%' " + 
			"and substr(a.refNo,7,length(a.refNo))=substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.txntime=b.txntime and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport7(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport a,EJIT b " + 
			"set a.ejStatus=b.respCode " + 
			"where b.originicid='A02' and b.desticid='V01' " + 
			"and a.originicid='A02' " + 
			"and a.desticid='V01' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport8(@Param("curRecDate") String curRecDate);
	


	
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport set switchStatus='NA' where switchStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport10(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport set switchStatusRev='NA' where switchStatusRev is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport11(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport set ejStatus='NA' where ejStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport12(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport set visaStatus='NA' where visaStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport13(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport set debitAcc='NA' where debitAcc is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport14(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update VISAGLTransactionStatusReport set creditAcc='NA' where creditAcc is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport15(@Param("curRecDate") String curRecDate);
	
	
	
/////////////////////////////////////TO POPULATE IN VIEW REPORT-GETTING COUNT AND AMOUNTS/////////////////////////////////
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT  " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	
//////////////////////////////////////////////////////GL CHANGES TO BE MADE AND ONLY TOTAL SHOULD SHOW/////////////////
	/*
	 * @Query(value = "SELECT count(*) " + "FROM VISAGLTransactionStatusReport " +
	 * "where txntype='CWDR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBLCount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT count(*) " + "FROM VISAGLTransactionStatusReport " +
	 * "where txntype='CWRR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBLCount (@Param("curRecDate")
	 * String curRecDate);
	 */
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBLCount
	(@Param("curRecDate") String curRecDate);
	
	
	/*
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAGLTransactionStatusReport " + "where txntype='CWDR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBLAmount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAGLTransactionStatusReport " + "where txntype='CWRR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBLAmount (@Param("curRecDate")
	 * String curRecDate);
	 */
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBLAmount
	(@Param("curRecDate") String curRecDate);
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/////////////this is final gl///////////
	
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' " + 
			"and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBLCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' " + 
			"and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBLCount
	(@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' " + 
			"and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBLAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' " + 
			"and substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	////////////////////////////////////
	
	
	
	
	///////QUERY FOR KBNA STARTS
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIntRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0200' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT  " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where visaStatus='00' and msgType='0420' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaDomRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	
/////////////GL CHANGE IS THERE//////////////////////////////
	/*
	 * @Query(value = "SELECT count(*) " + "FROM VISAGLTransactionStatusReport " +
	 * "where txntype='CWDR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBNCount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT count(*) " + "FROM VISAGLTransactionStatusReport " +
	 * "where txntype='CWRR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBNCount (@Param("curRecDate")
	 * String curRecDate);
	 */
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBNCount
	(@Param("curRecDate") String curRecDate);
	
	
	/*
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAGLTransactionStatusReport " + "where txntype='CWDR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBNAmount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAGLTransactionStatusReport " + "where txntype='CWRR' and " +
	 * "settlementCurrCode<>'356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBNAmount (@Param("curRecDate")
	 * String curRecDate);
	 */
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' and " + 
			"settlementCurrCode='356' and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLDomRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	////////////////////////////////////////////////////////
	
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' " + 
			"and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBNCount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT count(*) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' " + 
			"and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBNCount
	(@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWDR' " + 
			"and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntSuccKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAGLTransactionStatusReport " + 
			"where txntype='CWRR' " + 
			"and substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIntRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	
	
	
	
	
	
	
	
	////////////////////VISA TXN QUERY LIST BOOLEAN TABLE////////////////////
	
	@Query(value = "select * from VISAGLTransactionStatusReport where txndate=:frmdate",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ000(@Param("frmdate") String frmdate);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where txndate=:frmdate and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ010(@Param("frmdate") String frmdate,@Param("txnamt") String txnamt);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where txndate=:frmdate and pan=:cardnum",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ001(@Param("frmdate") String frmdate,@Param("cardnum") String cardnum);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where txndate=:frmdate and pan=:cardnum and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ011(@Param("frmdate") String frmdate,@Param("txnamt") String txnamt,@Param("cardnum") String cardnum);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate between :frmdate and :todate)",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ100(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate between :frmdate and :todate) and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ110(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("txnamt") String txnamt);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate between :frmdate and :todate) and pan=:cardnum",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ101(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate between :frmdate and :todate) and pan=:cardnum and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQ111(@Param("frmdate") String frmdate,@Param("todate") String todate,
			@Param("txnamt") String txnamt,@Param("cardnum") String cardnum);
	
	
	////////////////////VISA TXN QUERY LIST BOOLEAN TABLE WITHOUT TXN DATE////////////////////
	@Query(value = "select * from VISAGLTransactionStatusReport ",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW000();
	
	@Query(value = "select * from VISAGLTransactionStatusReport where txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW010(@Param("txnamt") String txnamt);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where pan=:cardnum",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW001(@Param("cardnum") String cardnum);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where pan=:cardnum and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW011(@Param("txnamt") String txnamt,@Param("cardnum") String cardnum);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate=:todate)",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW100(@Param("todate") String todate);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate=:todate) and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW110(@Param("todate") String todate,@Param("txnamt") String txnamt);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate=:todate) and pan=:cardnum",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW101(@Param("todate") String todate,@Param("cardnum") String cardnum);
	
	@Query(value = "select * from VISAGLTransactionStatusReport where (txndate=:todate) and pan=:cardnum and txnAmt=:txnamt",nativeQuery=true)
	public List<VISAGLTransactionStatusReport> getVISAACQW111(@Param("todate") String todate,
			@Param("txnamt") String txnamt,@Param("cardnum") String cardnum);
	
	
	
}
