package com.netz.ReconTxns.Model;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class ComplaintMaster 
{
	@Id
	private String complaintId="";
	private String cardNum="";
	private String complaintStage="";
	private String complaintStatus="";
	private String txnDate="";
	private String txnTime="";
	private String byWhom="";
	private String timeOfComplaint="";
	
	
	@OneToMany(mappedBy="compTxns")
	@JsonIgnore
	private Collection<ComplaintTxns> compList=new ArrayList<ComplaintTxns>();
	
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getComplaintStage() {
		return complaintStage;
	}
	public void setComplaintStage(String complaintStage) {
		this.complaintStage = complaintStage;
	}
	public String getComplaintStatus() {
		return complaintStatus;
	}
	public void setComplaintStatus(String complaintStatus) {
		this.complaintStatus = complaintStatus;
	}
	public String getTxnDate() {
		return txnDate;
	}
	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}
	public String getTxnTime() {
		return txnTime;
	}
	public void setTxnTime(String txnTime) {
		this.txnTime = txnTime;
	}
	public String getComplaintId() {
		return complaintId;
	}
	public void setComplaintId(String complaintId) {
		this.complaintId = complaintId;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getTimeOfComplaint() {
		return timeOfComplaint;
	}
	public void setTimeOfComplaint(String timeOfComplaint) {
		this.timeOfComplaint = timeOfComplaint;
	}
	public Collection<ComplaintTxns> getCompList() {
		return compList;
	}
	public void setCompList(Collection<ComplaintTxns> compList) {
		this.compList = compList;
	}	
	
}
