package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.Id;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

@Entity
@JsonAutoDetect(fieldVisibility = Visibility.ANY)
public class DisputeIT 
{
	@Id
	private String disputeId="";
	private String customerName="";
	private String accountNum="";
	private String accountType="";
	private String branch="";
	private String phoneNumber="";
	private String mailId="";
	private String entity="";
	private String txndate="";
	private String txntime="";
	private String cardNum="";
	private String txnAmount="";
	private String disputedAmount="";
	private String merchantDetails="";
	private String complaintDate="";
	private String complaintStatus="";
	private String statusDescr="";
	private String originData;
	private String switchData;
	private String destData;
	private String openOrClose="";
	private String byWhom="";
	private String actionDate="";
	private String cardIssRefData="";
	
	public String getCardIssRefData() {
		return cardIssRefData;
	}
	public void setCardIssRefData(String cardIssRefData) {
		this.cardIssRefData = cardIssRefData;
	}
	public String getDisputeId() {
		return disputeId;
	}
	public void setDisputeId(String disputeId) {
		this.disputeId = disputeId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getMailId() {
		return mailId;
	}
	public void setMailId(String mailId) {
		this.mailId = mailId;
	}
	public String getEntity() {
		return entity;
	}
	public void setEntity(String entity) {
		this.entity = entity;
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
	public String getTxnAmount() {
		return txnAmount;
	}
	public void setTxnAmount(String txnAmount) {
		this.txnAmount = txnAmount;
	}
	public String getDisputedAmount() {
		return disputedAmount;
	}
	public void setDisputedAmount(String disputedAmount) {
		this.disputedAmount = disputedAmount;
	}
	public String getMerchantDetails() {
		return merchantDetails;
	}
	public void setMerchantDetails(String merchantDetails) {
		this.merchantDetails = merchantDetails;
	}
	public String getComplaintDate() {
		return complaintDate;
	}
	public void setComplaintDate(String complaintDate) {
		this.complaintDate = complaintDate;
	}
	public String getComplaintStatus() {
		return complaintStatus;
	}
	public void setComplaintStatus(String complaintStatus) {
		this.complaintStatus = complaintStatus;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public String getOriginData() {
		return originData;
	}
	public void setOriginData(String originData) {
		this.originData = originData;
	}
	public String getSwitchData() {
		return switchData;
	}
	public void setSwitchData(String switchData) {
		this.switchData = switchData;
	}
	public String getDestData() {
		return destData;
	}
	public void setDestData(String destData) {
		this.destData = destData;
	}
	public String getOpenOrClose() {
		return openOrClose;
	}
	public void setOpenOrClose(String openOrClose) {
		this.openOrClose = openOrClose;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getActionDate() {
		return actionDate;
	}
	public void setActionDate(String actionDate) {
		this.actionDate = actionDate;
	}
}
