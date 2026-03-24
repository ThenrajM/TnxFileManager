package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class NFSAllDisputes 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String txnuid;
	@Column(name="UID1")
	private String uid;
	private String adjDateOriginal;
	private String adjType;
	private String acq;
	private String isr;
	private String response;
	private String txndateOriginal;
	private String txntime;
	private String rrn;
	private String atmid;
	private String cardNum;
	private String chbDateOriginal;
	private String chbRef;
	private String txnAmt;
	private String adjAmt;
	private String acqFee;
	private String issFee;
	private String issFeeSw;
	private String adjFee;
	private String npciFee;
	private String acqFeeTax;
	private String issFeeTax;
	private String npciTax;
	private String adjRef;
	private String bankAdjRef;
	private String adjProof;
	private String reasonDesc;
	private String pincode;
	private String atmLoc;
	private String multDispGroup="";
	private String fcqm;
	private String adjSetlDateOriginal="";
	private String panEntryMode="";
	private String serviceCode="";
	private String cardDataInputCapability="";
	private String customerPenalty;
	private String adjtime;
	private String updateUid;
	private String updateType;
	private String updateTxnAmt;
	private String updateAdjAmt;
	private String updateDate;
	private String originalUid;
	private String originalAdjType;
	private String originalTxnAmt;
	private String originalAdjAmt;
	private String originalAdjDate;
	private String debitacc;
	private String creditacc;
	private String adjdate;
	private String chbDate;
	private String adjSetlDate;
	private String txnDate;
	private String setlCycle;
	private String filedate;
	private String filename;
	private String bywhom;
	private String remarks;
	
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTxnuid() {
		return txnuid;
	}
	public void setTxnuid(String txnuid) {
		this.txnuid = txnuid;
	}
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getAdjDateOriginal() {
		return adjDateOriginal;
	}
	public void setAdjDateOriginal(String adjDateOriginal) {
		this.adjDateOriginal = adjDateOriginal;
	}
	public String getAdjType() {
		return adjType;
	}
	public void setAdjType(String adjType) {
		this.adjType = adjType;
	}
	public String getAcq() {
		return acq;
	}
	public void setAcq(String acq) {
		this.acq = acq;
	}
	public String getIsr() {
		return isr;
	}
	public void setIsr(String isr) {
		this.isr = isr;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	public String getTxndateOriginal() {
		return txndateOriginal;
	}
	public void setTxndateOriginal(String txndateOriginal) {
		this.txndateOriginal = txndateOriginal;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getChbDateOriginal() {
		return chbDateOriginal;
	}
	public void setChbDateOriginal(String chbDateOriginal) {
		this.chbDateOriginal = chbDateOriginal;
	}
	public String getChbRef() {
		return chbRef;
	}
	public void setChbRef(String chbRef) {
		this.chbRef = chbRef;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getAdjAmt() {
		return adjAmt;
	}
	public void setAdjAmt(String adjAmt) {
		this.adjAmt = adjAmt;
	}
	public String getAcqFee() {
		return acqFee;
	}
	public void setAcqFee(String acqFee) {
		this.acqFee = acqFee;
	}
	public String getIssFee() {
		return issFee;
	}
	public void setIssFee(String issFee) {
		this.issFee = issFee;
	}
	public String getIssFeeSw() {
		return issFeeSw;
	}
	public void setIssFeeSw(String issFeeSw) {
		this.issFeeSw = issFeeSw;
	}
	public String getAdjFee() {
		return adjFee;
	}
	public void setAdjFee(String adjFee) {
		this.adjFee = adjFee;
	}
	public String getNpciFee() {
		return npciFee;
	}
	public void setNpciFee(String npciFee) {
		this.npciFee = npciFee;
	}
	public String getAcqFeeTax() {
		return acqFeeTax;
	}
	public void setAcqFeeTax(String acqFeeTax) {
		this.acqFeeTax = acqFeeTax;
	}
	public String getIssFeeTax() {
		return issFeeTax;
	}
	public void setIssFeeTax(String issFeeTax) {
		this.issFeeTax = issFeeTax;
	}
	public String getNpciTax() {
		return npciTax;
	}
	public void setNpciTax(String npciTax) {
		this.npciTax = npciTax;
	}
	public String getAdjRef() {
		return adjRef;
	}
	public void setAdjRef(String adjRef) {
		this.adjRef = adjRef;
	}
	public String getBankAdjRef() {
		return bankAdjRef;
	}
	public void setBankAdjRef(String bankAdjRef) {
		this.bankAdjRef = bankAdjRef;
	}
	public String getAdjProof() {
		return adjProof;
	}
	public void setAdjProof(String adjProof) {
		this.adjProof = adjProof;
	}
	public String getReasonDesc() {
		return reasonDesc;
	}
	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getAtmLoc() {
		return atmLoc;
	}
	public void setAtmLoc(String atmLoc) {
		this.atmLoc = atmLoc;
	}
	public String getMultDispGroup() {
		return multDispGroup;
	}
	public void setMultDispGroup(String multDispGroup) {
		this.multDispGroup = multDispGroup;
	}
	public String getFcqm() {
		return fcqm;
	}
	public void setFcqm(String fcqm) {
		this.fcqm = fcqm;
	}
	public String getAdjSetlDateOriginal() {
		return adjSetlDateOriginal;
	}
	public void setAdjSetlDateOriginal(String adjSetlDateOriginal) {
		this.adjSetlDateOriginal = adjSetlDateOriginal;
	}
	public String getPanEntryMode() {
		return panEntryMode;
	}
	public void setPanEntryMode(String panEntryMode) {
		this.panEntryMode = panEntryMode;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getCardDataInputCapability() {
		return cardDataInputCapability;
	}
	public void setCardDataInputCapability(String cardDataInputCapability) {
		this.cardDataInputCapability = cardDataInputCapability;
	}
	public String getCustomerPenalty() {
		return customerPenalty;
	}
	public void setCustomerPenalty(String customerPenalty) {
		this.customerPenalty = customerPenalty;
	}
	public String getAdjtime() {
		return adjtime;
	}
	public void setAdjtime(String adjtime) {
		this.adjtime = adjtime;
	}
	public String getUpdateUid() {
		return updateUid;
	}
	public String getUpdateType() {
		return updateType;
	}
	public void setUpdateUid(String updateUid) {
		this.updateUid = updateUid;
	}
	public void setUpdateType(String updateType) {
		this.updateType = updateType;
	}
	public String getUpdateTxnAmt() {
		return updateTxnAmt;
	}
	public void setUpdateTxnAmt(String updateTxnAmt) {
		this.updateTxnAmt = updateTxnAmt;
	}
	public String getUpdateAdjAmt() {
		return updateAdjAmt;
	}
	public void setUpdateAdjAmt(String updateAdjAmt) {
		this.updateAdjAmt = updateAdjAmt;
	}
	public String getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}
	public String getOriginalUid() {
		return originalUid;
	}
	public void setOriginalUid(String originalUid) {
		this.originalUid = originalUid;
	}
	public String getOriginalAdjType() {
		return originalAdjType;
	}
	public void setOriginalAdjType(String originalAdjType) {
		this.originalAdjType = originalAdjType;
	}
	public String getOriginalTxnAmt() {
		return originalTxnAmt;
	}
	public void setOriginalTxnAmt(String originalTxnAmt) {
		this.originalTxnAmt = originalTxnAmt;
	}
	public String getOriginalAdjAmt() {
		return originalAdjAmt;
	}
	public void setOriginalAdjAmt(String originalAdjAmt) {
		this.originalAdjAmt = originalAdjAmt;
	}
	public String getOriginalAdjDate() {
		return originalAdjDate;
	}
	public void setOriginalAdjDate(String originalAdjDate) {
		this.originalAdjDate = originalAdjDate;
	}
	public String getDebitacc() {
		return debitacc;
	}
	public void setDebitacc(String debitacc) {
		this.debitacc = debitacc;
	}
	public String getCreditacc() {
		return creditacc;
	}
	public void setCreditacc(String creditacc) {
		this.creditacc = creditacc;
	}
	public String getAdjdate() {
		return adjdate;
	}
	public void setAdjdate(String adjdate) {
		this.adjdate = adjdate;
	}
	public String getChbDate() {
		return chbDate;
	}
	public void setChbDate(String chbDate) {
		this.chbDate = chbDate;
	}
	public String getAdjSetlDate() {
		return adjSetlDate;
	}
	public void setAdjSetlDate(String adjSetlDate) {
		this.adjSetlDate = adjSetlDate;
	}
	public String getTxnDate() {
		return txnDate;
	}
	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}
	public String getSetlCycle() {
		return setlCycle;
	}
	public void setSetlCycle(String setlCycle) {
		this.setlCycle = setlCycle;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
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
	
}
