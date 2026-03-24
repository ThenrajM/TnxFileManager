package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.MASTERIT;

@Repository
public interface TMBCCsettlementMasterRepository extends CrudRepository<MASTERIT,Integer> 
{
//------//-------------------Domestic------------------//-------------------Domestic------------------//-------------------Domestic------------------//
	
	@Transactional   //----ATM Offus Cash
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and msgtype='200' and (sourceAmount*0.01)=(destinationAmount*0.01) and mcc='6011' "
			+ "and aord not like '%0025007R%'",nativeQuery=true)
    public String[] getM01DomATMoffusCash(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Purchase (Pos/Ecom)
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and msgtype='200' and (sourceAmount*0.01)=(destinationAmount*0.01) and mcc<>'6011' "
			+ "and aord not like '%0025007R%'",nativeQuery=true)
    public String[] getM01DomPurchase(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Credit Reversal
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode='200000' and (sourceAmount*0.01)=(destinationAmount*0.01)  and msgtype='200' and aord like '%0025007R%'",nativeQuery=true)
    public String[] getM01DomCreditReversal(@Param("receiveddate") String receiveddate);
	
//------//-------------------International------------------//-------------------International------------------//-------------------International------------------//
	
	@Transactional   //----ATM Offus Cash
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and msgtype='200' and (sourceAmount*0.01)<(destinationAmount*0.01) and mcc='6011' "
			+ "and aord not like '%0025007R%'",nativeQuery=true)
    public String[] getM01IntATMoffusCash(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Purchase (Pos/Ecom)
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and msgtype='200' and (sourceAmount*0.01)<(destinationAmount*0.01) and mcc<>'6011' "
			+ "and aord not like '%0025007R%'",nativeQuery=true)
    public String[] getM01IntPurchase(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Credit Reversal
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode='200000' and (sourceAmount*0.01)<(destinationAmount*0.01) and msgtype='200' and aord like '%0025007R%'",nativeQuery=true)
    public String[] getM01IntCreditReversal(@Param("receiveddate") String receiveddate);
	
	
	
//------//---------------------Domestic---------------------//-------------------Domestic------------------//-------------------Domestic------------------//	International
	
	@Transactional   //----Refund (Merchandise Credit)
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode='200000' and msgtype='200' and (sourceAmount*0.01)=(destinationAmount*0.01) "
			+ "and aord not like '%0025007R%'",nativeQuery=true)
    public String[] getM01DomRefund(@Param("receiveddate") String receiveddate);
	
//	@Transactional   //----Card Payment (Original Credit)
//	@Query(value = "",nativeQuery=true)
//    public String[] getM01DomCardPayment(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Purchase Reversal
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and (sourceAmount*0.01)=(destinationAmount*0.01) and mcc<>'6011'  and msgtype='200' "
			+ "and aord like '%0025007R%'",nativeQuery=true)
    public String[] getM01DomPurchaseReversal(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----ATM Cash Reversal
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and (sourceAmount*0.01)=(destinationAmount*0.01) and mcc='6011' and msgtype='200' "
			+ "and aord like '%0025007R%'",nativeQuery=true)
    public String[] getM01DomATMCashReversal(@Param("receiveddate") String receiveddate);
	
	
//------//---------------------International---------------------//-------------------International------------------//-------------------International------------------//	
	
	@Transactional   //----Refund (Merchandise Credit)
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode='200000' and msgtype='200' and (sourceAmount*0.01)<(destinationAmount*0.01) "
			+ "and aord not like '%0025007R%'",nativeQuery=true)
    public String[] getM01IntRefund(@Param("receiveddate") String receiveddate);
	
//	@Transactional   //----Card Payment (Original Credit)
//	@Query(value = "",nativeQuery=true)
//    public String[] getM01IntCardPayment(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----Purchase Reversal
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and (sourceAmount*0.01)<(destinationAmount*0.01) and mcc<>'6011' and msgtype='200' "
			+ "and aord like '%0025007R%'",nativeQuery=true)
    public String[] getM01IntPurchaseReversal(@Param("receiveddate") String receiveddate);
	
	@Transactional   //----ATM Cash Reversal
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and pcode<>'200000' and (sourceAmount*0.01)<(destinationAmount*0.01) and mcc='6011' and msgtype='200' "
			+ "and aord like '%0025007R%'",nativeQuery=true)
    public String[] getM01IntATMCashReversal(@Param("receiveddate") String receiveddate);
	
	
//--------//--------------------Category---------------------//--------------------Category---------------------//--------------------Category---------------------//
	
	@Transactional   //----Dispute Chargeback Debit
	@Query(value = "select count(*),sum(sourceAmount)*0.01,sum(destinationAmount)*0.01 from masterit "
			+ "where receiveddate=:receiveddate and aord like '%MCC%' and msgtype in ('205','282')",nativeQuery=true)
    public String[] getM01DisputeChargebackDebit(@Param("receiveddate") String receiveddate);
	
//	@Transactional   //----Dispute Chargeback Credit
//	@Query(value = "",nativeQuery=true)
//    public String[] getM01DisputeChargebackCredit(@Param("receiveddate") String receiveddate);
	


}
