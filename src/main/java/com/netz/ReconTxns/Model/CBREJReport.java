package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class CBREJReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	@Column(name="DATE1")
    private String date="";
    private String cra="";
    private String zone="";
    private String craSno="";
    private String location="";
    private String atmid="";
    private String typeOfVisit="";
    private String time="";
    private String hopperNo="";
    private String currencyCode="";
    private String denomination="";
    private String CBROpngBill="";
    private String CBROpngAmt="";
    private String EJOpngBill="";
    private String EJOpngAmt="";
    private String CBRDispBill="";
    private String CBRDispAmt="";
    private String EJDispBill="";
    private String EJDispAmt="";
    private String CBRPurgeBill="";
    private String CBRPurgeAmt="";
    private String EJPurgeBill="";
    private String EJPurgeAmt="";
    private String CBROvrgBill="";
    private String CBROvrgAmt="";
    private String EJOvrgBill="";
    private String EJOvrgAmt="";
    private String CBRShtgBill="";
    private String CBRShtgAmt="";
    private String EJShtgBill="";
    private String EJShtgAmt="";
    private String CBRBefrclosingBill="";
    private String CBRBefrclosingAmt="";
    private String EJBefrclosingBill="";
    private String EJBefrclosingAmt="";
    private String CBRLoadBill="";
    private String CBRLoadAmt="";
    private String EJLoadBill="";
    private String EJLoadAmt="";
    private String CBRClosingBill="";
    private String CBRClosingAmt="";
    private String EJClosingBill="";
    private String EJClosingAmt="";
    private String CBRPrvBill="";
    private String CBRPrvAmt="";
    private String EJPrvBill="";
    private String EJPrvAmt="";
    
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
	public String getHopperNo() {
		return hopperNo;
	}
	public void setHopperNo(String hopperNo) {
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
	public String getCBROpngBill() {
		return CBROpngBill;
	}
	public void setCBROpngBill(String cBROpngBill) {
		CBROpngBill = cBROpngBill;
	}
	public String getCBROpngAmt() {
		return CBROpngAmt;
	}
	public void setCBROpngAmt(String cBROpngAmt) {
		CBROpngAmt = cBROpngAmt;
	}
	public String getEJOpngBill() {
		return EJOpngBill;
	}
	public void setEJOpngBill(String eJOpngBill) {
		EJOpngBill = eJOpngBill;
	}
	public String getEJOpngAmt() {
		return EJOpngAmt;
	}
	public void setEJOpngAmt(String eJOpngAmt) {
		EJOpngAmt = eJOpngAmt;
	}
	public String getCBRDispBill() {
		return CBRDispBill;
	}
	public void setCBRDispBill(String cBRDispBill) {
		CBRDispBill = cBRDispBill;
	}
	public String getCBRDispAmt() {
		return CBRDispAmt;
	}
	public void setCBRDispAmt(String cBRDispAmt) {
		CBRDispAmt = cBRDispAmt;
	}
	public String getEJDispBill() {
		return EJDispBill;
	}
	public void setEJDispBill(String eJDispBill) {
		EJDispBill = eJDispBill;
	}
	public String getEJDispAmt() {
		return EJDispAmt;
	}
	public void setEJDispAmt(String eJDispAmt) {
		EJDispAmt = eJDispAmt;
	}
	public String getCBRPurgeBill() {
		return CBRPurgeBill;
	}
	public void setCBRPurgeBill(String cBRPurgeBill) {
		CBRPurgeBill = cBRPurgeBill;
	}
	public String getCBRPurgeAmt() {
		return CBRPurgeAmt;
	}
	public void setCBRPurgeAmt(String cBRPurgeAmt) {
		CBRPurgeAmt = cBRPurgeAmt;
	}
	public String getEJPurgeBill() {
		return EJPurgeBill;
	}
	public void setEJPurgeBill(String eJPurgeBill) {
		EJPurgeBill = eJPurgeBill;
	}
	public String getEJPurgeAmt() {
		return EJPurgeAmt;
	}
	public void setEJPurgeAmt(String eJPurgeAmt) {
		EJPurgeAmt = eJPurgeAmt;
	}
	public String getCBROvrgBill() {
		return CBROvrgBill;
	}
	public void setCBROvrgBill(String cBROvrgBill) {
		CBROvrgBill = cBROvrgBill;
	}
	public String getCBROvrgAmt() {
		return CBROvrgAmt;
	}
	public void setCBROvrgAmt(String cBROvrgAmt) {
		CBROvrgAmt = cBROvrgAmt;
	}
	public String getEJOvrgBill() {
		return EJOvrgBill;
	}
	public void setEJOvrgBill(String eJOvrgBill) {
		EJOvrgBill = eJOvrgBill;
	}
	public String getEJOvrgAmt() {
		return EJOvrgAmt;
	}
	public void setEJOvrgAmt(String eJOvrgAmt) {
		EJOvrgAmt = eJOvrgAmt;
	}
	public String getCBRShtgBill() {
		return CBRShtgBill;
	}
	public void setCBRShtgBill(String cBRShtgBill) {
		CBRShtgBill = cBRShtgBill;
	}
	public String getCBRShtgAmt() {
		return CBRShtgAmt;
	}
	public void setCBRShtgAmt(String cBRShtgAmt) {
		CBRShtgAmt = cBRShtgAmt;
	}
	public String getEJShtgBill() {
		return EJShtgBill;
	}
	public void setEJShtgBill(String eJShtgBill) {
		EJShtgBill = eJShtgBill;
	}
	public String getEJShtgAmt() {
		return EJShtgAmt;
	}
	public void setEJShtgAmt(String eJShtgAmt) {
		EJShtgAmt = eJShtgAmt;
	}
	public String getCBRBefrclosingBill() {
		return CBRBefrclosingBill;
	}
	public void setCBRBefrclosingBill(String cBRBefrclosingBill) {
		CBRBefrclosingBill = cBRBefrclosingBill;
	}
	public String getCBRBefrclosingAmt() {
		return CBRBefrclosingAmt;
	}
	public void setCBRBefrclosingAmt(String cBRBefrclosingAmt) {
		CBRBefrclosingAmt = cBRBefrclosingAmt;
	}
	public String getEJBefrclosingBill() {
		return EJBefrclosingBill;
	}
	public void setEJBefrclosingBill(String eJBefrclosingBill) {
		EJBefrclosingBill = eJBefrclosingBill;
	}
	public String getEJBefrclosingAmt() {
		return EJBefrclosingAmt;
	}
	public void setEJBefrclosingAmt(String eJBefrclosingAmt) {
		EJBefrclosingAmt = eJBefrclosingAmt;
	}
	public String getCBRLoadBill() {
		return CBRLoadBill;
	}
	public void setCBRLoadBill(String cBRLoadBill) {
		CBRLoadBill = cBRLoadBill;
	}
	public String getCBRLoadAmt() {
		return CBRLoadAmt;
	}
	public void setCBRLoadAmt(String cBRLoadAmt) {
		CBRLoadAmt = cBRLoadAmt;
	}
	public String getEJLoadBill() {
		return EJLoadBill;
	}
	public void setEJLoadBill(String eJLoadBill) {
		EJLoadBill = eJLoadBill;
	}
	public String getEJLoadAmt() {
		return EJLoadAmt;
	}
	public void setEJLoadAmt(String eJLoadAmt) {
		EJLoadAmt = eJLoadAmt;
	}
	public String getCBRClosingBill() {
		return CBRClosingBill;
	}
	public void setCBRClosingBill(String cBRClosingBill) {
		CBRClosingBill = cBRClosingBill;
	}
	public String getCBRClosingAmt() {
		return CBRClosingAmt;
	}
	public void setCBRClosingAmt(String cBRClosingAmt) {
		CBRClosingAmt = cBRClosingAmt;
	}
	public String getEJClosingBill() {
		return EJClosingBill;
	}
	public void setEJClosingBill(String eJClosingBill) {
		EJClosingBill = eJClosingBill;
	}
	public String getEJClosingAmt() {
		return EJClosingAmt;
	}
	public void setEJClosingAmt(String eJClosingAmt) {
		EJClosingAmt = eJClosingAmt;
	}
	public String getCBRPrvBill() {
		return CBRPrvBill;
	}
	public void setCBRPrvBill(String cBRPrvBill) {
		CBRPrvBill = cBRPrvBill;
	}
	public String getCBRPrvAmt() {
		return CBRPrvAmt;
	}
	public void setCBRPrvAmt(String cBRPrvAmt) {
		CBRPrvAmt = cBRPrvAmt;
	}
	public String getEJPrvBill() {
		return EJPrvBill;
	}
	public void setEJPrvBill(String eJPrvBill) {
		EJPrvBill = eJPrvBill;
	}
	public String getEJPrvAmt() {
		return EJPrvAmt;
	}
	public void setEJPrvAmt(String eJPrvAmt) {
		EJPrvAmt = eJPrvAmt;
	}
}
