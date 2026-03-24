package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupayAllDisputes 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int sno;
    private String byWhom="";
    private String filename="";
    private String filedate="";
    private String fileType="";
    private String recondate="";
    private String cycle="";
    private String remarks="";
    private String iOrA="";
    private String reportDate="";
    private String disputeRaiseDate="";
    private String disputeRaisedSettlementDate="";
    private String caseNumber="";
    private String functionCode="";
    private String functionCodeAndDescr="";
    private String pan="";
    private String processingCode="";
    private String txndate="";
    private String txnAmount="";
    private String txnCurrCode="";
    private String settlementAmt="";
    private String settlementCurrCode="";
    private String txnSettleDate="";
    private String addAmount="";
    private String controlNumber="";
    private String disputeOriginatorPID="";
    private String disputeDestinationPID="";
    private String ARNorRRN="";
    private String approvalCode="";
    private String originatorPoint="";
    private String posEntryMode="";
    private String posConditionCode="";
    private String acquirerInstitutionIDCode="";
    private String acquirerNameAndCountry="";
    private String issuerInstitutionIDCode="";
    private String issuerNameAndCountry="";
    private String cardType="";
    private String cardBrand="";
    private String cardAcceptorTerminalID="";
    private String cardAcceptorName="";
    private String cardAcceptorLoc="";
    private String cardAcceptorCountryCode="";
    private String cardAcceptorBusinessCode="";
    private String disputeReasonCode="";
    private String disputeReasonCodeDescription="";
    private String disputeAmount="";
    private String fullPartialIndicator="";
    private String disputeMemberMessageText="";
    private String disputeDocumentIndicator="";
    private String documentAttachedDate="";
    private String mti="";
    private String incentiveAmount="";
    private String tierCodeOfNonfulfillment="";
    private String tierCodeOfFulfillment="";
    private String deadlineDate="";
    private String daysToAct="";
    private String directionOfDisputeInwardOrOutward="";
    private String rrn="";
    private String arn="";
    private String cardCheck="";
    private String fullCardNum="";
    private String binDiff="";
    private String creditAcc="";
    private String debitAcc="";
    private String txndate2="";
    private String acNumCheck="";
    private String actiondate="";
    private String actiontaken="";
    private String dum1="";
    private String dum2="";
    private String dum3="";
    private String dum4="";
    private String dum5="";
    private String glStatus="";
    private String glStatusRev="";
    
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
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getArn() {
		return arn;
	}
	public void setArn(String arn) {
		this.arn = arn;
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
	public String getTxndate2() {
		return txndate2;
	}
	public void setTxndate2(String txndate2) {
		this.txndate2 = txndate2;
	}
	public String getAcNumCheck() {
		return acNumCheck;
	}
	public void setAcNumCheck(String acNumCheck) {
		this.acNumCheck = acNumCheck;
	}
    
    
}
