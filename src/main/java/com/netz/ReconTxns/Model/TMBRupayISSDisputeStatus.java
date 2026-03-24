package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table(name="RupayISSDisputeStatus")
public class TMBRupayISSDisputeStatus 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int    sno;
    private String byWhom ="NA";
    private String filename ="NA";
    private String filedate ="NA";
    private String fileType ="NA";
    private String recondate ="NA";
    private String cycle ="NA";
    private String remarks ="NA";
    private String iOrA ="NA";
    private String reportDate ="NA";
    private String disputeRaiseDate ="NA";
    private String disputeRaisedSettlementDate ="NA";
    private String caseNumber ="NA";
    private String functionCode ="NA";
    private String functionCodeAndDescr ="NA";
    private String pan ="NA";
    private String processingCode ="NA";
    private String txndate ="NA";
    private String txnAmount ="NA";
    private String txnCurrCode ="NA";
    private String settlementAmt ="NA";
    private String settlementCurrCode ="NA";
    private String txnSettleDate ="NA";
    private String addAmount ="NA";
    private String controlNumber ="NA";
    private String disputeOriginatorPID ="NA";
    private String disputeDestinationPID ="NA";
    private String ARNorRRN ="NA";
    private String approvalCode ="NA";
    private String originatorPoint ="NA";
    private String posEntryMode ="NA";
    private String posConditionCode ="NA";
    private String acquirerInstitutionIDCode ="NA";
    private String acquirerNameAndCountry ="NA";
    private String issuerInstitutionIDCode ="NA";
    private String issuerNameAndCountry ="NA";
    private String cardType ="NA";
    private String cardBrand ="NA";
    private String cardAcceptorTerminalID ="NA";
    private String cardAcceptorName ="NA";
    private String cardAcceptorLoc ="NA";
    private String cardAcceptorCountryCode ="NA";
    private String cardAcceptorBusinessCode ="NA";
    private String disputeReasonCode ="NA";
    private String disputeReasonCodeDescription ="NA";
    private String disputeAmount ="NA";
    private String fullPartialIndicator ="NA";
    private String disputeMemberMessageText ="NA";
    private String disputeDocumentIndicator ="NA";
    private String documentAttachedDate ="NA";
    private String mti ="NA";
    private String incentiveAmount ="NA";
    private String tierCodeOfNonfulfillment ="NA";
    private String tierCodeOfFulfillment ="NA";
    private String deadlineDate ="NA";
    private String daysToAct ="NA";
    private String directionOfDisputeInwardOrOutward ="NA";
    private String txndate2 ="NA";
    private String arn ="NA";
    private String rrn ="NA";
    private String cardCheck ="NA";
    private String fullCardNum ="NA";
    private String binDiff ="NA";
    private String creditAcc ="NA";
    private String debitAcc ="NA";
    private String acNumCheck ="NA";
    private String actiondate ="NA";
    private String actiontaken ="NA";
    private String dum1 ="NA";
    private String dum2 ="NA";
    private String dum3 ="NA";
    private String dum4 ="NA";
    private String dum5 ="NA";
    private String glStatus ="NA";
    private String glStatusRev ="NA";
    private String cbstatus ="NA";
    private String cbdate ="NA";
    private String cbcycle ="NA";
    private String cbamount ="NA";
    private String cbdiff ="NA";
    private String cbdeadline ="NA";
    private String repactstatus ="NA";
    private String repactdate ="NA";
    private String repactcycle ="NA";
    private String repactamount ="NA";
    private String repactdiff ="NA";
    private String repactdeadline ="NA";
    private String refstatus ="NA";
    private String refdate ="NA";
    private String refcycle ="NA";
    private String refamount ="NA";
    private String refdiff ="NA";
    private String refdeadline ="NA";
    private String cradjstatus ="NA";
    private String cradjdate ="NA";
    private String cradjcycle ="NA";
    private String cradjamount ="NA";
    private String cradjdiff ="NA";
    private String cradjdeadline ="NA";
    private String dradjstatus ="NA";
    private String dradjdate ="NA";
    private String dradjcycle ="NA";
    private String dradjamount ="NA";
    private String dradjdiff ="NA";
    private String dradjdeadline ="NA";
    private String parbstatus ="NA";
    private String parbdate ="NA";
    private String parbcycle ="NA";
    private String parbamount ="NA";
    private String parbdiff ="NA";
    private String parbdeadline ="NA";
    private String parbrepactstatus ="NA";
    private String parbrepactdate ="NA";
    private String parbrepactcycle ="NA";
    private String parbrepactamount ="NA";
    private String parbrepactdiff ="NA";
    private String parbrepactdeadline ="NA";
    private String arbstatus ="NA";
    private String arbdate ="NA";
    private String arbcycle ="NA";
    private String arbamount ="NA";
    private String arbdiff ="NA";
    private String arbdeadline ="NA";
    private String arbrepactstatus ="NA";
    private String arbrepactdate ="NA";
    private String arbrepactcycle ="NA";
    private String arbrepactamount ="NA";
    private String arbrepactdiff ="NA";
    private String arbrepactdeadline ="NA";
    private String gfstatus ="NA";
    private String gfdate ="NA";
    private String gfcycle ="NA";
    private String gfamount ="NA";
    private String gfdiff ="NA";
    private String gfdeadline ="NA";
    private String gfrepactstatus ="NA";
    private String gfrepactdate ="NA";
    private String gfrepactcycle ="NA";
    private String gfrepactamount ="NA";
    private String gfrepactdiff ="NA";
    private String gfrepactdeadline ="NA";
    private String bfcstatus ="NA";
    private String bfcdate ="NA";
    private String bfccycle ="NA";
    private String bfcamount ="NA";
    private String bfcdiff ="NA";
    private String bfcdeadline ="NA";
    private String bfdstatus ="NA";
    private String bfddate ="NA";
    private String bfdcycle ="NA";
    private String bfdamount ="NA";
    private String bfddiff ="NA";
    private String bfddeadline ="NA";
    private String ovgshgstatus ="NA";
    private String recpending ="NA";
    private String ovgshgdate ="NA";
    
    
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getReportDate() {
		return reportDate;
	}
	public void setReportDate(String reportDate) {
		this.reportDate = reportDate;
	}
	public String getDisputeRaiseDate() {
		return disputeRaiseDate;
	}
	public void setDisputeRaiseDate(String disputeRaiseDate) {
		this.disputeRaiseDate = disputeRaiseDate;
	}
	public String getDisputeRaisedSettlementDate() {
		return disputeRaisedSettlementDate;
	}
	public void setDisputeRaisedSettlementDate(String disputeRaisedSettlementDate) {
		this.disputeRaisedSettlementDate = disputeRaisedSettlementDate;
	}
	public String getCaseNumber() {
		return caseNumber;
	}
	public void setCaseNumber(String caseNumber) {
		this.caseNumber = caseNumber;
	}
	public String getFunctionCode() {
		return functionCode;
	}
	public void setFunctionCode(String functionCode) {
		this.functionCode = functionCode;
	}
	public String getFunctionCodeAndDescr() {
		return functionCodeAndDescr;
	}
	public void setFunctionCodeAndDescr(String functionCodeAndDescr) {
		this.functionCodeAndDescr = functionCodeAndDescr;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getProcessingCode() {
		return processingCode;
	}
	public void setProcessingCode(String processingCode) {
		this.processingCode = processingCode;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getTxnAmount() {
		return txnAmount;
	}
	public void setTxnAmount(String txnAmount) {
		this.txnAmount = txnAmount;
	}
	public String getTxnCurrCode() {
		return txnCurrCode;
	}
	public void setTxnCurrCode(String txnCurrCode) {
		this.txnCurrCode = txnCurrCode;
	}
	public String getSettlementAmt() {
		return settlementAmt;
	}
	public void setSettlementAmt(String settlementAmt) {
		this.settlementAmt = settlementAmt;
	}
	public String getSettlementCurrCode() {
		return settlementCurrCode;
	}
	public void setSettlementCurrCode(String settlementCurrCode) {
		this.settlementCurrCode = settlementCurrCode;
	}
	public String getTxnSettleDate() {
		return txnSettleDate;
	}
	public void setTxnSettleDate(String txnSettleDate) {
		this.txnSettleDate = txnSettleDate;
	}
	public String getAddAmount() {
		return addAmount;
	}
	public void setAddAmount(String addAmount) {
		this.addAmount = addAmount;
	}
	public String getControlNumber() {
		return controlNumber;
	}
	public void setControlNumber(String controlNumber) {
		this.controlNumber = controlNumber;
	}
	public String getDisputeOriginatorPID() {
		return disputeOriginatorPID;
	}
	public void setDisputeOriginatorPID(String disputeOriginatorPID) {
		this.disputeOriginatorPID = disputeOriginatorPID;
	}
	public String getDisputeDestinationPID() {
		return disputeDestinationPID;
	}
	public void setDisputeDestinationPID(String disputeDestinationPID) {
		this.disputeDestinationPID = disputeDestinationPID;
	}
	public String getARNorRRN() {
		return ARNorRRN;
	}
	public void setARNorRRN(String aRNorRRN) {
		ARNorRRN = aRNorRRN;
	}
	public String getApprovalCode() {
		return approvalCode;
	}
	public void setApprovalCode(String approvalCode) {
		this.approvalCode = approvalCode;
	}
	public String getOriginatorPoint() {
		return originatorPoint;
	}
	public void setOriginatorPoint(String originatorPoint) {
		this.originatorPoint = originatorPoint;
	}
	public String getPosEntryMode() {
		return posEntryMode;
	}
	public void setPosEntryMode(String posEntryMode) {
		this.posEntryMode = posEntryMode;
	}
	public String getPosConditionCode() {
		return posConditionCode;
	}
	public void setPosConditionCode(String posConditionCode) {
		this.posConditionCode = posConditionCode;
	}
	public String getAcquirerInstitutionIDCode() {
		return acquirerInstitutionIDCode;
	}
	public void setAcquirerInstitutionIDCode(String acquirerInstitutionIDCode) {
		this.acquirerInstitutionIDCode = acquirerInstitutionIDCode;
	}
	public String getAcquirerNameAndCountry() {
		return acquirerNameAndCountry;
	}
	public void setAcquirerNameAndCountry(String acquirerNameAndCountry) {
		this.acquirerNameAndCountry = acquirerNameAndCountry;
	}
	public String getIssuerInstitutionIDCode() {
		return issuerInstitutionIDCode;
	}
	public void setIssuerInstitutionIDCode(String issuerInstitutionIDCode) {
		this.issuerInstitutionIDCode = issuerInstitutionIDCode;
	}
	public String getIssuerNameAndCountry() {
		return issuerNameAndCountry;
	}
	public void setIssuerNameAndCountry(String issuerNameAndCountry) {
		this.issuerNameAndCountry = issuerNameAndCountry;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getCardBrand() {
		return cardBrand;
	}
	public void setCardBrand(String cardBrand) {
		this.cardBrand = cardBrand;
	}
	public String getCardAcceptorTerminalID() {
		return cardAcceptorTerminalID;
	}
	public void setCardAcceptorTerminalID(String cardAcceptorTerminalID) {
		this.cardAcceptorTerminalID = cardAcceptorTerminalID;
	}
	public String getCardAcceptorName() {
		return cardAcceptorName;
	}
	public void setCardAcceptorName(String cardAcceptorName) {
		this.cardAcceptorName = cardAcceptorName;
	}
	public String getCardAcceptorLoc() {
		return cardAcceptorLoc;
	}
	public void setCardAcceptorLoc(String cardAcceptorLoc) {
		this.cardAcceptorLoc = cardAcceptorLoc;
	}
	public String getCardAcceptorCountryCode() {
		return cardAcceptorCountryCode;
	}
	public void setCardAcceptorCountryCode(String cardAcceptorCountryCode) {
		this.cardAcceptorCountryCode = cardAcceptorCountryCode;
	}
	public String getCardAcceptorBusinessCode() {
		return cardAcceptorBusinessCode;
	}
	public void setCardAcceptorBusinessCode(String cardAcceptorBusinessCode) {
		this.cardAcceptorBusinessCode = cardAcceptorBusinessCode;
	}
	public String getDisputeReasonCode() {
		return disputeReasonCode;
	}
	public void setDisputeReasonCode(String disputeReasonCode) {
		this.disputeReasonCode = disputeReasonCode;
	}
	public String getDisputeReasonCodeDescription() {
		return disputeReasonCodeDescription;
	}
	public void setDisputeReasonCodeDescription(String disputeReasonCodeDescription) {
		this.disputeReasonCodeDescription = disputeReasonCodeDescription;
	}
	public String getDisputeAmount() {
		return disputeAmount;
	}
	public void setDisputeAmount(String disputeAmount) {
		this.disputeAmount = disputeAmount;
	}
	public String getFullPartialIndicator() {
		return fullPartialIndicator;
	}
	public void setFullPartialIndicator(String fullPartialIndicator) {
		this.fullPartialIndicator = fullPartialIndicator;
	}
	public String getDisputeMemberMessageText() {
		return disputeMemberMessageText;
	}
	public void setDisputeMemberMessageText(String disputeMemberMessageText) {
		this.disputeMemberMessageText = disputeMemberMessageText;
	}
	public String getDisputeDocumentIndicator() {
		return disputeDocumentIndicator;
	}
	public void setDisputeDocumentIndicator(String disputeDocumentIndicator) {
		this.disputeDocumentIndicator = disputeDocumentIndicator;
	}
	public String getDocumentAttachedDate() {
		return documentAttachedDate;
	}
	public void setDocumentAttachedDate(String documentAttachedDate) {
		this.documentAttachedDate = documentAttachedDate;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getIncentiveAmount() {
		return incentiveAmount;
	}
	public void setIncentiveAmount(String incentiveAmount) {
		this.incentiveAmount = incentiveAmount;
	}
	public String getTierCodeOfNonfulfillment() {
		return tierCodeOfNonfulfillment;
	}
	public void setTierCodeOfNonfulfillment(String tierCodeOfNonfulfillment) {
		this.tierCodeOfNonfulfillment = tierCodeOfNonfulfillment;
	}
	public String getTierCodeOfFulfillment() {
		return tierCodeOfFulfillment;
	}
	public void setTierCodeOfFulfillment(String tierCodeOfFulfillment) {
		this.tierCodeOfFulfillment = tierCodeOfFulfillment;
	}
	public String getDeadlineDate() {
		return deadlineDate;
	}
	public void setDeadlineDate(String deadlineDate) {
		this.deadlineDate = deadlineDate;
	}
	public String getDaysToAct() {
		return daysToAct;
	}
	public void setDaysToAct(String daysToAct) {
		this.daysToAct = daysToAct;
	}
	public String getDirectionOfDisputeInwardOrOutward() {
		return directionOfDisputeInwardOrOutward;
	}
	public void setDirectionOfDisputeInwardOrOutward(String directionOfDisputeInwardOrOutward) {
		this.directionOfDisputeInwardOrOutward = directionOfDisputeInwardOrOutward;
	}
	public String getTxndate2() {
		return txndate2;
	}
	public void setTxndate2(String txndate2) {
		this.txndate2 = txndate2;
	}
	public String getArn() {
		return arn;
	}
	public void setArn(String arn) {
		this.arn = arn;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getCardCheck() {
		return cardCheck;
	}
	public void setCardCheck(String cardCheck) {
		this.cardCheck = cardCheck;
	}
	public String getFullCardNum() {
		return fullCardNum;
	}
	public void setFullCardNum(String fullCardNum) {
		this.fullCardNum = fullCardNum;
	}
	public String getBinDiff() {
		return binDiff;
	}
	public void setBinDiff(String binDiff) {
		this.binDiff = binDiff;
	}
	public String getCreditAcc() {
		return creditAcc;
	}
	public void setCreditAcc(String creditAcc) {
		this.creditAcc = creditAcc;
	}
	public String getDebitAcc() {
		return debitAcc;
	}
	public void setDebitAcc(String debitAcc) {
		this.debitAcc = debitAcc;
	}
	public String getAcNumCheck() {
		return acNumCheck;
	}
	public void setAcNumCheck(String acNumCheck) {
		this.acNumCheck = acNumCheck;
	}
	public String getActiondate() {
		return actiondate;
	}
	public void setActiondate(String actiondate) {
		this.actiondate = actiondate;
	}
	public String getActiontaken() {
		return actiontaken;
	}
	public void setActiontaken(String actiontaken) {
		this.actiontaken = actiontaken;
	}
	public String getDum1() {
		return dum1;
	}
	public void setDum1(String dum1) {
		this.dum1 = dum1;
	}
	public String getDum2() {
		return dum2;
	}
	public void setDum2(String dum2) {
		this.dum2 = dum2;
	}
	public String getDum3() {
		return dum3;
	}
	public void setDum3(String dum3) {
		this.dum3 = dum3;
	}
	public String getDum4() {
		return dum4;
	}
	public void setDum4(String dum4) {
		this.dum4 = dum4;
	}
	public String getDum5() {
		return dum5;
	}
	public void setDum5(String dum5) {
		this.dum5 = dum5;
	}
	public String getGlStatus() {
		return glStatus;
	}
	public void setGlStatus(String glStatus) {
		this.glStatus = glStatus;
	}
	public String getGlStatusRev() {
		return glStatusRev;
	}
	public void setGlStatusRev(String glStatusRev) {
		this.glStatusRev = glStatusRev;
	}
	public String getCbstatus() {
		return cbstatus;
	}
	public void setCbstatus(String cbstatus) {
		this.cbstatus = cbstatus;
	}
	public String getCbdate() {
		return cbdate;
	}
	public void setCbdate(String cbdate) {
		this.cbdate = cbdate;
	}
	public String getCbcycle() {
		return cbcycle;
	}
	public void setCbcycle(String cbcycle) {
		this.cbcycle = cbcycle;
	}
	public String getCbamount() {
		return cbamount;
	}
	public void setCbamount(String cbamount) {
		this.cbamount = cbamount;
	}
	public String getCbdiff() {
		return cbdiff;
	}
	public void setCbdiff(String cbdiff) {
		this.cbdiff = cbdiff;
	}
	public String getCbdeadline() {
		return cbdeadline;
	}
	public void setCbdeadline(String cbdeadline) {
		this.cbdeadline = cbdeadline;
	}
	public String getRepactstatus() {
		return repactstatus;
	}
	public void setRepactstatus(String repactstatus) {
		this.repactstatus = repactstatus;
	}
	public String getRepactdate() {
		return repactdate;
	}
	public void setRepactdate(String repactdate) {
		this.repactdate = repactdate;
	}
	public String getRepactcycle() {
		return repactcycle;
	}
	public void setRepactcycle(String repactcycle) {
		this.repactcycle = repactcycle;
	}
	public String getRepactamount() {
		return repactamount;
	}
	public void setRepactamount(String repactamount) {
		this.repactamount = repactamount;
	}
	public String getRepactdiff() {
		return repactdiff;
	}
	public void setRepactdiff(String repactdiff) {
		this.repactdiff = repactdiff;
	}
	public String getRepactdeadline() {
		return repactdeadline;
	}
	public void setRepactdeadline(String repactdeadline) {
		this.repactdeadline = repactdeadline;
	}
	public String getRefstatus() {
		return refstatus;
	}
	public void setRefstatus(String refstatus) {
		this.refstatus = refstatus;
	}
	public String getRefdate() {
		return refdate;
	}
	public void setRefdate(String refdate) {
		this.refdate = refdate;
	}
	public String getRefcycle() {
		return refcycle;
	}
	public void setRefcycle(String refcycle) {
		this.refcycle = refcycle;
	}
	public String getRefamount() {
		return refamount;
	}
	public void setRefamount(String refamount) {
		this.refamount = refamount;
	}
	public String getRefdiff() {
		return refdiff;
	}
	public void setRefdiff(String refdiff) {
		this.refdiff = refdiff;
	}
	public String getRefdeadline() {
		return refdeadline;
	}
	public void setRefdeadline(String refdeadline) {
		this.refdeadline = refdeadline;
	}
	public String getCradjstatus() {
		return cradjstatus;
	}
	public void setCradjstatus(String cradjstatus) {
		this.cradjstatus = cradjstatus;
	}
	public String getCradjdate() {
		return cradjdate;
	}
	public void setCradjdate(String cradjdate) {
		this.cradjdate = cradjdate;
	}
	public String getCradjcycle() {
		return cradjcycle;
	}
	public void setCradjcycle(String cradjcycle) {
		this.cradjcycle = cradjcycle;
	}
	public String getCradjamount() {
		return cradjamount;
	}
	public void setCradjamount(String cradjamount) {
		this.cradjamount = cradjamount;
	}
	public String getCradjdiff() {
		return cradjdiff;
	}
	public void setCradjdiff(String cradjdiff) {
		this.cradjdiff = cradjdiff;
	}
	public String getCradjdeadline() {
		return cradjdeadline;
	}
	public void setCradjdeadline(String cradjdeadline) {
		this.cradjdeadline = cradjdeadline;
	}
	public String getDradjstatus() {
		return dradjstatus;
	}
	public void setDradjstatus(String dradjstatus) {
		this.dradjstatus = dradjstatus;
	}
	public String getDradjdate() {
		return dradjdate;
	}
	public void setDradjdate(String dradjdate) {
		this.dradjdate = dradjdate;
	}
	public String getDradjcycle() {
		return dradjcycle;
	}
	public void setDradjcycle(String dradjcycle) {
		this.dradjcycle = dradjcycle;
	}
	public String getDradjamount() {
		return dradjamount;
	}
	public void setDradjamount(String dradjamount) {
		this.dradjamount = dradjamount;
	}
	public String getDradjdiff() {
		return dradjdiff;
	}
	public void setDradjdiff(String dradjdiff) {
		this.dradjdiff = dradjdiff;
	}
	public String getDradjdeadline() {
		return dradjdeadline;
	}
	public void setDradjdeadline(String dradjdeadline) {
		this.dradjdeadline = dradjdeadline;
	}
	public String getParbstatus() {
		return parbstatus;
	}
	public void setParbstatus(String parbstatus) {
		this.parbstatus = parbstatus;
	}
	public String getParbdate() {
		return parbdate;
	}
	public void setParbdate(String parbdate) {
		this.parbdate = parbdate;
	}
	public String getParbcycle() {
		return parbcycle;
	}
	public void setParbcycle(String parbcycle) {
		this.parbcycle = parbcycle;
	}
	public String getParbamount() {
		return parbamount;
	}
	public void setParbamount(String parbamount) {
		this.parbamount = parbamount;
	}
	public String getParbdiff() {
		return parbdiff;
	}
	public void setParbdiff(String parbdiff) {
		this.parbdiff = parbdiff;
	}
	public String getParbdeadline() {
		return parbdeadline;
	}
	public void setParbdeadline(String parbdeadline) {
		this.parbdeadline = parbdeadline;
	}
	public String getParbrepactstatus() {
		return parbrepactstatus;
	}
	public void setParbrepactstatus(String parbrepactstatus) {
		this.parbrepactstatus = parbrepactstatus;
	}
	public String getParbrepactdate() {
		return parbrepactdate;
	}
	public void setParbrepactdate(String parbrepactdate) {
		this.parbrepactdate = parbrepactdate;
	}
	public String getParbrepactcycle() {
		return parbrepactcycle;
	}
	public void setParbrepactcycle(String parbrepactcycle) {
		this.parbrepactcycle = parbrepactcycle;
	}
	public String getParbrepactamount() {
		return parbrepactamount;
	}
	public void setParbrepactamount(String parbrepactamount) {
		this.parbrepactamount = parbrepactamount;
	}
	public String getParbrepactdiff() {
		return parbrepactdiff;
	}
	public void setParbrepactdiff(String parbrepactdiff) {
		this.parbrepactdiff = parbrepactdiff;
	}
	public String getParbrepactdeadline() {
		return parbrepactdeadline;
	}
	public void setParbrepactdeadline(String parbrepactdeadline) {
		this.parbrepactdeadline = parbrepactdeadline;
	}
	public String getArbstatus() {
		return arbstatus;
	}
	public void setArbstatus(String arbstatus) {
		this.arbstatus = arbstatus;
	}
	public String getArbdate() {
		return arbdate;
	}
	public void setArbdate(String arbdate) {
		this.arbdate = arbdate;
	}
	public String getArbcycle() {
		return arbcycle;
	}
	public void setArbcycle(String arbcycle) {
		this.arbcycle = arbcycle;
	}
	public String getArbamount() {
		return arbamount;
	}
	public void setArbamount(String arbamount) {
		this.arbamount = arbamount;
	}
	public String getArbdiff() {
		return arbdiff;
	}
	public void setArbdiff(String arbdiff) {
		this.arbdiff = arbdiff;
	}
	public String getArbdeadline() {
		return arbdeadline;
	}
	public void setArbdeadline(String arbdeadline) {
		this.arbdeadline = arbdeadline;
	}
	public String getArbrepactstatus() {
		return arbrepactstatus;
	}
	public void setArbrepactstatus(String arbrepactstatus) {
		this.arbrepactstatus = arbrepactstatus;
	}
	public String getArbrepactdate() {
		return arbrepactdate;
	}
	public void setArbrepactdate(String arbrepactdate) {
		this.arbrepactdate = arbrepactdate;
	}
	public String getArbrepactcycle() {
		return arbrepactcycle;
	}
	public void setArbrepactcycle(String arbrepactcycle) {
		this.arbrepactcycle = arbrepactcycle;
	}
	public String getArbrepactamount() {
		return arbrepactamount;
	}
	public void setArbrepactamount(String arbrepactamount) {
		this.arbrepactamount = arbrepactamount;
	}
	public String getArbrepactdiff() {
		return arbrepactdiff;
	}
	public void setArbrepactdiff(String arbrepactdiff) {
		this.arbrepactdiff = arbrepactdiff;
	}
	public String getArbrepactdeadline() {
		return arbrepactdeadline;
	}
	public void setArbrepactdeadline(String arbrepactdeadline) {
		this.arbrepactdeadline = arbrepactdeadline;
	}
	public String getGfstatus() {
		return gfstatus;
	}
	public void setGfstatus(String gfstatus) {
		this.gfstatus = gfstatus;
	}
	public String getGfdate() {
		return gfdate;
	}
	public void setGfdate(String gfdate) {
		this.gfdate = gfdate;
	}
	public String getGfcycle() {
		return gfcycle;
	}
	public void setGfcycle(String gfcycle) {
		this.gfcycle = gfcycle;
	}
	public String getGfamount() {
		return gfamount;
	}
	public void setGfamount(String gfamount) {
		this.gfamount = gfamount;
	}
	public String getGfdiff() {
		return gfdiff;
	}
	public void setGfdiff(String gfdiff) {
		this.gfdiff = gfdiff;
	}
	public String getGfdeadline() {
		return gfdeadline;
	}
	public void setGfdeadline(String gfdeadline) {
		this.gfdeadline = gfdeadline;
	}
	public String getGfrepactstatus() {
		return gfrepactstatus;
	}
	public void setGfrepactstatus(String gfrepactstatus) {
		this.gfrepactstatus = gfrepactstatus;
	}
	public String getGfrepactdate() {
		return gfrepactdate;
	}
	public void setGfrepactdate(String gfrepactdate) {
		this.gfrepactdate = gfrepactdate;
	}
	public String getGfrepactcycle() {
		return gfrepactcycle;
	}
	public void setGfrepactcycle(String gfrepactcycle) {
		this.gfrepactcycle = gfrepactcycle;
	}
	public String getGfrepactamount() {
		return gfrepactamount;
	}
	public void setGfrepactamount(String gfrepactamount) {
		this.gfrepactamount = gfrepactamount;
	}
	public String getGfrepactdiff() {
		return gfrepactdiff;
	}
	public void setGfrepactdiff(String gfrepactdiff) {
		this.gfrepactdiff = gfrepactdiff;
	}
	public String getGfrepactdeadline() {
		return gfrepactdeadline;
	}
	public void setGfrepactdeadline(String gfrepactdeadline) {
		this.gfrepactdeadline = gfrepactdeadline;
	}
	public String getBfcstatus() {
		return bfcstatus;
	}
	public void setBfcstatus(String bfcstatus) {
		this.bfcstatus = bfcstatus;
	}
	public String getBfcdate() {
		return bfcdate;
	}
	public void setBfcdate(String bfcdate) {
		this.bfcdate = bfcdate;
	}
	public String getBfccycle() {
		return bfccycle;
	}
	public void setBfccycle(String bfccycle) {
		this.bfccycle = bfccycle;
	}
	public String getBfcamount() {
		return bfcamount;
	}
	public void setBfcamount(String bfcamount) {
		this.bfcamount = bfcamount;
	}
	public String getBfcdiff() {
		return bfcdiff;
	}
	public void setBfcdiff(String bfcdiff) {
		this.bfcdiff = bfcdiff;
	}
	public String getBfcdeadline() {
		return bfcdeadline;
	}
	public void setBfcdeadline(String bfcdeadline) {
		this.bfcdeadline = bfcdeadline;
	}
	public String getBfdstatus() {
		return bfdstatus;
	}
	public void setBfdstatus(String bfdstatus) {
		this.bfdstatus = bfdstatus;
	}
	public String getBfddate() {
		return bfddate;
	}
	public void setBfddate(String bfddate) {
		this.bfddate = bfddate;
	}
	public String getBfdcycle() {
		return bfdcycle;
	}
	public void setBfdcycle(String bfdcycle) {
		this.bfdcycle = bfdcycle;
	}
	public String getBfdamount() {
		return bfdamount;
	}
	public void setBfdamount(String bfdamount) {
		this.bfdamount = bfdamount;
	}
	public String getBfddiff() {
		return bfddiff;
	}
	public void setBfddiff(String bfddiff) {
		this.bfddiff = bfddiff;
	}
	public String getBfddeadline() {
		return bfddeadline;
	}
	public void setBfddeadline(String bfddeadline) {
		this.bfddeadline = bfddeadline;
	}
	public String getOvgshgstatus() {
		return ovgshgstatus;
	}
	public void setOvgshgstatus(String ovgshgstatus) {
		this.ovgshgstatus = ovgshgstatus;
	}
	public String getRecpending() {
		return recpending;
	}
	public void setRecpending(String recpending) {
		this.recpending = recpending;
	}
	public String getOvgshgdate() {
		return ovgshgdate;
	}
	public void setOvgshgdate(String ovgshgdate) {
		this.ovgshgdate = ovgshgdate;
	}
		
	
}
