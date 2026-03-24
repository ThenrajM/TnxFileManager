package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RUPAYFTRAWTRAILER_2")
public class RupayFTRawTrailer 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String byWhom="";
	private String filename="";
	private String filedate="";
	private String fileType="";
	private String msgSys="";
	private String iOrA="";
	private String remarks="";
	private String trailId="";
	private String numOfRec="";
	private String runTotalAmt="";
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public String getMsgSys() {
		return msgSys;
	}
	public void setMsgSys(String msgSys) {
		this.msgSys = msgSys;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getTrailId() {
		return trailId;
	}
	public void setTrailId(String trailId) {
		this.trailId = trailId;
	}
	public String getNumOfRec() {
		return numOfRec;
	}
	public void setNumOfRec(String numOfRec) {
		this.numOfRec = numOfRec;
	}
	public String getRunTotalAmt() {
		return runTotalAmt;
	}
	public void setRunTotalAmt(String runTotalAmt) {
		this.runTotalAmt = runTotalAmt;
	}
}
