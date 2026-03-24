package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayfttrailerINT")
public class RupayFTTrailerINT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String iOrA="NA";
	private String mti="NA";
	private String funCd="NA";
	private String recNum="NA";
	private String unFlNm="NA";
	private String txnCnt="NA";
	private String rnTtlAmt="NA";
	private String filedate="NA";
	private String fileType="NA";
	private String filename="NA";
	private String msgSys="NA";
	private String byWhom="NA";
	private String remarks="NA";
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getFunCd() {
		return funCd;
	}
	public void setFunCd(String funCd) {
		this.funCd = funCd;
	}
	public String getRecNum() {
		return recNum;
	}
	public void setRecNum(String recNum) {
		this.recNum = recNum;
	}
	public String getUnFlNm() {
		return unFlNm;
	}
	public void setUnFlNm(String unFlNm) {
		this.unFlNm = unFlNm;
	}
	public String getTxnCnt() {
		return txnCnt;
	}
	public void setTxnCnt(String txnCnt) {
		this.txnCnt = txnCnt;
	}
	public String getRnTtlAmt() {
		return rnTtlAmt;
	}
	public void setRnTtlAmt(String rnTtlAmt) {
		this.rnTtlAmt = rnTtlAmt;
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
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getMsgSys() {
		return msgSys;
	}
	public void setMsgSys(String msgSys) {
		this.msgSys = msgSys;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}
