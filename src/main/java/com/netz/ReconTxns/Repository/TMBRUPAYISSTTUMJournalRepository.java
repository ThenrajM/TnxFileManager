package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RUPAYIT;

@Repository
public interface TMBRUPAYISSTTUMJournalRepository
extends CrudRepository<RUPAYIT, String> 
{
    @Query(value=" select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType"
	    		+" from dsrcontroltotalsfile where setlDate=:frmdate and txnCycle in('C3','C4') and issBin<>'652207' and apprDec<>'D' "
	    		+ " group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
    public List<Object[]> getRupayIssJournalDOMCycle34(@Param("frmdate") String frmdate);
    
    @Query(value="select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType"
    		+ " from dsrcontroltotalsfile where setlDate=:frmdate and txnCycle in('C1','C2') and issBin<>'652207' and apprDec<>'D' "
    		+ " group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
    public List<Object[]> getRupayIssJournalDOMCycle12(@Param("frmdate") String frmdate);

    @Query(value="select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType"
    		+ " from dsrcontroltotalsfile where setlDate=:frmdate and txnCycle in('C3','C4') and issBin='652207' and apprDec<>'D' "
    		+ " group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
    public List<Object[]> getRupayIssJournalINTCycle34(@Param("frmdate") String frmdate);
    
    @Query(value="select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType "
    		+ " from dsrcontroltotalsfile where setlDate=:frmdate and txnCycle in('C1','C2') and issBin='652207' and apprDec<>'D' "
    		+ " group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
    public List<Object[]> getRupayIssJournalINTCycle12(@Param("frmdate") String frmdate);
    
  
    @Query(value="select Count(*),b.txndateTime,sum(a.amount)*0.01 from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00'"
    		+ " and a.originicid='RP1' and c.originicid='RP1' and  b.filedate=:frmdate and b.dum4='9' and b.dum5=:Jfrmdate and b.dum6=a.keyid "
    		+ " and a.keyid=c.keyid group by b.txndateTime order by b.txndateTime", nativeQuery=true)
    public List<Object[]> getRupayIssJournalSetlReport(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
   
    @Query(value="select count(*),a.txndateTime,sum(a.dum3)*0.01 from RupayPresentmentTable a,SwitchIT b where a.filedate=:frmdate and a.glcardnum='NA'"
    		+ "and a.processingCode='00' and a.dum5=:Jfrmdate and b.originicid='RP1' and a.dum6=b.keyid and b.stan<>substr(b.rrn,7,6) "
    		+ "group by a.txndateTime order by a.txndateTime", nativeQuery=true)
    public List<Object[]> getRupayIssJournalSetlReportMisMacthStan(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
 
  
    @Query(value="select Count(*),sum(a.amount)*0.01 ,sum((a.amount*0.01)-b.txnSettleAmt) from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' "
    		+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :Jfrmdate)  and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1' "
    		+ " and c.rrn=b.rrn  and a.amount*0.01>b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
    		+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and (c.receiveddate between :Todate and :Jfrmdate) and a.settlementstatus='NA'", nativeQuery=true)
    public String[] getRupayIssJournalSurChargeCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
    
    @Query(value="select a.cardNum,a.debitAcc,c.txndate as misdate,a.txndate,b.txndateUpdate,a.stan,a.rrn,c.destinationAmount*0.01,a.amount*0.01,b.txnAmt,'0.00' as setlAmt"
    		+ ",b.txnAmt as ClaimAmt,(a.amount*0.01)-b.txnSettleAmt as Charges ,(a.amount*0.01)-b.txnSettleAmt as DIFF,'SURCHARGE' as SurType from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' "
    		+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :Jfrmdate)  and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
    		+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01>b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
    		+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and (c.receiveddate between :Todate and :Jfrmdate) and a.settlementstatus='NA'", nativeQuery=true)
    public List<Object[]> getRupayIssJournalSurChargeTxns(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
    
    
    @Query(value="select a.cardNum,a.debitAcc,c.txndate as misdate,a.txndate,b.txndateUpdate,a.stan,a.rrn,c.destinationAmount*0.01,a.amount*0.01,b.txnAmt,'0.00' as setlAmt"
    		+ ",b.txnAmt as ClaimAmt,(a.amount*0.01)-b.txnSettleAmt as Charges ,(a.amount*0.01)-b.txnSettleAmt as DIFF,'SURCHARGE CREDIT' as SurType from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' "
    		+ " and a.originicid='RP1' and a.receiveddate=:Jfrmdate  and b.filedate=:PrvDate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
    		+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01>b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
    		+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and (c.receiveddate between :Todate and :Jfrmdate)", nativeQuery=true)
    public List<Object[]> getRupayIssJournalSurChargeCreditTxns(@Param("PrvDate") String PrvDate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);

    
    @Query(value="SELECT count(*),a.txndate,sum(a.amount*0.01)FROM RUPAYIT a,RupayPresentmentTable b where a.originalTxnType='70'  and a.aOrD='A' "
    		+ " and a.originalRespCode='00' and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) "
    		+ " and a.entityId=b.terminalId and substr(a.rrn,8,6) =substr(b.rrn,7,6) and b.filedate=:frmdate and a.receiveddate<=:Jfrmdate"
    		+ " group by a.txndate order by a.txndate", nativeQuery=true)
    public List<Object[]> getRupayIssCashatposCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
    
    @Query(value="select count(*),txndate,sum(amount*0.01),substr(cardNum,4,8) from RUPAYIT where  respCode='00' and (originalTxnType='25' OR substr(cardNum,4,6)='607950')"
    		+ " and txndate=:Jfrmdate  group by txndate,substr(cardNum,4,8) order by substr(cardNum,4,8) asc", nativeQuery=true)
    public List<Object[]> getRupayIssPrePaidList(@Param("Jfrmdate") String Jfrmdate);
 
    @Query(value="select count(*),txndateupdate,sum(dum3)*0.01,substr(pan,1,6) from RupayPresentmentTable where filedate=:frmdate and processingCode='00' and "
    		+ " (dum4='NA' OR dum4='DUP' OR dum5>:Jfrmdate) and substr(pan,1,6)='607950' group by txndateupdate,substr(pan,1,6)", nativeQuery=true)
    public List<Object[]> getRupayIssPrePaidList01(@Param("Jfrmdate") String Jfrmdate,@Param("frmdate") String frmdate);

    
    @Query(value="select count(*),sum(b.txnSettleAmt),sum(b.txnSettleAmt-(a.amount*0.01)) from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' "
    		+ " and a.originicid='RP1' and a.receiveddate<=:Jfrmdate and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
    		+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01<b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
    		+ "concat(substr(b.pan,1,6), substr(b.pan,16,4))", nativeQuery=true)
    public String[] getRupayIssJournalSurChargeDebitCountOLD(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
 
    @Query(value="select a.cardNum,a.debitAcc,c.txndate as misdate,a.txndate,b.txndateUpdate,a.stan,a.rrn,c.destinationAmount*0.01,a.amount*0.01,b.txnAmt,'0.00' as setlAmt"
    		+ ",b.txnSettleAmt as ClaimAmt,b.txnSettleAmt-(a.amount*0.01) as Charges ,b.txnSettleAmt-(a.amount*0.01) as DIFF,'SURCHARGE DEBIT' as SurType  from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' "
    		+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :Jfrmdate) and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
    		+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01<b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
    		+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and (c.receiveddate between :Todate and :Jfrmdate)", nativeQuery=true)
    public List<Object[]> getRupayIssJournalSurChargeDebitTxnsOLD(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
   
    
    @Query(value="select count(*),sum(b.txnSettleAmt),sum(b.txnSettleAmt-(a.amount*0.01)) from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' "
    		+ " and a.originicid='RP1' and b.filedate=:frmdate and c.originicid='RP1' and a.keyid=c.keyid and c.keyid=b.dum6"
    		+ " and a.amount*0.01<b.dum3*0.01", nativeQuery=true)
    public String[] getRupayIssJournalSurChargeDebitCount(@Param("frmdate") String frmdate);
 
    
    @Query(value="select a.cardNum,a.debitAcc,c.txndate as misdate,a.txndate,b.txndateUpdate,a.stan,a.rrn,c.destinationAmount*0.01,a.amount*0.01,b.txnAmt,'0.00' as setlAmt"
    		+ ",b.txnSettleAmt as ClaimAmt,b.txnSettleAmt-(a.amount*0.01) as Charges ,b.txnSettleAmt-(a.amount*0.01) as DIFF,'SURCHARGE DEBIT' as SurType  "
    		+ " from HostIT a,RupayPresentmentTable b ,SwitchIT c where b.processingCode='00' and a.originicid='RP1' and b.filedate=:frmdate and c.originicid='RP1' "
    		+ "and a.keyid=c.keyid and c.keyid=b.dum6 and a.amount*0.01<b.dum3*0.01", nativeQuery=true)
    public List<Object[]> getRupayIssJournalSurChargeDebitTxns(@Param("frmdate") String frmdate);
   
    @Query(value="select count(*),sum(dum3)*0.01 from RupayPresentmentTable where filedate=:frmdate and (txndateUpdate=:frmdate OR txndateUpdate=:Todate) and processingCode='00' "
    		+ " and (substr(pan,1,6)|| substr(pan,16,4)||substr(rrn,7,6)) not in(select (substr(cardNum,1,6)||substr(cardNum,13,4)||stan)"
    		+ " from HostIT where originicid='RP1' and receiveddate=:Jfrmdate)", nativeQuery=true)
    public String[] getRupayIssJournalNPCIPendingCountOLD(@Param("frmdate") String frmdate,@Param("Todate") String Todate,@Param("Jfrmdate") String Jfrmdate);
    
    @Query(value="select count(*),sum(dum3)*0.01 from RupayPresentmentTable where filedate=:frmdate and processingCode='00' and (dum4='NA' OR dum4='DUP' OR dum5>:Jfrmdate) and substr(pan,1,6)<>'607950'", nativeQuery=true)
    public String[] getRupayIssJournalNPCIPendingCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
    
    @Query(value="select count(*),sum(dum3)*0.01 from RupayPresentmentTable where filedate=:frmdate and processingCode='00' and dum4='9' and dum5>=:Jfrmdate", nativeQuery=true)
    public String[] getRupayIssJournalNPCIPendingCRCountOld(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate); 
    
    @Query(value="select count(*),sum(a.dum3)*0.01 from RupayPresentmentTable a,hostit b where a.filedate=:frmdate "
    		   + " and a.processingCode='00' and a.dum4='9' and a.dum5>=:Jfrmdate and b.receiveddate=:Jfrmdate and b.oreconstatus='9' and b.originicid='RP1' and a.dum6=b.keyid", nativeQuery=true)
    public String[] getRupayIssJournalNPCIPendingCRCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate); 
    
    @Query(value="select count(*),sum(a.amount*0.01),sum(a.amount*0.01-b.dum3*0.01) from HostIT a,RupayPresentmentTable b where "
    		+ " (substr(a.cardNum,1,6)||substr(a.cardNum,13,4))=(substr(b.pan,1,6)||substr(b.pan,16,4)) and a.stan=substr(b.rrn,7,6)"
    		+ " and b.txndateUpdate=:frmdate and b.filedate=:PvrReconDate and b.processingCode='00' and a.originicid='RP1' and "
    		+ " a.receiveddate=:Jfrmdate", nativeQuery=true)
    public String[] getRupayIssJournalNPCITalliedCount(@Param("frmdate") String frmdate,@Param("PvrReconDate") String PvrReconDate,@Param("Jfrmdate") String Jfrmdate);
    
/*    
    @Query(value="select count(*),sum(amount*0.01) from HostIT where originicid='RP1' and receiveddate=:Jfrmdate and (substr(cardNum,1,6)||substr(cardNum,13,4)||stan) "
    		+ " in ( select (substr(pan,1,6)|| substr(pan,16,4)||substr(rrn,7,6)) from RupayPresentmentTable where filedate=:PvrReconDate and "
    		+ " txndateUpdate=:frmdate and processingCode='00')", nativeQuery=true)
    public String[] getRupayIssJournalNPCITalliedCount(@Param("frmdate") String frmdate,@Param("PvrReconDate") String PvrReconDate,@Param("Jfrmdate") String Jfrmdate);
*/ 
    @Query(value="select count(*),sum(settlementAmt) from RupayAllDisputes where functionCode='205' and filedate=:frmdate", nativeQuery=true)
    public String[] getRupayIssJournalRePresentment(@Param("frmdate") String frmdate);

    @Query(value="select count(*),sum(settlementAmt) from RupayAllDisputes where functionCode='450' and filedate=:frmdate", nativeQuery=true)
    public String[] getRupayIssJournalChargeBack(@Param("frmdate") String frmdate);

    // Acount Tally Queries For Issuer Journal
    
    @Query(value="select 'TOTAL',count(*),sum(amount*0.01) from HostIT where originicid='RP1' and receiveddate=:frmdate", nativeQuery=true)
    public String[] getRupayIssJournalCoreTotal(@Param("frmdate") String frmdate);
    
    @Query(value="select 'NOTINSWITCH',count(*),sum(amount*0.01) from HostIT where originicid='RP1' and (substr(cardNum,0,6)||substr(cardNum,13,4)||stan||entityId)"
    		+ " not in (select (substr(cardNum,0,6)||substr(cardNum,13,4)||stan||entityId) from SwitchIT where originicid='RP1' and "
    		+ " receiveddate=:frmdate) and receiveddate=:frmdate", nativeQuery=true)
    public String[] getRupayIssJournalNotInSwitch(@Param("frmdate") String frmdate);
    
/*    
    @Query(value="Select 'PENDING',count(*),sum(amount*0.01) from HostIT where originicid='RP1' and receiveddate=:frmdate and "
    		+ " (stan||substr(cardNum,1,6)||substr(cardNum,13,4)||entityId) not in (select (substr(rrn,7,6)||substr(pan,1,6)||substr(pan,16,4)||terminalId)"
    		+ " from RupayPresentmentTable where  filedate=:Tdate)", nativeQuery=true)
    public String[] getRupayIssSummaryReportRP10(@Param("frmdate") String frmdate, @Param("Tdate") String Tdate); */
    
    
    @Query(value="Select 'PENDING',count(*),sum(amount*0.01) from HostIT where originicid='RP1' and receiveddate=:frmdate and "
    		+ " dReconday<>:frmdate and oReconStatus='9'", nativeQuery=true)
    public String[] getRupayIssSummaryReportRP10(@Param("frmdate") String frmdate);
    
    
    @Query(value="select 'TALLIED',Count(*),sum(a.amount)*0.01 from HostIT a,RupayPresentmentTable b where b.processingCode='00'"
    		+ " and a.originicid='RP1' and a.receiveddate=:frmdate and b.filedate=:Tdate and a.stan=substr(b.rrn,7,6)  and "
    		+ " concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6), substr(b.pan,16,4)) and a.entityId=b.terminalId "
    		+ " and b.txndateUpdate=:Tdate", nativeQuery=true)
    public String[] getRupayIssJournalSetlReport1(@Param("frmdate") String frmdate, @Param("Tdate") String Tdate);
    
    
    @Query(value="SELECT count(*),sum(disputeAmount) FROM RupayAllDisputes WHERE functionCode='262' and filedate=:frmdate and"
    		+ " arn in ( select substr(arn,1,length(arn)-13) from rupaypresentmenttable where dum4='DUP')", nativeQuery=true)
    public String[] getRupayIssJournalRefundDupClaims(@Param("frmdate") String frmdate);
    
    
    //Cash At Pos & PrePaid Card TTUM
    
    @Query(value="SELECT  b.gldebitacc,'D',b.dum3*0.01,'CASHATPOS',substr(b.rrn,7,6),b.glcardnum,a.txndate FROM RUPAYIT a,RupayPresentmentTable b where a.originalTxnType='70'  and a.aOrD='A' "
    		+ " and a.originalRespCode='00' and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) "
    		+ " and a.entityId=b.terminalId and substr(a.rrn,8,6) =substr(b.rrn,7,6) and b.filedate=:frmdate and a.receiveddate<=:Jfrmdate"
    		+ " order by a.txndate", nativeQuery=true)
    public List<Object[]> getRupayIssCashatposttum(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
    
    @Query(value="select '900300200800731','D',amount*0.01,'PREPAID',substr(rrn,8,6),substr(cardnum,4,16),txndate from RUPAYIT where   respCode='00' and (originalTxnType='25' OR substr(cardNum,4,6)='607950')"
    		+ " and txndate=:Jfrmdate  order by substr(cardNum,4,8) asc", nativeQuery=true)
    public List<Object[]> getRupayIssPrePaidttum(@Param("Jfrmdate") String Jfrmdate);
    
    @Query(value="select '900300200800731','D',dum3*0.01,'PREPAID',substr(rrn,7,6),(case when TO_CHAR(glcardnum)='NA' then TO_CHAR(pan) else TO_CHAR(glcardnum) end),txndateupdate from RupayPresentmentTable where filedate=:frmdate and processingCode='00' and "
    		+ " (dum4='NA' OR dum4='DUP' OR dum5>:Jfrmdate) and substr(pan,1,6)='607950'", nativeQuery=true)
    public List<Object[]> getRupayIssPrePaidttum01(@Param("Jfrmdate") String Jfrmdate,@Param("frmdate") String frmdate);
    
    @Query(value="select '900300200800731','D',disputeAmount,'PREPAID-SURCHRG',rrn,(case when TO_CHAR(fullCardNum)='NA' then TO_CHAR(pan) else TO_CHAR(fullCardNum) end),substr(dum1,1,5) "
    		+ " from  RupayAllDisputes where functionCode='265' and filedate=:frmdate", nativeQuery=true)
    public List<Object[]> getRupayIssPrePaidSurchrgsttum(@Param("frmdate") String frmdate);
 
    //Cash At Pos Charges
    @Query(value="SELECT b.gldebitacc,'D',c.feeAmt*0.01,'CASHATPOS CHRGS',substr(b.rrn,7,6),substr(a.cardNum,4,16),a.txndate"
    		+ " FROM RUPAYIT a,RupayPresentmentTable b,rupayftfee c where a.originalTxnType='70'  and a.aOrD='A'  and a.originalRespCode='00' "
    		+ " and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) and a.entityId=b.terminalId and "
    		+ " substr(a.rrn,8,6) =substr(b.rrn,7,6) and  substr(c.fileType,1,2)='01' and c.intrchngCtg='1914' and b.approvalCode=c.apprvlCd "
    		+ " and substr(a.cardNum,4,16)=c.cardNum and a.entityId=c.crdAcptTrmId and  b.filedate=:frmdate and a.receiveddate<=:Jfrmdate", nativeQuery=true)
    public List<Object[]> getRupayIssCashatposchrgsttum(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
     
    
    //************************************************* INTL ********************************************
    // RUPAY ISS INTERNATIONAL QUERY
    
    @Query(value=" select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType"
    		+" from dsrcontroltotalsfileINT where setlDate=:frmdate and txnCycle in('C3','C4') and issBin<>'652207' and apprDec<>'D' "
    		+ " and txnstage not like '%Collection-1070%' group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalDOMCycle34(@Param("frmdate") String frmdate);
	
	@Query(value="select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType"
			+ " from dsrcontroltotalsfileINT where setlDate=:frmdate and txnCycle in('C1','C2') and issBin<>'652207' and apprDec<>'D' "
			+ " and txnstage not like '%Collection-1070%'group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalDOMCycle12(@Param("frmdate") String frmdate);
	
	@Query(value="select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType"
			+ " from dsrcontroltotalsfileINT where setlDate=:frmdate and txnCycle in('C3','C4') and issBin='652207' and apprDec<>'D' "
			+ " and txnstage not like '%Collection-1070%' group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalINTCycle34(@Param("frmdate") String frmdate);
	
	@Query(value="select setlDate,txnCycle,txnstage,apprDec,sum(txnCount),sum(setlAmtDr),sum(setlAmtCr),sum(othFeeDr),sum(othFeeCr),sum(icFeeDr),sum(icFeeCr),txnType "
			+ " from dsrcontroltotalsfileINT where setlDate=:frmdate and txnCycle in('C1','C2') and issBin='652207' and apprDec<>'D' "
			+ " and txnstage not like '%Collection-1070%' group by setlDate,txnCycle,txnstage,apprDec,txnType", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalINTCycle12(@Param("frmdate") String frmdate);
	
	@Query(value="select Count(*),b.txndateTime,sum(a.amount)*0.01 from HostIT a,RupayPresentmentTableINT b where b.processingCode='00'"
			+ " and a.originicid='RP1' and a.receiveddate<=:Jfrmdate and b.filedate=:frmdate and a.stan=substr(b.rrn,7,6)  and "
			+ " concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6), substr(b.pan,16,4)) and a.entityId=b.terminalId "
			+ " and a.originalTxnType in ('ERI','PRI') group by b.txndateTime", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalSetlReport(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
	
	@Query(value="select Count(*),sum(a.amount)*0.01 ,sum((a.amount*0.01)-b.txnSettleAmt) from HostIT a,RupayPresentmentTableINT b ,SwitchIT c where b.processingCode='00' "
			+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :frmdate) and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1' "
			+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01>b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
			+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and  (c.receiveddate between :Todate and :Jfrmdate) and a.originalTxnType in ('ERI','PRI')", nativeQuery=true)
	public String[] getRupayIssIntlJournalSurChargeCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
	
	@Query(value="select a.cardNum,a.debitAcc,c.txndate as misdate,a.txndate,b.txndateUpdate,a.stan,a.rrn,c.destinationAmount*0.01,a.amount*0.01,b.txnAmt,'0.00' as setlAmt"
			+ ",b.txnAmt as ClaimAmt,(a.amount*0.01)-b.txnSettleAmt as Charges ,(a.amount*0.01)-b.txnSettleAmt as DIFF,'SURCHARGE' as SurType from HostIT a,RupayPresentmentTableINT b ,SwitchIT c where b.processingCode='00' "
			+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :frmdate) and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
			+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01>b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
			+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and (c.receiveddate between :Todate and :Jfrmdate) and a.originalTxnType in ('ERI','PRI') ", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalSurChargeTxns(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
	
	/*   @Query(value="select count(*),txndate,sum(amount)*0.01 from RUPAYIT where originalTxnType='70' and respCode='00' and receiveddate=:Jfrmdate "
			+ " group by txndate order by txndate", nativeQuery=true)
	public List<Object[]> getRupayIssCashatposCount(@Param("Jfrmdate") String Jfrmdate);
	*/ 
	@Query(value="SELECT count(*),a.txndate,sum(a.amount*0.01)FROM RUPAYITINT a,RupayPresentmentTableINT b where a.originalTxnType='70'  and a.aOrD='A' "
			+ " and a.originalRespCode='00' and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) "
			+ " and a.entityId=b.terminalId and substr(a.rrn,8,6) =substr(b.rrn,7,6) and b.filedate=:frmdate and a.receiveddate<=:Jfrmdate"
			+ " group by a.txndate order by a.txndate", nativeQuery=true)
	public List<Object[]> getRupayIssIntlCashatposCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate);
	
	
	@Query(value="select count(*),txndate,sum(amount*0.01),substr(cardNum,4,8) from RUPAYITINT where  originalTxnType='25' and respCode='00' and substr(cardNum,4,6)='607950'"
			+ " and receiveddate=:Jfrmdate  group by txndate,substr(cardNum,4,8) order by substr(cardNum,4,8) asc", nativeQuery=true)
	public List<Object[]> getRupayIssIntlPrePaidList(@Param("Jfrmdate") String Jfrmdate);
	
	
	@Query(value="select count(*),sum(b.txnSettleAmt),sum(b.txnSettleAmt-(a.amount*0.01)) from HostIT a,RupayPresentmentTableINT b ,SwitchIT c where b.processingCode='00' "
			+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :Jfrmdate) and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
			+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01<b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
			+ "concat(substr(b.pan,1,6), substr(b.pan,16,4))  and (c.receiveddate between :Todate and :Jfrmdate) and a.originalTxnType in ('ERI','PRI')", nativeQuery=true)
	public String[] getRupayIssIntlJournalSurChargeDebitCount(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
	
	@Query(value="select a.cardNum,a.debitAcc,c.txndate as misdate,a.txndate,b.txndateUpdate,a.stan,a.rrn,c.destinationAmount*0.01,a.amount*0.01,b.txnAmt,'0.00' as setlAmt"
			+ ",b.txnSettleAmt as ClaimAmt,b.txnSettleAmt-(a.amount*0.01) as Charges ,b.txnSettleAmt-(a.amount*0.01) as DIFF,'SURCHARGE DEBIT' as SurType  from HostIT a,"
			+ " RupayPresentmentTableINT b ,SwitchIT c where b.processingCode='00' and a.originalTxnType in ('ERI','PRI') "
			+ " and a.originicid='RP1' and (a.receiveddate between :Todate and :Jfrmdate) and b.filedate=:frmdate and a.stan=c.stan and a.cardNum=c.cardNum and c.originicid='RP1'"
			+ " and a.stan=substr(b.rrn,7,6)  and a.amount*0.01<b.txnSettleAmt and a.entityId=b.terminalId and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
			+ "concat(substr(b.pan,1,6), substr(b.pan,16,4)) and (c.receiveddate between :Todate and :Jfrmdate)", nativeQuery=true)
	public List<Object[]> getRupayIssIntlJournalSurChargeDebitTxns(@Param("frmdate") String frmdate,@Param("Jfrmdate") String Jfrmdate,@Param("Todate") String Todate);
	
	@Query(value="select count(*),sum(txnAmt) from RupayPresentmentTableINT where filedate=:frmdate and txndateUpdate=:Todate and processingCode='00' "
			+ " and (substr(pan,1,6)|| substr(pan,16,4)||substr(rrn,7,6)) not in(select (substr(cardNum,1,6)||substr(cardNum,13,4)||stan)"
			+ " from HostIT where originicid='RP1' and receiveddate=:Jfrmdate)", nativeQuery=true)
	public String[] getRupayIssIntlJournalNPCIPendingCount(@Param("frmdate") String frmdate,@Param("Todate") String Todate,@Param("Jfrmdate") String Jfrmdate);
	
	/*    @Query(value="select count(*),sum(amount*0.01) from HostIT where originicid='RP1' and receiveddate=:Jfrmdate and concat(substr(cardNum,1,6),substr(cardNum,13,4),stan) "
			+ " in ( select concat(substr(pan,1,6), substr(pan,16,4),substr(rrn,7,6)) from RupayPresentmentTable where filedate=:PvrReconDate and "
			+ " txndateUpdate=:frmdate and processingCode='00')", nativeQuery=true)
	public String[] getRupayIssJournalNPCITalliedCount(@Param("frmdate") String frmdate,@Param("PvrReconDate") String PvrReconDate,@Param("Jfrmdate") String Jfrmdate);
	*/
	@Query(value="select count(*),sum(a.amount*0.01),sum(a.amount*0.01-b.dum3*0.01) from HostIT a,RupayPresentmentTableINT b where "
			+ " (substr(a.cardNum,1,6)||substr(a.cardNum,13,4))= (substr(b.pan,1,6)||substr(b.pan,16,4)) and a.stan=substr(b.rrn,7,6)"
			+ " and b.txndateUpdate=:frmdate and b.filedate=:PvrReconDate and b.processingCode='00' and a.originicid='RP1' and "
			+ " a.receiveddate=:Jfrmdate and a.originalTxnType in ('ERI','PRI')", nativeQuery=true)
	public String[] getRupayIssIntlJournalNPCITalliedCount(@Param("frmdate") String frmdate,@Param("PvrReconDate") String PvrReconDate,@Param("Jfrmdate") String Jfrmdate);
	
	@Query(value="select count(*),sum(settlementAmt) from RupayAllDisputesINT where functionCode='205' and filedate=:frmdate", nativeQuery=true)
	public String[] getRupayIssIntlJournalRePresentment(@Param("frmdate") String frmdate);
	
	@Query(value="select count(*),sum(settlementAmt) from RupayAllDisputesINT where functionCode='450' and filedate=:frmdate", nativeQuery=true)
	public String[] getRupayIssIntlJournalChargeBack(@Param("frmdate") String frmdate);
  
    
}

