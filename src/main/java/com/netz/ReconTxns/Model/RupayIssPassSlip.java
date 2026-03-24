package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayisspassslip")
public class RupayIssPassSlip 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String sno;
	private String recondate="";
	private String cyclenumber="";
	private String cycleamount="";
	private String txntype="";
	private String remarks="";
	private String bywhom="";
	private String actiontaken="";
	private String actiondate="";
	private String recondate2="";
	private String curRecDate="";
	
	
	public String getCurRecDate() {
		return curRecDate;
	}
	public void setCurRecDate(String curRecDate) {
		this.curRecDate = curRecDate;
	}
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
	public String getCyclenumber() {
		return cyclenumber;
	}
	public void setCyclenumber(String cyclenumber) {
		this.cyclenumber = cyclenumber;
	}
	public String getCycleamount() {
		return cycleamount;
	}
	public void setCycleamount(String cycleamount) {
		this.cycleamount = cycleamount;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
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
	public String getActiontaken() {
		return actiontaken;
	}
	public void setActiontaken(String actiontaken) {
		this.actiontaken = actiontaken;
	}
	public String getActiondate() {
		return actiondate;
	}
	public void setActiondate(String actiondate) {
		this.actiondate = actiondate;
	}
	public String getRecondate2() {
		return recondate2;
	}
	public void setRecondate2(String recondate2) {
		this.recondate2 = recondate2;
	}
}
