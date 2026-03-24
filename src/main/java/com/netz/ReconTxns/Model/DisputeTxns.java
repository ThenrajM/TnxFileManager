package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="disputeTxns")
public class DisputeTxns 
{
	@Id
	public String cbid="";
	public String primaryAccountNumber="";
	public String acquirerReferenceData="";
	public String amountReconciliation="";
	public String amountTransaction="";
	public String amountAdditional="";
	public String approvedOrNot="";
	public String cardAcceptorBusinessCde="";
	public String cardAcceptorIdCde="";
	public String cardAcceptorNameLoc="";
	public String cardAcceptorTerminalId="";
	public String cardIssuerReferenceData="";
	public String cardSequenceNumber="";
	public String cardholderIdMethod="";
	public String cDecDate="";
	public String checker="";
	public String conversionRate="";
	public String exceptionFileInd="";
	public String currencyCdeTxn="";
	public String dateAndTime="";
	public String documentIndicator="";
	public String entityId="";
	public String functionCde="";
	public String keyId="";
	public String maker="";
	public String mDecDate="";
	public String messageReasonCde="";
	public String mti="";
	public String posEntryMde="";
	public String posTerminalCapability="";
	public String processingCde="";
	public String reconStatus="";
	public String rrn="";
	public String tc="";
	public String terminalType="";
	public String txnLifeCycle="";
	public String txnId="";
	public String openOrClose="";
	public String timeLimit="";
	
