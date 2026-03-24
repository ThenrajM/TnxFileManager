package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AtmEJData {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String  TDATE;
	private String  TTIME;
	private String  ATMNUMBER;
	private String  BRANCH;
	private String  TXNID;
	private String  RESPCODE;
	private String  CARDNUM;
	private String  AUTHCODE;
	private String  ACCTNUM="******************";
	private String  AMOUNT="0";
	private String  CURRENCY;
	private String  REFNUM;
	private int  	AVLBAL;
	private String  AVCURRENCY;
	private String  TXNTYPE;
	private String  FROMACC;
	private String  TSTATUS;
	private String  BANK;
	private String  reconday;
	private String  filename;
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTDATE() {
		return TDATE;
	}
	public void setTDATE(String tDATE) {
		TDATE = tDATE;
	}
	public String getTTIME() {
		return TTIME;
	}
	public void setTTIME(String tTIME) {
		TTIME = tTIME;
	}
	public String getATMNUMBER() {
		return ATMNUMBER;
	}
	public void setATMNUMBER(String aTMNUMBER) {
		ATMNUMBER = aTMNUMBER;
	}
	public String getBRANCH() {
		return BRANCH;
	}
	public void setBRANCH(String bRANCH) {
		BRANCH = bRANCH;
	}
	public String getTXNID() {
		return TXNID;
	}
	public void setTXNID(String tXNID) {
		TXNID = tXNID;
	}
	public String getRESPCODE() {
		return RESPCODE;
	}
	public void setRESPCODE(String rESPCODE) {
		RESPCODE = rESPCODE;
	}
	public String getCARDNUM() {
		return CARDNUM;
	}
	public void setCARDNUM(String cARDNUM) {
		CARDNUM = cARDNUM;
	}
	public String getAUTHCODE() {
		return AUTHCODE;
	}
	public void setAUTHCODE(String aUTHCODE) {
		AUTHCODE = aUTHCODE;
	}
	public String getACCTNUM() {
		return ACCTNUM;
	}
	public void setACCTNUM(String aCCTNUM) {
		ACCTNUM = aCCTNUM;
	}
	
	public String getAMOUNT() {
		return AMOUNT;
	}
	public void setAMOUNT(String aMOUNT) {
		AMOUNT = aMOUNT;
	}
	public String getCURRENCY() {
		return CURRENCY;
	}
	public void setCURRENCY(String cURRENCY) {
		CURRENCY = cURRENCY;
	}
	public String getREFNUM() {
		return REFNUM;
	}
	public void setREFNUM(String rEFNUM) {
		REFNUM = rEFNUM;
	}
	public int getAVLBAL() {
		return AVLBAL;
	}
	public void setAVLBAL(int aVLBAL) {
		AVLBAL = aVLBAL;
	}
	public String getAVCURRENCY() {
		return AVCURRENCY;
	}
	public void setAVCURRENCY(String aVCURRENCY) {
		AVCURRENCY = aVCURRENCY;
	}
	public String getTXNTYPE() {
		return TXNTYPE;
	}
	public void setTXNTYPE(String tXNTYPE) {
		TXNTYPE = tXNTYPE;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getReconday() {
		return reconday;
	}
	public void setReconday(String reconday) {
		this.reconday = reconday;
	}
	public String getBANK() {
		return BANK;
	}
	public void setBANK(String bANK) {
		BANK = bANK;
	}
	public String getTSTATUS() {
		return TSTATUS;
	}
	public void setTSTATUS(String tSTATUS) {
		TSTATUS = tSTATUS;
	}
	public String getFROMACC() {
		return FROMACC;
	}
	public void setFROMACC(String fROMACC) {
		FROMACC = fROMACC;
	} 
	
}