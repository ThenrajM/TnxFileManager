package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNACRACLStatus 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	private String bank="";
	@Column(name="DATE1")
	private String date="";
	private String cra="";
	private String zone="";
	private String craSno="";
	private String location="";
	private String atmid="";
	private String typeOfVisit="";
	private String time="00:00";
	private int hopperNo=0;
	private String currencyCode="INR";
	private String denomination="";
	private String opngBill="0";
	private String opngAmt="0";
	private String dispBill="0";
	private String dispAmt="0";
	private String purgeBill="0";
	private String purgeAmt="0";
	private String ovrgBill="0";
	private String ovrgAmt="0";
	private String shtgBill="0";
	private String shtgAmt="0";
	private String bclsBill="0";
	private String bclsAmt="0";
	private String loadBill="0";
	private String loadAmt="0";
	private String clsBill="0";
	private String clsAmt="0";
	private String lastTxnNo="0";
	private String lastTxnTime="0";
	private String cashDepEnv="0";
	private String chqDepEnv="0";
	private String cardsCaptured="0";
	private String remarks="0";
	private String clsBalSwitchAdmCounterBill="0";
	private String clsBalSwitchAdmCounterAmt="0";
	private String remarksOnAdmCounter="0";
	private String prvBill="0";
	private String prvAmt="0";
	private String cbrStatusDetailed="";
	private String cbrStatus="";
	private String evacBill="0";
	private String evacAmt="0";
	private String retainBill="0";
	private String retainAmt="0";
	private String depositBill="0";
	private String depositAmt="0";
	private String lastTxnDate="";
	private String versionNum="";
	private String keyVal="";
	private String dum1="";
	private String dum2="";
	
	
	public String getVersionNum() {
		return versionNum;
	}
	public void setVersionNum(String versionNum) {
		this.versionNum = versionNum;
	}
	public String getKeyVal() {
		return keyVal;
	}
	public void setKeyVal(String keyVal) {
		this.keyVal = keyVal;
	}
	public String getDum1() {
		return dum1;
	}
	public void setDum1(String dum1) {
		this.dum1 = dum1;
	}
	public String getDum2() {
		return dum2;
	}
	public void setDum2(String dum2) {
		this.dum2 = dum2;
	}
	public String getLastTxnDate() {
		return lastTxnDate;
	}
	public void setLastTxnDate(String lastTxnDate) {
		this.lastTxnDate = lastTxnDate;
	}
	public String getRetainBill() {
		return retainBill;
	}
	public void setRetainBill(String retainBill) {
		this.retainBill = retainBill;
	}
	public String getRetainAmt() {
		return retainAmt;
	}
	public void setRetainAmt(String retainAmt) {
		this.retainAmt = retainAmt;
	}
	public String getDepositBill() {
		return depositBill;
	}
	public void setDepositBill(String depositBill) {
		this.depositBill = depositBill;
	}
	public String getDepositAmt() {
		return depositAmt;
	}
	public void setDepositAmt(String depositAmt) {
		this.depositAmt = depositAmt;
	}
	public String getEvacBill() {
		return evacBill;
	}
	public void setEvacBill(String evacBill) {
		this.evacBill = evacBill;
	}
	public String getEvacAmt() {
		return evacAmt;
	}
	public void setEvacAmt(String evacAmt) {
		this.evacAmt = evacAmt;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getBank() {
		return bank;
	}
	public void setBank(String bank) {
		this.bank = bank;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getCra() {
		return cra;
	}
	public void setCra(String cra) {
		this.cra = cra;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getCraSno() {
		return craSno;
	}
	public void setCraSno(String craSno) {
		this.craSno = craSno;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getTypeOfVisit() {
		return typeOfVisit;
	}
	public void setTypeOfVisit(String typeOfVisit) {
		this.typeOfVisit = typeOfVisit;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public int getHopperNo() {
		return hopperNo;
	}
	public void setHopperNo(int hopperNo) {
		this.hopperNo = hopperNo;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public String getDenomination() {
		return denomination;
	}
	public void setDenomination(String denomination) {
		this.denomination = denomination;
	}
	public String getOpngBill() {
		return opngBill;
	}
	public void setOpngBill(String opngBill) {
		this.opngBill = opngBill;
	}
	public String getOpngAmt() {
		return opngAmt;
	}
	public void setOpngAmt(String opngAmt) {
		this.opngAmt = opngAmt;
	}
	public String getDispBill() {
		return dispBill;
	}
	public void setDispBill(String dispBill) {
		this.dispBill = dispBill;
	}
	public String getDispAmt() {
		return dispAmt;
	}
	public void setDispAmt(String dispAmt) {
		this.dispAmt = dispAmt;
	}
	public String getPurgeBill() {
		return purgeBill;
	}
	public void setPurgeBill(String purgeBill) {
		this.purgeBill = purgeBill;
	}
	public String getPurgeAmt() {
		return purgeAmt;
	}
	public void setPurgeAmt(String purgeAmt) {
		this.purgeAmt = purgeAmt;
	}
	public String getOvrgBill() {
		return ovrgBill;
	}
	public void setOvrgBill(String ovrgBill) {
		this.ovrgBill = ovrgBill;
	}
	public String getOvrgAmt() {
		return ovrgAmt;
	}
	public void setOvrgAmt(String ovrgAmt) {
		this.ovrgAmt = ovrgAmt;
	}
	public String getShtgBill() {
		return shtgBill;
	}
	public void setShtgBill(String shtgBill) {
		this.shtgBill = shtgBill;
	}
	public String getShtgAmt() {
		return shtgAmt;
	}
	public void setShtgAmt(String shtgAmt) {
		this.shtgAmt = shtgAmt;
	}
	public String getBclsBill() {
		return bclsBill;
	}
	public void setBclsBill(String bclsBill) {
		this.bclsBill = bclsBill;
	}
	public String getBclsAmt() {
		return bclsAmt;
	}
	public void setBclsAmt(String bclsAmt) {
		this.bclsAmt = bclsAmt;
	}
	public String getLoadBill() {
		return loadBill;
	}
	public void setLoadBill(String loadBill) {
		this.loadBill = loadBill;
	}
	public String getLoadAmt() {
		return loadAmt;
	}
	public void setLoadAmt(String loadAmt) {
		this.loadAmt = loadAmt;
	}
	public String getClsBill() {
		return clsBill;
	}
	public void setClsBill(String clsBill) {
		this.clsBill = clsBill;
	}
	public String getClsAmt() {
		return clsAmt;
	}
	public void setClsAmt(String clsAmt) {
		this.clsAmt = clsAmt;
	}
	public String getLastTxnNo() {
		return lastTxnNo;
	}
	public void setLastTxnNo(String lastTxnNo) {
		this.lastTxnNo = lastTxnNo;
	}
	public String getLastTxnTime() {
		return lastTxnTime;
	}
	public void setLastTxnTime(String lastTxnTime) {
		this.lastTxnTime = lastTxnTime;
	}
	public String getCashDepEnv() {
		return cashDepEnv;
	}
	public void setCashDepEnv(String cashDepEnv) {
		this.cashDepEnv = cashDepEnv;
	}
	public String getChqDepEnv() {
		return chqDepEnv;
	}
	public void setChqDepEnv(String chqDepEnv) {
		this.chqDepEnv = chqDepEnv;
	}
	public String getCardsCaptured() {
		return cardsCaptured;
	}
	public void setCardsCaptured(String cardsCaptured) {
		this.cardsCaptured = cardsCaptured;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getClsBalSwitchAdmCounterBill() {
		return clsBalSwitchAdmCounterBill;
	}
	public void setClsBalSwitchAdmCounterBill(String clsBalSwitchAdmCounterBill) {
		this.clsBalSwitchAdmCounterBill = clsBalSwitchAdmCounterBill;
	}
	public String getClsBalSwitchAdmCounterAmt() {
		return clsBalSwitchAdmCounterAmt;
	}
	public void setClsBalSwitchAdmCounterAmt(String clsBalSwitchAdmCounterAmt) {
		this.clsBalSwitchAdmCounterAmt = clsBalSwitchAdmCounterAmt;
	}
	public String getRemarksOnAdmCounter() {
		return remarksOnAdmCounter;
	}
	public void setRemarksOnAdmCounter(String remarksOnAdmCounter) {
		this.remarksOnAdmCounter = remarksOnAdmCounter;
	}
	public String getPrvBill() {
		return prvBill;
	}
	public void setPrvBill(String prvBill) {
		this.prvBill = prvBill;
	}
	public String getPrvAmt() {
		return prvAmt;
	}
	public void setPrvAmt(String prvAmt) {
		this.prvAmt = prvAmt;
	}
	public String getCbrStatusDetailed() {
		return cbrStatusDetailed;
	}
	public void setCbrStatusDetailed(String cbrStatusDetailed) {
		this.cbrStatusDetailed = cbrStatusDetailed;
	}
	public String getCbrStatus() {
		return cbrStatus;
	}
	public void setCbrStatus(String cbrStatus) {
		this.cbrStatus = cbrStatus;
	}
}
