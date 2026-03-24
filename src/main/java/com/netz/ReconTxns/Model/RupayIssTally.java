package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "rupayisstally")
public class RupayIssTally {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String sno;
	private String recondate = "";
	private String closingbalance = "";
	private String lastcycledate = "";
	private String eoddiff = "";
	private String totaloverage = "";
	private String totalshortage = "";
	private String doubleentries = "";
	private String duplicateentries = "";
	private String bqrdebited = "";
	private String custsettle = "";
	private String smsindms = "";
	private String finaldiff = "";
	private String remarks = "";
	private String bywhom = "";
	private String txntype = "";
	private String recondate2 = "";
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getClosingbalance() {
		return closingbalance;
	}
	public void setClosingbalance(String closingbalance) {
		this.closingbalance = closingbalance;
	}
	public String getLastcycledate() {
		return lastcycledate;
	}
	public void setLastcycledate(String lastcycledate) {
		this.lastcycledate = lastcycledate;
	}
	public String getEoddiff() {
		return eoddiff;
	}
	public void setEoddiff(String eoddiff) {
		this.eoddiff = eoddiff;
	}
	public String getTotaloverage() {
		return totaloverage;
	}
	public void setTotaloverage(String totaloverage) {
		this.totaloverage = totaloverage;
	}
	public String getTotalshortage() {
		return totalshortage;
	}
	public void setTotalshortage(String totalshortage) {
		this.totalshortage = totalshortage;
	}
	public String getDoubleentries() {
		return doubleentries;
	}
	public void setDoubleentries(String doubleentries) {
		this.doubleentries = doubleentries;
	}
	public String getDuplicateentries() {
		return duplicateentries;
	}
	public void setDuplicateentries(String duplicateentries) {
		this.duplicateentries = duplicateentries;
	}
	public String getBqrdebited() {
		return bqrdebited;
	}
	public void setBqrdebited(String bqrdebited) {
		this.bqrdebited = bqrdebited;
	}
	public String getCustsettle() {
		return custsettle;
	}
	public void setCustsettle(String custsettle) {
		this.custsettle = custsettle;
	}
	public String getSmsindms() {
		return smsindms;
	}
	public void setSmsindms(String smsindms) {
		this.smsindms = smsindms;
	}
	public String getFinaldiff() {
		return finaldiff;
	}
	public void setFinaldiff(String finaldiff) {
		this.finaldiff = finaldiff;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getBywhom() {
		return bywhom;
	}
	public void setBywhom(String bywhom) {
		this.bywhom = bywhom;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getRecondate2() {
		return recondate2;
	}
	public void setRecondate2(String recondate2) {
		this.recondate2 = recondate2;
	}
}
