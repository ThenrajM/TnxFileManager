package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="nfsAcqFile")
public class NfsAcqFile 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String bankadjref;
	private String flag;
	private String shser;
	private String shcrd;
	private String shdat;
	private String adjamount;
	private String specifyothers;
	private String bywhom;
	private String filename;
	private String reason;
	private String remarks;
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getBankadjref() {
		return bankadjref;
	}
	public void setBankadjref(String bankadjref) {
		this.bankadjref = bankadjref;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public String getShser() {
		return shser;
	}
	public void setShser(String shser) {
		this.shser = shser;
	}
	public String getShcrd() {
		return shcrd;
	}
	public void setShcrd(String shcrd) {
		this.shcrd = shcrd;
	}
	public String getShdat() {
		return shdat;
	}
	public void setShdat(String shdat) {
		this.shdat = shdat;
	}
	public String getAdjamount() {
		return adjamount;
	}
	public void setAdjamount(String adjamount) {
		this.adjamount = adjamount;
	}
	public String getSpecifyothers() {
		return specifyothers;
	}
	public void setSpecifyothers(String specifyothers) {
		this.specifyothers = specifyothers;
	}
	public String getBywhom() {
		return bywhom;
	}
	public void setBywhom(String bywhom) {
		this.bywhom = bywhom;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
}
