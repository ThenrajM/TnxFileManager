package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RUPAYFTRAWHEADER_2")
public class RupayFTRawHeader 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String byWhom="";
	private String filename="";
	private String filedate="";
	private String fileType="";
	private String msgSys="";
	private String remarks="";
	private String iOrA="";
	private String headId="";
	private String fileDtTm="";
	private String settleDate="";
	private String participantId="";
	private String fileCat="";
	private String verNum="";
	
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
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getHeadId() {
		return headId;
	}
	public void setHeadId(String headId) {
		this.headId = headId;
	}
	public String getFileDtTm() {
		return fileDtTm;
	}
	public void setFileDtTm(String fileDtTm) {
		this.fileDtTm = fileDtTm;
	}
	public String getSettleDate() {
		return settleDate;
	}
	public void setSettleDate(String settleDate) {
		this.settleDate = settleDate;
	}
	public String getParticipantId() {
		return participantId;
	}
	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}
	public String getFileCat() {
		return fileCat;
	}
	public void setFileCat(String fileCat) {
		this.fileCat = fileCat;
	}
	public String getVerNum() {
		return verNum;
	}
	public void setVerNum(String verNum) {
		this.verNum = verNum;
	}
}
