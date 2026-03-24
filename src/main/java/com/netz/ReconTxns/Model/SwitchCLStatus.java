package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SwitchCLStatus 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	@Column(name="DATE1")
	private String date="";
	private String time="";
	private String typeOfVisit="";
	private String lotNo="";
	private int hopperNo=0;
	private String currencyCode="";
	private String denomination="";
	private String opngBill="0";
	private String dispBill="0";
	private String purgeBill="0";
	private String ovrgBill="0";
	private String shtgBill="0";
	private String bclsBill="0";
	private String loadBill="0";
	private String clsBill="0";
	private String prvBill="0";
	private String opngAmt="0";
	private String dispAmt="0";
	private String purgeAmt="0";
	private String ovrgAmt="0";
	private String shtgAmt="0";
	private String bclsAmt="0";
	private String loadAmt="0";
	private String clsAmt="0";
	private String prvAmt="0";
	private String lastTxnNo="";
	private String keyID="";
	private String atmid="";
	
	public String getAtmid() {
		return atmid;
	}

	public void setAtmid(String atmid) {
		this.atmid = atmid;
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

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getTypeOfVisit() {
		return typeOfVisit;
	}

	public void setTypeOfVisit(String typeOfVisit) {
		this.typeOfVisit = typeOfVisit;
	}

	public String getLotNo() {
		return lotNo;
	}

	public void setLotNo(String lotNo) {
		this.lotNo = lotNo;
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

	public String getDispBill() {
		return dispBill;
	}

	public void setDispBill(String dispBill) {
		this.dispBill = dispBill;
	}

	public String getPurgeBill() {
		return purgeBill;
	}

	public void setPurgeBill(String purgeBill) {
		this.purgeBill = purgeBill;
	}

	public String getOvrgBill() {
		return ovrgBill;
	}

	public void setOvrgBill(String ovrgBill) {
		this.ovrgBill = ovrgBill;
	}

	public String getShtgBill() {
		return shtgBill;
	}

	public void setShtgBill(String shtgBill) {
		this.shtgBill = shtgBill;
	}

	public String getBclsBill() {
		return bclsBill;
	}

	public void setBclsBill(String bclsBill) {
		this.bclsBill = bclsBill;
	}

	public String getLoadBill() {
		return loadBill;
	}

	public void setLoadBill(String loadBill) {
		this.loadBill = loadBill;
	}

	public String getClsBill() {
		return clsBill;
	}

	public void setClsBill(String clsBill) {
		this.clsBill = clsBill;
	}

	public String getPrvBill() {
		return prvBill;
	}

	public void setPrvBill(String prvBill) {
		this.prvBill = prvBill;
	}

	public String getOpngAmt() {
		return opngAmt;
	}

	public void setOpngAmt(String opngAmt) {
		this.opngAmt = opngAmt;
	}

	public String getDispAmt() {
		return dispAmt;
	}

	public void setDispAmt(String dispAmt) {
		this.dispAmt = dispAmt;
	}

	public String getPurgeAmt() {
		return purgeAmt;
	}

	public void setPurgeAmt(String purgeAmt) {
		this.purgeAmt = purgeAmt;
	}

	public String getOvrgAmt() {
		return ovrgAmt;
	}

	public void setOvrgAmt(String ovrgAmt) {
		this.ovrgAmt = ovrgAmt;
	}

	public String getShtgAmt() {
		return shtgAmt;
	}

	public void setShtgAmt(String shtgAmt) {
		this.shtgAmt = shtgAmt;
	}

	public String getBclsAmt() {
		return bclsAmt;
	}

	public void setBclsAmt(String bclsAmt) {
		this.bclsAmt = bclsAmt;
	}

	public String getLoadAmt() {
		return loadAmt;
	}

	public void setLoadAmt(String loadAmt) {
		this.loadAmt = loadAmt;
	}

	public String getClsAmt() {
		return clsAmt;
	}

	public void setClsAmt(String clsAmt) {
		this.clsAmt = clsAmt;
	}

	public String getPrvAmt() {
		return prvAmt;
	}

	public void setPrvAmt(String prvAmt) {
		this.prvAmt = prvAmt;
	}

	public String getLastTxnNo() {
		return lastTxnNo;
	}

	public void setLastTxnNo(String lastTxnNo) {
		this.lastTxnNo = lastTxnNo;
	}

	public String getKeyID() {
		return keyID;
	}

	public void setKeyID(String keyID) {
		this.keyID = keyID;
	}
}
