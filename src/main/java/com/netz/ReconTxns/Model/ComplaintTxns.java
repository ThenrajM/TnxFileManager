package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
public class ComplaintTxns 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	
	private String cardNum="";
	private String txnid="";
	private String keyId="";
	private String amount="";
	private String currencyCode="";
	private String entityId="";
	private String txndate="";
	private String txntime="";
	private String complaintStatus="";
	private String complaintStage="";
	private String maker="";
	private String mDecDate="";
	private String checker="";
	private String cDecDate="";
	private String approval="";
	
	@ManyToOne
	@JoinColumn(name="complaintId")
	@NotFound(action=NotFoundAction.IGNORE)
	private ComplaintMaster compTxns=new ComplaintMaster();
	
	public ComplaintMaster getCompTxns() {
		return compTxns;
	}
	public void setCompTxns(ComplaintMaster compTxns) {
		this.compTxns = compTxns;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getTxnid() {
		return txnid;
	}
	public void setTxnid(String txnid) {
		this.txnid = txnid;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getEntityId() {
		return entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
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
	public String getComplaintStatus() {
		return complaintStatus;
	}
	public void setComplaintStatus(String complaintStatus) {
		this.complaintStatus = complaintStatus;
	}
	public String getComplaintStage() {
		return complaintStage;
	}
	public void setComplaintStage(String complaintStage) {
		this.complaintStage = complaintStage;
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
	public String getChecker() {
		return checker;
	}
	public void setChecker(String checker) {
		this.checker = checker;
	}
	public String getcDecDate() {
		return cDecDate;
	}
	public void setcDecDate(String cDecDate) {
		this.cDecDate = cDecDate;
	}
	public String getApproval() {
		return approval;
	}
	public void setApproval(String approval) {
		this.approval = approval;
	}
}
