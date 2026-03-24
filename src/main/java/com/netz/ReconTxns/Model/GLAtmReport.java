package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class GLAtmReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	@Column(name="DATE1")
	private String date;
	private String location;
	private String vaultName;
	private String atmId;
	private String  acNo="0";
	private String eod;
	private String opgBal="0";
	private String glDisp="0";
	private String cbrCashDispensed="0";
	private String dispDiff="0";
	private String clsBefrRep="0";
	private String cbrClsBefrRep="0";
	private String overage="0";
	private String shortage="0";
	private String cashRemoval="0";
	private String cashLoading="0";
	private String atmClosingBal="0";
	private String glOvgShg="0";
	private String overageSettled="0";
	private String shortageSettled="0";
	private String pendingAtmSusp="0";
	private String lastEodDetails="0";
	private String cashEvacuation="0";
	private String glOvg="0";
	private String glShg="0";
	private String glLoro="0";
	private String totalOvg="0";
	
	public String getGlOvg() {
		return glOvg;
	}
	public void setGlOvg(String glOvg) {
		this.glOvg = glOvg;
	}
	public String getGlShg() {
		return glShg;
	}
	public void setGlShg(String glShg) {
		this.glShg = glShg;
	}
	public String getGlLoro() {
		return glLoro;
	}
	public void setGlLoro(String glLoro) {
		this.glLoro = glLoro;
	}
	public String getTotalOvg() {
		return totalOvg;
	}
	public void setTotalOvg(String totalOvg) {
		this.totalOvg = totalOvg;
	}
	public String getCbrCashDispensed() {
		return cbrCashDispensed;
	}
	public void setCbrCashDispensed(String cbrCashDispensed) {
		this.cbrCashDispensed = cbrCashDispensed;
	}
	public String getDispDiff() {
		return dispDiff;
	}
	public void setDispDiff(String dispDiff) {
		this.dispDiff = dispDiff;
	}
	public String getCashEvacuation() {
		return cashEvacuation;
	}
	public void setCashEvacuation(String cashEvacuation) {
		this.cashEvacuation = cashEvacuation;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getVaultName() {
		return vaultName;
	}
	public void setVaultName(String vaultName) {
		this.vaultName = vaultName;
	}
	public String getAtmId() {
		return atmId;
	}
	public void setAtmId(String atmId) {
		this.atmId = atmId;
	}
	public String getAcNo() {
		return acNo;
	}
	public void setAcNo(String acNo) {
		this.acNo = acNo;
	}
	public String getEod() {
		return eod;
	}
	public void setEod(String eod) {
		this.eod = eod;
	}
	public String getOpgBal() {
		return opgBal;
	}
	public void setOpgBal(String opgBal) {
		this.opgBal = opgBal;
	}
	public String getGlDisp() {
		return glDisp;
	}
	public void setGlDisp(String glDisp) {
		this.glDisp = glDisp;
	}
	public String getClsBefrRep() {
		return clsBefrRep;
	}
	public void setClsBefrRep(String clsBefrRep) {
		this.clsBefrRep = clsBefrRep;
	}
	public String getCbrClsBefrRep() {
		return cbrClsBefrRep;
	}
	public void setCbrClsBefrRep(String cbrClsBefrRep) {
		this.cbrClsBefrRep = cbrClsBefrRep;
	}
	public String getOverage() {
		return overage;
	}
	public void setOverage(String overage) {
		this.overage = overage;
	}
	public String getShortage() {
		return shortage;
	}
	public void setShortage(String shortage) {
		this.shortage = shortage;
	}
	public String getCashRemoval() {
		return cashRemoval;
	}
	public void setCashRemoval(String cashRemoval) {
		this.cashRemoval = cashRemoval;
	}
	public String getCashLoading() {
		return cashLoading;
	}
	public void setCashLoading(String cashLoading) {
		this.cashLoading = cashLoading;
	}
	public String getAtmClosingBal() {
		return atmClosingBal;
	}
	public void setAtmClosingBal(String atmClosingBal) {
		this.atmClosingBal = atmClosingBal;
	}
	public String getGlOvgShg() {
		return glOvgShg;
	}
	public void setGlOvgShg(String glOvgShg) {
		this.glOvgShg = glOvgShg;
	}
	public String getOverageSettled() {
		return overageSettled;
	}
	public void setOverageSettled(String overageSettled) {
		this.overageSettled = overageSettled;
	}
	public String getShortageSettled() {
		return shortageSettled;
	}
	public void setShortageSettled(String shortageSettled) {
		this.shortageSettled = shortageSettled;
	}
	public String getPendingAtmSusp() {
		return pendingAtmSusp;
	}
	public void setPendingAtmSusp(String pendingAtmSusp) {
		this.pendingAtmSusp = pendingAtmSusp;
	}
	public String getLastEodDetails() {
		return lastEodDetails;
	}
	public void setLastEodDetails(String lastEodDetails) {
		this.lastEodDetails = lastEodDetails;
	}
}
