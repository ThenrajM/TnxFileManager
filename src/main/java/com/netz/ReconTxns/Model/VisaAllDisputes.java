package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class VisaAllDisputes 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String filename="";
	private String filedate="";
	private String bywhom="";
	private String remarks="";
	private String destinationIdentifier="";
	private String sourceIdentifier="";
	private String vcrRecordIdentifier="";
	private String disputeStatus="";
	private String disputeTxnCode="";
	private String disputeTxnCodeQual="";
	private String originatorRecInd="";
	private String accountNum="";
	private String accountNumExt="";
	private String arn="";
	private String purDate="";
	private String sourceAmount="";
	private String sourceCurrCode="";
	private String merchantName="";
	private String merchantCity="";
	private String merchantCountryCode="";
	private String mcc="";
	private String merchantState="";
	private String merchantZip="";
	private String reqPaymentService="";
	private String authCode="";
	private String posEntryMode="";
	private String centralProcDate="";
	private String cardAcceptorId="";
	private String reimburseAttr="";
	private String networkIdCode="";
	private String dispCondition="";
	private String vrolFinId="";
	private String vrolCaseNumber="";
	private String vrolBundleCaseNumber="";
	private String clientCaseNumber="";
	private String multClearingSeqNum="";
	private String multClearingSeqCount="";
	private String prodId="";
	private String spendQualInd="";
	private String dispFinReasonCode="";
	private String settlementFlag="";
	private String usageCode="";
	private String txnIdenfier="";
	private String acqBusinessId="";
	private String orgTxnAmount="";
	private String orgTxnCurrCode="";
	private String specialCbInd="";
	private String destsourceSetlAmt="";
	private String destsourceSetlCurr="";
	private String sourceSetlAmtSign="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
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
	public String getBywhom() {
		return bywhom;
	}
	public void setBywhom(String bywhom) {
		this.bywhom = bywhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getDestinationIdentifier() {
		return destinationIdentifier;
	}
	public void setDestinationIdentifier(String destinationIdentifier) {
		this.destinationIdentifier = destinationIdentifier;
	}
	public String getSourceIdentifier() {
		return sourceIdentifier;
	}
	public void setSourceIdentifier(String sourceIdentifier) {
		this.sourceIdentifier = sourceIdentifier;
	}
	public String getVcrRecordIdentifier() {
		return vcrRecordIdentifier;
	}
	public void setVcrRecordIdentifier(String vcrRecordIdentifier) {
		this.vcrRecordIdentifier = vcrRecordIdentifier;
	}
	public String getDisputeStatus() {
		return disputeStatus;
	}
	public void setDisputeStatus(String disputeStatus) {
		this.disputeStatus = disputeStatus;
	}
	public String getDisputeTxnCode() {
		return disputeTxnCode;
	}
	public void setDisputeTxnCode(String disputeTxnCode) {
		this.disputeTxnCode = disputeTxnCode;
	}
	public String getDisputeTxnCodeQual() {
		return disputeTxnCodeQual;
	}
	public void setDisputeTxnCodeQual(String disputeTxnCodeQual) {
		this.disputeTxnCodeQual = disputeTxnCodeQual;
	}
	public String getOriginatorRecInd() {
		return originatorRecInd;
	}
	public void setOriginatorRecInd(String originatorRecInd) {
		this.originatorRecInd = originatorRecInd;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public String getAccountNumExt() {
		return accountNumExt;
	}
	public void setAccountNumExt(String accountNumExt) {
		this.accountNumExt = accountNumExt;
	}
	public String getArn() {
		return arn;
	}
	public void setArn(String arn) {
		this.arn = arn;
	}
	public String getPurDate() {
		return purDate;
	}
	public void setPurDate(String purDate) {
		this.purDate = purDate;
	}
	public String getSourceAmount() {
		return sourceAmount;
	}
	public void setSourceAmount(String sourceAmount) {
		this.sourceAmount = sourceAmount;
	}
	public String getSourceCurrCode() {
		return sourceCurrCode;
	}
	public void setSourceCurrCode(String sourceCurrCode) {
		this.sourceCurrCode = sourceCurrCode;
	}
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getMerchantCity() {
		return merchantCity;
	}
	public void setMerchantCity(String merchantCity) {
		this.merchantCity = merchantCity;
	}
	public String getMerchantCountryCode() {
		return merchantCountryCode;
	}
	public void setMerchantCountryCode(String merchantCountryCode) {
		this.merchantCountryCode = merchantCountryCode;
	}
	public String getMcc() {
		return mcc;
	}
	public void setMcc(String mcc) {
		this.mcc = mcc;
	}
	public String getMerchantState() {
		return merchantState;
	}
	public void setMerchantState(String merchantState) {
		this.merchantState = merchantState;
	}
	public String getMerchantZip() {
		return merchantZip;
	}
	public void setMerchantZip(String merchantZip) {
		this.merchantZip = merchantZip;
	}
	public String getReqPaymentService() {
		return reqPaymentService;
	}
	public void setReqPaymentService(String reqPaymentService) {
		this.reqPaymentService = reqPaymentService;
	}
	public String getAuthCode() {
		return authCode;
	}
	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}
	public String getPosEntryMode() {
		return posEntryMode;
	}
	public void setPosEntryMode(String posEntryMode) {
		this.posEntryMode = posEntryMode;
	}
	public String getCentralProcDate() {
		return centralProcDate;
	}
	public void setCentralProcDate(String centralProcDate) {
		this.centralProcDate = centralProcDate;
	}
	public String getCardAcceptorId() {
		return cardAcceptorId;
	}
	public void setCardAcceptorId(String cardAcceptorId) {
		this.cardAcceptorId = cardAcceptorId;
	}
	public String getReimburseAttr() {
		return reimburseAttr;
	}
	public void setReimburseAttr(String reimburseAttr) {
		this.reimburseAttr = reimburseAttr;
	}
	public String getNetworkIdCode() {
		return networkIdCode;
	}
	public void setNetworkIdCode(String networkIdCode) {
		this.networkIdCode = networkIdCode;
	}
	public String getDispCondition() {
		return dispCondition;
	}
	public void setDispCondition(String dispCondition) {
		this.dispCondition = dispCondition;
	}
	public String getVrolFinId() {
		return vrolFinId;
	}
	public void setVrolFinId(String vrolFinId) {
		this.vrolFinId = vrolFinId;
	}
	public String getVrolCaseNumber() {
		return vrolCaseNumber;
	}
	public void setVrolCaseNumber(String vrolCaseNumber) {
		this.vrolCaseNumber = vrolCaseNumber;
	}
	public String getVrolBundleCaseNumber() {
		return vrolBundleCaseNumber;
	}
	public void setVrolBundleCaseNumber(String vrolBundleCaseNumber) {
		this.vrolBundleCaseNumber = vrolBundleCaseNumber;
	}
	public String getClientCaseNumber() {
		return clientCaseNumber;
	}
	public void setClientCaseNumber(String clientCaseNumber) {
		this.clientCaseNumber = clientCaseNumber;
	}
	public String getMultClearingSeqNum() {
		return multClearingSeqNum;
	}
	public void setMultClearingSeqNum(String multClearingSeqNum) {
		this.multClearingSeqNum = multClearingSeqNum;
	}
	public String getMultClearingSeqCount() {
		return multClearingSeqCount;
	}
	public void setMultClearingSeqCount(String multClearingSeqCount) {
		this.multClearingSeqCount = multClearingSeqCount;
	}
	public String getProdId() {
		return prodId;
	}
	public void setProdId(String prodId) {
		this.prodId = prodId;
	}
	public String getSpendQualInd() {
		return spendQualInd;
	}
	public void setSpendQualInd(String spendQualInd) {
		this.spendQualInd = spendQualInd;
	}
	public String getDispFinReasonCode() {
		return dispFinReasonCode;
	}
	public void setDispFinReasonCode(String dispFinReasonCode) {
		this.dispFinReasonCode = dispFinReasonCode;
	}
	public String getSettlementFlag() {
		return settlementFlag;
	}
	public void setSettlementFlag(String settlementFlag) {
		this.settlementFlag = settlementFlag;
	}
	public String getUsageCode() {
		return usageCode;
	}
	public void setUsageCode(String usageCode) {
		this.usageCode = usageCode;
	}
	public String getTxnIdenfier() {
		return txnIdenfier;
	}
	public void setTxnIdenfier(String txnIdenfier) {
		this.txnIdenfier = txnIdenfier;
	}
	public String getAcqBusinessId() {
		return acqBusinessId;
	}
	public void setAcqBusinessId(String acqBusinessId) {
		this.acqBusinessId = acqBusinessId;
	}
	public String getOrgTxnAmount() {
		return orgTxnAmount;
	}
	public void setOrgTxnAmount(String orgTxnAmount) {
		this.orgTxnAmount = orgTxnAmount;
	}
	public String getOrgTxnCurrCode() {
		return orgTxnCurrCode;
	}
	public void setOrgTxnCurrCode(String orgTxnCurrCode) {
		this.orgTxnCurrCode = orgTxnCurrCode;
	}
	public String getSpecialCbInd() {
		return specialCbInd;
	}
	public void setSpecialCbInd(String specialCbInd) {
		this.specialCbInd = specialCbInd;
	}
	public String getDestsourceSetlAmt() {
		return destsourceSetlAmt;
	}
	public void setDestsourceSetlAmt(String destsourceSetlAmt) {
		this.destsourceSetlAmt = destsourceSetlAmt;
	}
	public String getDestsourceSetlCurr() {
		return destsourceSetlCurr;
	}
	public void setDestsourceSetlCurr(String destsourceSetlCurr) {
		this.destsourceSetlCurr = destsourceSetlCurr;
	}
	public String getSourceSetlAmtSign() {
		return sourceSetlAmtSign;
	}
	public void setSourceSetlAmtSign(String sourceSetlAmtSign) {
		this.sourceSetlAmtSign = sourceSetlAmtSign;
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
}
