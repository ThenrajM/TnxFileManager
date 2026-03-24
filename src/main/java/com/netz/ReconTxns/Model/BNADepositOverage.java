package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNADepositOverage 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmid="";
	private String amount="";
	private String txndate="";
	private String txntime="";
	private String errorcodes="";
	private String narration="";
    private String txntype="";
	private String originicid="";
    private String desticid="";
	private String stan="";
	private String cardnum="";
    private String creditacc="";
	private String debitacc="";
	private String curRecDate="";
	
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
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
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
	public String getErrorcodes() {
		return errorcodes;
	}
	public void setErrorcodes(String errorcodes) {
		this.errorcodes = errorcodes;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getOriginicid() {
		return originicid;
	}
	public void setOriginicid(String originicid) {
		this.originicid = originicid;
	}
	public String getDesticid() {
		return desticid;
	}
	public void setDesticid(String desticid) {
		this.desticid = desticid;
	}
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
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
	public String getCurRecDate() {
		return curRecDate;
	}
	public void setCurRecDate(String curRecDate) {
		this.curRecDate = curRecDate;
	}
}
