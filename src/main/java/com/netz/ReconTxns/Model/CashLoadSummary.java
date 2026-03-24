package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class CashLoadSummary 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String Bank="NA";
	private String zone="NA";
	private String cla="NA";
	private String branchName="NA";
	private String atmID="NA";
	private String cbrStatus="NA";
	private String eodTime="00:00:00";
	private String cashEnvelopes="0";
	private String chqEnvelopes="0";
	private String cardsCaptured="0";
	private String traceno="0";
	private int Cas1Dnm=0;
	private int Cas2Dnm=0;
	private int Cas3Dnm=0;
	private int Cas4Dnm=0;
	private int CashIncrease=0;
	private int CashDecrease=0;
	private int CashOverage=0;
	private int CashShortage=0;
	private int CashFinalBalance=0;
	private String lastSuccTxnNo="0";
	private String lastSuccTxnTime="00:00:00";
	private String Remarks="NA";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getBank() {
		return Bank;
	}
	public void setBank(String bank) {
		Bank = bank;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getCla() {
		return cla;
	}
	public void setCla(String cla) {
		this.cla = cla;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getAtmID() {
		return atmID;
	}
	public void setAtmID(String atmID) {
		this.atmID = atmID;
	}
	public String getCbrStatus() {
		return cbrStatus;
	}
	public void setCbrStatus(String cbrStatus) {
		this.cbrStatus = cbrStatus;
	}
	public String getEodTime() {
		return eodTime;
	}
	public void setEodTime(String eodTime) {
		this.eodTime = eodTime;
	}
	public String getCashEnvelopes() {
		return cashEnvelopes;
	}
	public void setCashEnvelopes(String cashEnvelopes) {
		this.cashEnvelopes = cashEnvelopes;
	}
	public String getChqEnvelopes() {
		return chqEnvelopes;
	}
	public void setChqEnvelopes(String chqEnvelopes) {
		this.chqEnvelopes = chqEnvelopes;
	}
	public String getCardsCaptured() {
		return cardsCaptured;
	}
	public void setCardsCaptured(String cardsCaptured) {
		this.cardsCaptured = cardsCaptured;
	}
	public String getTraceno() {
		return traceno;
	}
	public void setTraceno(String traceno) {
		this.traceno = traceno;
	}
	public int getCas1Dnm() {
		return Cas1Dnm;
	}
	public void setCas1Dnm(int cas1Dnm) {
		Cas1Dnm = cas1Dnm;
	}
	public int getCas2Dnm() {
		return Cas2Dnm;
	}
	public void setCas2Dnm(int cas2Dnm) {
		Cas2Dnm = cas2Dnm;
	}
	public int getCas3Dnm() {
		return Cas3Dnm;
	}
	public void setCas3Dnm(int cas3Dnm) {
		Cas3Dnm = cas3Dnm;
	}
	public int getCas4Dnm() {
		return Cas4Dnm;
	}
	public void setCas4Dnm(int cas4Dnm) {
		Cas4Dnm = cas4Dnm;
	}
	public int getCashIncrease() {
		return CashIncrease;
	}
	public void setCashIncrease(int cashIncrease) {
		CashIncrease = cashIncrease;
	}
	public int getCashDecrease() {
		return CashDecrease;
	}
	public void setCashDecrease(int cashDecrease) {
		CashDecrease = cashDecrease;
	}
	public int getCashOverage() {
		return CashOverage;
	}
	public void setCashOverage(int cashOverage) {
		CashOverage = cashOverage;
	}
	public int getCashShortage() {
		return CashShortage;
	}
	public void setCashShortage(int cashShortage) {
		CashShortage = cashShortage;
	}
	public int getCashFinalBalance() {
		return CashFinalBalance;
	}
	public void setCashFinalBalance(int cashFinalBalance) {
		CashFinalBalance = cashFinalBalance;
	}
	public String getLastSuccTxnNo() {
		return lastSuccTxnNo;
	}
	public void setLastSuccTxnNo(String lastSuccTxnNo) {
		this.lastSuccTxnNo = lastSuccTxnNo;
	}
	public String getLastSuccTxnTime() {
		return lastSuccTxnTime;
	}
	public void setLastSuccTxnTime(String lastSuccTxnTime) {
		this.lastSuccTxnTime = lastSuccTxnTime;
	}
	public String getRemarks() {
		return Remarks;
	}
	public void setRemarks(String remarks) {
		Remarks = remarks;
	}
}
