package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AtmCasIncr 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmId;
	@Column(name="DATE1")
	private String date;
	private String time;
	private String cas1Inc;
	private String cas2Inc;
	private String cas3Inc;
	private String cas4Inc;
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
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
	public String getCas1Inc() {
		return cas1Inc;
	}
	public void setCas1Inc(String cas1Inc) {
		this.cas1Inc = cas1Inc;
	}
	public String getCas2Inc() {
		return cas2Inc;
	}
	public void setCas2Inc(String cas2Inc) {
		this.cas2Inc = cas2Inc;
	}
	public String getCas3Inc() {
		return cas3Inc;
	}
	public void setCas3Inc(String cas3Inc) {
		this.cas3Inc = cas3Inc;
	}
	public String getCas4Inc() {
		return cas4Inc;
	}
	public void setCas4Inc(String cas4Inc) {
		this.cas4Inc = cas4Inc;
	}	
}
