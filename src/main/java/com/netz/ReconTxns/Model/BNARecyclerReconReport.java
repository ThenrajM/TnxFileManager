package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNARecyclerReconReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filename="";
	private String bywhom="";
	private String remarks="";
	private String txndate="";
	private String activityType="";
	private String bnaLocation="";
	private String accNum="";
	private String bnaId="";
	private String eodPerformance="";
	private String openingBalance="";
	private String glDeposits="";
	private String glWithdrawals="";
	private String netGlBal="";
	private String branchDeposit="";
	private String checkCol="";
	private String cbrCash="";
	private String excessCash="";
	private String settledClaim="";
	private String pendingExcessCash="";
	private String cashloaded="";
	private String closingBal="";
	private String eodDate="";
	private String eodTime="";
	private String vaultName="";
	private String refNo="";
	private String amount1="";
	private String ownloro="";
	private String nfsloro="";
	private String visaloro="";
	private String jcbupiloro="";
	private String totalglwithdrawals="";
	
	private String cbrDeposit="";
	private String cbrWithdrawals="";
	private String cbrRetained="";
	private String cbrOverage="";
	private String cbrShortage="";
	private String netDepDiff="";
	private String netWithDiff="";

	public String getCbrDeposit() {
		return cbrDeposit;
	}
	public void setCbrDeposit(String cbrDeposit) {
		this.cbrDeposit = cbrDeposit;
	}
	public String getCbrWithdrawals() {
		return cbrWithdrawals;
	}
	public void setCbrWithdrawals(String cbrWithdrawals) {
		this.cbrWithdrawals = cbrWithdrawals;
	}
	public String getCbrRetained() {
		return cbrRetained;
	}
	public void setCbrRetained(String cbrRetained) {
		this.cbrRetained = cbrRetained;
	}
	public String getCbrOverage() {
		return cbrOverage;
	}
	public void setCbrOverage(String cbrOverage) {
		this.cbrOverage = cbrOverage;
	}
	public String getCbrShortage() {
		return cbrShortage;
	}
	public void setCbrShortage(String cbrShortage) {
		this.cbrShortage = cbrShortage;
	}
	public String getNetDepDiff() {
		return netDepDiff;
	}
	public void setNetDepDiff(String netDepDiff) {
		this.netDepDiff = netDepDiff;
	}
	public String getNetWithDiff() {
		return netWithDiff;
	}
	public void setNetWithDiff(String netWithDiff) {
		this.netWithDiff = netWithDiff;
	}
	public String getOwnloro() {
		return ownloro;
	}
	public void setOwnloro(String ownloro) {
		this.ownloro = ownloro;
	}
	public String getNfsloro() {
		return nfsloro;
	}
	public void setNfsloro(String nfsloro) {
		this.nfsloro = nfsloro;
	}
	public String getVisaloro() {
		return visaloro;
	}
	public void setVisaloro(String visaloro) {
		this.visaloro = visaloro;
	}
	public String getJcbupiloro() {
		return jcbupiloro;
	}
	public void setJcbupiloro(String jcbupiloro) {
		this.jcbupiloro = jcbupiloro;
	}
	public String getTotalglwithdrawals() {
		return totalglwithdrawals;
	}
	public void setTotalglwithdrawals(String totalglwithdrawals) {
		this.totalglwithdrawals = totalglwithdrawals;
	}
	public String getVaultName() {
		return vaultName;
	}
	public void setVaultName(String vaultName) {
		this.vaultName = vaultName;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getAmount1() {
		return amount1;
	}
	public void setAmount1(String amount1) {
		this.amount1 = amount1;
	}
	public String getEodPerformance() {
		return eodPerformance;
	}
	public void setEodPerformance(String eodPerformance) {
		this.eodPerformance = eodPerformance;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getBywhom() {
		return bywhom;
	}
	public void setBywhom(String bywhom) {
		this.bywhom = bywhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getActivityType() {
		return activityType;
	}
	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
	public String getBnaLocation() {
		return bnaLocation;
	}
	public void setBnaLocation(String bnaLocation) {
		this.bnaLocation = bnaLocation;
	}
	public String getAccNum() {
		return accNum;
	}
	public void setAccNum(String accNum) {
		this.accNum = accNum;
	}
	public String getBnaId() {
		return bnaId;
	}
	public void setBnaId(String bnaId) {
		this.bnaId = bnaId;
	}
	public String getOpeningBalance() {
		return openingBalance;
	}
	public void setOpeningBalance(String openingBalance) {
		this.openingBalance = openingBalance;
	}
	public String getGlDeposits() {
		return glDeposits;
	}
	public void setGlDeposits(String glDeposits) {
		this.glDeposits = glDeposits;
	}
	public String getGlWithdrawals() {
		return glWithdrawals;
	}
	public void setGlWithdrawals(String glWithdrawals) {
		this.glWithdrawals = glWithdrawals;
	}
	public String getNetGlBal() {
		return netGlBal;
	}
	public void setNetGlBal(String netGlBal) {
		this.netGlBal = netGlBal;
	}
	public String getBranchDeposit() {
		return branchDeposit;
	}
	public void setBranchDeposit(String branchDeposit) {
		this.branchDeposit = branchDeposit;
	}
	public String getCheckCol() {
		return checkCol;
	}
	public void setCheckCol(String checkCol) {
		this.checkCol = checkCol;
	}
	public String getCbrCash() {
		return cbrCash;
	}
	public void setCbrCash(String cbrCash) {
		this.cbrCash = cbrCash;
	}
	public String getExcessCash() {
		return excessCash;
	}
	public void setExcessCash(String excessCash) {
		this.excessCash = excessCash;
	}
	public String getSettledClaim() {
		return settledClaim;
	}
	public void setSettledClaim(String settledClaim) {
		this.settledClaim = settledClaim;
	}
	public String getPendingExcessCash() {
		return pendingExcessCash;
	}
	public void setPendingExcessCash(String pendingExcessCash) {
		this.pendingExcessCash = pendingExcessCash;
	}
	public String getCashloaded() {
		return cashloaded;
	}
	public void setCashloaded(String cashloaded) {
		this.cashloaded = cashloaded;
	}
	public String getClosingBal() {
		return closingBal;
	}
	public void setClosingBal(String closingBal) {
		this.closingBal = closingBal;
	}
	public String getEodDate() {
		return eodDate;
	}
	public void setEodDate(String eodDate) {
		this.eodDate = eodDate;
	}
	public String getEodTime() {
		return eodTime;
	}
	public void setEodTime(String eodTime) {
		this.eodTime = eodTime;
	}
}
