package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class CBCLAStat 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	private String cbid="";
	private String CRA="";
	@Column(name="DATE1")
	private String date="";
	private String time="";
	private String loadedAmt="";
	private String loadedATM="";
	private String keyID="";
	private String atmLoc="";
	
	public String getAtmLoc() {
		return atmLoc;
	}
	public void setAtmLoc(String atmLoc) {
		this.atmLoc = atmLoc;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCbid() {
		return cbid;
	}
	public void setCbid(String cbid) {
		this.cbid = cbid;
	}
	public String getCRA() {
		return CRA;
	}
	public void setCRA(String cRA) {
		CRA = cRA;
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
	public String getLoadedAmt() {
		return loadedAmt;
	}
	public void setLoadedAmt(String loadedAmt) {
		this.loadedAmt = loadedAmt;
	}
	public String getLoadedATM() {
		return loadedATM;
	}
	public void setLoadedATM(String loadedATM) {
		this.loadedATM = loadedATM;
	}
	public String getKeyID() {
		return keyID;
	}
	public void setKeyID(String keyID) {
		this.keyID = keyID;
	}
}
