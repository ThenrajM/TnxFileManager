package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RUPAYITINT;

@Repository
public interface TMBRUPAYISSINTLRepository extends CrudRepository<RUPAYITINT, String> 
{
    @Query(value="select a.cardNum, a.DebitAcc, c.txndate as c, a.originalTxnDate, b.filedate as b, a.stan as stanno, b.rrn,"
    		+ "  c.amount*0.01 as txnamount,a.amount*0.01 as cbsamount, b.dum2*0.01 as nwamount, '0.00' as a1,b.dum3*0.01 as claimamount, "
    		+ " c.fee as charges, (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3)*0.01) as diffamount,"
    		+ " (case when (TO_NUMBER(a.amount)*0.01<TO_NUMBER(b.dum3)*0.01) then (TO_NUMBER(b.dum3)*0.01-TO_NUMBER(a.amount)*0.01) else TO_NUMBER('0.00') end) as RevAmt, a.entityId, a.cbsTranId, "
    		+ " a.originalTxnType, a.stan, 'A', '0' as num1, 'NA' as a2,'0' as num3, b.cardaccptloc,b.dum2*0.01 as totsttamount, 'RECONCILED AND CLAIMED',"
    		+ "  b.filedate, b.txncurrcode, b.txnorigininstid from HostIT a,RupayPresentmentTableINT b,SwitchIT c  where b.dum4<>'DUP' and c.rrn=b.rrn and "
    		+ " a.stan=c.stan and a.cardNum=c.cardNum and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6), "
    		+ " substr(b.pan,16,4)) and a.entityId=c.entityId and a.entityId=b.terminalId and a.originicid='RP1' and c.originicid='RP1' "
			+" and b.filedate=:TDate and (a.receiveddate between :Todate and :frmdate) and (c.receiveddate between :Todate and :frmdate)"
    		+" and a.originaltxntype not in('PRD','ERD','KRD') and c.amount*1<>c.destinationamount*1"
    		, nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP01old(@Param("Todate") String Todate,@Param("frmdate") String frmdate,@Param("TDate") String TDate);
    
    @Query(value="select a.cardNum, a.DebitAcc, c.txndate as c, a.originalTxnDate, b.filedate as b, a.stan as stanno, b.rrn,"
    		+ "  c.amount*0.01 as txnamount,a.amount*0.01 as cbsamount, b.dum2*0.01 as nwamount, '0.00' as a1,b.dum3*0.01 as claimamount, "
    		+ " c.fee as charges, (case when (TO_NUMBER(a.amount)*0.01>TO_NUMBER(b.dum3)*0.01) then (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3)*0.01) else TO_NUMBER('0.00') end) as diffamount,"
    		+ " (case when (TO_NUMBER(a.amount)*0.01<TO_NUMBER(b.dum3)*0.01) then (TO_NUMBER(b.dum3)*0.01-TO_NUMBER(a.amount)*0.01) else TO_NUMBER('0.00') end) as RevAmt, a.entityId, a.cbsTranId, "
    		+ " a.originalTxnType, a.stan, 'A', '0' as num1, 'NA' as a2,'0' as num3, b.cardaccptloc,b.dum2*0.01 as totsttamount, 'RECONCILED AND CLAIMED',"
    		+ "  b.filedate, b.txncurrcode, b.txnorigininstid from HostIT a,RupayPresentmentTableINT b,SwitchIT c  where b.dum4<>'DUP' and c.rrn=b.rrn and "
    		+ " a.stan=c.stan and a.cardNum=c.cardNum and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6), "
    		+ " substr(b.pan,16,4)) and a.entityId=c.entityId and a.entityId=b.terminalId and a.originicid='RP1' and c.originicid='RP1' "
			+" and b.filedate=:TDate and (a.receiveddate between :Todate and :frmdate) and (c.receiveddate between :Todate and :frmdate)"
			+" and a.originaltxntype not in('PRD','ERD','KRD') and c.amount*1<>c.destinationamount*1"
			, nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP01(@Param("Todate") String Todate,@Param("frmdate") String frmdate,@Param("TDate") String TDate);

    @Query(value="select a.cardNum, a.DebitAcc, c.txndate as c, a.originalTxnDate, b.filedate as b, a.stan as stanno, b.rrn, "
    		+ " c.amount*0.01 as txnamount,a.amount*0.01 as cbsamount, b.dum2*0.01 as nwamount, '0.00' as a1,b.dum3*0.01 as claimamount,"
    		+ " c.fee as charges, (case when (TO_NUMBER(a.amount)*0.01>TO_NUMBER(b.dum3)*0.01) then (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3)*0.01) else TO_NUMBER('0.00') end) as diffamount,"
    		+ " (case when (TO_NUMBER(a.amount)*0.01<TO_NUMBER(b.dum3*0.01)) then (TO_NUMBER(b.dum3)*0.01-TO_NUMBER(a.amount)*0.01) else TO_NUMBER('0.00') end) as RevAmt, a.entityId, a.cbsTranId, "
    		+ " a.originalTxnType, a.stan, 'A', '0' as num1, 'NA' as a2,'0' as num3,b.cardaccptloc,b.dum2*0.01 as totsttamount, 'RECONCILED AND CLAIMED',"
    		+ "  b.filedate, b.txncurrcode, b.txnorigininstid from HostIT a,RupayPresentmentTableINT b,SwitchIT c  where b.dum4<>'DUP' and c.rrn=b.rrn and "
    		+ " a.stan=c.stan and a.cardNum=c.cardNum and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6),"
    		+ " substr(b.pan,16,4)) and a.entityId=c.entityId and a.entityId=b.terminalId  and a.originicid='RP1' and c.originicid='RP1' "
			+ " and b.filedate=:TDate and  a.receiveddate=:frmdate and (c.receiveddate between :Todate and :frmdate)"
			+" and a.originaltxntype not in('PRD','ERD','KRD') and c.amount*1<>c.destinationamount*1"
			, nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP02(@Param("Todate") String Todate,@Param("frmdate") String frmdate,@Param("TDate") String TDate);

    @Query(value="select a.cardNum, a.DebitAcc, c.txndate as c, a.originalTxnDate, b.filedate as b, a.stan as stanno, b.rrn, "
    		+ " c.amount*0.01 as txnamount,a.amount*0.01 as cbsamount, b.dum2*0.01 as nwamount, '0.00' as a1,b.dum3*0.01 as claimamount,"
    		+ "  c.fee as charges, (case when (TO_NUMBER(a.amount)*0.01>TO_NUMBER(b.dum3)*0.01) then (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3)*0.01) else TO_NUMBER('0.00') end) as diffamount,"
    		+ " (case when (TO_NUMBER(a.amount)*0.01<TO_NUMBER(b.dum3*0.01)) then (TO_NUMBER(b.dum3)*0.01-TO_NUMBER(a.amount)*0.01) else TO_NUMBER('0.00') end) as RevAmt, a.entityId, a.cbsTranId,"
    		+ "  a.originalTxnType, a.stan, 'A', '0' as num1, 'NA' as a2,'0' as num3,b.cardaccptloc,b.dum2*0.01 as totsttamount, 'RECONCILED AND CLAIMED', "
    		+ " b.filedate, b.txncurrcode, b.txnorigininstid from HostIT a,RupayPresentmentTableINT b,SwitchIT c  where b.dum4<>'DUP' and c.rrn=b.rrn and a.stan=c.stan "
    		+ " and a.cardNum=c.cardNum and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) "
			+ " and a.entityId=c.entityId and a.entityId=b.terminalId  and a.originicid='RP1' and c.originicid='RP1' "
    		+ " and b.filedate=:TDate and (a.receiveddate between :Todate and :frmdate) and (c.receiveddate between :Todate and :frmdate)"
    		+" and a.originaltxntype not in('PRD','ERD','KRD') and c.amount*1<>c.destinationamount*1"
    		, nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP03(@Param("Todate") String Todate,@Param("frmdate") String frmdate,@Param("TDate") String TDate);

    @Query(value="SELECT substr(cardNum,4,16),txndate,txntime,substr(rrn,8,6),substr(rrn,2,12),amount*0.01,'0.00' as feeAmt,originalRespCode,aOrD,entityId,'PENDING IN NW' as status ,"
    		+ " 'PREPAID' as txntype FROM RUPAYITINT where originalTxnType='25' and aOrD='A' and originalRespCode='00' and receiveddate=:frmdate", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP04(@Param("frmdate") String frmdate);
    
    @Query(value="SELECT substr(a.cardNum,4,16),a.txndate,a.txntime,substr(b.rrn,7,6),b.rrn,a.amount*0.01,c.feeAmt*0.01,a.originalRespCode,a.aOrD,a.entityId,'PENDING IN NW' as sts ,"
    		+ " 'CASH-AT-POS' as txntype FROM RUPAYITINT a,RupayPresentmentTableINT b,rupayftfeeINT c where a.originalTxnType='70'  and a.aOrD='A'  and a.originalRespCode='00' "
    		+ " and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) and a.entityId=b.terminalId and "
    		+ " substr(a.rrn,8,6) =substr(b.rrn,7,6) and  substr(c.fileType,1,2)='01' and c.intrchngCtg='1914' and b.approvalCode=c.apprvlCd "
    		+ " and substr(a.cardNum,4,16)=c.cardNum and a.entityId=c.crdAcptTrmId and  b.filedate=:TDate and a.receiveddate<=:frmdate", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP14(@Param("frmdate") String frmdate,@Param("TDate") String TDate);

    @Query(value=" select cardNum,dum1,txndate,txntime,dum2,stan,destinationAmount*0.01,amount*0.01,fee,entityId,'IN MIS NOT IN CORE' as sts, "
    		+ " 'NA' as ava   from SwitchIT where concat(cardNum,stan) not in (select concat(cardNum,stan) from HostIT where receiveddate=:frmdate "
    		+ " and originicid='RP1' and originaltxntype not in('PRD','ERD','KRD')) and receiveddate=:frmdate and originicid='RP1' and amount*1<>destinationamount*1", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP05(@Param("frmdate") String frmdate);
    
    @Query(value="select cardNum,debitAcc,txndate,txntime,dum1,stan,amount*0.01,entityId,dum2,cbsTranId,'IN CORE NOT IN MIS' as sts,"
    		+ " txndate as ava   from HostIT where concat(cardNum,stan) not in (select concat(cardNum,stan) from SwitchIT where receiveddate=:frmdate "
    		+ " and originicid='RP1' and amount*1<>destinationamount*1) and receiveddate=:frmdate and originicid='RP1' and originaltxntype not in('PRD','ERD','KRD')", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP15(@Param("frmdate") String frmdate);

    @Query(value=" select substr(pan,4,16),'NA' as Acc,'NA' as MisDate,msgSys,'NA' as CBSDate,txntime,substr(rrn,7,6),rrn,'0.00' as MisAmt,txnAmt*0.01  "
    		+ " ,'0.00' as cbsAmt,'0.00' as stlmAmt,'0.00' as revAmt,termId,txnType,substr(rrn,7,6) as APPCode,'D' as Acode, 'NA' as Jour,"
    		+ " cardaccepidaddress,'DECLINED'as sts,txnccy,acqid from RUPAYFT86INT where  txnType in('21','70') and respCode<>'00' and "
    		+ " concat(substr(rrn,7,6),substr(pan,4,16)) not in  (select concat(stan,cardNum) from HostIT where receiveddate=:frmdate and originicid='RP1' and originaltxntype not in('PRD','ERD','KRD'))and "
    		+ " msgSys=:frmdate", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP06(@Param("frmdate") String frmdate);

    @Query(value=" select substr(a.pan,4,16),c.debitAcc,b.receiveddate as misdate,a.msgSys as NwDate,c.receiveddate as CBSDate,a.txntime,"
    		+ " b.stan,a.rrn, b.amount*0.01 as MisAmt,a.txnAmt*0.01 as NwAmt,c.amount*0.01 as cbsAmt,'0.00' as stlmAmt,'0.00' as revAmt,"
    		+ " a.termId,a.respCode,b.stan as appcode,'D' as Acode, c.cbsTranId,a.cardaccepidaddress,'DECLINED'as sts,a.txnccy,a.acqid from RUPAYFT86INT a,"
    		+ " SwitchIT b,HostIT c where  a.txnType in('21','70') and substr(a.rrn,7,6)=b.stan and b.stan=c.stan and b.cardNum=c.cardNum and  "
    		+ " substr(a.pan,4,16)=c.cardNum  and a.respCode<>'00' and a.msgSys=:frmdate and b.receiveddate=:frmdate "
    		+ " and c.receiveddate=:frmdate and c.originicid='RP1' and b.originicid='RP1' and c.originaltxntype not in('PRD','ERD','KRD')"
    		+" and b.amount*1<>b.destinationamount*1", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP07(@Param("frmdate") String frmdate);
	
	@Query(value=" select substr(a.pan,4,16),b.debitAcc,'NA' as misdate,a.msgSys as NwDate,b.receiveddate as CBSDate,a.txntime,"
    		+ " b.stan,a.rrn, '0' as MisAmt,a.txnAmt*0.01 as NwAmt,b.amount*0.01 as cbsAmt,'0.00' as stlmAmt,'0.00' as revAmt,"
    		+ " a.termId,a.respCode,b.stan as appcode,'D' as Acode, b.cbsTranId,a.cardaccepidaddress,'DECLINED'as sts,a.txnccy,a.acqid from RUPAYFT86INT a,"
    		+ " HostIT b where  a.txnType in('21','70') and substr(a.rrn,7,6)=b.stan and substr(a.pan,4,16)=b.cardNum  and a.respCode<>'00' "
    		+ " and (a.msgSys between :Todate and :frmdate) and b.receiveddate=:frmdate and b.originicid='RP1'"
    		+ " and b.originaltxntype not in('PRD','ERD','KRD')", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP17(@Param("Todate") String Todate,@Param("frmdate") String frmdate);

    @Query(value="select (case when TO_CHAR(fullCardNum)is null then TO_CHAR(pan) else TO_CHAR(fullCardNum) end),debitAcc,txndate2,dum2,substr(rrn,7),rrn,approvalCode,"
    		+ " disputeAmount as RefundAmt  ,disputeAmount as stlRefundAmt ,cardAcceptorTerminalID,arn,functionCode,'RECONCILED' as sts ,"
    		+ " 'REV' as RefundSts ,'1' as RepeatCount,caseNumber from RupayAllDisputesINT where functionCode='262' and filedate=:frmdate"
    		+ " and arn NOT IN ( select substr(arn,1,length(arn)-13) from rupaypresentmenttableINT where dum4='DUP')", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP08(@Param("frmdate") String frmdate);

    @Query(value="Select cardNum,dum1,txndate,txntime,stan,rrn,amount*0.01,fee,entityId,'RECONCILED NOT CLAIMED' as sts  "
    		+ " from SwitchIT where originicid='RP1' and receiveddate=:frmdate and amount*1<>destinationamount*1 and (stan||substr(cardNum,1,6)||substr(cardNum,13,4)) not in "
    		+ " ( select (substr(rrn,7,6)||substr(pan,1,6)||substr(pan,16,4)) from RupayPresentmentTableINT where  filedate=:Tdate)", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP09(@Param("frmdate") String frmdate, @Param("Tdate") String Tdate);

    @Query(value="Select cardNum,debitAcc,txndate,txntime,stan,rrn,amount*0.01,entityId,cbsTranId,dum2,originalTxnType,'RECONCILED NOT CLAIMED' as sts"
    		+ "  from HostIT where originicid='RP1' and receiveddate=:frmdate and originaltxntype not in('PRD','ERD','KRD') and (stan||substr(cardNum,1,6)||substr(cardNum,13,4)) not in "
    		+ " ( select (substr(rrn,7,6)||substr(pan,1,6)||substr(pan,16,4)) from RupayPresentmentTableINT where filedate=:Tdate)", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP10(@Param("frmdate") String frmdate, @Param("Tdate") String Tdate);

    @Query(value="select (case when TO_CHAR(fullCardNum)is null then TO_CHAR(pan) else TO_CHAR(fullCardNum) end),substr(dum1,1,5),'NA' as ADJTYPE,arn,substr(rrn,7),rrn,"
    		+ " disputeAmount as txnamt  ,disputeAmount as stlRefundAmt,addAmount as DRAmt,addAmount as CRAmt ,cardAcceptorTerminalID,'NA' as MTI,"
    		+ " functionCode,'NA' as RefundSts ,'NA' as Sts,filedate from  RupayAllDisputesINT where functionCode<>'262' "
    		+ " and filedate=:frmdate", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportRP11(@Param("frmdate") String frmdate);
	
	@Query(value="select count(caseNumber) as diff,caseNumber as caseid from RupayAllDisputesINT where functionCode='262'  and substr(dum1,1,5)<=:frmdate "
    		+ " group by caseNumber having count(caseNumber)>1", nativeQuery=true)
    public List<Object[]> getRupayIssRefundCount(@Param("frmdate") String frmdate);
    
	
    @Query(value="select pan,txndateUpdate,substr(rrn,7,6),rrn,txnAmt,processingCode,'A' as actionCode ,terminalId,'PENDING IN NW' as sts,txnorigininstid "
    		+ " from RupayPresentmentTableINT where filedate=:frmdate and (txndateUpdate=:frmdate OR txndateUpdate=:Todate) and processingCode='00' and "
    		+ "(substr(pan,1,6)|| substr(pan,16,4)||substr(rrn,7,6)) not in(select (substr(cardNum,1,6)||substr(cardNum,13,4)||stan) "
    		+ "from HostIT where originicid='RP1' and receiveddate=:Jdate and originaltxntype not in('PRD','ERD','KRD'))", nativeQuery=true)
    public List<Object[]> getRupayIssNPCIPendingTxnsOLD(@Param("frmdate") String frmdate, @Param("Jdate") String Jdate, @Param("Todate") String Todate);
     
    @Query(value="select pan,txndateUpdate,substr(rrn,7,6),rrn,txnAmt,processingCode,'A' as actionCode ,terminalId,'PENDING IN NW' as sts,txnorigininstid "
    		+ " from RupayPresentmentTableINT where filedate=:frmdate and processingCode='00' and (dum4='NA' OR dum5>:Jdate) and "
    		+ "(substr(pan,1,6)|| substr(pan,16,4)||substr(rrn,7,6)) not in(select (substr(cardNum,1,6)||substr(cardNum,13,4)||stan) "
    		+ "from HostIT where originicid='RP1' and settlementstatus='MANUAL CREDIT' and originaltxntype not in('PRD','ERD','KRD')) order by txndateUpdate", nativeQuery=true)
    public List<Object[]> getRupayIssNPCIPendingTxns(@Param("frmdate") String frmdate, @Param("Jdate") String Jdate);

    
    @Query(value="select pan,txndateUpdate,substr(rrn,7,6),rrn,txnAmt,processingCode,'A' as actionCode ,terminalId,'MANUAL CREDIT IN CORE' as sts,txnorigininstid "
    		+ " from RupayPresentmentTableINT where filedate=:frmdate and dum4='NA' and processingCode='00' and "
    		+ "(substr(pan,1,6)|| substr(pan,16,4)||substr(rrn,7,6)) in(select (substr(cardNum,1,6)||substr(cardNum,13,4)||stan) "
    		+ "from HostIT where originicid='RP1' and settlementstatus='MANUAL CREDIT' and originaltxntype not in('PRD','ERD','KRD'))", nativeQuery=true)
    public List<Object[]> getRupayIssNPCIPendingTxns1(@Param("frmdate") String frmdate);
    
    @Query(value="select pan,txndateUpdate,substr(rrn,7,6),rrn,txnAmt,processingCode,'A' as actionCode ,terminalId,'DUPLICATE PRESENTMENT' as sts "
    		+ ",txnorigininstid from RupayPresentmentTableINT where filedate=:frmdate and dum4='DUP'", nativeQuery=true)
    public List<Object[]> getRupayIssNPCIPendingTxns2(@Param("frmdate") String frmdate);

    
    @Query(value=" select a.cardNum, a.DebitAcc, 'NA' as c, a.originalTxnDate, b.filedate as b, a.stan as stanno, a.rrn,'0.00' as txnamount,a.amount*0.01 as cbsamount"
    		+ " , b.dum2*0.01 as nwamount, '0.00' as a1,b.dum3*0.01 as claimamount,'0.00' as charges,(TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3)*0.01) as diffamount,"
    		+ " (case when (TO_NUMBER(a.amount)*0.01<TO_NUMBER(b.dum3)*0.01) then (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3)*0.01) else TO_NUMBER('0.00') end) as RevAmt,a.entityId, a.cbsTranId,a.originalTxnType,"
    		+ " a.stan, 'A', '0' as num1, 'NA' as a2,'0' as num3, 'NA' as a3,b.dum2 as totsttamount, 'RECONCILED AND CLAIMED', b.filedate, 'NA' as a4, ''  as a5 "
    		+ " from HostIT a,RupayPresentmentTableINT b  where a.stan=substr(b.rrn,7,6) and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6),"
    		+ " substr(b.pan,16,4)) and a.originicid='RP1'and b.processingCode='00' and concat(a.stan,a.cardNum) not in ( select concat(stan,cardNum) from SwitchIT "
    		+ " where originicid='RP1' and(receiveddate between :Todate and :frmdate) and amount*1<>destinationamount*1) and b.filedate=:FileDate and (a.receiveddate between :Todate and :frmdate)"
    		+ " and a.originaltxntype not in('PRD','ERD','KRD')", nativeQuery=true)
    public List<Object[]> getRupayIssSummaryReportNotInMIS(@Param("Todate") String Todate,@Param("frmdate") String frmdate,@Param("FileDate") String FileDate);

    @Query(value="select a.cardNum, a.DebitAcc, c.txndate as c, a.originalTxnDate, b.filedate as b, a.stan as stanno, a.rrn,"
    		+ " c.amount*0.01 as txnamount,a.amount*0.01 as cbsamount, b.dum2*0.01 as nwamount, '0.00' as a1,b.dum3*0.01 as claimamount,"
    		+ " c.fee as charges, (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum2)*0.01) as diffamount,"
    		+ " (case when (TO_NUMBER(a.amount)*0.01<TO_NUMBER(b.dum3*0.01)) then (TO_NUMBER(a.amount)*0.01-TO_NUMBER(b.dum3*0.01)) else TO_NUMBER('0.00') end) as RevAmt, a.entityId, a.cbsTranId,"
    		+ " a.originalTxnType, a.stan, 'A', '0' as num1, 'NA' as a2,'0' as num3, 'NA' as a3,b.dum2*0.01 as totsttamount, 'RECONCILED AND CLAIMED',"
    		+ " b.filedate, 'NA' as a4, ''  as a5  from HostIT a,RupayPresentmentTableINT b,SwitchIT c  where a.stan=substr(b.rrn,7,6) and a.stan=c.stan "
    		+ " and a.cardNum=c.cardNum and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.pan,1,6),substr(b.pan,16,4)) "
    		+ " and a.entityId=c.entityId and a.entityId=b.terminalId and a.originicid='RP1' and c.originicid='RP1' "
    		+ " and b.filedate=:PvrDate and a.receiveddate=:JDate and c.receiveddate=:JDate and b.txndateUpdate=:frmdate"
    		+ " and c.amount*1<>c.destinationamount*1 and a.originaltxntype not in('PRD','ERD','KRD')", nativeQuery=true)
    public List<Object[]> getRupayIssNPCIPendingTallyTxns(@Param("PvrDate") String PvrDate,@Param("frmdate") String frmdate,@Param("JDate") String JDate);

    @Query(value="select txndateupdate,pan,terminalid,rrn,dum2*0.01,dum3*0.01,arn,processingcode,approvalcode,'RECONCILED AND CLAIMED' "
    		+ " from rupaypresentmenttableINT where filedate=:frmdate and dum4='9'", nativeQuery=true)
    public List<Object[]> getRupayIssPresentmentTallyTxns(@Param("frmdate") String frmdate);

    @Query(value="select txndateupdate,pan,terminalid,rrn,dum2*0.01,dum3*0.01,arn,processingcode,approvalcode,'RECONCILED AND CLAIMED' "
    		+ " from rupaypresentmenttableINT where filedate=:frmdate and dum4='NA'", nativeQuery=true)
    public List<Object[]> getRupayIssPresentmentPendingTxns(@Param("frmdate") String frmdate);

    @Query(value="SELECT fullCardNum,debitAcc,txndate,substr(rrn,7,6),rrn,disputeAmount,cardAcceptorTerminalID,cardAcceptorName,"
    		+ "'REFUND DUPLICATE PRESENTMENT' as sts,filedate,sno,settlementAmt,pan FROM RupayAllDisputesINT WHERE functionCode='262' "
    		+ " and filedate=:frmdate and arn in ( select substr(arn,1,23) from rupaypresentmenttableint where dum4='DUP')", nativeQuery=true)
    public List<Object[]> getRupayIssRefundDupClaims(@Param("frmdate") String frmdate);
    
    @Query(value="select b.sno,a.cardnum,b.gldebitacc,b.filedate,b.txndateupdate,b.rrn,substr(b.arn,1,23),b.txnorigininstid,b.txndestinstid,b.approvalcode,b.terminalid,"
    		+ " b.cardaccptname,b.cardaccptbusinesscode,b.dum3*0.01,a.feeamt*0.01 from rupayftfeeint a,rupaypresentmenttableint b where  b.filedate=:frmdate"
    		+ " and a.feedcind='C' and a.crdacpttrmid=b.terminalid and a.apprvlcd=b.approvalcode", nativeQuery=true)
    public List<Object[]> getRupayIssCommissionDetails(@Param("frmdate") String frmdate);

    
    
    
	//GL Tally Report New 
	
    @Query(value="SELECT 'TOTAL',count(*) , sum(amount*0.01) FROM HostIT WHERE receiveddate=:frmdate and originicid='RP1' and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public Object[] RupayGlTallyReportcount00 (@Param("frmdate") String frmdate);
	
	@Query(value="SELECT 'TALLIED',count(*) ,sum(amount*0.01) FROM HostIT WHERE receiveddate=:frmdate and originicid='RP1' and originaltxntype not in('PRD','ERD','KRD')"
			+ " and oReconStatus='9' and dReconStatus='9'",nativeQuery=true)
	public Object[] RupayGlTallyReportcount01 (@Param("frmdate") String frmdate);
	
	@Query(value="SELECT 'DECLINE',count(*) , sum(a.amount*0.01) FROM HostIT a,RUPAYIT b WHERE a.stan=substr(b.rrn,8,6) and "
			+ " concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.cardNum,4,6),substr(b.cardNum,16,4)) and a.entityId=b.entityId "
			+ " and a.originicid='RP1' and (b.receiveddate between :Todate and :frmdate) and a.receiveddate=:frmdate and b.respCode<>'00'"
			+ " and a.originaltxntype not in('PRD','ERD','KRD') ",nativeQuery=true)
	public Object[] RupayGlTallyReportcount02 (@Param("frmdate") String frmdate,@Param("Todate") String Todate);
	
	@Query(value="SELECT 'RECONCILED',count(*) , sum(amount*0.01) FROM HostIT WHERE receiveddate=:frmdate and originicid='RP1'"
			+ " and oReconStatus='9' and dReconStatus='7'  and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public Object[] RupayGlTallyReportcount03(@Param("frmdate") String frmdate);
	
	@Query(value="SELECT 'PENDING',count(*) , sum(amount*0.01) FROM HostIT WHERE receiveddate=:frmdate and originicid='RP1'"
			+ " and oReconStatus='0' and dReconStatus='0'  and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public Object[] RupayGlTallyReportcount04(@Param("frmdate") String frmdate);
	
	/// Rupay GL Tally Reports  DETAILS  
	
	@Query(value="SELECT cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'Reconcilled and Claimed ',dreconday"
			+ " FROM HostIT WHERE receiveddate=:frmdate and originicid='RP1' and oReconStatus='9' and dReconStatus='9'"
			+ "  and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> RupayGlTallyReportDetails01 (@Param("frmdate") String frmdate);
	
	@Query(value="SELECT cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'RECONCILED','NA'  FROM HostIT  "
			+ " WHERE receiveddate=:frmdate and originicid='RP1' and oReconStatus='9' and dReconStatus='7'"
			+ "  and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> RupayGlTallyReportDetails02 (@Param("frmdate") String frmdate);

	@Query(value="SELECT a.cardNum,a.debitAcc,a.txndate,a.stan,substr(b.rrn,2,12),a.amount*0.01,a.entityId,a.dum2,'Declined','NA' FROM HostIT a,RUPAYITINT b WHERE a.stan=substr(b.rrn,8,6) and "
			+ " concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.cardNum,4,6),substr(b.cardNum,16,4)) and a.entityId=b.entityId "
			+ " and a.originicid='RP1' and (b.receiveddate between :Todate and :frmdate) and a.receiveddate=:frmdate and b.respCode<>'00'"
			+ " and a.originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> RupayGlTallyReportDetails03 (@Param("frmdate") String frmdate,@Param("Todate") String Todate);
		
	@Query(value="SELECT substr(a.cardNum,4,16),'NA',a.txndate,substr(b.rrn,7,6),b.rrn,b.dum3*0.01,b.terminalId,b.cardAccptName,'Declined with Debit',b.filedate"
		+ " FROM RUPAYITINT a,RupayPresentmentTableINT b WHERE  a.respCode<>'00' and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4)) =concat(substr(b.pan,1,6),substr(b.pan,16,4))"
		+ " and substr(a.rrn,2,12)=b.rrn and (a.receiveddate between :Todate and :frmdate) and b.filedate=:TDate",nativeQuery=true)
	public List<Object[]> RupayGlTallyReportDetails0301 (@Param("frmdate") String frmdate,@Param("Todate") String Todate,@Param("TDate") String TDate);
	
	@Query(value="select cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'Manual Credit',settlementDate"
			+ " from HostIT where originicid='RP1' and settlementStatus='MANUAL CREDIT' and dReconStatus='8' and "
			+ "receiveddate=:frmdate  and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> RupayGlTallyReportDetails04 (@Param("frmdate") String frmdate);
	
	@Query(value="SELECT cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'PENDING','NA' FROM HostIT WHERE originicid='RP1' "
			+ " and receiveddate=:frmdate and oReconStatus='0' and dReconStatus='0' and originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public  List<Object[]> RupayGlTallyReportDetails05 (@Param("frmdate") String frmdate);
	
	// Rupay NPCI Tally
	@Query(value="select a.cardNum,a.debitAcc,a.txndate,a.stan,b.rrn,b.dum3*0.01,a.entityId,a.dum2,(case when b.processingCode='00' then 'Reconcilled and Claimed'else 'Reconcilled and NPCI Declined'end) as sts"
			+ ",b.filedate,a.sno from HostIT a, RupayPresentmentTableINT b where a.stan=substr(b.rrn,7,6) and a.entityId=b.terminalId and a.originicid='RP1'"
			+ " and b.filedate=:fldate and (substr(a.cardNum,1,6)||substr(a.cardNum,13,4))=(substr(b.pan,1,6)||substr(b.pan,16,4))  and "
			+ "(a.receiveddate between :frmdate and :todate) and a.originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> getRupayNPCITallyPresentmentListOLD(@Param("fldate") String fldate,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="select a.cardNum,a.debitAcc,a.txndate,a.stan,b.rrn,b.dum3*0.01,a.entityId,a.dum2,(case when b.processingCode='00' then 'Reconcilled and Claimed'else 'Reconcilled and NPCI Declined'end) as sts"
			+ ",b.filedate,a.sno from HostIT a, RupayPresentmentTableINT b where a.originicid='RP1' and a.keyid=b.dum6 and b.dum4='9'"
			+ " and b.filedate=:fldate and a.originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> getRupayNPCITallyPresentmentList(@Param("fldate") String fldate);

	@Query(value="select substr(b.cardnum,4,16),'NA' as AccNo,a.txndateupdate,substr(a.rrn,7,6),a.rrn,a.dum3*0.01,a.terminalid,'NA','Not In Core' as sts,a.filedate,a.sno "
			+ "from RupayPresentmentTableINT a,rupayitINT b  where a.filedate=:fldate and substr(b.rrn,2,12)=a.rrn and (substr(a.pan,1,6)||substr(a.pan,16,4))=(substr(b.cardNum,4,6)||substr(b.cardNum,16,4))"
			+ "and a.dum4='NA' and a.processingCode='00'",nativeQuery=true)
	public List<Object[]> getRupayNPCIPendingPresentmentList(@Param("fldate") String fldate);
	
	@Query(value="select substr(b.cardnum,4,16),'NA' as AccNo,a.txndateupdate,substr(a.rrn,7,6),a.rrn,a.dum3*0.01,a.terminalid,'NA','Duplicate Presentment' as sts,a.filedate,a.sno "
			+ "from RupayPresentmentTableINT a,rupayitINT b  where a.filedate=:fldate and substr(b.rrn,2,12)=a.rrn and (substr(a.pan,1,6)||substr(a.pan,16,4))=(substr(b.cardNum,4,6)||substr(b.cardNum,16,4))"
			+ "and a.dum4='DUP' and a.processingCode='00'",nativeQuery=true)
	public List<Object[]> getRupayNPCIDupClaimPresentmentList(@Param("fldate") String fldate);
	
	@Query(value="select pan,'NA' as AccNo,txndateupdate,substr(rrn,7,6),rrn,dum3*0.01,terminalid,'NA','Not In Core' as sts,filedate,sno "
			+ " from RupayPresentmentTableINT  where filedate=:fldate and (substr(rrn,7,6)||terminalId||(substr(pan,1,6)||substr(pan,16,4))) "
			+ " not in (select (stan||entityId||substr(cardNum,1,6)||substr(cardNum,13,4)) from HostIT where originicid='RP1' and "
			+ " (receiveddate between :frmdate and :todate)  and originaltxntype not in('PRD','ERD','KRD'))",nativeQuery=true)
	public List<Object[]> getRupayNPCIPendingPresentmentListDUMMY(@Param("fldate") String fldate,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	
	@Query(value="select substr(b.cardNum,4,16),a.debitAcc,b.txndate,a.stan,substr(b.rrn,2,12),b.amount*0.01,a.entityId,a.dum2,'Reconcilled' as sts,b.receiveddate,a.sno "
			+ " from HostIT a, RUPAYITINT b Where a.stan=substr(b.rrn,8,6) and a.entityId=b.entityId and a.originicid='RP1' and b.receiveddate=:todate and "
			+ "(substr(a.cardNum,1,6)||substr(a.cardNum,13,4))=(substr(b.cardNum,4,6)||substr(b.cardNum,16,4))"
			+ " and b.respCode='00' and b.aOrD='A' and (a.receiveddate between :frmdate and :todate)"
			+ " and a.originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> getRupayNPCITallyAprovalList(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	// Daily Refund NewFormate
	
	@Query(value="SELECT fullCardNum,debitAcc,txndate,substr(rrn,7,6),rrn,disputeAmount,cardAcceptorTerminalID,cardAcceptorName,"
			+ "'REFUND' as sts,filedate,sno,settlementAmt,pan FROM RupayAllDisputesINT WHERE functionCode='262' and "
			+ " (substr(dum1,1,5) between :frmdate and :todate)  and arn NOT IN "
			+ "(select substr(arn,1,length(arn)-13) from rupaypresentmenttableINT where dum4='DUP')",nativeQuery=true)
	public List<Object[]> RupayDailyRefundRepoList(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="SELECT count(*),sum(disputeAmount) FROM RupayAllDisputesINT WHERE functionCode='262' and"
			+ " (substr(dum1,1,5) between :frmdate and :todate)  and arn NOT IN "
			+ " (select substr(arn,1,length(arn)-13) from rupaypresentmenttableINT where dum4='DUP')",nativeQuery=true)
	public Object[] getRupayDailyRefundCount(@Param("frmdate") String frmdate,@Param("todate") String todate);

	
	// Fee Collection Report
	@Query(value="select pan,disputeMemberMessageText,caseNumber,settlementAmt,functionCodeAndDescr,filedate,sno from RupayAllDisputesINT"
			+ "  where functionCode in ('700','701','761','760') and (substr(dum1,1,5) between :fDate and :toDate)",nativeQuery=true)
	public List<Object[]> getRupayFeeCltnList02(@Param("fDate") String fDate,@Param("toDate") String toDate);

	

	// *********DoubtFull Transaction Report***********
	
	// Duplicate Txn
	@Query(value="select sno,substr(cardnum,4,16),'NA' as AccNo,txndate,substr(rrn,8,6),substr(rrn,2,12),amount*0.01,"
			+ " entityId,'NA' as MerType,'NPCI DUPLICATE','NA' as ClDate from RUPAYITINT where"
			+ " receiveddate = :frmdate and dum3 in (select dum3 from RUPAYITINT where receiveddate=:frmdate"
			+ " group by dum3 having count(*)>1) order by dum3",nativeQuery=true)
	public List<Object[]> getDuplicateslist(@Param("frmdate") String frmdate);

	// -- Declien And Debit Txn

	@Query(value="SELECT a.sno,a.cardNum,a.debitAcc,a.txndate,a.stan,substr(b.rrn,2,12),c.dum3*0.01,a.entityId,a.dum2,'Decline With Debit',c.filedate FROM "
			+ "	HostIT a,RUPAYITINT b,RupayPresentmentTableINT c WHERE a.stan=substr(b.rrn,8,6) and substr(b.rrn,2,12)=c.rrn and "
			+ "	concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(c.pan,1,6),substr(c.pan,16,4)) and "
			+ "	concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))=concat(substr(b.cardNum,4,6),substr(b.cardNum,16,4)) and a.entityId=b.entityId"
			+ "	and a.originicid='RP1' and (b.receiveddate between :Todate and :frmdate) and (a.receiveddate between :Todate and :frmdate) "
			+ "	and c.filedate=:Tdate AND  b.respCode<>'00' and a.originaltxntype not in('PRD','ERD','KRD')",nativeQuery=true)
	public List<Object[]> getDeclineandDebit(@Param("Todate") String Todate,@Param("frmdate") String frmdate,@Param("Tdate") String Tdate);
	
	// -- Presentment Reversal Txn
	
	@Query(value="select sno,pan,'NA' as AccNo,txndateUpdate,substr(rrn,7,6),rrn,dum3*0.01,terminalId,cardAccptName,'Presentment Reversal',filedate "
			+ "from RupayPresentmentTableINT where substr(funcCode,1,3)='420' and filedate=:Tdate",nativeQuery=true)
	public List<Object[]> getPresentmentReversal(@Param("Tdate") String Tdate);
	

	
	// --- NOT CHANGED INTERNATIONAL BELOW

	// ************************************* OVERALL REPORT  ************************************************
	
	// ------------------------------- PREPAID / GIFT CARD List ------------------------------
	    @Query(value ="select sno,cardNum,'NA' as a,txndate,substr(rrn,8,6),rrn,amount*0.01,entityId,'NA' as b,'Reconciled','NA' as c "
	    		+ "from RUPAYIT where originalTxnType='25'and respCode='00' and substr(cardNum,4,6)='607950' and (receiveddate between :frmdate and :todate)",nativeQuery=true)
	    public List<Object[]> getPrepaidandGiftList(@Param("frmdate") String frmdate,@Param("todate") String todate);
	    
		
	 // ------------------------------- MANUAL CREDIT List ------------------------------
	    @Query(value ="select sno,cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'Manual Credit',settlementDate "
	    		+ "from HostIT where originicid='RP1' and settlementStatus='MANUAL CREDIT' and dReconStatus='8' and  (receiveddate between :frmdate and :todate)",nativeQuery=true)
	    public List<Object[]> getManualCreditList(@Param("frmdate") String frmdate,@Param("todate") String todate);
	    
	    
	// ------------------------------- RECONCILED / NOT CLAIMED List ------------------------------

		@Query(value ="SELECT a.sno,a.cardNum,a.debitAcc,a.txndate,a.stan,substr(b.rrn,2,12),a.amount*0.01,a.entityId,a.dum2,'Reconciled','NA' "
				+ "FROM HostIT a,RUPAYIT b WHERE a.stan=substr(b.rrn,8,6) and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
				+ "concat(substr(b.cardNum,4,6),substr(b.cardNum,16,4)) and a.entityId=b.entityId and a.originicid='RP1' and "
				+ "(b.receiveddate between :frmdate and :todate) and a.receiveddate=:todate and b.respCode='00'and "
				+ "(a.stan||substr(a.cardNum,1,6)||substr(a.cardNum,13,4)) not in (select (substr(rrn,7,6)||substr(pan,1,6)||substr(pan,16,4)) "
				+ "from RupayPresentmentTable where substr(rrn,1,4)<'3014')",nativeQuery=true)
	    public List<Object[]> getReconandNotClaimList(@Param("frmdate") String frmdate,@Param("todate") String todate);

	    
	//------------------------------- PENDING CORE List ------------------------------
		@Query(value ="SELECT sno,cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'PENDING','NA' as a FROM HostIT  WHERE (stan||substr(cardNum,1,6)||substr(cardNum,13,4)||entityId) "
				+ "not in (select (substr(rrn,8,6)||substr(cardNum,4,6)||substr(cardNum,16,4)||entityId) from  RUPAYIT where "
				+ "(receiveddate between :frmdate and :todate))and originicid='RP1' and (receiveddate between :frmdate and :todate)",nativeQuery=true)
		public List<Object[]> getPendCoreList(@Param("frmdate") String frmdate,@Param("todate") String todate);
		
		
	//------------------------------- REFUND TXNS List ------------------------------
		@Query(value ="SELECT a.sno,a.cardNum,a.debitAcc,a.txndate,a.stan,b.rrn,b.txnAmount,a.entityId,a.dum2,'REFUND' as sts,b.filedate "
				+ "FROM HostIT a,RupayAllDisputes b WHERE a.stan=substr(b.rrn,7,6) and concat(substr(a.cardNum,1,6),substr(a.cardNum,13,4))="
				+ "concat(substr(b.pan,1,6),substr(b.pan,16,4)) and b.functionCode='262' and a.originicid='RP1' and (substr(b.dum1,1,5) between :frmdate and :todate) and "
				+ " a.receiveddate<=:todate",nativeQuery=true)
		public List<Object[]> getRefundTxnsList(@Param("frmdate") String frmdate,@Param("todate") String todate);
		
	//------------------------------- PENDING IN NETWORK NOT IN CORE List ------------------------------
		@Query(value ="SELECT sno,cardNum,'NA' as a,txndate,stan,rrn,amount*0.01,entityId,'NA' as b,'PENDING','NA' as c FROM RUPAYIT  WHERE (substr(rrn,8,6)||substr(cardNum,4,6)||substr(cardNum,16,4)) "
				+ "not in (select (stan||substr(cardNum,1,6)||substr(cardNum,13,4))  from  HostIT where (receiveddate between :frmdate and :todate)"
				+ " and originicid='RP1')  and (receiveddate between :frmdate and :todate)",nativeQuery=true)
		public List<Object[]> getPendInNetNinCoreList(@Param("frmdate") String frmdate,@Param("todate") String todate);
		

	//------------------------------- HOST PENDING List ------------------------------
		@Query(value ="SELECT sno,cardNum,debitAcc,txndate,stan,rrn,amount*0.01,entityId,dum2,'PENDING','NA' as a FROM HostIT  WHERE (stan||substr(cardNum,1,6)||substr(cardNum,13,4)) not in "
				+ "(select (stan||substr(cardNum,1,6)||substr(cardNum,13,4))  from  SwitchIT where (receiveddate between :frmdate and :todate) "
				+ "and originicid='RP1' )and originicid='RP1'  and (receiveddate between :frmdate and :todate)",nativeQuery=true)
		public List<Object[]> getHostPendingList(@Param("frmdate") String frmdate,@Param("todate") String todate);

	//------------------------------- SWITCH PENDING List ------------------------------
		@Query(value ="SELECT  sno,cardNum,dum1,txndate,stan,rrn,amount*0.01,entityId,dum2,'PENDING','NA' as b FROM SwitchIT  WHERE (stan||substr(cardNum,1,6)||substr(cardNum,13,4)) not in "
				+ "(select (stan||substr(cardNum,1,6)||substr(cardNum,13,4))  from  HostIT where (receiveddate between :frmdate and :todate) "
				+ "and originicid='RP1' )and originicid='RP1'  and (receiveddate between :frmdate and :todate)",nativeQuery=true)
		public List<Object[]> getSwitchPendingList(@Param("frmdate") String frmdate,@Param("todate") String todate);
		
	//------------------------------- DECLINED DEBIT List ------------------------------
//		@Query(value ="SELECT a.sno,substr(a.cardNum,4,16),'NA',a.txndate,substr(b.rrn,7,6),b.rrn,b.dum3*0.01,b.terminalId,b.cardAccptName,' Declined with Debit',b.filedate "
//				+ "FROM RUPAYIT a,RupayPresentmentTable b WHERE  a.respCode<>'00' and  concat(substr(a.cardNum,4,6),substr(a.cardNum,16,4))="
//				+ "concat(substr(b.pan,1,6),substr(b.pan,16,4)) and substr(a.rrn,2,12)=b.rrn and (a.receiveddate between :frmdate and :todate) and substr(b.rrn,1,4)<:Tdate",nativeQuery=true)
//		public List<Object[]> getDeclinedDebitList(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("Tdate") String Tdate);
//    
		@Query(value ="SELECT a.sno,b.cardNum,b.debitacc,a.txndate,b.stan,substr(b.rrn,2,12),b.amount*0.01,b.entityId,b.dum2,' Declined with Debit',b.receiveddate "
				+ "FROM RUPAYIT a,HostIT b WHERE  a.respCode<>'00' and b.originicid='RP1' and a.keyid=b.keyid and (a.receiveddate between :frmdate and :todate)"
				+ " and (b.receiveddate between :Tdate and :todate)",nativeQuery=true)
		public List<Object[]> getDeclinedDebitList(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("Tdate") String Tdate);
  
}

