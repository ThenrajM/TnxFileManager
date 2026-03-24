package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNACashCount 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String remarks="";
	private String atmId="";
	@Column(name="DATE1")
	private String date="";
	private String time="";
	
	private String casADeno="";
	private String casBDeno="";
	private String casCDeno="";
	private String casDDeno="";
	private String casEDeno="";
	private String casFDeno="";
	private String casRDeno="";
	
	private String casAInit="";
	private String casBInit="";
	private String casCInit="";
	private String casDInit="";
	private String casEInit="";
	private String casFInit="";
	private String casRInit="";
	
	private String casACurrent="";
	private String casBCurrent="";
	private String casCCurrent="";
	private String casDCurrent="";
	private String casECurrent="";
	private String casFCurrent="";
	private String casRCurrent="";
	
	private String casAStatus="";
	private String casBStatus="";
	private String casCStatus="";
	private String casDStatus="";
	private String casEStatus="";
	private String casFStatus="";
	private String casRStatus="";
	
	private String totalReplenishment="";
	private String curTotCount="";
	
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
	public String getCasADeno() {
		return casADeno;
	}
	public void setCasADeno(String casADeno) {
		this.casADeno = casADeno;
	}
	public String getCasBDeno() {
		return casBDeno;
	}
	public void setCasBDeno(String casBDeno) {
		this.casBDeno = casBDeno;
	}
	public String getCasCDeno() {
		return casCDeno;
	}
	public void setCasCDeno(String casCDeno) {
		this.casCDeno = casCDeno;
	}
	public String getCasDDeno() {
		return casDDeno;
	}
	public void setCasDDeno(String casDDeno) {
		this.casDDeno = casDDeno;
	}
	public String getCasEDeno() {
		return casEDeno;
	}
	public void setCasEDeno(String casEDeno) {
		this.casEDeno = casEDeno;
	}
	public String getCasFDeno() {
		return casFDeno;
	}
	public void setCasFDeno(String casFDeno) {
		this.casFDeno = casFDeno;
	}
	public String getCasRDeno() {
		return casRDeno;
	}
	public void setCasRDeno(String casRDeno) {
		this.casRDeno = casRDeno;
	}
	public String getCasAInit() {
		return casAInit;
	}
	public void setCasAInit(String casAInit) {
		this.casAInit = casAInit;
	}
	public String getCasBInit() {
		return casBInit;
	}
	public void setCasBInit(String casBInit) {
		this.casBInit = casBInit;
	}
	public String getCasCInit() {
		return casCInit;
	}
	public void setCasCInit(String casCInit) {
		this.casCInit = casCInit;
	}
	public String getCasDInit() {
		return casDInit;
	}
	public void setCasDInit(String casDInit) {
		this.casDInit = casDInit;
	}
	public String getCasEInit() {
		return casEInit;
	}
	public void setCasEInit(String casEInit) {
		this.casEInit = casEInit;
	}
	public String getCasFInit() {
		return casFInit;
	}
	public void setCasFInit(String casFInit) {
		this.casFInit = casFInit;
	}
	public String getCasRInit() {
		return casRInit;
	}
	public void setCasRInit(String casRInit) {
		this.casRInit = casRInit;
	}
	public String getCasACurrent() {
		return casACurrent;
	}
	public void setCasACurrent(String casACurrent) {
		this.casACurrent = casACurrent;
	}
	public String getCasBCurrent() {
		return casBCurrent;
	}
	public void setCasBCurrent(String casBCurrent) {
		this.casBCurrent = casBCurrent;
	}
	public String getCasCCurrent() {
		return casCCurrent;
	}
	public void setCasCCurrent(String casCCurrent) {
		this.casCCurrent = casCCurrent;
	}
	public String getCasDCurrent() {
		return casDCurrent;
	}
	public void setCasDCurrent(String casDCurrent) {
		this.casDCurrent = casDCurrent;
	}
	public String getCasECurrent() {
		return casECurrent;
	}
	public void setCasECurrent(String casECurrent) {
		this.casECurrent = casECurrent;
	}
	public String getCasFCurrent() {
		return casFCurrent;
	}
	public void setCasFCurrent(String casFCurrent) {
		this.casFCurrent = casFCurrent;
	}
	public String getCasRCurrent() {
		return casRCurrent;
	}
	public void setCasRCurrent(String casRCurrent) {
		this.casRCurrent = casRCurrent;
	}
	public String getCasAStatus() {
		return casAStatus;
	}
	public void setCasAStatus(String casAStatus) {
		this.casAStatus = casAStatus;
	}
	public String getCasBStatus() {
		return casBStatus;
	}
	public void setCasBStatus(String casBStatus) {
		this.casBStatus = casBStatus;
	}
	public String getCasCStatus() {
		return casCStatus;
	}
	public void setCasCStatus(String casCStatus) {
		this.casCStatus = casCStatus;
	}
	public String getCasDStatus() {
		return casDStatus;
	}
	public void setCasDStatus(String casDStatus) {
		this.casDStatus = casDStatus;
	}
	public String getCasEStatus() {
		return casEStatus;
	}
	public void setCasEStatus(String casEStatus) {
		this.casEStatus = casEStatus;
	}
	public String getCasFStatus() {
		return casFStatus;
	}
	public void setCasFStatus(String casFStatus) {
		this.casFStatus = casFStatus;
	}
	public String getCasRStatus() {
		return casRStatus;
	}
	public void setCasRStatus(String casRStatus) {
		this.casRStatus = casRStatus;
	}
	public String getTotalReplenishment() {
		return totalReplenishment;
	}
	public void setTotalReplenishment(String totalReplenishment) {
		this.totalReplenishment = totalReplenishment;
	}
	public String getCurTotCount() {
		return curTotCount;
	}
	public void setCurTotCount(String curTotCount) {
		this.curTotCount = curTotCount;
	}
}