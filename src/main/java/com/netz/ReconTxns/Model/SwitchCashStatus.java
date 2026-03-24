package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SwitchCashStatus 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String remarks="";
	private String atmId="";
	private String atmLocation="";
	private String bank="";
	private String srlNo="";
	private String cardNo="";
	@Column(name="DATE1")
	private String date="";
	private String time="";
	private String cas1StrCount="";
	private String cas1IncCount="";
	private String cas1OutCount="";
	private String cas1EndCount="";	
	private String cas2StrCount="";
	private String cas2IncCount="";
	private String cas2OutCount="";
	private String cas2EndCount="";	
	private String cas3StrCount="";
	private String cas3IncCount="";
	private String cas3OutCount="";
	private String cas3EndCount="";	
	private String cas4StrCount="";
	private String cas4IncCount="";
	private String cas4OutCount="";
	private String cas4EndCount="";
	private String cas1StrAmount="";
	private String cas1IncAmount="";
	private String cas1OutAmount="";
	private String cas1EndAmount="";	
	private String cas2StrAmount="";
	private String cas2IncAmount="";
	private String cas2OutAmount="";
	private String cas2EndAmount="";	
	private String cas3StrAmount="";
	private String cas3IncAmount="";
	private String cas3OutAmount="";
	private String cas3EndAmount="";	
	private String cas4StrAmount="";
	private String cas4IncAmount="";
	private String cas4OutAmount="";
	private String cas4EndAmount="";
	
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
	public String getAtmLocation() {
		return atmLocation;
	}
	public void setAtmLocation(String atmLocation) {
		this.atmLocation = atmLocation;
	}
	public String getBank() {
		return bank;
	}
	public void setBank(String bank) {
		this.bank = bank;
	}
	public String getSrlNo() {
		return srlNo;
	}
	public void setSrlNo(String srlNo) {
		this.srlNo = srlNo;
	}
	public String getCardNo() {
		return cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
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
	public String getCas1StrCount() {
		return cas1StrCount;
	}
	public void setCas1StrCount(String cas1StrCount) {
		this.cas1StrCount = cas1StrCount;
	}
	public String getCas1IncCount() {
		return cas1IncCount;
	}
	public void setCas1IncCount(String cas1IncCount) {
		this.cas1IncCount = cas1IncCount;
	}
	public String getCas1OutCount() {
		return cas1OutCount;
	}
	public void setCas1OutCount(String cas1OutCount) {
		this.cas1OutCount = cas1OutCount;
	}
	public String getCas1EndCount() {
		return cas1EndCount;
	}
	public void setCas1EndCount(String cas1EndCount) {
		this.cas1EndCount = cas1EndCount;
	}
	public String getCas2StrCount() {
		return cas2StrCount;
	}
	public void setCas2StrCount(String cas2StrCount) {
		this.cas2StrCount = cas2StrCount;
	}
	public String getCas2IncCount() {
		return cas2IncCount;
	}
	public void setCas2IncCount(String cas2IncCount) {
		this.cas2IncCount = cas2IncCount;
	}
	public String getCas2OutCount() {
		return cas2OutCount;
	}
	public void setCas2OutCount(String cas2OutCount) {
		this.cas2OutCount = cas2OutCount;
	}
	public String getCas2EndCount() {
		return cas2EndCount;
	}
	public void setCas2EndCount(String cas2EndCount) {
		this.cas2EndCount = cas2EndCount;
	}
	public String getCas3StrCount() {
		return cas3StrCount;
	}
	public void setCas3StrCount(String cas3StrCount) {
		this.cas3StrCount = cas3StrCount;
	}
	public String getCas3IncCount() {
		return cas3IncCount;
	}
	public void setCas3IncCount(String cas3IncCount) {
		this.cas3IncCount = cas3IncCount;
	}
	public String getCas3OutCount() {
		return cas3OutCount;
	}
	public void setCas3OutCount(String cas3OutCount) {
		this.cas3OutCount = cas3OutCount;
	}
	public String getCas3EndCount() {
		return cas3EndCount;
	}
	public void setCas3EndCount(String cas3EndCount) {
		this.cas3EndCount = cas3EndCount;
	}
	public String getCas4IncCount() {
		return cas4IncCount;
	}
	public void setCas4IncCount(String cas4IncCount) {
		this.cas4IncCount = cas4IncCount;
	}
	public String getCas4OutCount() {
		return cas4OutCount;
	}
	public void setCas4OutCount(String cas4OutCount) {
		this.cas4OutCount = cas4OutCount;
	}
	public String getCas4EndCount() {
		return cas4EndCount;
	}
	public void setCas4EndCount(String cas4EndCount) {
		this.cas4EndCount = cas4EndCount;
	}
	public String getCas1StrAmount() {
		return cas1StrAmount;
	}
	public void setCas1StrAmount(String cas1StrAmount) {
		this.cas1StrAmount = cas1StrAmount;
	}
	public String getCas1IncAmount() {
		return cas1IncAmount;
	}
	public void setCas1IncAmount(String cas1IncAmount) {
		this.cas1IncAmount = cas1IncAmount;
	}
	public String getCas1OutAmount() {
		return cas1OutAmount;
	}
	public void setCas1OutAmount(String cas1OutAmount) {
		this.cas1OutAmount = cas1OutAmount;
	}
	public String getCas1EndAmount() {
		return cas1EndAmount;
	}
	public void setCas1EndAmount(String cas1EndAmount) {
		this.cas1EndAmount = cas1EndAmount;
	}
	public String getCas2StrAmount() {
		return cas2StrAmount;
	}
	public void setCas2StrAmount(String cas2StrAmount) {
		this.cas2StrAmount = cas2StrAmount;
	}
	public String getCas2IncAmount() {
		return cas2IncAmount;
	}
	public void setCas2IncAmount(String cas2IncAmount) {
		this.cas2IncAmount = cas2IncAmount;
	}
	public String getCas2OutAmount() {
		return cas2OutAmount;
	}
	public void setCas2OutAmount(String cas2OutAmount) {
		this.cas2OutAmount = cas2OutAmount;
	}
	public String getCas2EndAmount() {
		return cas2EndAmount;
	}
	public void setCas2EndAmount(String cas2EndAmount) {
		this.cas2EndAmount = cas2EndAmount;
	}
	public String getCas3StrAmount() {
		return cas3StrAmount;
	}
	public void setCas3StrAmount(String cas3StrAmount) {
		this.cas3StrAmount = cas3StrAmount;
	}
	public String getCas3IncAmount() {
		return cas3IncAmount;
	}
	public void setCas3IncAmount(String cas3IncAmount) {
		this.cas3IncAmount = cas3IncAmount;
	}
	public String getCas3OutAmount() {
		return cas3OutAmount;
	}
	public void setCas3OutAmount(String cas3OutAmount) {
		this.cas3OutAmount = cas3OutAmount;
	}
	public String getCas3EndAmount() {
		return cas3EndAmount;
	}
	public void setCas3EndAmount(String cas3EndAmount) {
		this.cas3EndAmount = cas3EndAmount;
	}
	public String getCas4IncAmount() {
		return cas4IncAmount;
	}
	public void setCas4IncAmount(String cas4IncAmount) {
		this.cas4IncAmount = cas4IncAmount;
	}
	public String getCas4OutAmount() {
		return cas4OutAmount;
	}
	public void setCas4OutAmount(String cas4OutAmount) {
		this.cas4OutAmount = cas4OutAmount;
	}
	public String getCas4EndAmount() {
		return cas4EndAmount;
	}
	public void setCas4EndAmount(String cas4EndAmount) {
		this.cas4EndAmount = cas4EndAmount;
	}
	public String getCas4StrCount() {
		return cas4StrCount;
	}
	public void setCas4StrCount(String cas4StrCount) {
		this.cas4StrCount = cas4StrCount;
	}
	public String getCas4StrAmount() {
		return cas4StrAmount;
	}
	public void setCas4StrAmount(String cas4StrAmount) {
		this.cas4StrAmount = cas4StrAmount;
	}
}
