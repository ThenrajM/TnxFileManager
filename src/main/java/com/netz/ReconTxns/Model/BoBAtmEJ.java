package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bobatm")
public class BoBAtmEJ 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmid;
	private String location="NA";
	private String txndate;
	private String txntime="00:00:00";
	private String cardNum="NA";
	private String stan="NA";
	private String txntype;
	private String amount="0.00";
	private String accnum="NA";
	private String respcode="";
	private String respdesc="NA";
	private String denom="";
	private String cassdenom = "NA";
	private String avlcashcst="NA";
	private String avlcashrej="NA";
	private String avlcashrem="";
	private String avlcashdisp="NA";
	private String avlcashtot="NA";
	private String lodcashcst="NA";
	private String lodcashrej="NA";
	private String lodcashrem="NA";
	private String lodcashdisp="NA";
	private String lodcashtot="NA";
	private String lastload="NA";
	private String dispdet="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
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
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAccnum() {
		return accnum;
	}
	public void setAccnum(String accnum) {
		this.accnum = accnum;
	}
	public String getRespcode() {
		return respcode;
	}
	public void setRespcode(String respcode) {
		this.respcode = respcode;
	}
	public String getRespdesc() {
		return respdesc;
	}
	public void setRespdesc(String respdesc) {
		this.respdesc = respdesc;
	}
	public String getDenom() {
		return denom;
	}
	public void setDenom(String denom) {
		this.denom = denom;
	}
	public String getCassdenom() {
		return cassdenom;
	}
	public void setCassdenom(String cassdenom) {
		this.cassdenom = cassdenom;
	}
	public String getAvlcashcst() {
		return avlcashcst;
	}
	public void setAvlcashcst(String avlcashcst) {
		this.avlcashcst = avlcashcst;
	}
	public String getAvlcashrej() {
		return avlcashrej;
	}
	public void setAvlcashrej(String avlcashrej) {
		this.avlcashrej = avlcashrej;
	}
	public String getAvlcashrem() {
		return avlcashrem;
	}
	public void setAvlcashrem(String avlcashrem) {
		this.avlcashrem = avlcashrem;
	}
	public String getAvlcashdisp() {
		return avlcashdisp;
	}
	public void setAvlcashdisp(String avlcashdisp) {
		this.avlcashdisp = avlcashdisp;
	}
	public String getAvlcashtot() {
		return avlcashtot;
	}
	public void setAvlcashtot(String avlcashtot) {
		this.avlcashtot = avlcashtot;
	}
	public String getLodcashcst() {
		return lodcashcst;
	}
	public void setLodcashcst(String lodcashcst) {
		this.lodcashcst = lodcashcst;
	}
	public String getLodcashrej() {
		return lodcashrej;
	}
	public void setLodcashrej(String lodcashrej) {
		this.lodcashrej = lodcashrej;
	}
	public String getLodcashrem() {
		return lodcashrem;
	}
	public void setLodcashrem(String lodcashrem) {
		this.lodcashrem = lodcashrem;
	}
	public String getLodcashdisp() {
		return lodcashdisp;
	}
	public void setLodcashdisp(String lodcashdisp) {
		this.lodcashdisp = lodcashdisp;
	}
	public String getLodcashtot() {
		return lodcashtot;
	}
	public void setLodcashtot(String lodcashtot) {
		this.lodcashtot = lodcashtot;
	}
	
	public String getLastload() {
		return lastload;
	}
	public void setLastload(String lastload) {
		this.lastload = lastload;
	}
	public String getDispDet() {
		return dispdet;
	}
	public void setDispdet(String dispDet) {
		this.dispdet = dispDet;
	}
	public BoBAtmEJ toNewObj(BoBAtmEJ gl)
	{
		BoBAtmEJ shd = new BoBAtmEJ();
		shd = gl;
		return shd;
	}
	
	public String toString(String splitter)
	{
		return (this.atmid+splitter+
				this.location+splitter+
				this.txndate+splitter+
				this.txntime+splitter+
				this.cardNum+splitter+
				this.stan+splitter+
				this.txntype+splitter+
				this.amount+splitter+
				this.accnum+splitter+
				this.respcode+splitter+
				this.respdesc+splitter+
				"NA|NA|NA|NA|NA|"+
				this.denom+splitter+
				this.avlcashrem+splitter+
				this.dispdet+splitter+
				"DONE");
	}
	public String toString1(String splitter)
	{
		return (this.atmid+splitter+
				this.location+splitter+
				this.txndate+splitter+
				this.txntime+splitter+
				this.cardNum+splitter+
				this.stan+splitter+
				this.txntype+splitter+
				this.amount+splitter+
				this.accnum+splitter+
				this.respcode+splitter+
				this.respdesc+splitter+
				"NA|NA|NA|NA|NA|"+
				this.denom+splitter+
				this.avlcashrem+splitter+
				this.dispdet+splitter+
				"DONE");
		//atmId+"|"+atmLoc+"|"+txnDate+"|"+txnTime+"|"+cardNo+"|"+stan+"|"+txnType+"|"+amount+"|"+fromAcc+"|"+respCode+"|"+respDesc+"|"+currDen+"|"+machineSeqNo+"|"+hostSeqNo+"|"+FID+"|"+errorDesc+"|"+cashDisb+"|"+t32balance+"|"+dispdet+"|DONE";
	}
}