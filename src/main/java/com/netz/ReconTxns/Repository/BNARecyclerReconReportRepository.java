package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.BNARecyclerReconReport;

@Repository
public interface BNARecyclerReconReportRepository extends CrudRepository<BNARecyclerReconReport,Integer>
{
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set settledClaim=settledClaim+:settledAmt"
			+ ",pendingExcessCash=pendingExcessCash-:settledAmt where bnaId=:bnaid and txndate=:recondate ",
            nativeQuery=true
    )
    public void markucInSummary(@Param("settledAmt") String settledAmt,
    		@Param("recondate") String recondate,@Param("bnaid") String bnaid);
	
	@Transactional
	@Query(value = "select sum(excessCash) from BNARecyclerReconReport where txndate=:recondate and activityType=:activityType", nativeQuery = true)
	public String getBNATOTALEXCESS(@Param("recondate")String recondate,@Param("activityType") String activityType);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where txndate=:txndate and bnaId=:bnaId", nativeQuery = true)
	public List<BNARecyclerReconReport> getBNARecyclerReconReport(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where txndate=:txndate and bnaId=:bnaId", nativeQuery = true)
	public BNARecyclerReconReport getExactBNAValue(@Param("txndate") String txndate,
			@Param("bnaId") String bnaId);
	
	@Transactional
	@Query(value = "SELECT vaultName,sum(cbrCash),sum(cashloaded),count(*),txndate FROM BNARecyclerReconReport " + 
				"where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and activityType='Vaulting' group by txndate,vaultName", nativeQuery = true)
	public List<Object[]> getVaulWiseTotal(@Param("frmdate") String frmdate);

	@Transactional
	@Query(value = "SELECT vaultName,sum(cbrCash),sum(cashloaded),count(*),txndate FROM BNARecyclerReconReport " + 
				"where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and activityType='Vaulting' group by txndate,vaultName", nativeQuery = true)
	public List<Object[]> getVaulWiseTotal(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where txndate=:txndate and activityType=:activityType", nativeQuery = true)
	public List<BNARecyclerReconReport> getBnaList(@Param("txndate")String txndate,@Param("activityType") String activityType);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where txndate=:txndate and activityType=:activityType and bnaId=:bnaId", nativeQuery = true)
	public List<BNARecyclerReconReport> getBnaList2(@Param("txndate")String txndate,@Param("activityType") String activityType,@Param("bnaId") String bnaId);
	
	
	@Modifying
	@Transactional
	@Query(value = "delete FROM KblReconTxns.BNARecyclerReconReport where txndate=:txndate",
            nativeQuery=true
    )
    public void deleteBNARR1(@Param("txndate") String txndate);
	
	
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNARecyclerReconReport(filename,bywhom,remarks,txndate, " + 
			"activityType,bnaId,openingBalance, " + 
			"cbrCash,cashloaded,closingBal,eodDate,eodTime,vaultName,refNo,cbrDeposit,cbrWithdrawals,cbrRetained,cbrOverage,cbrShortage) " + 
			"(Select 'BNAREPORT','root','NA',DATE1,typeOfVisit,atmid,opngAmt, " + 
			"bClsAmt,loadAmt,clsAmt,lastTxnDate,lastTxnTime,zone,lastTxnNo,depositAmt,dispAmt,purgeAmt,ovrgAmt,shtgAmt " + 
			"from BNACRACLStatus where hopperNo='5' " + 
			"and DATE1=:txndate)",
            nativeQuery=true
    )
    public void InsertBNARR1(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNARecyclerReconReport(filename,bywhom,remarks,txndate, " + 
			"activityType,bnaId,openingBalance, " + 
			"cbrCash,cashloaded,closingBal,eodDate,eodTime) " + 
			"(Select 'BNAREPORT','root','NA',DATE1,typeOfVisit,atmid,opngAmt, " + 
			"bClsAmt,loadAmt,clsAmt,lastTxnDate,lastTxnTime " + 
			"from BNACRACLStatus where hopperNo='5' and typeOfVisit<>'Vaulting' " + 
			"and DATE1=:txndate)",
            nativeQuery=true
    )
    public void InsertBNARR1Old(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport a join KblReconMaster.AtmMaster b " + 
			"on a.bnaId=b.atmid " + 
			"set a.accNum=b.cashInAtmAcNo " + 
			"where a.txndate=:txndate and substr(b.atmid,1,3)='KBN' ",
            nativeQuery=true
    )
    public void UpdateBNARR1(@Param("txndate") String txndate);

	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport a join BNABranchDeposit b " + 
			"on a.accNum=b.accNum " + 
			"set a.bnaLocation=b.accName,a.branchDeposit=b.evacuatedAmt " + 
			"where a.txndate=:txndate and b.repDate=:txndate",
            nativeQuery=true
    )
    public void UpdateBNARR2(@Param("txndate") String txndate);

	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set branchDeposit='0' " + 
			"where txndate=:txndate and branchDeposit is null",
            nativeQuery=true
    )
    public void UpdateBNARR2a(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set openingBalance=replace(openingBalance,'.0',''), " + 
			"cbrCash=replace(cbrCash,'.0',''), " + 
			"cashLoaded=replace(cashLoaded,'.0',''), " + 
			"closingBal=replace(closingBal,'.0','') " + 
			"where txndate=:txndate",
            nativeQuery=true
    )
    public void UpdateBNARR3(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set checkCol='CHECK' where checkCol is null and txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR4(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set checkCol='CHECK' where checkCol is null and txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR4ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash='0' where excessCash is null and txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR5(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash='0' where excessCash is null and txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR5ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set settledClaim='0' where settledClaim is null and txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR6(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set settledClaim='0' where settledClaim is null and txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR6ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash='0' where pendingExcessCash is null and txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR7(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash='0' where pendingExcessCash is null and txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR7ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set glDeposits='0' where glDeposits is null and txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR8(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set glDeposits='0' where glDeposits is null and txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR8ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set glWithdrawals='0' where glWithdrawals is null and txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR9(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set glWithdrawals='0' where glWithdrawals is null and txndate=:txndate and bnaId=:bnaId ",
            nativeQuery=true
    )
    public void UpdateBNARR9ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set netGlBal=((cast(openingBalance as signed) " + 
			"+cast(glDeposits as signed)) " + 
			"-cast(totalglwithdrawals as signed)) where txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR10(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set netGlBal=((cast(openingBalance as signed) " + 
			"+cast(glDeposits as signed)) " + 
			"-cast(totalglwithdrawals as signed)) where txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR10ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set checkCol= " + 
			"(case when branchDeposit=cbrCash then 'OK' else 'CHECK' end) " + 
			"where txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR11(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set checkCol= " + 
			"(case when branchDeposit=cbrCash then 'OK' else 'CHECK' end) " + 
			"where txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR11ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set checkCol='OK' " + 
			"where txndate=:txndate and activityType='Vaulting' ",
            nativeQuery=true
    )
    public void UpdateBNARR11a(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set checkCol='OK' " + 
			"where txndate=:txndate and activityType='Vaulting' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR11aATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set eodPerformance=(case when cbrCash='0' then 'NO EOD' else 'EOD' end) " + 
			"where txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR11b(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set eodPerformance=(case when cbrCash='0' then 'NO EOD' else 'EOD' end) " + 
			"where txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR11bATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set eodPerformance=(case when branchDeposit='0' then 'NO EOD' else 'EOD' end) " + 
			"where txndate=:txndate and activityType<>'Vaulting'",
            nativeQuery=true
    )
    public void UpdateBNARR11c(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set eodPerformance=(case when branchDeposit='0' then 'NO EOD' else 'EOD' end) " + 
			"where txndate=:txndate and activityType<>'Vaulting' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR11cATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash= " + 
			"(case when eodPerformance='EOD' then(cast(branchDeposit as signed) " + 
			"-cast(netGlBal as signed)) else '0' end) where txndate=:txndate ",
            nativeQuery=true
    )
    public void UpdateBNARR12(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash= " + 
			"(case when eodPerformance='EOD' then(cast(branchDeposit as signed) " + 
			"-cast(netGlBal as signed)) else '0' end) where txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR12ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash=(cast(excessCash as signed) " + 
			"-cast(settledClaim as signed)) where txndate=:txndate",
            nativeQuery=true
    )
    public void UpdateBNARR13(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash=(cast(excessCash as signed) " + 
			"-cast(settledClaim as signed)) where txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR13ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash=(cast(cbrCash as signed) " + 
			"-cast(netGlBal as signed)) where txndate=:txndate and activityType='Vaulting' and eodPerformance='EOD'",
            nativeQuery=true
    )
    public void UpdateBNARR14(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash=(cast(cbrCash as signed) " + 
			"-cast(netGlBal as signed)) where txndate=:txndate and activityType='Vaulting' and eodPerformance='EOD' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR14ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash=(cast(cbrCash as signed) " + 
			"-cast(netGlBal as signed)) where txndate=:txndate and activityType='Vaulting' and eodPerformance='EOD'",
            nativeQuery=true
    )
    public void UpdateBNARR15(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash=(cast(cbrCash as signed) " + 
			"-cast(netGlBal as signed)) where txndate=:txndate and activityType='Vaulting' and eodPerformance='EOD' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR15ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash='0' where txndate=:txndate and eodPerformance='NO EOD'",
            nativeQuery=true
    )
    public void UpdateBNARR16(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set excessCash='0' where txndate=:txndate and eodPerformance='NO EOD' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR16ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash='0' where txndate=:txndate and eodPerformance='NO EOD'",
            nativeQuery=true
    )
    public void UpdateBNARR17(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set pendingExcessCash='0' where txndate=:txndate and eodPerformance='NO EOD' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR17ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set netGlBal='0' where txndate=:txndate and eodPerformance='NO EOD'",
            nativeQuery=true
    )
    public void UpdateBNARR18(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set netGlBal='0' where txndate=:txndate and eodPerformance='NO EOD' and bnaId=:bnaId",
            nativeQuery=true
    )
    public void UpdateBNARR18ATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set eodDate=:eodDate,refNo=:refNo where txndate=:txndate and bnaId=:atmid and eodPerformance='EOD' ",
            nativeQuery=true
    )
    public void UpdateBNARR19(@Param("txndate") String txndate,@Param("atmid") String atmid,@Param("refNo") String refNo,@Param("eodDate") String eodDate);

	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set glDeposits=:amount,eodPerformance=:eod where bnaId=:entityId and txndate=:txndate",
            nativeQuery=true
    )
    public void saveDeposits(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate,@Param("eod") String eod);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set glWithdrawals=:amount,eodPerformance=:eod where bnaId=:entityId and txndate=:txndate",
            nativeQuery=true
    )
    public void saveWDLS(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate,@Param("eod") String eod);

	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set nfsloro=:amount where bnaId=:entityId and txndate=:txndate",
            nativeQuery=true
    )
    public void saveNFSLORO(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate);


	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set ownloro=:amount where bnaId=:entityId and txndate=:txndate",
            nativeQuery=true
    )
    public void saveATMLORO(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate);


	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set visaloro=:amount where bnaId=:entityId and txndate=:txndate",
            nativeQuery=true
    )
    public void saveVISALORO(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set visaloro='0',nfsloro='0',ownloro='0',totalglwithdrawals='0' "
			+ "where txndate=:txndate",
            nativeQuery=true
    )
    public void initialLoro(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set totalglwithdrawals=(cast(glWithdrawals as signed)+cast(ownloro as signed)"
			+ "+cast(nfsloro as signed)+cast(visaloro as signed)) "
			+ "where txndate=:txndate",
            nativeQuery=true
    )
    public void updateFinalGLWDL(@Param("txndate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNARecyclerReconReport set totalglwithdrawals=(cast(glWithdrawals as signed)+cast(ownloro as signed)"
			+ "+cast(nfsloro as signed)+cast(visaloro as signed)) "
			+ "where txndate=:txndate and bnaId=:bnaId",
            nativeQuery=true
    )
    public void updateFinalGLWDLATMID(@Param("txndate") String txndate,@Param("bnaId") String bnaId);
	
	
	//////////////RECYCLER RECON REPORT BOOLEAN
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and activityType=:activityType", nativeQuery = true)
	public List<BNARecyclerReconReport> getBNARecyclerReconReport00(@Param("frmdate") String frmdate
			,@Param("activityType") String activityType);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and activityType=:activityType and bnaId=:bnaId ", nativeQuery = true)
	public List<BNARecyclerReconReport> getBNARecyclerReconReport01(@Param("frmdate") String frmdate
			,@Param("activityType") String activityType,@Param("bnaId") String bnaId);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between "
			+ ":frmdate and :todate) and activityType=:activityType", nativeQuery = true)
	public List<BNARecyclerReconReport> getBNARecyclerReconReport10(@Param("frmdate") String frmdate,@Param("todate") String todate
			,@Param("activityType") String activityType);
	
	@Transactional
	@Query(value = "select * from BNARecyclerReconReport where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between "
			+ ":frmdate and :todate) and activityType=:activityType and bnaId=:bnaId ", nativeQuery = true)
	public List<BNARecyclerReconReport> getBNARecyclerReconReport11(@Param("frmdate") String frmdate,@Param("todate") String todate
			,@Param("activityType") String activityType,@Param("bnaId") String bnaId);


}
