package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class NFSBulkClaimRep 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filedate="";
	private String filename="";
	private String byWhom="";
	private String remarks="";
	private String debitAcc="";
	private String creditAcc="";
	private String claimId="";
	private String network="";
	private String receivedDate="";
	private String days="";
	private String accountNum="";
	private String name="";
	private String cardNum="";
	private String tranId="";
	private String txndate="";
	private String amount="";
	private String rcvdAmt="";
	private String refNo="";
	private String fileOption="";
	private String solId="";
	private String verified="";
	private String claimMarkedTo="";
	private String claimMarkedDate="";
	private String claimSettledTo="";
	private String claimSettledDate="";
	private String status="";
	private String comments="";
	private String nextWorkingDay="";
	private String creditForAcid="";
	private String atmid="";
	private String rrn="";
	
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
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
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
	public String getDebitAcc() {
		return debitAcc;
	}
	public void setDebitAcc(String debitAcc) {
		this.debitAcc = debitAcc;
	}
	public String getCreditAcc() {
		return creditAcc;
	}
	public void setCreditAcc(String creditAcc) {
		this.creditAcc = creditAcc;
	}
	public String getClaimId() {
		return claimId;
	}
	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}
	public String getNetwork() {
		return network;
	}
	public void setNetwork(String network) {
		this.network = network;
	}
	public String getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}
	public String getDays() {
		return days;
	}
	public void setDays(String days) {
		this.days = days;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getTranId() {
		return tranId;
	}
	public void setTranId(String tranId) {
		this.tranId = tranId;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getRcvdAmt() {
		return rcvdAmt;
	}
	public void setRcvdAmt(String rcvdAmt) {
		this.rcvdAmt = rcvdAmt;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getFileOption() {
		return fileOption;
	}
	public void setFileOption(String fileOption) {
		this.fileOption = fileOption;
	}
	public String getSolId() {
		return solId;
	}
	public void setSolId(String solId) {
		this.solId = solId;
	}
	public String getVerified() {
		return verified;
	}
	public void setVerified(String verified) {
		this.verified = verified;
	}
	public String getClaimMarkedTo() {
		return claimMarkedTo;
	}
	public void setClaimMarkedTo(String claimMarkedTo) {
		this.claimMarkedTo = claimMarkedTo;
	}
	public String getClaimMarkedDate() {
		return claimMarkedDate;
	}
	public void setClaimMarkedDate(String claimMarkedDate) {
		this.claimMarkedDate = claimMarkedDate;
	}
	public String getClaimSettledTo() {
		return claimSettledTo;
	}
	public void setClaimSettledTo(String claimSettledTo) {
		this.claimSettledTo = claimSettledTo;
	}
	public String getClaimSettledDate() {
		return claimSettledDate;
	}
	public void setClaimSettledDate(String claimSettledDate) {
		this.claimSettledDate = claimSettledDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getNextWorkingDay() {
		return nextWorkingDay;
	}
	public void setNextWorkingDay(String nextWorkingDay) {
		this.nextWorkingDay = nextWorkingDay;
	}
	public String getCreditForAcid() {
		return creditForAcid;
	}
	public void setCreditForAcid(String creditForAcid) {
		this.creditForAcid = creditForAcid;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
}
