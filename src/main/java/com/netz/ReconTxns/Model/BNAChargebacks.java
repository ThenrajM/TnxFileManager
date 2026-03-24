package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNAChargebacks 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String claimId="";
	private String accountNum="";
	private String custName="";
	private String bnaId="";
	private String txndate="";
	private String txntime="";
	private String cardNum="";
	private String msq="";
	private String settleAmt="";
	private String reasonForCredit="";
	private String remarks="";
	private String fileUploadDate="";
	private String filename="";
	private String fileUploadBy="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String recondate="";
	private String settleStatus="";
	private String settledOn="";
	private String settledBy="";
	private String activityType="";
	
	public String getActivityType() {
		return activityType;
	}
	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getSettleStatus() {
		return settleStatus;
	}
	public void setSettleStatus(String settleStatus) {
		this.settleStatus = settleStatus;
	}
	public String getSettledOn() {
		return settledOn;
	}
	public void setSettledOn(String settledOn) {
		this.settledOn = settledOn;
	}
	public String getSettledBy() {
		return settledBy;
	}
	public void setSettledBy(String settledBy) {
		this.settledBy = settledBy;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getClaimId() {
		return claimId;
	}
	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getBnaId() {
		return bnaId;
	}
	public void setBnaId(String bnaId) {
		this.bnaId = bnaId;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getMsq() {
		return msq;
	}
	public void setMsq(String msq) {
		this.msq = msq;
	}
	public String getSettleAmt() {
		return settleAmt;
	}
	public void setSettleAmt(String settleAmt) {
		this.settleAmt = settleAmt;
	}
	public String getReasonForCredit() {
		return reasonForCredit;
	}
	public void setReasonForCredit(String reasonForCredit) {
		this.reasonForCredit = reasonForCredit;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFileUploadDate() {
		return fileUploadDate;
	}
	public void setFileUploadDate(String fileUploadDate) {
		this.fileUploadDate = fileUploadDate;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFileUploadBy() {
		return fileUploadBy;
	}
	public void setFileUploadBy(String fileUploadBy) {
		this.fileUploadBy = fileUploadBy;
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
}
