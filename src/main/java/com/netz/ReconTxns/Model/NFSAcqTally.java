package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class NFSAcqTally 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String txndate="";
	private String txntype="";
	private String openingBalance="";
	private String closingBalance="";
	private String nfsBalance="";
	private String overage="";
	private String shortage="";
	private String settlementBalance="";
	private String manualCredits="";
	private String manualDebits="";
	private String lateReversal="";
	private String carryFrwd="";
	private String broughtFrwd="";
	private String loro="";
	private String jcbBalance="";
	private String bywhom="";
	private String remarks="";
	private String carryFrwdCorrection="";
	private String carryFrwdadd="";
	private String carryFrwdtotal="";
	
	public String getCarryFrwdadd() {
		return carryFrwdadd;
	}
	public void setCarryFrwdadd(String carryFrwdadd) {
		this.carryFrwdadd = carryFrwdadd;
	}
	public String getCarryFrwdtotal() {
		return carryFrwdtotal;
	}
	public void setCarryFrwdtotal(String carryFrwdtotal) {
		this.carryFrwdtotal = carryFrwdtotal;
	}
	public String getCarryFrwdCorrection() {
		return carryFrwdCorrection;
	}
	public void setCarryFrwdCorrection(String carryFrwdCorrection) {
		this.carryFrwdCorrection = carryFrwdCorrection;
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
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getOpeningBalance() {
		return openingBalance;
	}
	public void setOpeningBalance(String openingBalance) {
		this.openingBalance = openingBalance;
	}
	public String getClosingBalance() {
		return closingBalance;
	}
	public void setClosingBalance(String closingBalance) {
		this.closingBalance = closingBalance;
	}
	public String getNfsBalance() {
		return nfsBalance;
	}
	public void setNfsBalance(String nfsBalance) {
		this.nfsBalance = nfsBalance;
	}
	public String getOverage() {
		return overage;
	}
	public void setOverage(String overage) {
		this.overage = overage;
	}
	public String getShortage() {
		return shortage;
	}
	public void setShortage(String shortage) {
		this.shortage = shortage;
	}
	public String getSettlementBalance() {
		return settlementBalance;
	}
	public void setSettlementBalance(String settlementBalance) {
		this.settlementBalance = settlementBalance;
	}
	public String getManualCredits() {
		return manualCredits;
	}
	public void setManualCredits(String manualCredits) {
		this.manualCredits = manualCredits;
	}
	public String getManualDebits() {
		return manualDebits;
	}
	public void setManualDebits(String manualDebits) {
		this.manualDebits = manualDebits;
	}
	public String getLateReversal() {
		return lateReversal;
	}
	public void setLateReversal(String lateReversal) {
		this.lateReversal = lateReversal;
	}
	public String getCarryFrwd() {
		return carryFrwd;
	}
	public void setCarryFrwd(String carryFrwd) {
		this.carryFrwd = carryFrwd;
	}
	public String getBroughtFrwd() {
		return broughtFrwd;
	}
	public void setBroughtFrwd(String broughtFrwd) {
		this.broughtFrwd = broughtFrwd;
	}
	public String getLoro() {
		return loro;
	}
	public void setLoro(String loro) {
		this.loro = loro;
	}
	public String getJcbBalance() {
		return jcbBalance;
	}
	public void setJcbBalance(String jcbBalance) {
		this.jcbBalance = jcbBalance;
	}
}
