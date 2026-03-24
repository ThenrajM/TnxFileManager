package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.VISAIT;

public interface TMBVISAITIssStlmRepository
extends CrudRepository<VISAIT, Integer> 
{
    @Query(value="select a.recondate,(case when a.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,"
    		+ " (case when substr(a.correction,length(a.correction)-2,length(a.correction))='060' then 'R' else 'O' end )as ORGREV,a.arn,a.authCode,"
    		+ " 'NA' as ACQR_INSTITUITION_ID,'NA'as CARD_ACCEPTOR_ID,a.entityId,a.cardNum,a.mcc,'NA' as LOCAL_TXN_DATE,'NA' as LOCAL_TXN_TIME,"
    		+ " substr(a.correction,length(a.correction)-2,length(a.correction)) as TRANS_TYPE,'SALE' as TRANS_DESC,'NA'as STATUS,a.reasonCode as ERRORNO,"
    		+ " a.sourceCurr as TXN_CCY , a.amount*0.01 as TXN_AMT ,a.destinationCurr as SETTLE_CCY, a.destinationAmount*0.01 as SETTLEAMT,"
    		+ " 'IND' as SETTLE_CCY_BY_VISA ,'NA' as emptycell,b.rrn as RET_REF_NO ,b.stan as SYS_TRACE_NO ,a.authCode as AUTHID,b.cardNum as CARD_NO,"
    		+ " b.originalTxnDate as TXN_DATE,b.txntime as TXN_TIME,a.destinationCurr as SETTLE_CCY1 ,a.sourceCurr as TXN_CCY1,b.entityId as TERM_ID ,"
    		+ " 'ONLINE' as DESCRIPTION , b.dum2 as MERCHANT_NAME from VISAIT a ,HostIT b where a.cardNum=b.cardNum and a.authCode=b.stan and "
    		+ " a.originicid='V01' and b.originicid='V01'and a.recondate=:fromdate and b.receiveddate=:fromdate and a.originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getVHMatchList(@Param("fromdate") String fromdate);

    @Query(value="select recondate,(case when mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,"
    		+ " (case when substr(correction,length(correction)-2,length(correction))='060' then 'R' else 'O' end )as ORGREV,arn,authCode,"
    		+ " 'NA' as ACQR_INSTITUITION_ID,'NA'as CARD_ACCEPTOR_ID,entityId,cardNum,mcc,'NA' as LOCAL_TXN_DATE,'NA' as LOCAL_TXN_TIME,"
    		+ " substr(correction,length(correction)-2,length(correction)) as TRANS_TYPE,'SALE' as TRANS_DESC,'NA'as STATUS,reasonCode as ERRORNO ,"
    		+ " sourceCurr as TXN_CCY , amount*0.01 as TXN_AMT ,destinationCurr as SETTLE_CCY, destinationAmount*0.01 as SETTLEAMT,'IND' as SETTLE_CCY_BY_VISA ,"
    		+ " 'NA' as emptycell,'NA' as RET_REF_NO ,'NA' as SYS_TRACE_NO ,'NA' as AUTHID,'NA' as CARD_NO,'NA' as TXN_DATE,'NA' as TXN_TIME,'NA' as SETTLE_CCY1 ,"
    		+ " 'NA' as TXN_CCY1,'NA' as TERM_ID ,'OFFLINE' as DESCRIPTION , merchantName as MERCHANT_NAME from VISAIT where  originicid='V01' and "
    		+ " concat(cardNum,authCode) not in ( select concat(cardNum,stan) from HostIT where originicid='V01' and receiveddate=:fromdate)  and "
    		+ " recondate=:fromdate and originalTxnType<>'CC' ", nativeQuery=true)
    public List<Object[]> getVHUnmatchList(@Param("fromdate") String fromdate);

    @Query(value="SELECT b.cardNum,b.debitAcc,b.originalTxnDate,b.txntime,(case when c.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,"
    		+ " (case when substr(c.correction,length(c.correction)-2,length(c.correction))='060' then 'R' else 'O' end )as ORGREV,b.stan,"
    		+ " b.entityId,b.dum2,a.destinationAmount*0.01,b.amount*0.01,c.destinationAmount*0.01,(c.destinationAmount-b.amount)*0.01 as DIFFAMT"
    		+ " FROM SwitchIT a ,HostIT b , VISAIT c  where a.cardNum=b.cardNum and c.cardNum=b.cardNum and a.entityId=b.entityId and"
    		+ " a.stan=b.stan and a.stan=c.authCode  and c.destinationAmount*0.01>b.amount*0.01 and a.originicid='V01'"
    		+ " and b.originicid='V01'and c.originicid='V01'  and a.dum4='NA' and c.dreconday=:fromdate and c.dum4<>'DUP' and "
    		+ " b.oreconday=:fromdate and c.originalTxnType<>'CC' and a.oreconday=:fromdate ", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports01(@Param("fromdate") String fromdate);

    @Query(value="SELECT b.cardNum,b.debitAcc,b.originalTxnDate,b.txntime,(case when c.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,"
    		+ " (case when substr(c.correction,length(c.correction)-2,length(c.correction))='060' then 'R' else 'O' end )as ORGREV,b.stan,b.entityId,"
    		+ " b.dum2,a.destinationAmount*0.01,b.amount*0.01,c.destinationAmount*0.01,(b.amount-c.destinationAmount)*0.01 as DiffAmount  FROM "
    		+ " SwitchIT a ,HostIT b ,VISAIT c where a.cardNum=b.cardNum and c.cardNum=b.cardNum  and a.stan=b.stan  and a.entityId=b.entityId "
    		+ " and a.stan=c.authCode and c.destinationAmount*0.01<b.amount*0.01 and substr(c.correction,length(c.correction)-2,length(c.correction))<>'060'  and "
    		+ " a.originicid='V01' and b.originicid='V01'and c.originicid='V01' and a.dum4='NA' and c.dreconday=:fromdate and "
    		+ " b.oreconday=:fromdate and c.originalTxnType<>'CC' and a.oreconday=:fromdate and c.dum4<>'DUP'", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports02(@Param("fromdate") String fromdate);

    @Query(value="SELECT b.cardNum,b.debitAcc,b.originalTxnDate,b.txntime,(case when c.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,"
    		+ " (case when substr(c.correction,length(c.correction)-2,length(c.correction))='060' then 'R' else 'O' end )as ORGREV,b.stan,"
    		+ " b.entityId,b.dum2,a.destinationAmount*0.01,b.amount*0.01,c.destinationAmount*0.01,a.fee FROM SwitchIT a ,HostIT b ,"
    		+ " VISAIT c where a.cardNum=b.cardNum and c.cardNum=b.cardNum and a.stan=b.stan and a.stan=c.authCode and c.mcc='6011' and "
    		+ " a.originicid='V01' and b.originicid='V01'and c.originicid='V01' and a.entityId=b.entityId  and a.dum4='NA' and c.dreconday=:fromdate and "
    		+ " b.oreconday=:fromdate and c.originalTxnType<>'CC'  and a.oreconday=:fromdate and c.dum4<>'DUP'",nativeQuery=true)
    public List<Object[]> VisaMisMatchReports03(@Param("fromdate") String fromdate);

 /*   @Query(value="select a.cardNum,a.dum1,a.txndate,a.txntime,a.stan,a.entityId,(case when trim(b.dum2)='ATM' then 'ATM' else 'POS' end) as channel,"
    		+ " b.dum2,a.destinationAmount*0.01,a.fee,b.amount*0.01 ,'AWAITING SETTLEMENT' as sts,'NA' as settDate  from SwitchIT a , HostIT b where "
    		+ " (a.cardNum||a.stan||a.txndate) not in (select (cardNum||authCode||txndate) from VISAIT where receiveddate<=:fromdate and dReconStatus<>'9'"
    		+ " and originalTxnType<>'CC' and dum4<>'DUP') and  a.cardNum=b.cardNum and a.stan=b.stan and a.originicid='V01' and b.originicid='V01' and a.dum4='NA' and "
    		+ " a.entityId=b.entityId  and a.receiveddate<=:fromdate and b.receiveddate<=:fromdate  and a.oReconStatus='0' and b.oReconStatus='0' and "
    		+ " (b.settlementDate='NA' OR b.settlementDate>:fromdate)", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports04(@Param("fromdate") String fromdate);
*/
    
    	@Query(value="select cardNum,accNum,txndate,txntime,stan,entityid,channaltype,merchantType,destinationAmt*0.01,swfee,swtxnAmt*0.01,'AWAITING SETTLEMENT' as sts"
			+ ",'NA' as setldate from PENDINGTXNISS where receiveddate<=:fromdate and (settlementDate='NA' OR settlementDate>:fromdate) "
			+ " and (reconday='00000' OR reconday>:fromdate) and originicid='V01' ORDER BY txndate", nativeQuery=true)
    	public List<Object[]> VisaMisMatchReports04(@Param("fromdate") String fromdate);


    @Query(value=" select b.cardNum,b.dum1,b.txndate,b.txntime,(case when a.mcc='6011' then 'ATM' else 'POS' end) as CHANNEL,"
    		+ " (case when substr(a.correction,length(a.correction)-2,length(a.correction))='060' then 'R' else 'O' end)as ORGREV,a.authCode,"
    		+ " a.rrn,a.entityId,a.merchantName,c.cbsTranId,a.mcc,b.destinationAmount*0.01,c.amount*0.01,a.destinationAmount*0.01,b.fee from VISAIT a,"
    		+ " SwitchIT b,HostIT c where a.authCode=b.stan  and b.stan=c.stan and a.cardNum=c.cardNum and a.cardNum=b.cardNum and a.originicid='V01' "
    		+ " and b.originicid='V01' and c.originicid='V01' and (b.fee='0' OR a.destinationAmount>b.destinationAmount) and a.destinationAmount=c.amount and a.reasonCode='00' and "
    		+ " substr(a.correction,length(a.correction)-2,length(a.correction))in ('050','070')  and b.dum4='NA' and a.dum4<>'DUP'and c.oreconday=:fromdate"
    		+ " and a.dreconday=:fromdate and b.oreconday=:fromdate and a.originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports05(@Param("fromdate") String fromdate);

    
    @Query(value="SELECT originalTxnDate,txntime,'NA' as stlmDate,cardNum,debitAcc,stan,entityId,amount*0.01,'0.00' as stlmAmt,dum2 as Merchant,'NA' as  arn,"
    		+ " 'NA' as MCC ,'NA' as STS FROM HostIT  where originicid='V01' and concat(cardNum,stan) not in (select concat(cardNum,stan) from "
    		+ " SwitchIT where originicid='V01' and dum4='NA' and (receiveddate between :Todate and :fromdate)) and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports06(@Param("Todate") String Todate,@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,'NA' as stlmDate,cardNum,dum1,stan,entityId,amount*0.01,fee,destinationAmount*0.01,'0.00' as stlmAmt,"
    		+ " 'NA' as Merchant,'NA'as  arn,'NA' as MCC ,'NA' as STS FROM SwitchIT  where  originicid='V01' and dum4='NA' and concat(cardNum,stan) not in "
    		+ " (select concat(cardNum,stan) from HostIT where originicid='V01' and (receiveddate between :Todate and :fromdate)) and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports07(@Param("Todate") String Todate,@Param("fromdate") String fromdate);

    @Query(value="SELECT txndate,txntime,cardNum,dum1,stan,entityId,amount*0.01,fee,destinationAmount*0.01 FROM SwitchIT  "
    		+ " where  originicid='V01' and dum4='DUP' and receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> VisaMisMatchReports08(@Param("fromdate") String fromdate);
    
    @Query(value="SELECT a.cardNum,a.debitAcc,a.txndate,a.txntime,b.receiveddate,(case when trim(a.dum2)='ATM' then 'ATM' else 'POS' end) as channelType "
    		+ " ,'O' as txntype ,a.stan,a.entityId,a.amount*0.01,b.destinationAmount*0.01, a.dum2 as Merchant,b.arn ,b.mcc,'Not in MIS' as STS FROM HostIT a,VISAIT b "
    		+ " where a.originicid='V01'  and b.originicid='V01' and a.cardNum=b.cardNum and a.stan=b.authCode and concat(a.cardNum,a.stan) not in "
    		+ " (select concat(cardNum,stan) from SwitchIT where originicid='V01' and dum4='NA' and (receiveddate between :Todate and :fromdate))"
    		+ " and (a.receiveddate between :Todate and :fromdate) and b.dum4<>'DUP' and b.receiveddate=:fromdate and b.dreconstatus='0'"
    		+ " and substr(b.correction,length(b.correction)-2,length(b.correction)) in ('050','070')", nativeQuery=true)
    public List<Object[]> VisaMisMatchReportsNotinMIS(@Param("Todate") String Todate,@Param("fromdate") String fromdate);
    
    @Query(value="select  txndate,cardNum,arn,authcode,entityId,merchantname,amount*0.01,destinationAmount*0.01,mcc from "
    		+ "VISAIT where receiveddate=:fromdate and dreconstatus='0' and reasonCode ='00' and dum4<>'DUP' and originalTxnType<>'CC' and "
    		+ "substr(correction,length(correction)-2,length(correction)) in ('050','070')", nativeQuery=true)
    public List<Object[]> VisaMisMatchReportsNotInCoreAndSwitch(@Param("fromdate") String fromdate);
    
    @Query(value="SELECT txndate,cardNum,arn,authcode,entityId,merchantname,amount*0.01,destinationAmount*0.01,mcc FROM "
    		+ " visait where receiveddate=:fromdate and reasonCode ='00' and originalTxnType<>'CC' and (cardnum||authcode)"
    		+ " in(SELECT (cardnum||authcode) FROM visait where receiveddate=:fromdate and reasonCode ='00' and originalTxnType<>'CC'"
    		+ " and substr(correction,length(correction)-2,length(correction)) in ('050','070') GROUP by cardnum,authcode"
    		+ " having count(cardnum||authcode)>1)", nativeQuery=true)
    public List<Object[]> VisaMisMatchReportsDupSale(@Param("fromdate") String fromdate);
    
    @Query(value="SELECT txndate,cardNum,arn,authcode,entityId,merchantname,amount*0.01,destinationAmount*0.01,mcc FROM "
    		+ " visait where receiveddate=:fromdate and reasonCode ='00' and originalTxnType<>'CC' and "
    		+ " substr(correction,length(correction)-2,length(correction))='250'", nativeQuery=true)
    public List<Object[]> VisaMisMatchReportsPurRev(@Param("fromdate") String fromdate);

    
   // *****************UPDATE REFUND TRANSACTION *************
    
    @Modifying
	@Transactional
	@Query(value="UPDATE HostIT a, visamasterrefundpendingtxn b SET b.actiontaken='SETTLED',a.settlementStatus='SETTLED',a.settlementDate=b.actiondate  WHERE a.cardNum=b.cardNum"
			+ " and a.stan=b.stan and a.originicid='V01' and b.originicid='V01' and a.txndate=b.txndate and a.amount=b.amount and a.settlementStatus='NA' and  a.settlementDate='NA'"
			+ " and b.actiontaken='PENDING'", nativeQuery=true)
	    public void VisaRefundPendingTxns();
	    
    @Modifying
   	@Transactional
   	@Query(value="UPDATE HostIT SET oReconStatus='9',oreconday=:fromdate WHERE oReconStatus='0' and originicid='V01' and "
   			+ " (cardNum||stan||txndate||entityId) in (select (cardNum||stan||txndate||entityId) from SwitchIT where  "
   			+ "  originicid='V01' and oReconStatus='9' and oreconday=:fromdate)", nativeQuery=true)
   	    public void HostSwitchUpdate(@Param("fromdate") String fromdate);
    
    @Modifying
   	@Transactional
   	@Query(value="UPDATE HostIT SET oReconStatus='9',oreconday=:fromdate WHERE oReconStatus='0' and originicid='V01' and "
   			+ " (cardNum||stan||amount*1||entityId) in (select (cardNum||stan||destinationAmount*1||entityId) from SwitchIT where  "
   			+ "  originicid='V01' and oReconStatus='9' and oreconday=:fromdate)", nativeQuery=true)
   	    public void HostSwitchUpdate1(@Param("fromdate") String fromdate);

  // *********** OVER ALL REPORTS *************
    
    // IN CORE NOT IN MIS

    @Transactional   
	@Query(value = "SELECT txndate,txntime,cardNum,debitAcc,stan,entityId,dum2,originalTxnType,cbsTranId,amount*0.01 FROM hostit "
			+ " where originicid='V01' and oreconstatus='0' and (cardNum||stan||entityid) not in (select (cardNum||stan||entityid) from switchit where originicid='V01' and "
			+ " oreconstatus='0' and (receiveddate between :PrvDate and :todate) and dum4='NA') and (receiveddate between :frmdate and :todate) ",nativeQuery=true)
    public List<Object[]> VisaInCoreNotInMISMonthlyReport(@Param("frmdate") String frmdate, @Param("todate") String todate, @Param("PrvDate") String PrvDate);

    
    @Transactional   
	@Query(value = "select sno,receiveddate,'NA' as ACQ_INSTID,cardnum,entityid,txndate,rrn,authcode,arn,merchantname,merchantcity,mcc,sourceamount*0.01,destinationamount*0.01,dum5*1 from visait "
			+ " where (receiveddate between :frmdate and :todate) and originaltxntype<>'CC' and substr(correction,length(correction)-2,length(correction)) in ('050') and dum5<>'NA'",nativeQuery=true)
    public List<Object[]> getVisaIcFeeReportDC(@Param("frmdate") String frmdate, @Param("todate") String todate);
    
    @Transactional   
   	@Query(value = "select sno,receiveddate,'NA' as ACQ_INSTID,cardnum,entityid,txndate,rrn,authcode,arn,merchantname,merchantcity,mcc,sourceamount*0.01,destinationamount*0.01,dum5*1 from visait "
   			+ " where (receiveddate between :frmdate and :todate) and originaltxntype='CC' and substr(correction,length(correction)-2,length(correction)) in ('050') and dum5<>'NA'",nativeQuery=true)
       public List<Object[]> getVisaIcFeeReportCC(@Param("frmdate") String frmdate, @Param("todate") String todate);

}
