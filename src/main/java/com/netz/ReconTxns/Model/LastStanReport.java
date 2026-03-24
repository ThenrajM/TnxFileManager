package com.netz.ReconTxns.Model;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class LastStanReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmid="NA";
	private String location="NA";
	private String eodPerformance="NA";
	private String tDate="NA";
	private String tTime="NA";
	private String cashBefore="NA";
	private String cashLoad="NA";
	private String cashAfter="NA";
	private String lastStan="NA";
	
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
}
