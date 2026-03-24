package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AtmAccTally 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String atmid="";
	private String accountnum="";
	private String recondate="";
	private String txntime="";
	private String refNo="";
	private String glBalance="";
	private String txntype="";
	private String opgload="";
	private String opgevac="";
	private String opgdisp="";
	private String closeload="";
	private String closeevac="";
	private String closedisp="";
	private String custovgs="";
	private String diff="";
	private String ejcheck="";
	private String totalevac="";
	private String comptotal="";
	private String finaldiff="";
	private String manualentry="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getAccountnum() {
		return accountnum;
	}
	public void setAccountnum(String accountnum) {
		this.accountnum = accountnum;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getGlBalance() {
		return glBalance;
	}
	public void setGlBalance(String glBalance) {
		this.glBalance = glBalance;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getOpgload() {
		return opgload;
	}
	public void setOpgload(String opgload) {
		this.opgload = opgload;
	}
	public String getOpgevac() {
		return opgevac;
	}
	public void setOpgevac(String opgevac) {
		this.opgevac = opgevac;
	}
	public String getOpgdisp() {
		return opgdisp;
	}
	public void setOpgdisp(String opgdisp) {
		this.opgdisp = opgdisp;
	}
	public String getCloseload() {
		return closeload;
	}
	public void setCloseload(String closeload) {
		this.closeload = closeload;
	}
	public String getCloseevac() {
		return closeevac;
	}
	public void setCloseevac(String closeevac) {
		this.closeevac = closeevac;
	}
	public String getClosedisp() {
		return closedisp;
	}
	public void setClosedisp(String closedisp) {
		this.closedisp = closedisp;
	}
	public String getCustovgs() {
		return custovgs;
	}
	public void setCustovgs(String custovgs) {
		this.custovgs = custovgs;
	}
	public String getDiff() {
		return diff;
	}
	public void setDiff(String diff) {
		this.diff = diff;
	}
	public String getEjcheck() {
		return ejcheck;
	}
	public void setEjcheck(String ejcheck) {
		this.ejcheck = ejcheck;
	}
	public String getTotalevac() {
		return totalevac;
	}
	public void setTotalevac(String totalevac) {
		this.totalevac = totalevac;
	}
	public String getComptotal() {
		return comptotal;
	}
	public void setComptotal(String comptotal) {
		this.comptotal = comptotal;
	}
	public String getFinaldiff() {
		return finaldiff;
	}
	public void setFinaldiff(String finaldiff) {
		this.finaldiff = finaldiff;
	}
	public String getManualentry() {
		return manualentry;
	}
	public void setManualentry(String manualentry) {
		this.manualentry = manualentry;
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
	public String getDum4() {
		return dum4;
	}
	public void setDum4(String dum4) {
		this.dum4 = dum4;
	}
	public String getDum5() {
		return dum5;
	}
	public void setDum5(String dum5) {
		this.dum5 = dum5;
	}
}
