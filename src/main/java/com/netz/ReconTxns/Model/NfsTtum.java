package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="nfsttum")
public class NfsTtum 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String source="";
	private String cycle="";
	private String txnDay="";
	private String abbr="";
	private String txnuid="";
	@Column(name="UID1")
	private String uid="";
	private String adjDate="";
	private String adjType="";
	private String acq="";
	private String isr="";
	private String IorA="";
	private String txndate="";
	private String rrn="";
	private String atmid="";
	private String cardNum="";
	private String CorD="";
	private String ACAJtype="";
	private String ttumtype="";
	private String txnAmt="";
	private String adjAmt="";
	private String chbDate="";
	private String accnum="";
	private String narration="";
	private String updateType="";

	public String getTtumtype() {
		return ttumtype;
	}
	public void setTtumtype(String ttumtype) {
		this.ttumtype = ttumtype;
	}
	public String getIorA() {
		return IorA;
	}
	public void setIorA(String iorA) {
		IorA = iorA;
	}
	public String getCorD() {
		return CorD;
	}
	public void setCorD(String corD) {
		CorD = corD;
	}
	public String getACAJtype() {
		return ACAJtype;
	}
	public void setACAJtype(String aCAJtype) {
		ACAJtype = aCAJtype;
	}
	public String getChbDate() {
		return chbDate;
	}
	public void setChbDate(String chbDate) {
		this.chbDate = chbDate;
	}
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public String getTxnDay() {
		return txnDay;
	}
	public void setTxnDay(String txnDay) {
		this.txnDay = txnDay;
	}
	public String getAbbr() {
		return abbr;
	}
	public void setAbbr(String abbr) {
		this.abbr = abbr;
	}
	public String getTxnuid() {
		return txnuid;
	}
	public void setTxnuid(String txnuid) {
		this.txnuid = txnuid;
	}
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getAdjDate() {
		return adjDate;
	}
	public void setAdjDate(String adjDate) {
		this.adjDate = adjDate;
	}
	public String getAdjType() {
		return adjType;
	}
	public void setAdjType(String adjType) {
		this.adjType = adjType;
	}
	public String getAcq() {
		return acq;
	}
	public void setAcq(String acq) {
		this.acq = acq;
	}
	public String getIsr() {
		return isr;
	}
	public void setIsr(String isr) {
		this.isr = isr;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getAdjAmt() {
		return adjAmt;
	}
	public void setAdjAmt(String adjAmt) {
		this.adjAmt = adjAmt;
	}
	public String getAccnum() {
		return accnum;
	}
	public void setAccnum(String accnum) {
		this.accnum = accnum;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getUpdateType() {
		return updateType;
	}
	public void setUpdateType(String updateType) {
		this.updateType = updateType;
	}
	
}