package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class CLother 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	private String cardsRetained="";
	private String depositsCount="";
	private String depositsAmt="";
	private String cmrclDepCount="";
	private String cmrclDepAmt="";
	private String paymentsCount="";
	private String paymentsAmt="";
	private String checksCount="";
	private String checksAmt="";
	private String logOnlyCount="";
	private String onusDebit="";
	private String onusCredit="";
	private String lastSettledDate="";
	private String lastSettledTime="";
	private String amtCurrCode="";
	private String balanceFlag="";
	private String byWhom="";
	@Column(name="DATE1")
	private String date="";
	private String time="";
	private String atmid="";
	
	
	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getCardsRetained() {
		return cardsRetained;
	}

	public void setCardsRetained(String cardsRetained) {
		this.cardsRetained = cardsRetained;
	}

	public String getDepositsCount() {
		return depositsCount;
	}

	public void setDepositsCount(String depositsCount) {
		this.depositsCount = depositsCount;
	}

	public String getDepositsAmt() {
		return depositsAmt;
	}

	public void setDepositsAmt(String depositsAmt) {
		this.depositsAmt = depositsAmt;
	}

	public String getCmrclDepCount() {
		return cmrclDepCount;
	}

	public void setCmrclDepCount(String cmrclDepCount) {
		this.cmrclDepCount = cmrclDepCount;
	}

	public String getCmrclDepAmt() {
		return cmrclDepAmt;
	}

	public void setCmrclDepAmt(String cmrclDepAmt) {
		this.cmrclDepAmt = cmrclDepAmt;
	}

	public String getPaymentsCount() {
		return paymentsCount;
	}

	public void setPaymentsCount(String paymentsCount) {
		this.paymentsCount = paymentsCount;
	}

	public String getPaymentsAmt() {
		return paymentsAmt;
	}

	public void setPaymentsAmt(String paymentsAmt) {
		this.paymentsAmt = paymentsAmt;
	}

	public String getChecksCount() {
		return checksCount;
	}

	public void setChecksCount(String checksCount) {
		this.checksCount = checksCount;
	}

	public String getChecksAmt() {
		return checksAmt;
	}

	public void setChecksAmt(String checksAmt) {
		this.checksAmt = checksAmt;
	}

	public String getLogOnlyCount() {
		return logOnlyCount;
	}

	public void setLogOnlyCount(String logOnlyCount) {
		this.logOnlyCount = logOnlyCount;
	}

	public String getOnusDebit() {
		return onusDebit;
	}

	public void setOnusDebit(String onusDebit) {
		this.onusDebit = onusDebit;
	}

	public String getOnusCredit() {
		return onusCredit;
	}

	public void setOnusCredit(String onusCredit) {
		this.onusCredit = onusCredit;
	}

	public String getLastSettledDate() {
		return lastSettledDate;
	}

	public void setLastSettledDate(String lastSettledDate) {
		this.lastSettledDate = lastSettledDate;
	}

	public String getLastSettledTime() {
		return lastSettledTime;
	}

	public void setLastSettledTime(String lastSettledTime) {
		this.lastSettledTime = lastSettledTime;
	}

	public String getAmtCurrCode() {
		return amtCurrCode;
	}

	public void setAmtCurrCode(String amtCurrCode) {
		this.amtCurrCode = amtCurrCode;
	}

	public String getBalanceFlag() {
		return balanceFlag;
	}

	public void setBalanceFlag(String balanceFlag) {
		this.balanceFlag = balanceFlag;
	}

	public String getByWhom() {
		return byWhom;
	}

	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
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

	public String getAtmid() {
		return atmid;
	}

	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
}
