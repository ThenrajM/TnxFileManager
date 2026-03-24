package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VISAISSGLTransactionStatusReport;

@Repository
public interface VISAISSGLTransactionStatusReportRepository extends CrudRepository<VISAISSGLTransactionStatusReport,Integer>
{

	@Transactional
	@Modifying
	@Query(value="delete from VISAISSGLTransactionStatusReport where curRecDate=:curRecDate",nativeQuery=true)
	public void DeleteVisaTransactionReport(@Param("curRecDate") String curRecDate);


	@Transactional
	@Modifying
	@Query(value="insert into VISAISSGLTransactionStatusReport (UID1,txndate,txntime,iOrA,debitAcc,creditAcc,pan,refNo,txnAmt,txnType, " + 
			"atmid,dum2,txndateJulian,originicid,desticid,actionTaken,txnStatus,uctime,isskey,dum1,curRecDate) " + 
			"(select :curRecDateCon,txndate,txntime,i_a,debitAcc,creditAcc,cardNum,concat(substr(txndate,2,length(txndate)),substr(txntime,1,2),substr(stan,2,length(stan))),amount,dum1, " + 
			"entityId,fee,originalTxnDate,originicid, " + 
			"desticid,'PENDING','UNCLAIMED',(txndate+2),concat(cardNum,substr(stan,2,length(stan))),originalTxnType,:curRecDate from HostIT where receiveddate=:curRecDateCon and originicid='V01')",nativeQuery=true)
	public void InsertVisaTransactionReport(@Param("curRecDate") String curRecDate,@Param("curRecDateCon") String curRecDateCon);


	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport a,SwitchIT b " + 
			"set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode, " + 
			"a.oReconStatus=b.oReconStatus, " + 
			"a.dReconStatus=b.dReconStatus where b.originicid='V01' " + 
			"and a.originicid='V01' " + 
			"and substr(a.refNo,6,6)=b.stan and a.pan=b.cardNum " + 
			"and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport1(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport a,VISAIT b " + 
			"set a.visaStatus=b.reasonCode,a.msgType=b.msgType,a.settlementCurrCode=b.settlementCurrCode,a.dReconStatus2=b.receiveddate,"+
			"a.merchantName=b.merchantName,a.merchantCity=b.merchantCity,a.merchantCountryCode=b.merchantCountryCode," + 
			"a.merchantZipCode=b.merchantZipCode,a.merchantState=b.merchantState,a.postermcap=b.postermcap," + 
			"a.posentrymode=b.posentrymode,a.reimbursementAttr=b.reimbursementAttr,a.specialCondInd=b.specialCondInd," + 
			"a.settlementFlag=b.settlementFlag,a.chargebackReasonCode=b.chargebackReasonCode,a.centralProcDate=b.centralProcDate," + 
			"a.arn=b.arn,a.mcc=b.mcc,a.sourceAmount=b.sourceAmount," + 
			"a.destinationAmount=b.destinationAmount,a.sourceCurr=b.sourceCurr,a.destinationCurr=b.destinationCurr "+
			"where b.originicid='V01' " + 
			"and a.originicid='V01' " + 
			"and substr(a.refNo,6,length(a.refNo))=b.authCode " + 
			"and a.pan=b.cardNum and (a.curRecDate=:curRecDate or a.visaStatus='NA') "+
			"and substr(b.correction,length(b.correction)-2,length(b.correction))='050' ",nativeQuery=true)
	public void UpdateVisaTransactionReport2(@Param("curRecDate") String curRecDate);


	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport a,VISAIT b " + 
			"set a.visaStatus=b.reasonCode,a.msgType=b.msgType,a.settlementCurrCode=b.settlementCurrCode,a.dReconStatus2=b.receiveddate," + 
			"a.merchantName=b.merchantName,a.merchantCity=b.merchantCity,a.merchantCountryCode=b.merchantCountryCode," + 
			"a.merchantZipCode=b.merchantZipCode,a.merchantState=b.merchantState,a.postermcap=b.postermcap," + 
			"a.posentrymode=b.posentrymode,a.reimbursementAttr=b.reimbursementAttr,a.specialCondInd=b.specialCondInd," + 
			"a.settlementFlag=b.settlementFlag,a.chargebackReasonCode=b.chargebackReasonCode,a.centralProcDate=b.centralProcDate," + 
			"a.arn=b.arn,a.mcc=b.mcc,a.sourceAmount=b.sourceAmount," + 
			"a.destinationAmount=b.destinationAmount,a.sourceCurr=b.sourceCurr,a.destinationCurr=b.destinationCurr " + 
			"where b.originicid='V01' " + 
			"and a.originicid='V01' " + 
			"and a.txnType like '%PRRR%' " + 
			"and substr(a.refNo,7,length(a.refNo))=substr(b.stan,2,length(b.stan)) " + 
			"and a.pan=b.cardNum and (a.curRecDate=:curRecDate or a.visaStatus='NA') "+
			"and substr(b.correction,length(b.correction)-2,length(b.correction))='050' ",nativeQuery=true)
	public void UpdateVisaTransactionReport3(@Param("curRecDate") String curRecDate);


	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport a,EJIT b " + 
			"set a.ejStatus=b.respCode " + 
			"where b.originicid='V01' " + 
			"and a.originicid='V01' " + 
			"and substr(a.refNo,7,length(a.refNo)) =substr(b.stan,2,length(b.stan)) " + 
			"and a.txndate=b.txndate and a.atmid=b.entityId and a.curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport4(@Param("curRecDate") String curRecDate);



	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set switchStatus='NA' where switchStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport10(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set switchStatusRev='NA' where switchStatusRev is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport11(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set ejStatus='NA' where ejStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport12(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set visaStatus='NA' where visaStatus is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport13(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set debitAcc='NA' where debitAcc is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport14(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set creditAcc='NA' where creditAcc is null and curRecDate=:curRecDate",nativeQuery=true)
	public void UpdateVisaTransactionReport15(@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport set txnStatus='CLAIMED' where visaStatus<>'NA' and txnStatus='UNCLAIMED' ",nativeQuery=true)
	public void UpdateVisaTransactionReport16();

	@Transactional
	@Modifying
	@Query(value="update VISAISSGLTransactionStatusReport a join VISAISSGLTransactionStatusReport b " + 
			"on a.isskey=b.isskey set a.hostRev='R' where a.txnType='PRCR' AND b.txnType='PRRR' ",nativeQuery=true)
	public void UpdateVisaTransactionReport17();
	/////////////////////////////////////TO POPULATE IN VIEW REPORT-GETTING COUNT AND AMOUNTS/////////////////////////////////

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntSuccKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntRevKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomSuccKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomRevKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntSuccKBLAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntRevKBLAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomSuccKBLAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT  " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomRevKBLAmount
	(@Param("curRecDate") String curRecDate);

	//////////////////////////////////////////////////////GL CHANGES TO BE MADE AND ONLY TOTAL SHOULD SHOW/////////////////
	/*
	 * @Query(value = "SELECT count(*) " + "FROM VISAISSGLTransactionStatusReport " +
	 * "where txntype='PRCR' and " +
	 * "substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBLCount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT count(*) " + "FROM VISAISSGLTransactionStatusReport " +
	 * "where txntype='PRRR' and " +
	 * "substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBLCount (@Param("curRecDate")
	 * String curRecDate);
	 */

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomSuccKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomRevKBLCount
	(@Param("curRecDate") String curRecDate);


	/*
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAISSGLTransactionStatusReport " + "where txntype='PRCR' and " +
	 * "substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBLAmount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAISSGLTransactionStatusReport " + "where txntype='PRRR' and " +
	 * "substr(atmid,1,3)='KBL' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBLAmount (@Param("curRecDate")
	 * String curRecDate);
	 */

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomSuccKBLAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/////////////this is final gl///////////


	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' " + 
			"and originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntSuccKBLCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' " + 
			"and originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntRevKBLCount
	(@Param("curRecDate") String curRecDate);


	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' " + 
			"and originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntSuccKBLAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' " + 
			"and originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntRevKBLAmount
	(@Param("curRecDate") String curRecDate);
	////////////////////////////////////




	///////QUERY FOR KBNA STARTS
	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntSuccKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntRevKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomSuccKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomRevKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntSuccKBNAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssIntRevKBNAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomSuccKBNAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT  " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where visaStatus='00' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer visaIssDomRevKBNAmount
	(@Param("curRecDate") String curRecDate);

	/////////////GL CHANGE IS THERE//////////////////////////////
	/*
	 * @Query(value = "SELECT count(*) " + "FROM VISAISSGLTransactionStatusReport " +
	 * "where txntype='PRCR' and " +
	 * "substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBNCount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT count(*) " + "FROM VISAISSGLTransactionStatusReport " +
	 * "where txntype='PRRR' and " +
	 * "substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBNCount (@Param("curRecDate")
	 * String curRecDate);
	 */

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomSuccKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomRevKBNCount
	(@Param("curRecDate") String curRecDate);


	/*
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAISSGLTransactionStatusReport " + "where txntype='PRCR' and " +
	 * "substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntSuccKBNAmount (@Param("curRecDate")
	 * String curRecDate);
	 * 
	 * @Query(value = "SELECT " +
	 * "(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " +
	 * "FROM VISAISSGLTransactionStatusReport " + "where txntype='PRRR' and " +
	 * "substr(atmid,1,3)='KBN' and txndateJulian=:curRecDate"
	 * ,nativeQuery=true) public Integer GLIntRevKBNAmount (@Param("curRecDate")
	 * String curRecDate);
	 */

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomSuccKBNAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssDomRevKBNAmount
	(@Param("curRecDate") String curRecDate);
	////////////////////////////////////////////////////////


	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntSuccKBNCount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT count(*) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' and " + 
			"originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntRevKBNCount
	(@Param("curRecDate") String curRecDate);


	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRCR' " + 
			"and originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntSuccKBNAmount
	(@Param("curRecDate") String curRecDate);

	@Query(value = "SELECT " + 
			"(case when sum(txnAmt) is null then 0 else sum(txnAmt)*0.01 end) " + 
			"FROM VISAISSGLTransactionStatusReport " + 
			"where txntype='PRRR' " + 
			"and originicid='V01' and txndateJulian=:curRecDate",nativeQuery=true)
	public Integer GLIssIntRevKBNAmount
	(@Param("curRecDate") String curRecDate);


	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where txndate=:frmdate and visaStatus in ('NA','') and txnStatus='UNCLAIMED' and originicid='V01' and actionTaken='PENDING' and hostRev is null",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getPendingUnclaimedVISAISS(@Param("frmdate") String frmdate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where (txndate between :frmdate and :todate) and visaStatus in ('NA','') and txnStatus='UNCLAIMED' and originicid='V01' and actionTaken='PENDING' and hostRev is null",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getPendingUnclaimedVISAISS(@Param("frmdate") String frmdate,@Param("todate") String todate);

///////QUERIES TO GET UNCLAIMED REPORTS
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS000
	(@Param("frmdate") String frmdate,@Param("todate") String todate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01'  and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) "
			+ "and (cast(txnAmt as char)*0.01=:toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS001
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and (cast(txnAmt as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS010
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS011
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS100
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01=:toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS101
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS110
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('NA','') "
			+ "and txnStatus='UNCLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISS111
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt,@Param("toamt") String toamt);


///////////////////////QUERIES TO GET CLAIMED REPORTS
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED000
	(@Param("frmdate") String frmdate,@Param("todate") String todate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) "
			+ "and (cast(txnAmt as char)*0.01=:toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED001
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and (cast(txnAmt as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED010
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED011
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED100
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01=:toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED101
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED110
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSCLAIMED111
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

	/////////////////SEARCH BOOLEAN TABLE FOR DUP CLAIMS
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and "
			+ "hostRev is null and (UID1 between :frmdate and :todate)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED000
	(@Param("frmdate") String frmdate,@Param("todate") String todate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) "
			+ "and (cast(txnAmt as char)*0.01=:toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED001
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and (cast(txnAmt as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED010
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED011
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED100
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01=:toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED101
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED110
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where visaStatus in ('00') "
			+ "and txnStatus='CLAIMED' and originicid='V01' and txnType='PRCR' and dum2='D' and  "
			+ "hostRev is null and (UID1 between :frmdate and :todate) and pan=:cardnum and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISAISSDUPCLAIMED111
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

	
	
	///////////////////BOOLEAN FOR TRANSACTION QUERY
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0000(@Param("cardnum") String cardnum);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (cast(txnAmt as char)*0.01=:toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0001(@Param("cardnum") String cardnum,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (cast(txnAmt as char)*0.01=:frmamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0010(@Param("cardnum") String cardnum,@Param("frmamt") String frmamt);
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (cast(txnAmt as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0011(@Param("cardnum") String cardnum,@Param("frmamt") String frmamt,@Param("toamt") String toamt);
	
	
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate=:todate ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0100(@Param("cardnum") String cardnum,@Param("todate") String todate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate:todate and (cast(txnAmt as char)*0.01=:toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0101(@Param("cardnum") String cardnum,@Param("todate") String todate,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate:todate and (cast(txnAmt as char)*0.01=:frmamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0110(@Param("cardnum") String cardnum,@Param("todate") String todate,@Param("frmamt") String frmamt);
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate:todate and (cast(txnAmt as char)*0.01 between :frmamt and :toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY0111(@Param("cardnum") String cardnum,@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);
	
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate=:frmdate",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1000(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate=:frmdate and txndate=:frmdate and (cast(txnAmt as char)*0.01=:toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1001(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate=:frmdate and (cast(txnAmt as char)*0.01=:frmamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1010(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,@Param("frmamt") String frmamt);
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and txndate=:frmdate and (cast(txnAmt as char)*0.01 between :frmamt and :toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1011(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);
	
	
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (txndate between :frmdate and :todate) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1100(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,@Param("todate") String todate);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (txndate between :frmdate and :todate) and (cast(txnAmt as char)*0.01=:toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1101(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("toamt") String toamt);

	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (txndate between :frmdate and :todate) and (cast(txnAmt as char)*0.01=:frmamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1110(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt);
	
	@Query(value = "SELECT * FROM VISAISSGLTransactionStatusReport where "
			+ "originicid='V01' and pan=:cardnum and (txndate between :frmdate and :todate) and (cast(txnAmt as char)*0.01 between :frmamt and :toamt) ",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY1111(@Param("cardnum") String cardnum,@Param("frmdate") String frmdate,
			@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

	
	////////////////////////HOTEL TIPS RECORD
	
	@Query(value = "SELECT * FROM " + 
			"KblReconTxns.VISAISSGLTransactionStatusReport where visaStatus<>'NA' " + 
			"and txnAmt<>destinationAmount and settlementFlag='8' and dReconStatus2=:curRecDate "+
			"and hostRev is null",nativeQuery=true)
	public List<VISAISSGLTransactionStatusReport> getHotelTipsTxns(@Param("curRecDate") String curRecDate);
	
}
