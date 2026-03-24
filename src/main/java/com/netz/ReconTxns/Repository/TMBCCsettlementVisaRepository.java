package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.MASTERIT;
import com.netz.ReconTxns.Model.VISAIT;

@Repository
public interface TMBCCsettlementVisaRepository extends CrudRepository<VISAIT,Integer> 
{
	//------//-------------------Domestic------------------//-------------------Domestic------------------//-------------------Domestic------------------//
	
		@Transactional   //----ATM Offus Cash
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate and "
				+ "originaltxntype='CC' and settlementflag='8' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='070'",nativeQuery=true)
	    public String[] getV01DomATMoffusCash(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Purchase (Pos/Ecom)
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='8' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='050'",nativeQuery=true)
	    public String[] getV01DomPurchase(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Credit Reversal
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='8' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='260'",nativeQuery=true)
	    public String[] getV01DomCreditReversal(@Param("receiveddate") String receiveddate);
		
	//------//-------------------International------------------//-------------------International------------------//-------------------International------------------//
		
		@Transactional   //----ATM Offus Cash
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='070'",nativeQuery=true)
	    public String[] getV01IntATMoffusCash(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Purchase (Pos/Ecom)
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='050'",nativeQuery=true)
	    public String[] getV01IntPurchase(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Credit Reversal
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='260'",nativeQuery=true)
	    public String[] getV01IntCreditReversal(@Param("receiveddate") String receiveddate);
		
		
		
	//------//---------------------Domestic---------------------//-------------------Domestic------------------//-------------------Domestic------------------//	International
		
		@Transactional   //----Refund (Merchandise Credit)
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='8' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='060'",nativeQuery=true)
	    public String[] getV01DomRefund(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Card Payment (Original Credit)
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='8' and merchantcity='Visa Direct'",nativeQuery=true)
	    public String[] getV01DomCardPayment(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Purchase Reversal
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='8' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='250'",nativeQuery=true)
	    public String[] getV01DomPurchaseReversal(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----ATM Cash Reversal
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='8' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='270'",nativeQuery=true)
	    public String[] getV01DomATMCashReversal(@Param("receiveddate") String receiveddate);
		
		
	//------//---------------------International---------------------//-------------------International------------------//-------------------International------------------//	
		
		@Transactional   //----Refund (Merchandise Credit)
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='060'",nativeQuery=true)
	    public String[] getV01IntRefund(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Card Payment (Original Credit)
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and merchantcity='Visa Direct'",nativeQuery=true)
	    public String[] getV01IntCardPayment(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----Purchase Reversal
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='250'",nativeQuery=true)
	    public String[] getV01IntPurchaseReversal(@Param("receiveddate") String receiveddate);
		
		@Transactional   //----ATM Cash Reversal
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and settlementflag='0' and merchantcity<>'Visa Direct' and substr(correction,length(correction)-2,length(correction))='270'",nativeQuery=true)
	    public String[] getV01IntATMCashReversal(@Param("receiveddate") String receiveddate);
		
		
	//--------//--------------------Category---------------------//--------------------Category---------------------//--------------------Category---------------------//
		
		@Transactional   //----Dispute Chargeback Debit
		@Query(value = "select count(*),sum(amount)*0.01,sum(destinationAmount)*0.01 from visait where receiveddate=:receiveddate "
				+ "and originaltxntype='CC' and reasoncode='13'",nativeQuery=true)
	    public String[] getV01DisputeChargebackDebit(@Param("receiveddate") String receiveddate);
		
//		@Transactional   //----Dispute Chargeback Credit
//		@Query(value = "",nativeQuery=true)
//	    public String[] getV01DisputeChargebackCredit(@Param("receiveddate") String receiveddate);
		
	


}
