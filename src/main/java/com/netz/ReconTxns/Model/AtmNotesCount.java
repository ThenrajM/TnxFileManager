package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AtmNotesCount 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmId="";
	private String stan="";
	private String date1="";
	private String time="";
	private String txnType="";
	private String txnAmt="";
	private String cas1Deno="";
	private String cas1Str="";
	private String cas1Rej="";
	private String cas1Rem="";
	private String cas1Disp="";
	private String cas1Tot="";
	private String cas2Deno="";
	private String cas2Str="";
	private String cas2Rej="";
	private String cas2Rem="";
	private String cas2Disp="";
	private String cas2Tot="";
	private String cas3Deno="";
	private String cas3Str="";
	private String cas3Rej="";
	private String cas3Rem="";
	private String cas3Disp="";
	private String cas3Tot="";
	private String cas4Deno="";
	private String cas4Str="";
	private String cas4Rej="";
	private String cas4Rem="";
	private String cas4Disp="";
	private String cas4Tot="";
	private String initAmt="";
	private String dispAmt="";
	private String storAmt="";
	private String remAmt="";
	private String lastClearedDate="";
	private String lastClearedTime="";
	private String cardsCaptured="";
	private String activityCount="";
	private String byWhom="";
	private String remarks="";
	private String atmmake="";
	
	public String getAtmmake() {
		return atmmake;
	}
	public void setAtmmake(String atmmake) {
		this.atmmake = atmmake;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getAtmId() {
		return atmId;
	}
	public void setAtmId(String atmId) {
		this.atmId = atmId;
	}
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
	}
	public String getDate1() {
		return date1;
	}
	public void setDate1(String date1) {
		this.date1 = date1;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getCas1Deno() {
		return cas1Deno;
	}
	public void setCas1Deno(String cas1Deno) {
		this.cas1Deno = cas1Deno;
	}
	public String getCas1Str() {
		return cas1Str;
	}
	public void setCas1Str(String cas1Str) {
		this.cas1Str = cas1Str;
	}
	public String getCas1Rej() {
		return cas1Rej;
	}
	public void setCas1Rej(String cas1Rej) {
		this.cas1Rej = cas1Rej;
	}
	public String getCas1Rem() {
		return cas1Rem;
	}
	public void setCas1Rem(String cas1Rem) {
		this.cas1Rem = cas1Rem;
	}
	public String getCas1Disp() {
		return cas1Disp;
	}
	public void setCas1Disp(String cas1Disp) {
		this.cas1Disp = cas1Disp;
	}
	public String getCas1Tot() {
		return cas1Tot;
	}
	public void setCas1Tot(String cas1Tot) {
		this.cas1Tot = cas1Tot;
	}
	public String getCas2Deno() {
		return cas2Deno;
	}
	public void setCas2Deno(String cas2Deno) {
		this.cas2Deno = cas2Deno;
	}
	public String getCas2Str() {
		return cas2Str;
	}
	public void setCas2Str(String cas2Str) {
		this.cas2Str = cas2Str;
	}
	public String getCas2Rej() {
		return cas2Rej;
	}
	public void setCas2Rej(String cas2Rej) {
		this.cas2Rej = cas2Rej;
	}
	public String getCas2Rem() {
		return cas2Rem;
	}
	public void setCas2Rem(String cas2Rem) {
		this.cas2Rem = cas2Rem;
	}
	public String getCas2Disp() {
		return cas2Disp;
	}
	public void setCas2Disp(String cas2Disp) {
		this.cas2Disp = cas2Disp;
	}
	public String getCas2Tot() {
		return cas2Tot;
	}
	public void setCas2Tot(String cas2Tot) {
		this.cas2Tot = cas2Tot;
	}
	public String getCas3Deno() {
		return cas3Deno;
	}
	public void setCas3Deno(String cas3Deno) {
		this.cas3Deno = cas3Deno;
	}
	public String getCas3Str() {
		return cas3Str;
	}
	public void setCas3Str(String cas3Str) {
		this.cas3Str = cas3Str;
	}
	public String getCas3Rej() {
		return cas3Rej;
	}
	public void setCas3Rej(String cas3Rej) {
		this.cas3Rej = cas3Rej;
	}
	public String getCas3Rem() {
		return cas3Rem;
	}
	public void setCas3Rem(String cas3Rem) {
		this.cas3Rem = cas3Rem;
	}
	public String getCas3Disp() {
		return cas3Disp;
	}
	public void setCas3Disp(String cas3Disp) {
		this.cas3Disp = cas3Disp;
	}
	public String getCas3Tot() {
		return cas3Tot;
	}
	public void setCas3Tot(String cas3Tot) {
		this.cas3Tot = cas3Tot;
	}
	public String getCas4Deno() {
		return cas4Deno;
	}
	public void setCas4Deno(String cas4Deno) {
		this.cas4Deno = cas4Deno;
	}
	public String getCas4Str() {
		return cas4Str;
	}
	public void setCas4Str(String cas4Str) {
		this.cas4Str = cas4Str;
	}
	public String getCas4Rej() {
		return cas4Rej;
	}
	public void setCas4Rej(String cas4Rej) {
		this.cas4Rej = cas4Rej;
	}
	public String getCas4Rem() {
		return cas4Rem;
	}
	public void setCas4Rem(String cas4Rem) {
		this.cas4Rem = cas4Rem;
	}
	public String getCas4Disp() {
		return cas4Disp;
	}
	public void setCas4Disp(String cas4Disp) {
		this.cas4Disp = cas4Disp;
	}
	public String getCas4Tot() {
		return cas4Tot;
	}
	public void setCas4Tot(String cas4Tot) {
		this.cas4Tot = cas4Tot;
	}
	public String getLastClearedDate() {
		return lastClearedDate;
	}
	public void setLastClearedDate(String lastClearedDate) {
		this.lastClearedDate = lastClearedDate;
	}
	public String getLastClearedTime() {
		return lastClearedTime;
	}
	public void setLastClearedTime(String lastClearedTime) {
		this.lastClearedTime = lastClearedTime;
	}
	public String getCardsCaptured() {
		return cardsCaptured;
	}
	public void setCardsCaptured(String cardsCaptured) {
		this.cardsCaptured = cardsCaptured;
	}
	public String getActivityCount() {
		return activityCount;
	}
	public void setActivityCount(String activityCount) {
		this.activityCount = activityCount;
	}
	public String getInitAmt() {
		return initAmt;
	}
	public void setInitAmt(String initAmt) {
		this.initAmt = initAmt;
	}
	public String getDispAmt() {
		return dispAmt;
	}
	public void setDispAmt(String dispAmt) {
		this.dispAmt = dispAmt;
	}
	public String getStorAmt() {
		return storAmt;
	}
	public void setStorAmt(String storAmt) {
		this.storAmt = storAmt;
	}
	public String getRemAmt() {
		return remAmt;
	}
	public void setRemAmt(String remAmt) {
		this.remAmt = remAmt;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public String toShortString(String splitter)
	{
		return (Integer.toString(this.sno)+splitter+
				
				this.atmId+splitter+
				this.stan+splitter+
				this.date1+splitter+
				this.time+splitter+
				this.txnType+splitter+
				this.txnAmt+splitter+
				this.cas1Deno+splitter+
				this.cas1Str+splitter+
				this.cas1Rej+splitter+
				this.cas1Rem+splitter+
				this.cas1Disp+splitter+
				this.cas1Tot+splitter+
				this.cas2Deno+splitter+
				this.cas2Str+splitter+
				this.cas2Rej+splitter+
				this.cas2Rem+splitter+
				this.cas2Disp+splitter+
				this.cas2Tot+splitter+
				this.cas3Deno+splitter+
				this.cas3Str+splitter+
				this.cas3Rej+splitter+
				this.cas3Rem+splitter+
				this.cas3Disp+splitter+
				this.cas3Tot+splitter+
				this.cas4Deno+splitter+
				this.cas4Str+splitter+
				this.cas4Rej+splitter+
				this.cas4Rem+splitter+
				this.cas4Disp+splitter+
				this.cas4Tot+splitter+
				this.lastClearedDate+splitter+
				this.lastClearedTime+splitter+
				this.cardsCaptured+splitter+
				this.activityCount+splitter+
				this.byWhom+splitter+
				this.remarks+splitter+
				this.atmmake);
	}
}