	public String getPrimaryAccountNumber() {
		return primaryAccountNumber;
	}
	public void setPrimaryAccountNumber(String primaryAccountNumber) {
		this.primaryAccountNumber = primaryAccountNumber;
	}
	public String getAcquirerReferenceData() {
		return acquirerReferenceData;
	}
	public void setAcquirerReferenceData(String acquirerReferenceData) {
		this.acquirerReferenceData = acquirerReferenceData;
	}
	public String getAmountReconciliation() {
		return amountReconciliation;
	}
	public void setAmountReconciliation(String amountReconciliation) {
		this.amountReconciliation = amountReconciliation;
	}
	public String getAmountTransaction() {
		return amountTransaction;
	}
	public void setAmountTransaction(String amountTransaction) {
		this.amountTransaction = amountTransaction;
	}
	public String getAmountAdditional() {
		return amountAdditional;
	}
	public void setAmountAdditional(String amountAdditional) {
		this.amountAdditional = amountAdditional;
	}
	public String getApprovedOrNot() {
		return approvedOrNot;
	}
	public void setApprovedOrNot(String approvedOrNot) {
		this.approvedOrNot = approvedOrNot;
	}
	public String getCardAcceptorBusinessCde() {
		return cardAcceptorBusinessCde;
	}
	public void setCardAcceptorBusinessCde(String cardAcceptorBusinessCde) {
		this.cardAcceptorBusinessCde = cardAcceptorBusinessCde;
	}
	public String getCardAcceptorIdCde() {
		return cardAcceptorIdCde;
	}
	public void setCardAcceptorIdCde(String cardAcceptorIdCde) {
		this.cardAcceptorIdCde = cardAcceptorIdCde;
	}
	public String getCardAcceptorNameLoc() {
		return cardAcceptorNameLoc;
	}
	public void setCardAcceptorNameLoc(String cardAcceptorNameLoc) {
		this.cardAcceptorNameLoc = cardAcceptorNameLoc;
	}
	public String getCardAcceptorTerminalId() {
		return cardAcceptorTerminalId;
	}
	public void setCardAcceptorTerminalId(String cardAcceptorTerminalId) {
		this.cardAcceptorTerminalId = cardAcceptorTerminalId;
	}
	public String getCardIssuerReferenceData() {
		return cardIssuerReferenceData;
	}
	public void setCardIssuerReferenceData(String cardIssuerReferenceData) {
		this.cardIssuerReferenceData = cardIssuerReferenceData;
	}
	public String getCardSequenceNumber() {
		return cardSequenceNumber;
	}
	public void setCardSequenceNumber(String cardSequenceNumber) {
		this.cardSequenceNumber = cardSequenceNumber;
	}
	public String getCardholderIdMethod() {
		return cardholderIdMethod;
	}
	public void setCardholderIdMethod(String cardholderIdMethod) {
		this.cardholderIdMethod = cardholderIdMethod;
	}
	public String getcDecDate() {
		return cDecDate;
	}
	public void setcDecDate(String cDecDate) {
		this.cDecDate = cDecDate;
	}
	public String getChecker() {
		return checker;
	}
	public void setChecker(String checker) {
		this.checker = checker;
	}
	public String getCbid() {
		return cbid;
	}
	public void setCbid(String cbid) {
		this.cbid = cbid;
	}
	public String getConversionRate() {
		return conversionRate;
	}
	public void setConversionRate(String conversionRate) {
		this.conversionRate = conversionRate;
	}
	public String getExceptionFileInd() {
		return exceptionFileInd;
	}
	public void setExceptionFileInd(String exceptionFileInd) {
		this.exceptionFileInd = exceptionFileInd;
	}
	public String getCurrencyCdeTxn() {
		return currencyCdeTxn;
	}
	public void setCurrencyCdeTxn(String currencyCdeTxn) {
		this.currencyCdeTxn = currencyCdeTxn;
	}
	public String getDateAndTime() {
		return dateAndTime;
	}
	public void setDateAndTime(String dateAndTime) {
		this.dateAndTime = dateAndTime;
	}
	public String getDocumentIndicator() {
		return documentIndicator;
	}
	public void setDocumentIndicator(String documentIndicator) {
		this.documentIndicator = documentIndicator;
	}
	public String getEntityId() {
		return entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}
	public String getFunctionCde() {
		return functionCde;
	}
	public void setFunctionCde(String functionCde) {
		this.functionCde = functionCde;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getMaker() {
		return maker;
	}
	public void setMaker(String maker) {
		this.maker = maker;
	}
	public String getmDecDate() {
		return mDecDate;
	}
	public void setmDecDate(String mDecDate) {
		this.mDecDate = mDecDate;
	}
	public String getMessageReasonCde() {
		return messageReasonCde;
	}
	public void setMessageReasonCde(String messageReasonCde) {
		this.messageReasonCde = messageReasonCde;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getPosEntryMde() {
		return posEntryMde;
	}
	public void setPosEntryMde(String posEntryMde) {
		this.posEntryMde = posEntryMde;
	}
	public String getPosTerminalCapability() {
		return posTerminalCapability;
	}
	public void setPosTerminalCapability(String posTerminalCapability) {
		this.posTerminalCapability = posTerminalCapability;
	}
	public String getProcessingCde() {
		return processingCde;
	}
	public void setProcessingCde(String processingCde) {
		this.processingCde = processingCde;
	}
	public String getReconStatus() {
		return reconStatus;
	}
	public void setReconStatus(String reconStatus) {
		this.reconStatus = reconStatus;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getTc() {
		return tc;
	}
	public void setTc(String tc) {
		this.tc = tc;
	}
	public String getTerminalType() {
		return terminalType;
	}
	public void setTerminalType(String terminalType) {
		this.terminalType = terminalType;
	}
	public String getTxnLifeCycle() {
		return txnLifeCycle;
	}
	public void setTxnLifeCycle(String txnLifeCycle) {
		this.txnLifeCycle = txnLifeCycle;
	}
	public String getTxnId() {
		return txnId;
	}
	public void setTxnId(String txnId) {
		this.txnId = txnId;
	}
	public String getOpenOrClose() {
		return openOrClose;
	}
	public void setOpenOrClose(String openOrClose) {
		this.openOrClose = openOrClose;
	}
	public String getTimeLimit() {
		return timeLimit;
	}
	public void setTimeLimit(String timeLimit) {
		this.timeLimit = timeLimit;
	}
}
