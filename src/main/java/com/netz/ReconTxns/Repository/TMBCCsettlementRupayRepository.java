package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.RupayPresentmentTable;

@Repository
public interface TMBCCsettlementRupayRepository extends CrudRepository<RupayPresentmentTable,Integer> 
{
//------//-------------------Domestic------------------//-------------------Domestic------------------//-------------------Domestic------------------//
	
//	@Transactional   //----ATM Offus Cash
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01DomATMoffusCash(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Purchase (Pos/Ecom)
	@Query(value = "select count(*) as count, (case when sum(txnsettleamt)>0 then sum(txnsettleamt) else 0 end) as settleamt from rupaypresentmenttable "
			+ "where processingcode='00' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01DomPurchase(@Param("filedate") String filedate);
	
//	@Transactional   //----Credit Reversal
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01DomCreditReversal(@Param("receiveddate") String receiveddate);
	
//------//-------------------International------------------//-------------------International------------------//-------------------International------------------//
	
//	@Transactional   //----ATM Offus Cash
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01IntATMoffusCash(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Purchase (Pos/Ecom)
	@Query(value = "select count(*) as count, (case when sum(txnsettleamt)>0 then sum(txnsettleamt) else 0 end) as settleamt from rupaypresentmenttableint "
			+ "where processingcode='00' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01IntPurchase(@Param("filedate") String filedate);
	
//	@Transactional   //----Credit Reversal
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01IntCreditReversal(@Param("receiveddate") String receiveddate);
	
	
	
//------//---------------------Domestic---------------------//-------------------Domestic------------------//-------------------Domestic------------------//	International
	
	@Transactional   //----Refund (Merchandise Credit)
	@Query(value = "select count(*) as count, (case when sum(settlementamt)>0 then sum(settlementamt) else 0 end) as settlementamt from rupayalldisputes "
			+ "where functioncode='262' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01DomRefund(@Param("filedate") String filedate);
	
//	@Transactional   //----Card Payment (Original Credit)
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01DomCardPayment(@Param("receiveddate") String receiveddate);
	
//	@Transactional   //----Purchase Reversal
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01DomPurchaseReversal(@Param("receiveddate") String receiveddate);
//	
//	@Transactional   //----ATM Cash Reversal
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01DomATMCashReversal(@Param("receiveddate") String receiveddate);
	
	
//------//---------------------International---------------------//-------------------International------------------//-------------------International------------------//	
	
	@Transactional   //----Refund (Merchandise Credit)
	@Query(value = "select count(*) as count, (case when sum(settlementamt)>0 then sum(settlementamt) else 0 end) as settlementamt from rupayalldisputesint "
			+ "where functioncode='262' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01IntRefund(@Param("filedate") String filedate);
	
//	@Transactional   //----Card Payment (Original Credit)
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01IntCardPayment(@Param("receiveddate") String receiveddate);
	
//	@Transactional   //----Purchase Reversal
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01IntPurchaseReversal(@Param("receiveddate") String receiveddate);
//	
//	@Transactional   //----ATM Cash Reversal
//	@Query(value = "",nativeQuery=true)
//    public String[] getR01IntATMCashReversal(@Param("receiveddate") String receiveddate);
//	
	
//--------//--------------------Category---------------------//--------------------Category---------------------//--------------------Category---------------------//
	
	@Transactional   //----Dispute Chargeback Domestic Debit
	@Query(value = "select count(*) as count, (case when sum(settlementamt)>0 then sum(settlementamt) else 0 end) as settlementamt from rupayalldisputes "
			+ "where functioncode='205' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01DisputeChargebackDomesticDebit(@Param("filedate") String filedate);
	
	@Transactional   //----Dispute Chargeback International Debit
	@Query(value = "select count(*) as count, (case when sum(settlementamt)>0 then sum(settlementamt) else 0 end) as settlementamt from rupayalldisputesint "
			+ "where functioncode='205' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01DisputeChargebackInternationalDebit(@Param("filedate") String filedate);
	
	@Transactional   //----Dispute Chargeback Domestic Credit
	@Query(value = "select count(*) as count, (case when sum(settlementamt)>0 then sum(settlementamt) else 0 end) as settlementamt from rupayalldisputes "
			+ "where functioncode='205' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01DisputeChargebackDomesticCredit(@Param("filedate") String filedate);
	
	@Transactional   //----Dispute Chargeback Domestic Credit
	@Query(value = "select count(*) as count, (case when sum(settlementamt)>0 then sum(settlementamt) else 0 end) as settlementamt from rupayalldisputesint "
			+ "where functioncode='205' and filedate=:filedate and substr(pan,1,6) in ('653026','652938')",nativeQuery=true)
    public String[] getR01DisputeChargebackInternationalCredit(@Param("filedate") String filedate);
	


}
