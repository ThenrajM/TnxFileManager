package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="atmcashbalance")
public class ATMCashBalance 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	//txnamount, atmid, stan, txndate, txntime, txntype, respcode, revcode,
	//cas1, cas2, cas3, cas4, castotal, cas1rej, cas2rej, cas3rej, cas4rej, rejtotal, dum1, dum2, dum3, dum4, dum5
	private int sno;
	private String txnamount = "000000000000000";
	private String atmid = "NA";	
	private String stan = "NA";
	private String cardnum = "NA";	
	private String narration = "NA";
	private String txndate = "NA";
	private String txntime = "NA";
	private String receiveddate = "NA";
	private String txntype = "NA";
	private String respCode = "NA";
	private String revCode = "NA";
	private String cas1 = "0";
	private String cas2 = "0";
	private String cas3 = "0";
	private String cas4 = "0";
	private String casTotal = "0";
	private String originalcasTotal = "0";
	private String cas1rej = "0";
	private String cas2rej = "0";
	private String cas3rej = "0";
	private String cas4rej = "0";
	private String rejTotal = "0";
	private String dum1 = "NA";
	private String dum2 = "NA";
	private String dum3 = "NA";
	private String dum4 = "NA";
	private String dum5 = "NA";
	

	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTxnamount() {
		return txnamount;
	}
	public void setTxnamount(String txnamount) {
		this.txnamount = txnamount;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getCardnum() {
		return cardnum;
	}
	public void setCardnum(String cardnum) {
		this.cardnum = cardnum;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getReceiveddate() {
		return receiveddate;
	}
	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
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
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getRespCode() {
		return respCode;
	}
	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}
	public String getRevCode() {
		return revCode;
	}
	public void setRevCode(String revCode) {
		this.revCode = revCode;
	}
	public String getCas1() {
		return cas1;
	}
	public void setCas1(String cas1) {
		this.cas1 = cas1;
	}
	public String getCas2() {
		return cas2;
	}
	public void setCas2(String cas2) {
		this.cas2 = cas2;
	}
	public String getCas3() {
		return cas3;
	}
	public void setCas3(String cas3) {
		this.cas3 = cas3;
	}
	public String getCas4() {
		return cas4;
	}
	public void setCas4(String cas4) {
		this.cas4 = cas4;
	}
	public String getCasTotal() {
		return casTotal;
	}
	public void setCasTotal(String casTotal) {
		this.casTotal = casTotal;
	}
	public String getOriginalcasTotal() {
		return originalcasTotal;
	}
	public void setOriginalcasTotal(String orginalcasTotal) {
		this.originalcasTotal = orginalcasTotal;
	}
	public String getCas1rej() {
		return cas1rej;
	}
	public void setCas1rej(String cas1rej) {
		this.cas1rej = cas1rej;
	}
	public String getCas2rej() {
		return cas2rej;
	}
	public void setCas2rej(String cas2rej) {
		this.cas2rej = cas2rej;
	}
	public String getCas3rej() {
		return cas3rej;
	}
	public void setCas3rej(String cas3rej) {
		this.cas3rej = cas3rej;
	}
	public String getCas4rej() {
		return cas4rej;
	}
	public void setCas4rej(String cas4rej) {
		this.cas4rej = cas4rej;
	}
	public String getRejTotal() {
		return rejTotal;
	}
	public void setRejTotal(String rejTotal) {
		this.rejTotal = rejTotal;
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