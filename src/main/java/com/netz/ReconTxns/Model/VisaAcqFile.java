package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="visaAcqFile")
public class VisaAcqFile 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public int sno;
	@Column(name="DATE1")
	public String date;
	public String time;
	public String tcTcr;
	public String data;
	public String txnCount;
	public String amtCount;
	public String processorid;
	public String acqBin;
	public String done;
	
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
	public String getTcTcr() {
		return tcTcr;
	}
	public void setTcTcr(String tcTcr) {
		this.tcTcr = tcTcr;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getTxnCount() {
		return txnCount;
	}
	public void setTxnCount(String txnCount) {
		this.txnCount = txnCount;
	}
	public String getAmtCount() {
		return amtCount;
	}
	public void setAmtCount(String amtCount) {
		this.amtCount = amtCount;
	}
	public String getProcessorid() {
		return processorid;
	}
	public void setProcessorid(String processorid) {
		this.processorid = processorid;
	}
	public String getAcqBin() {
		return acqBin;
	}
	public void setAcqBin(String acqBin) {
		this.acqBin = acqBin;
	}
	public String getDone() {
		return done;
	}
	public void setDone(String done) {
		this.done = done;
	}
}
