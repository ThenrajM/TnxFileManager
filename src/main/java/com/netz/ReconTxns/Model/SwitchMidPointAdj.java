package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SwitchMidPointAdj 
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
	private String cassetteNo="";
	private String strBalCount="";
	private String cashInCount="";
	private String cashOutCount="";
	private String currBalCount="";
	private String strBalAmount="";
	private String cashInAmount="";
	private String cashOutAmount="";
	private String currBalAmount="";
	private String cashDecCount="";
	private String cashDecAmount="";
	private String mSeqNo="";
	private String hostSeqNo="";
	
	public String getmSeqNo() {
		return mSeqNo;
	}
	public void setmSeqNo(String mSeqNo) {
		this.mSeqNo = mSeqNo;
	}
	public String getHostSeqNo() {
		return hostSeqNo;
	}
	public void setHostSeqNo(String hostSeqNo) {
		this.hostSeqNo = hostSeqNo;
	}
	public String getCashDecCount() {
		return cashDecCount;
	}
	public void setCashDecCount(String cashDecCount) {
		this.cashDecCount = cashDecCount;
	}
	public String getCashDecAmount() {
		return cashDecAmount;
	}
	public void setCashDecAmount(String cashDecAmount) {
		this.cashDecAmount = cashDecAmount;
	}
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
	public String getCassetteNo() {
		return cassetteNo;
	}
	public void setCassetteNo(String cassetteNo) {
		this.cassetteNo = cassetteNo;
	}
	public String getStrBalCount() {
		return strBalCount;
	}
	public void setStrBalCount(String strBalCount) {
		this.strBalCount = strBalCount;
	}
	public String getCashInCount() {
		return cashInCount;
	}
	public void setCashInCount(String cashInCount) {
		this.cashInCount = cashInCount;
	}
	public String getCashOutCount() {
		return cashOutCount;
	}
	public void setCashOutCount(String cashOutCount) {
		this.cashOutCount = cashOutCount;
	}
	public String getCurrBalCount() {
		return currBalCount;
	}
	public void setCurrBalCount(String currBalCount) {
		this.currBalCount = currBalCount;
	}
	public String getStrBalAmount() {
		return strBalAmount;
	}
	public void setStrBalAmount(String strBalAmount) {
		this.strBalAmount = strBalAmount;
	}
	public String getCashInAmount() {
		return cashInAmount;
	}
	public void setCashInAmount(String cashInAmount) {
		this.cashInAmount = cashInAmount;
	}
	public String getCashOutAmount() {
		return cashOutAmount;
	}
	public void setCashOutAmount(String cashOutAmount) {
		this.cashOutAmount = cashOutAmount;
	}
	public String getCurrBalAmount() {
		return currBalAmount;
	}
	public void setCurrBalAmount(String currBalAmount) {
		this.currBalAmount = currBalAmount;
	}
}
