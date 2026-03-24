package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.MASTERIT;

public interface TMBMASTERCARDISSRepository extends CrudRepository<MASTERIT, Integer> 
{
	 // ********************************* Credit Card *****************
	
	  @Query(value="SELECT * from MASTERIT where receiveddate=:fromdate", nativeQuery=true)
	  public List<MASTERIT> getAllMasterISS(@Param("fromdate") String fromdate);
	  
	  @Query(value="SELECT * from MASTERIT where aord like '%DMC%' and sourceAmount*1<destinationAmount*1 and (receiveddate between :fromdate and :todate)", nativeQuery=true)
	  public List<MASTERIT> MASTERT112IntlDCReport(@Param("fromdate") String fromdate,@Param("todate") String todate);
	  
	  @Query(value="SELECT * from MASTERIT where aord like '%DMC%' and sourceAmount*1=destinationAmount*1 and (receiveddate between :fromdate and :todate)", nativeQuery=true)
	  public List<MASTERIT> MASTERT112DomDCReport(@Param("fromdate") String fromdate,@Param("todate") String todate);
	    
	// *********** CC END ******** 
	
    @Query(value="SELECT b.cardNum,b.debitAcc,b.originalTxnDate,b.txntime,(case when c.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,b.originalTxnType,b.stan,b.entityId,b.dum2,"
    		+ " a.destinationAmount*0.01,b.amount*0.01,c.destinationAmount*0.01,(TO_NUMBER(c.destinationAmount)*0.01-TO_NUMBER(b.amount)*0.01) as DIFFAMT "
    		+ " FROM SwitchIT a , HostIT b , MASTERIT c  where a.cardNum=b.cardNum and c.cardNum=a.cardNum and a.stan=b.stan and a.stan=c.authCode  "
    		+ " and c.destinationAmount*0.01>b.amount*0.01 and a.originicid='M01' and b.originicid='M01'and c.originicid='M01'  and a.dum4='NA' and c.dum4<>'DUP' and "
    		+ " c.dreconday=:fromdate and b.oreconday=:fromdate and a.oreconday=:fromdate and a.entityId=b.entityId ", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports01(@Param("fromdate") String fromdate);

    @Query(value="SELECT b.cardNum,b.debitAcc,b.originalTxnDate,b.txntime,(case when c.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,b.originalTxnType,b.stan,b.entityId,"
    		+ " b.dum2,a.destinationAmount*0.01,b.amount*0.01,c.destinationAmount*0.01, (TO_NUMBER(b.amount)*0.01-TO_NUMBER(c.destinationAmount)*0.01) as DiffAmount FROM SwitchIT a ,"
    		+ " HostIT b ,MASTERIT c  where a.cardNum=b.cardNum and c.cardNum=a.cardNum and a.stan=b.stan and a.stan=c.stan and "
    		+ " c.destinationAmount*0.01<b.amount*0.01 and  substr(c.pcode,1,2)<>'20' and c.msgtype='200' and a.originicid='M01' and b.originicid='M01'and c.originicid='M01' "
    		+ " and a.dum4='NA' and c.dum4<>'DUP' and a.entityId=b.entityId and c.dreconday=:fromdate and b.oreconday=:fromdate and  a.oreconday=:fromdate"
    		, nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports02(@Param("fromdate") String fromdate);

    @Query(value="SELECT b.cardNum,b.debitAcc,b.originalTxnDate,b.txntime,(case when c.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL ,b.originalTxnType,b.stan,b.entityId,"
    		+ " b.dum2,a.destinationAmount*0.01,b.amount*0.01,c.destinationAmount*0.01,a.fee  FROM SwitchIT a ,HostIT b ,"
    		+ " MASTERIT c where a.cardNum=b.cardNum and c.cardNum=a.cardNum  and a.stan=b.stan and a.stan=c.authCode and c.mcc='6011' and "
    		+ " a.originicid='M01' and b.originicid='M01'and c.originicid='M01' and  c.dreconday=:fromdate and b.oreconday=:fromdate  and a.dum4='NA'"
    		+ " and c.dum4<>'DUP' and a.entityId=b.entityId and a.oreconday=:fromdate ", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports03(@Param("fromdate") String fromdate);

    /*
    @Query(value="select a.cardNum,a.dum1,a.txndate,a.txntime,(case when trim(b.dum2)='ATM' then 'ATM' else 'POS' end) as channel ,a.stan,a.entityId,"
    		+ " b.cbsTranId,b.dum2,'AWAITING SETTLEMENT' as sts,'NA' as settDate,a.destinationAmount*0.01,a.amount*0.01 ,b.amount*0.01,a.fee,"
    		+ " '0.00' as DebitAmt,'0.00' as ComAdjAmt from SwitchIT a , HostIT b where (a.cardNum||a.stan||a.txndate) not in ( select (cardNum||authCode||txndate)"
    		+ " from MASTERIT where receiveddate<=:fromdate and dReconStatus='0' and dum4<>'DUP') and a.cardNum=b.cardNum and a.stan=b.stan and a.originicid='M01' and"
    		+ " b.originicid='M01' and a.dum4='NA' and a.entityId=b.entityId and a.receiveddate<=:fromdate and b.receiveddate<=:fromdate"
    		+ " and a.oReconStatus='0' and b.oReconStatus='0' and (b.settlementDate='NA' OR b.settlementDate>:fromdate)", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports04(@Param("fromdate") String fromdate);
*/

    @Query(value="select cardNum,accNum,txndate,txntime,channaltype,stan,entityid,cbstranId,merchantType,'AWAITING SETTLEMENT' as sts,'NA' as setldate "
    		+ ",destinationAmt*0.01,swtxnAmt*0.01,coreTxnAmount*0.01,swfee,TO_NUMBER('0.00') as DIFF,TO_NUMBER('0.00') as CommAdj "
			+ "from PENDINGTXNISS where receiveddate<=:fromdate and (settlementDate='NA' OR settlementDate>:fromdate) "
			+ " and (reconday='00000' OR reconday>:fromdate) and originicid='M01' ORDER BY txndate", nativeQuery=true)
   public List<Object[]> MASTERMisMatchReports04(@Param("fromdate") String fromdate);
  
    
    @Query(value="select b.cardNum,b.dum1,(case when TO_NUMBER(a.mcc)='6011' then 'WDL' else 'DEB' end) as TxnType,b.txndate,b.txntime,c.txndate as coredate, "
    		+ " (case when TO_NUMBER(a.mcc)='6011' then 'ATM' else 'POS' end) as CHANNEL, a.authCode,a.arn,b.rrn,a.msgType,a.reasonCode,a.entityId,c.cbsTranId,"
    		+ " c.dum2,'RECONCILED' as STS,b.destinationAmount*0.01,b.amount*0.01, c.amount*0.01,a.amount*0.01,a.sourceAmount*0.01,a.destinationAmount*0.01,"
    		+ " b.fee,(case when TO_NUMBER(a.mcc)='6011' then (case when TO_NUMBER(c.amount)*0.01=TO_NUMBER(a.destinationAmount)*0.01 then TO_NUMBER(b.fee) else"
    		+ " TO_NUMBER(c.amount)*0.01-TO_NUMBER(a.destinationAmount)*0.01 end) else (case when TO_NUMBER(c.amount)*0.01<TO_NUMBER(a.destinationAmount)*0.01 "
    		+ " then TO_NUMBER(a.destinationAmount)*0.01-TO_NUMBER(c.amount)*0.01 else TO_NUMBER('0.00') end)  end) as DebitAMT ,"
    		+ " (case when TO_NUMBER(c.amount)*0.01>TO_NUMBER(a.destinationAmount)*0.01 then TO_NUMBER(c.amount)*0.01-TO_NUMBER(a.destinationAmount)*0.01 else TO_NUMBER('0.00') end) as AdjAMT "
    		+ " from MASTERIT a,SwitchIT b,HostIT c  where a.authCode=b.stan  and b.stan=c.stan and a.cardNum=c.cardNum and a.cardNum=b.cardNum and "
    		+ " a.originicid='M01' and  b.originicid='M01' and b.entityId=c.entityId and a.dum4<>'DUP' and b.dum4='NA' and c.originicid='M01' and substr(a.pcode,1,2)<>'20' and  "
    		+ " a.dreconday=:fromdate and b.oreconday=:fromdate and c.oreconday=:fromdate", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports05(@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,cardNum,debitAcc,stan,entityId,dum2,originalTxnType,cbsTranId,amount*0.01 FROM HostIT   "
    		+ " where originicid='M01' and concat(cardNum,stan) not in (select concat(cardNum,stan) from SwitchIT where originicid='M01' and "
    		+ " (receiveddate between :Todate and :fromdate) and dum4='NA') and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports06(@Param("Todate") String Todate,@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,cardNum,dum1,stan,entityId,'NA' as Merchant,destinationAmount*0.01,amount*0.01,fee "
    		+ " FROM SwitchIT   where  originicid='M01' and dum4='NA' and concat(cardNum,stan) not in ( select concat(cardNum,stan)"
    		+ " from HostIT where originicid='M01' and (receiveddate between :Todate and :fromdate)) and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports07(@Param("Todate") String Todate,@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,cardNum,dum1,stan,entityId,'NA' as Merchant,destinationAmount*0.01,amount*0.01,fee FROM SwitchIT "
    		+ " where  originicid='M01' and dum4='DUP' and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports08(@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,cardNum,'NA' as Acc,stan,entityId,'NA' as Merchant,destinationAmount*0.01,amount*0.01,'0.00' as fee FROM "
    		+ " MASTERIT  where  originicid='M01' and dum4='DUP' and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReports09(@Param("fromdate") String fromdate);
    
    @Query(value="SELECT a.cardNum,a.debitAcc,a.txndate,a.txntime,b.receiveddate,(case when trim(a.dum2)='ATM' then 'ATM' else 'POS' end) as channelType "
    		+ ",'O' as txntype ,a.stan,a.entityId,a.amount*0.01,b.destinationAmount*0.01, a.dum2 as Merchant,b.arn ,b.mcc,'Not in MIS' as STS FROM HostIT a,MASTERIT b "
    		+ "where a.originicid='M01'  and b.originicid='M01' and a.cardNum=b.cardNum and a.stan=b.authCode and concat(a.cardNum,a.stan) not in "
    		+ "(select concat(cardNum,stan) from SwitchIT where originicid='M01' and dum4='NA' and (receiveddate between :Todate and :fromdate)) and "
    		+ "(a.receiveddate between :Todate and :fromdate) and b.dum4<>'DUP' and b.receiveddate=:fromdate and substr(b.pcode,1,2)<>'20'", nativeQuery=true)
    public List<Object[]> MasterMisMatchReportsNotinMIS(@Param("Todate") String Todate,@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,cardNum,arn,authcode,entityId,merchantcity,amount*0.01,destinationAmount*0.01,mcc FROM "
    		+ " MASTERIT where dReconStatus='0' and dum4<>'DUP' and receiveddate=:fromdate and substr(pcode,1,2)<>'20' and substr(cardNum,1,6)<>'529080' "
    		+ " and aord like '%DMC%' and msgType='200'", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReportsNotInCoreAndSwitch(@Param("fromdate") String fromdate);
    
    @Query(value="SELECT txndate,txntime,cardNum,arn,authcode,entityId,merchantcity,amount*0.01,destinationAmount*0.01,mcc FROM"
    		+ " MASTERIT where receiveddate=:fromdate and substr(pcode,1,2)<>'20' and aord like '%DMC%' and msgType='200' and (cardnum||authcode)"
    		+ " in(SELECT (cardnum||authcode) FROM MASTERIT where receiveddate=:fromdate and substr(pcode,1,2)<>'20' and aord like '%DMC%' "
    		+ " and msgType='200' GROUP by cardnum,authcode having count(cardnum||authcode)>1)", nativeQuery=true)
    public List<Object[]> MASTERMisMatchReportsDupSale(@Param("fromdate") String fromdate);
    
    
   // *****************UPDATE REFUND TRANSACTION *************
    
    @Modifying
	@Transactional
	@Query(value="UPDATE HostIT a, visamasterrefundpendingtxn b SET b.actiontaken='SETTLED',a.settlementStatus='SETTLED',a.settlementDate=b.actiondate  WHERE a.cardNum=b.cardNum"
			+ " and a.stan=b.stan and a.originicid='M01' and b.originicid='M01' and a.txndate=b.txndate and a.amount=b.amount and a.settlementStatus='NA' and  a.settlementDate='NA'"
			+ " and b.actiontaken='PENDING'", nativeQuery=true)
	    public void MasterUpdateRefundtxns();
	    
    @Modifying
   	@Transactional
   	@Query(value="UPDATE HostIT SET oReconStatus='9',oreconday=:fromdate  WHERE oReconStatus='0' and originicid='M01' and "
   			+ " (cardNum||stan||txndate||entityId) in (select (cardNum||stan||txndate||entityId) from SwitchIT where  "
   			+ "  originicid='M01' and oReconStatus='9' and oreconday=:fromdate)", nativeQuery=true)
   	    public void HostSwitchUpdate(@Param("fromdate") String fromdate);
    
    @Modifying
   	@Transactional
   	@Query(value="UPDATE HostIT SET oReconStatus='9',oreconday=:fromdate  WHERE oReconStatus='0' and originicid='M01' and "
   			+ " (cardNum||stan||amount*1||entityId) in (select (cardNum||stan||destinationAmount*1||entityId) from SwitchIT where  "
   			+ "  originicid='M01' and oReconStatus='9' and oreconday=:fromdate)", nativeQuery=true)
   	    public void HostSwitchUpdate1(@Param("fromdate") String fromdate);
    
    
    
    
    // ********************* MASTER T112 REPORT  ***********************

    @Query(value="SELECT  amount*0.01,cardNum,rrn,authCode,entityId,txndate,txntime,txnid,arn,mcc,reasonCode,"
    		+ "msgType,sourceCurr,sourceAmount*0.01,destinationAmount*0.01,posentrymode,merchantName,merchantCity,'NA'"
    		+ "FROM MASTERIT where receiveddate=:rcvDate", nativeQuery=true)
    public List<Object[]> MASTERT112Report(@Param("rcvDate") String rcvDate);

    // *********** OVER ALL REPORTS *************
    
    // IN CORE NOT IN MIS
    
    @Transactional   
	@Query(value = "SELECT txndate,txntime,cardNum,debitAcc,stan,entityId,dum2,originalTxnType,cbsTranId,amount*0.01 FROM hostit "
			+ "where originicid='M01' and oreconstatus='0' and (cardNum||stan||entityid) not in (select (cardNum||stan||entityid) from switchit where originicid='M01' and "
			+ "oreconstatus='0' and (receiveddate between :PrvDate and :todate) and dum4='NA') and (receiveddate between :frmdate and :todate) ",nativeQuery=true)
    public List<Object[]> MasterInCoreNotInMISMonthlyReport(@Param("frmdate") String frmdate, @Param("todate") String todate, @Param("PrvDate") String PrvDate);
    
    
    // ********** INTL MASTER JOURNAL WITH  CONVERTION RATE
    
    // Sale
    @Transactional   
	@Query(value = "select  encpan,amount*0.01,cardnum,authcode,merchantcity,sourceamount*0.01,destinationamount*0.01 from MASTERIT where receiveddate=:frmdate "
			+ "and aord like '%DMC%' and sourceamount*1<destinationamount*1 and aord not like'%25007R%' and substr(pcode,1,2)<>'20'",nativeQuery=true)
    public List<Object[]> getMasterIntlConvRatelist(@Param("frmdate") String frmdate);
    
    @Transactional   
    @Query(value = "select  encpan,amount*0.01,cardnum,authcode,merchantcity,sourceamount*0.01,destinationamount*0.01 from MASTERIT where receiveddate=:frmdate "
			+ "and aord like '%DMC%' and sourceamount*1<destinationamount*1 and aord like'%25007R%' and substr(pcode,1,2)='20'",nativeQuery=true)
    public List<Object[]> getMasterIntlConvRatelist01(@Param("frmdate") String frmdate);

    
    // Refund
    @Transactional   
    @Query(value = "select  encpan,amount*0.01,cardnum,authcode,merchantcity,sourceamount*0.01,destinationamount*0.01 from MASTERIT where receiveddate=:frmdate "
			+ "and aord like '%DMC%' and sourceamount*1<destinationamount*1 and aord not like'%25007R%' and substr(pcode,1,2)='20'",nativeQuery=true)
    public List<Object[]> getMasterIntlConvRateRefundList(@Param("frmdate") String frmdate);
    
    @Transactional   
	@Query(value = "select  encpan,amount*0.01,cardnum,authcode,merchantcity,sourceamount*0.01,destinationamount*0.01 from MASTERIT where receiveddate=:frmdate "
			+ "and aord like '%DMC%' and sourceamount*1<destinationamount*1 and aord like'%25007R%' and substr(pcode,1,2)<>'20'",nativeQuery=true)
    public List<Object[]> getMasterIntlConvRateRefundList01(@Param("frmdate") String frmdate);

    
}
