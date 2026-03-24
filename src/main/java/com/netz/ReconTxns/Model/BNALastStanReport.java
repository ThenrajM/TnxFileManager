package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNALastStanReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmid;
	private String location;
	private String accNum;
	private String activityType;
	private String eodPerformance;
	private String tDate;
	private String tTime;
	private String cashBefore;
	private String cashLoad;
	private String cashAfter;
	private String branchCash;
	private String lastStan;
	private String lastStanDate;
	private String currStan;
	
	public String getAccNum() {
		return accNum;
	}
	public void setAccNum(String accNum) {
		this.accNum = accNum;
	}
	public String getActivityType() {
		return activityType;
	}
	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
	public String getBranchCash() {
		return branchCash;
	}
	public void setBranchCash(String branchCash) {
		this.branchCash = branchCash;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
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
	public String getEodPerformance() {
		return eodPerformance;
	}
	public void setEodPerformance(String eodPerformance) {
		this.eodPerformance = eodPerformance;
	}
	public String gettDate() {
		return tDate;
	}
	public void settDate(String tDate) {
		this.tDate = tDate;
	}
	public String gettTime() {
		return tTime;
	}
	public void settTime(String tTime) {
		this.tTime = tTime;
	}
	public String getCashBefore() {
		return cashBefore;
	}
	public void setCashBefore(String cashBefore) {
		this.cashBefore = cashBefore;
	}
	public String getCashLoad() {
		return cashLoad;
	}
	public void setCashLoad(String cashLoad) {
		this.cashLoad = cashLoad;
	}
	public String getCashAfter() {
		return cashAfter;
	}
	public void setCashAfter(String cashAfter) {
		this.cashAfter = cashAfter;
	}
	public String getLastStan() {
		return lastStan;
	}
	public void setLastStan(String lastStan) {
		this.lastStan = lastStan;
	}
	public String getLastStanDate() {
		return lastStanDate;
	}
	public void setLastStanDate(String lastStanDate) {
		this.lastStanDate = lastStanDate;
	}
	public String getCurrStan() {
		return currStan;
	}
	public void setCurrStan(String currStan) {
		this.currStan = currStan;
	}
}
