package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

@Entity
@JsonAutoDetect(fieldVisibility = Visibility.ANY)
public class DisputeITAdditional 
{
	@Id
	private String disputeId="";
	private String sharedCardDetViaPhn="";
	private String phoneNumber="";
	private String reasonByCaller="";
	private String callReceivedTime="";
	private String smsAfterTxn="";
	private String pinCvvShared="";
	private String sharedCardDetToOthers="";
	private String sharedCardDetToFamily="";
	private String hotListingDone="";
	private String hotListingDate="";
	private String hotListingTime="";
	private String regularUsage="";
	private String policeComplaint="";
	private String nameOfPoliceStation="";
	private String dateOfPoliceComplaint="";
	
	
    //@Column(name="copyOfDocs", nullable=false, columnDefinition="mediumblob")
	@Column(name="copyOfDocs", nullable=false)
    private byte[] copyOfDocs;

	public String getDisputeId() {
		return disputeId;
	}

	public void setDisputeId(String disputeId) {
		this.disputeId = disputeId;
	}

	public String getSharedCardDetViaPhn() {
		return sharedCardDetViaPhn;
	}

	public void setSharedCardDetViaPhn(String sharedCardDetViaPhn) {
		this.sharedCardDetViaPhn = sharedCardDetViaPhn;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getReasonByCaller() {
		return reasonByCaller;
	}

	public void setReasonByCaller(String reasonByCaller) {
		this.reasonByCaller = reasonByCaller;
	}

	public String getCallReceivedTime() {
		return callReceivedTime;
	}

	public void setCallReceivedTime(String callReceivedTime) {
		this.callReceivedTime = callReceivedTime;
	}

	public String getSmsAfterTxn() {
		return smsAfterTxn;
	}

	public void setSmsAfterTxn(String smsAfterTxn) {
		this.smsAfterTxn = smsAfterTxn;
	}

	public String getPinCvvShared() {
		return pinCvvShared;
	}

	public void setPinCvvShared(String pinCvvShared) {
		this.pinCvvShared = pinCvvShared;
	}

	public String getSharedCardDetToOthers() {
		return sharedCardDetToOthers;
	}

	public void setSharedCardDetToOthers(String sharedCardDetToOthers) {
		this.sharedCardDetToOthers = sharedCardDetToOthers;
	}

	public String getSharedCardDetToFamily() {
		return sharedCardDetToFamily;
	}

	public void setSharedCardDetToFamily(String sharedCardDetToFamily) {
		this.sharedCardDetToFamily = sharedCardDetToFamily;
	}

	public String getHotListingDate() {
		return hotListingDate;
	}

	public void setHotListingDate(String hotListingDate) {
		this.hotListingDate = hotListingDate;
	}

	public String getHotListingTime() {
		return hotListingTime;
	}

	public void setHotListingTime(String hotListingTime) {
		this.hotListingTime = hotListingTime;
	}

	public String getRegularUsage() {
		return regularUsage;
	}

	public void setRegularUsage(String regularUsage) {
		this.regularUsage = regularUsage;
	}

	public String getHotListingDone() {
		return hotListingDone;
	}

	public void setHotListingDone(String hotListingDone) {
		this.hotListingDone = hotListingDone;
	}

	public String getPoliceComplaint() {
		return policeComplaint;
	}

	public void setPoliceComplaint(String policeComplaint) {
		this.policeComplaint = policeComplaint;
	}

	public String getNameOfPoliceStation() {
		return nameOfPoliceStation;
	}

	public void setNameOfPoliceStation(String nameOfPoliceStation) {
		this.nameOfPoliceStation = nameOfPoliceStation;
	}

	public String getDateOfPoliceComplaint() {
		return dateOfPoliceComplaint;
	}

	public void setDateOfPoliceComplaint(String dateOfPoliceComplaint) {
		this.dateOfPoliceComplaint = dateOfPoliceComplaint;
	}

	public byte[] getCopyOfDocs() {
		return copyOfDocs;
	}

	public void setCopyOfDocs(byte[] copyOfDocs) {
		this.copyOfDocs = copyOfDocs;
	}
}
