package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNABranchDeposit 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String accName="";
	private String accNum="";
	private String clearBalanceAccounts="";
	private String totalDeposits="";
	private String totalCreditAmount="";
	private String totalReversalCount="";
	private String totalReversalAmount="";
	private String lastTxnTime="";
	private String evacuatedAmt="";
	private String byWhom="";
	private String remarks="";
	private String filename="";
	private String filedate="";
	private String repDate="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getAccName() {
		return accName;
	}
	public void setAccName(String accName) {
		this.accName = accName;
	}
	public String getAccNum() {
		return accNum;
	}
	public void setAccNum(String accNum) {
		this.accNum = accNum;
	}
	public String getClearBalanceAccounts() {
		return clearBalanceAccounts;
	}
	public void setClearBalanceAccounts(String clearBalanceAccounts) {
		this.clearBalanceAccounts = clearBalanceAccounts;
	}
	public String getTotalDeposits() {
		return totalDeposits;
	}
	public void setTotalDeposits(String totalDeposits) {
		this.totalDeposits = totalDeposits;
	}
	public String getTotalCreditAmount() {
		return totalCreditAmount;
	}
	public void setTotalCreditAmount(String totalCreditAmount) {
		this.totalCreditAmount = totalCreditAmount;
	}
	public String getTotalReversalCount() {
		return totalReversalCount;
	}
	public void setTotalReversalCount(String totalReversalCount) {
		this.totalReversalCount = totalReversalCount;
	}
	public String getTotalReversalAmount() {
		return totalReversalAmount;
	}
	public void setTotalReversalAmount(String totalReversalAmount) {
		this.totalReversalAmount = totalReversalAmount;
	}
	public String getLastTxnTime() {
		return lastTxnTime;
	}
	public void setLastTxnTime(String lastTxnTime) {
		this.lastTxnTime = lastTxnTime;
	}
	public String getEvacuatedAmt() {
		return evacuatedAmt;
	}
	public void setEvacuatedAmt(String evacuatedAmt) {
		this.evacuatedAmt = evacuatedAmt;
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
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getRepDate() {
		return repDate;
	}
	public void setRepDate(String repDate) {
		this.repDate = repDate;
	}
}
