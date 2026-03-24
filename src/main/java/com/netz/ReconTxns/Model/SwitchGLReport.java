package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SwitchGLReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int sno;
	@Column(name="DATE1")
    private String date="";
    private String atmid="";
    private String location="";
    private String openingBalance="";
    private String cashLoaded="";
    private String total1="";
    private String ourCard="";
    private String uncertainDispense="";
    private String suspect="";
    private String nfs="";
    private String visa="";
    private String df="";
    private String jcb="";
    private String total3="";
    private String cashDecrease="";
    private String arrivedBalance="";
    private String availableBalance="";
    private String overageShortage="";
    private String glDay="";
    private String diff="";
    private String remarks="";
    private String glCBR="";
    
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
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getOpeningBalance() {
		return openingBalance;
	}
	public void setOpeningBalance(String openingBalance) {
		this.openingBalance = openingBalance;
	}
	public String getCashLoaded() {
		return cashLoaded;
	}
	public void setCashLoaded(String cashLoaded) {
		this.cashLoaded = cashLoaded;
	}
	public String getTotal1() {
		return total1;
	}
	public void setTotal1(String total1) {
		this.total1 = total1;
	}
	public String getOurCard() {
		return ourCard;
	}
	public void setOurCard(String ourCard) {
		this.ourCard = ourCard;
	}
	public String getUncertainDispense() {
		return uncertainDispense;
	}
	public void setUncertainDispense(String uncertainDispense) {
		this.uncertainDispense = uncertainDispense;
	}
	public String getSuspect() {
		return suspect;
	}
	public void setSuspect(String suspect) {
		this.suspect = suspect;
	}
	public String getNfs() {
		return nfs;
	}
	public void setNfs(String nfs) {
		this.nfs = nfs;
	}
	public String getVisa() {
		return visa;
	}
	public void setVisa(String visa) {
		this.visa = visa;
	}
	public String getDf() {
		return df;
	}
	public void setDf(String df) {
		this.df = df;
	}
	public String getJcb() {
		return jcb;
	}
	public void setJcb(String jcb) {
		this.jcb = jcb;
	}
	public String getTotal3() {
		return total3;
	}
	public void setTotal3(String total3) {
		this.total3 = total3;
	}
	public String getCashDecrease() {
		return cashDecrease;
	}
	public void setCashDecrease(String cashDecrease) {
		this.cashDecrease = cashDecrease;
	}
	public String getArrivedBalance() {
		return arrivedBalance;
	}
	public void setArrivedBalance(String arrivedBalance) {
		this.arrivedBalance = arrivedBalance;
	}
	public String getAvailableBalance() {
		return availableBalance;
	}
	public void setAvailableBalance(String availableBalance) {
		this.availableBalance = availableBalance;
	}
	public String getOverageShortage() {
		return overageShortage;
	}
	public void setOverageShortage(String overageShortage) {
		this.overageShortage = overageShortage;
	}
	public String getGlDay() {
		return glDay;
	}
	public void setGlDay(String glDay) {
		this.glDay = glDay;
	}
	public String getDiff() {
		return diff;
	}
	public void setDiff(String diff) {
		this.diff = diff;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getGlCBR() {
		return glCBR;
	}
	public void setGlCBR(String glCBR) {
		this.glCBR = glCBR;
	}
}
