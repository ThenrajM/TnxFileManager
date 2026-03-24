package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupayPresentmentTable 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filedate="";
	private String iOrA="";
	private String reportDate="";
	private String presentRaiseDate="";
	private String presentSettleDate="";
	private String funcCode="";
	private String pan="";
	private String txndateTime="";
	private String arn="";
	private String processingCode="";
	private String txnCurrCode="";
	private String ecomInd="";
	private String txnAmt="";
	private String addAmt="";
	private String txnSettleAmt="";
	private String addSettleAmt="";
	private String approvalCode="";
	private String originatorPoint="";
	private String posEntryMode="";
	private String posCondCode="";
	private String acqInstId="";
	private String txnOriginInstId="";
	private String acqNameCountry="";
	private String issuerInstId="";
	private String txnDestInstId="";
	private String issNameCountry="";
	private String cardType="";
	private String cardBrand="";
	private String terminalId="";
	private String cardAccptName="";
	private String cardAccptLoc="";
	private String cardAccptCountryCode="";
	private String cardAccptBusinessCode="";
	private String cardAccptIdCode="";
	private String cardAccptStateCode="";
	private String cardAccptCity="";
	private String daysAged="";
	private String mti="";
	private String txndateUpdate="";
	private String glAmount="";
	private String glAmountDiff="";
	private String glCreditAcc="";
	private String glDebitAcc="";
	private String glCardnum="";
	private String byWhom="";
	private String remarks="";
	private String filename="";
	private String rrn="";
	private String tatdate="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	private String dum6="";
	private String dum7="";
	private String dum8="";
	private String dum9="";
	
	
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getTatdate() {
		return tatdate;
	}
	public void setTatdate(String tatdate) {
		this.tatdate = tatdate;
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
	public String getDum6() {
		return dum6;
	}
	public void setDum6(String dum6) {
		this.dum6 = dum6;
	}
	public String getDum7() {
		return dum7;
	}
	public void setDum7(String dum7) {
		this.dum7 = dum7;
	}
	public String getDum8() {
		return dum8;
	}
	public void setDum8(String dum8) {
		this.dum8 = dum8;
	}
	public String getDum9() {
		return dum9;
	}
	public void setDum9(String dum9) {
		this.dum9 = dum9;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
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
	public String getPresentRaiseDate() {
		return presentRaiseDate;
	}
	public void setPresentRaiseDate(String presentRaiseDate) {
		this.presentRaiseDate = presentRaiseDate;
	}
	public String getPresentSettleDate() {
		return presentSettleDate;
	}
	public void setPresentSettleDate(String presentSettleDate) {
		this.presentSettleDate = presentSettleDate;
	}
	public String getFuncCode() {
		return funcCode;
	}
	public void setFuncCode(String funcCode) {
		this.funcCode = funcCode;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getTxndateTime() {
		return txndateTime;
	}
	public void setTxndateTime(String txndateTime) {
		this.txndateTime = txndateTime;
	}
	public String getArn() {
		return arn;
	}
	public void setArn(String arn) {
		this.arn = arn;
	}
	public String getProcessingCode() {
		return processingCode;
	}
	public void setProcessingCode(String processingCode) {
		this.processingCode = processingCode;
	}
	public String getTxnCurrCode() {
		return txnCurrCode;
	}
	public void setTxnCurrCode(String txnCurrCode) {
		this.txnCurrCode = txnCurrCode;
	}
	public String getEcomInd() {
		return ecomInd;
	}
	public void setEcomInd(String ecomInd) {
		this.ecomInd = ecomInd;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getAddAmt() {
		return addAmt;
	}
	public void setAddAmt(String addAmt) {
		this.addAmt = addAmt;
	}
	public String getTxnSettleAmt() {
		return txnSettleAmt;
	}
	public void setTxnSettleAmt(String txnSettleAmt) {
		this.txnSettleAmt = txnSettleAmt;
	}
	public String getAddSettleAmt() {
		return addSettleAmt;
	}
	public void setAddSettleAmt(String addSettleAmt) {
		this.addSettleAmt = addSettleAmt;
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
	public String getPosCondCode() {
		return posCondCode;
	}
	public void setPosCondCode(String posCondCode) {
		this.posCondCode = posCondCode;
	}
	public String getAcqInstId() {
		return acqInstId;
	}
	public void setAcqInstId(String acqInstId) {
		this.acqInstId = acqInstId;
	}
	public String getTxnOriginInstId() {
		return txnOriginInstId;
	}
	public void setTxnOriginInstId(String txnOriginInstId) {
		this.txnOriginInstId = txnOriginInstId;
	}
	public String getAcqNameCountry() {
		return acqNameCountry;
	}
	public void setAcqNameCountry(String acqNameCountry) {
		this.acqNameCountry = acqNameCountry;
	}
	public String getIssuerInstId() {
		return issuerInstId;
	}
	public void setIssuerInstId(String issuerInstId) {
		this.issuerInstId = issuerInstId;
	}
	public String getTxnDestInstId() {
		return txnDestInstId;
	}
	public void setTxnDestInstId(String txnDestInstId) {
		this.txnDestInstId = txnDestInstId;
	}
	public String getIssNameCountry() {
		return issNameCountry;
	}
	public void setIssNameCountry(String issNameCountry) {
		this.issNameCountry = issNameCountry;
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
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}
	public String getCardAccptName() {
		return cardAccptName;
	}
	public void setCardAccptName(String cardAccptName) {
		this.cardAccptName = cardAccptName;
	}
	public String getCardAccptLoc() {
		return cardAccptLoc;
	}
	public void setCardAccptLoc(String cardAccptLoc) {
		this.cardAccptLoc = cardAccptLoc;
	}
	public String getCardAccptCountryCode() {
		return cardAccptCountryCode;
	}
	public void setCardAccptCountryCode(String cardAccptCountryCode) {
		this.cardAccptCountryCode = cardAccptCountryCode;
	}
	public String getCardAccptBusinessCode() {
		return cardAccptBusinessCode;
	}
	public void setCardAccptBusinessCode(String cardAccptBusinessCode) {
		this.cardAccptBusinessCode = cardAccptBusinessCode;
	}
	public String getCardAccptIdCode() {
		return cardAccptIdCode;
	}
	public void setCardAccptIdCode(String cardAccptIdCode) {
		this.cardAccptIdCode = cardAccptIdCode;
	}
	public String getCardAccptStateCode() {
		return cardAccptStateCode;
	}
	public void setCardAccptStateCode(String cardAccptStateCode) {
		this.cardAccptStateCode = cardAccptStateCode;
	}
	public String getCardAccptCity() {
		return cardAccptCity;
	}
	public void setCardAccptCity(String cardAccptCity) {
		this.cardAccptCity = cardAccptCity;
	}
	public String getDaysAged() {
		return daysAged;
	}
	public void setDaysAged(String daysAged) {
		this.daysAged = daysAged;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getTxndateUpdate() {
		return txndateUpdate;
	}
	public void setTxndateUpdate(String txndateUpdate) {
		this.txndateUpdate = txndateUpdate;
	}
	public String getGlAmount() {
		return glAmount;
	}
	public void setGlAmount(String glAmount) {
		this.glAmount = glAmount;
	}
	public String getGlAmountDiff() {
		return glAmountDiff;
	}
	public void setGlAmountDiff(String glAmountDiff) {
		this.glAmountDiff = glAmountDiff;
	}
	public String getGlCreditAcc() {
		return glCreditAcc;
	}
	public void setGlCreditAcc(String glCreditAcc) {
		this.glCreditAcc = glCreditAcc;
	}
	public String getGlDebitAcc() {
		return glDebitAcc;
	}
	public void setGlDebitAcc(String glDebitAcc) {
		this.glDebitAcc = glDebitAcc;
	}
	public String getGlCardnum() {
		return glCardnum;
	}
	public void setGlCardnum(String glCardnum) {
		this.glCardnum = glCardnum;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
