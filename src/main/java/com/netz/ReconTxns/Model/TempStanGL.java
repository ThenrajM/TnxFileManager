package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class TempStanGL 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmid;
	
	@Column(name="12th")
	private String date12;
	
	@Column(name="13th")
	private String date13;
	
	@Column(name="14th")
	private String date14;
	
	@Column(name="15th")
	private String date15;
	
	@Column(name="16th")
	private String date16;
	
	@Column(name="17th")
	private String date17;
	
	@Column(name="18th")
	private String date18;
	
	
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
	public String getDate12() {
		return date12;
	}
	public void setDate12(String date12) {
		this.date12 = date12;
	}
	public String getDate13() {
		return date13;
	}
	public void setDate13(String date13) {
		this.date13 = date13;
	}
	public String getDate14() {
		return date14;
	}
	public void setDate14(String date14) {
		this.date14 = date14;
	}
	public String getDate15() {
		return date15;
	}
	public void setDate15(String date15) {
		this.date15 = date15;
	}
	public String getDate16() {
		return date16;
	}
	public void setDate16(String date16) {
		this.date16 = date16;
	}
	public String getDate17() {
		return date17;
	}
	public void setDate17(String date17) {
		this.date17 = date17;
	}
	public String getDate18() {
		return date18;
	}
	public void setDate18(String date18) {
		this.date18 = date18;
	}
}
