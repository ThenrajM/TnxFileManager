package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AtmCashStatus 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String remarks="";
	private String atmId="";
	@Column(name="DATE1")
	private String date="";
	private String time="";
	private String cas1Str="";
	private String cas1Rej="";
	private String cas1Rem="";
	private String cas1Disp="";
	private String cas1Tot="";
	private String cas2Str="";
	private String cas2Rej="";
	private String cas2Rem="";
	private String cas2Disp="";
	private String cas2Tot="";
	private String cas3Str="";
	private String cas3Rej="";
	private String cas3Rem="";
	private String cas3Disp="";
	private String cas3Tot="";
	private String cas4Str="";
	private String cas4Rej="";
	private String cas4Rem="";
	private String cas4Disp="";
	private String cas4Tot="";
	private String lastClearedDate="";
	private String lastClearedTime="";
	private String cardsCaptured="";
	private String activityCount="";
	
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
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
	public String getAtmId() {
		return atmId;
	}
	public void setAtmId(String atmId) {
		this.atmId = atmId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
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
}
