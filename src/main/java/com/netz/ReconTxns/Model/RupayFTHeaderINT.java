package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayftheaderINT")
public class RupayFTHeaderINT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	private String iOrA="NA";
	private String mti="NA";
	private String funCd="NA";
	private String recNum="NA";
	private String dtTmFlGen="NA";
	private String memInstCd="NA";
	private String unFlNm="NA";
	private String dtSet="NA";
	private String prodCd="NA";
	private String setBIN="NA";
	private String flCatg="NA";
	private String verNum="NA";
	private String flRejInd="NA";
	private String flRejRsnCd="NA";
	private String filedate="NA";
	private String fileType="NA";
	private String filename="NA";
	private String msgSys="NA";
	private String byWhom="NA";
	private String remarks="NA";
	public void setSno(int sno) {
		this.sno = sno;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public void setFunCd(String funCd) {
		this.funCd = funCd;
	}
	public void setRecNum(String recNum) {
		this.recNum = recNum;
	}
	public void setDtTmFlGen(String dtTmFlGen) {
		this.dtTmFlGen = dtTmFlGen;
	}
	public void setMemInstCd(String memInstCd) {
		this.memInstCd = memInstCd;
	}
	public void setUnFlNm(String unFlNm) {
		this.unFlNm = unFlNm;
	}
	public void setDtSet(String dtSet) {
		this.dtSet = dtSet;
	}
	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}
	public void setSetBIN(String setBIN) {
		this.setBIN = setBIN;
	}
	public void setFlCatg(String flCatg) {
		this.flCatg = flCatg;
	}
	public void setVerNum(String verNum) {
		this.verNum = verNum;
	}
	public void setFlRejInd(String flRejInd) {
		this.flRejInd = flRejInd;
	}
	public void setFlRejRsnCd(String flRejRsnCd) {
		this.flRejRsnCd = flRejRsnCd;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public void setMsgSys(String msgSys) {
		this.msgSys = msgSys;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getSno() {
		return sno;
	}
	public String getiOrA() {
		return iOrA;
	}
	public String getMti() {
		return mti;
	}
	public String getFunCd() {
		return funCd;
	}
	public String getRecNum() {
		return recNum;
	}
	public String getDtTmFlGen() {
		return dtTmFlGen;
	}
	public String getMemInstCd() {
		return memInstCd;
	}
	public String getUnFlNm() {
		return unFlNm;
	}
	public String getDtSet() {
		return dtSet;
	}
	public String getProdCd() {
		return prodCd;
	}
	public String getSetBIN() {
		return setBIN;
	}
	public String getFlCatg() {
		return flCatg;
	}
	public String getVerNum() {
		return verNum;
	}
	public String getFlRejInd() {
		return flRejInd;
	}
	public String getFlRejRsnCd() {
		return flRejRsnCd;
	}
	public String getFiledate() {
		return filedate;
	}
	public String getFileType() {
		return fileType;
	}
	public String getFilename() {
		return filename;
	}
	public String getMsgSys() {
		return msgSys;
	}
	public String getByWhom() {
		return byWhom;
	}
	public String getRemarks() {
		return remarks;
	}
	
	
}
