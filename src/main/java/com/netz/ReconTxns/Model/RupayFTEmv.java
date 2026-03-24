package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupayFTEmv 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String filename="";
	private String filedate="";
	private String fileType="";
	private String msgSys="";
	private String remarks="";
	private String iOrA="";
	private String mti="";
	private String funCd="";
	private String recNum="";
	private String amtAuthorized="";
	private String amtOther="";
	private String appIdentfier="";
	private String aip="";
	private String atc="";
	private String appCrypto="";
	private String appUsageControl="";
	private String cid="";
	private String cvmResults="";
	private String dedicatedFileName="";
	private String ifdNum="";
	private String iad="";
	private String issAuthData="";
	private String issScriptTemp1="";
	private String issScriptTemp2="";
	private String termAppVerNum="";
	private String termCapability="";
	private String termCountryCode="";
	private String termType="";
	private String tvr="";
	private String txndate="";
	private String txntype="";
	private String txnCurrCode="";
	private String unpredictNum="";
	private String txnSeqNum="";
	private String pan="";
	private String panSeq="";
	private String txntime="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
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
	public String getAmtAuthorized() {
		return amtAuthorized;
	}
	public void setAmtAuthorized(String amtAuthorized) {
		this.amtAuthorized = amtAuthorized;
	}
	public String getAmtOther() {
		return amtOther;
	}
	public void setAmtOther(String amtOther) {
		this.amtOther = amtOther;
	}
	public String getAppIdentfier() {
		return appIdentfier;
	}
	public void setAppIdentfier(String appIdentfier) {
		this.appIdentfier = appIdentfier;
	}
	public String getAip() {
		return aip;
	}
	public void setAip(String aip) {
		this.aip = aip;
	}
	public String getAtc() {
		return atc;
	}
	public void setAtc(String atc) {
		this.atc = atc;
	}
	public String getAppCrypto() {
		return appCrypto;
	}
	public void setAppCrypto(String appCrypto) {
		this.appCrypto = appCrypto;
	}
	public String getAppUsageControl() {
		return appUsageControl;
	}
	public void setAppUsageControl(String appUsageControl) {
		this.appUsageControl = appUsageControl;
	}
	public String getCid() {
		return cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}
	public String getCvmResults() {
		return cvmResults;
	}
	public void setCvmResults(String cvmResults) {
		this.cvmResults = cvmResults;
	}
	public String getDedicatedFileName() {
		return dedicatedFileName;
	}
	public void setDedicatedFileName(String dedicatedFileName) {
		this.dedicatedFileName = dedicatedFileName;
	}
	public String getIfdNum() {
		return ifdNum;
	}
	public void setIfdNum(String ifdNum) {
		this.ifdNum = ifdNum;
	}
	public String getIad() {
		return iad;
	}
	public void setIad(String iad) {
		this.iad = iad;
	}
	public String getIssAuthData() {
		return issAuthData;
	}
	public void setIssAuthData(String issAuthData) {
		this.issAuthData = issAuthData;
	}
	public String getIssScriptTemp1() {
		return issScriptTemp1;
	}
	public void setIssScriptTemp1(String issScriptTemp1) {
		this.issScriptTemp1 = issScriptTemp1;
	}
	public String getIssScriptTemp2() {
		return issScriptTemp2;
	}
	public void setIssScriptTemp2(String issScriptTemp2) {
		this.issScriptTemp2 = issScriptTemp2;
	}
	public String getTermAppVerNum() {
		return termAppVerNum;
	}
	public void setTermAppVerNum(String termAppVerNum) {
		this.termAppVerNum = termAppVerNum;
	}
	public String getTermCapability() {
		return termCapability;
	}
	public void setTermCapability(String termCapability) {
		this.termCapability = termCapability;
	}
	public String getTermCountryCode() {
		return termCountryCode;
	}
	public void setTermCountryCode(String termCountryCode) {
		this.termCountryCode = termCountryCode;
	}
	public String getTermType() {
		return termType;
	}
	public void setTermType(String termType) {
		this.termType = termType;
	}
	public String getTvr() {
		return tvr;
	}
	public void setTvr(String tvr) {
		this.tvr = tvr;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getTxnCurrCode() {
		return txnCurrCode;
	}
	public void setTxnCurrCode(String txnCurrCode) {
		this.txnCurrCode = txnCurrCode;
	}
	public String getUnpredictNum() {
		return unpredictNum;
	}
	public void setUnpredictNum(String unpredictNum) {
		this.unpredictNum = unpredictNum;
	}
	public String getTxnSeqNum() {
		return txnSeqNum;
	}
	public void setTxnSeqNum(String txnSeqNum) {
		this.txnSeqNum = txnSeqNum;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getPanSeq() {
		return panSeq;
	}
	public void setPanSeq(String panSeq) {
		this.panSeq = panSeq;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
}