package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "rupayissovgshg")
public class RupayIssOvgShg {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String sno;
	private String recondate = "";
	private String tranid = "";
	private String stan = "";
	private String txndate = "";
	private String txntime = "";
	private String txnamt = "";
	private String setamt = "";
	private String cardnum = "";
	private String creditacc = "";
	private String debitacc = "";
	private String rrn = "";
	private String actioncode = "";
	private String responsecode = "";
	private String ovgshgamt = "";
	private String ovgshg = "";
	private String actiontaken = "";
	private String actiondate = "";
	private String remarks = "";
	private String bywhom = "";
	private String txntype = "";
	private String recondate2="";
	
	public String getRecondate2() {
		return recondate2;
	}

	public void setRecondate2(String recondate2) {
		this.recondate2 = recondate2;
	}

	public String getTxntype() {
		return txntype;
	}

	public void setTxntype(String txntype) {
		this.txntype = txntype;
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

	public String getTranid() {
		return tranid;
	}

	public void setTranid(String tranid) {
		this.tranid = tranid;
	}

	public String getStan() {
		return stan;
	}

	public void setStan(String stan) {
		this.stan = stan;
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

	public String getTxnamt() {
		return txnamt;
	}

	public void setTxnamt(String txnamt) {
		this.txnamt = txnamt;
	}

	public String getSetamt() {
		return setamt;
	}

	public void setSetamt(String setamt) {
		this.setamt = setamt;
	}

	public String getCardnum() {
		return cardnum;
	}

	public void setCardnum(String cardnum) {
		this.cardnum = cardnum;
	}

	public String getCreditacc() {
		return creditacc;
	}

	public void setCreditacc(String creditacc) {
		this.creditacc = creditacc;
	}

	public String getDebitacc() {
		return debitacc;
	}

	public void setDebitacc(String debitacc) {
		this.debitacc = debitacc;
	}

	public String getRrn() {
		return rrn;
	}

	public void setRrn(String rrn) {
		this.rrn = rrn;
	}

	public String getActioncode() {
		return actioncode;
	}

	public void setActioncode(String actioncode) {
		this.actioncode = actioncode;
	}

	public String getResponsecode() {
		return responsecode;
	}

	public void setResponsecode(String responsecode) {
		this.responsecode = responsecode;
	}

	public String getOvgshgamt() {
		return ovgshgamt;
	}

	public void setOvgshgamt(String ovgshgamt) {
		this.ovgshgamt = ovgshgamt;
	}

	public String getOvgshg() {
		return ovgshg;
	}

	public void setOvgshg(String ovgshg) {
		this.ovgshg = ovgshg;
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

}
