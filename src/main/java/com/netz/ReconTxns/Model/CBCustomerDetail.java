package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

@Entity
@JsonAutoDetect(fieldVisibility = Visibility.ANY)
public class CBCustomerDetail 
{
	@Id
	private String complaintId;
	private String customerName;
	private String phoneNumber;
	private String reasonForCb;
	private String txnAmt;
	private String disputedAmt;
	private String txnDate;
	private String accountNum;
	private String cardNum;
	private String docsPath;
	private String timeOfComplaint;
	private String byWhom;
	
	@Lob
    @Column(name="docsProvided", nullable=false, columnDefinition="mediumblob")
    private byte[] docs;
	
	public String getComplaintId() {
		return complaintId;
	}
	public void setComplaintId(String complaintId) {
		this.complaintId = complaintId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getReasonForCb() {
		return reasonForCb;
	}
	public void setReasonForCb(String reasonForCb) {
		this.reasonForCb = reasonForCb;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getDisputedAmt() {
		return disputedAmt;
	}
	public void setDisputedAmt(String disputedAmt) {
		this.disputedAmt = disputedAmt;
	}
	public String getTxnDate() {
		return txnDate;
	}
	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public byte[] getDocs() {
		return docs;
	}
	public void setDocs(byte[] docs) {
		this.docs = docs;
	}
	public String getDocsPath() {
		return docsPath;
	}
	public void setDocsPath(String docsPath) {
		this.docsPath = docsPath;
	}
	public String getTimeOfComplaint() {
		return timeOfComplaint;
	}
	public void setTimeOfComplaint(String timeOfComplaint) {
		this.timeOfComplaint = timeOfComplaint;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
}
