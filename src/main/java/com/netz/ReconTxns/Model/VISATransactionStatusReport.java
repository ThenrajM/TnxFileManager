package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class VISATransactionStatusReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	@Column(name="UID1")
	private String uid;
	private String txndate;
	private String txntime;
	private String iOrA;
	private String creditAcc;
	private String debitAcc;
	private String pan;
	private String refNo;
	private String txnAmt;
	private String txnType;
	private String atmid;
	private String visaStatus;
	private String glStatus;
	private String glStatusRev;
	private String switchStatus;
	private String switchStatusRev;
	private String ejStatus;
	private String oReconStatus;
	private String dReconStatus;
	private String originicid;
	private String desticid;
	private String txnDateJulian;
	private String curRecDate;
	private String dReconStatus2;
	private String settlementCurrCode;
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getCreditAcc() {
		return creditAcc;
	}
	public void setCreditAcc(String creditAcc) {
		this.creditAcc = creditAcc;
	}
	public String getDebitAcc() {
		return debitAcc;
	}
	public void setDebitAcc(String debitAcc) {
		this.debitAcc = debitAcc;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getVisaStatus() {
		return visaStatus;
	}
	public void setVisaStatus(String visaStatus) {
		this.visaStatus = visaStatus;
	}
	public String getGlStatus() {
		return glStatus;
	}
	public void setGlStatus(String glStatus) {
		this.glStatus = glStatus;
	}
	public String getGlStatusRev() {
		return glStatusRev;
	}
	public void setGlStatusRev(String glStatusRev) {
		this.glStatusRev = glStatusRev;
	}
	public String getSwitchStatus() {
		return switchStatus;
	}
	public void setSwitchStatus(String switchStatus) {
		this.switchStatus = switchStatus;
	}
	public String getSwitchStatusRev() {
		return switchStatusRev;
	}
	public void setSwitchStatusRev(String switchStatusRev) {
		this.switchStatusRev = switchStatusRev;
	}
	public String getEjStatus() {
		return ejStatus;
	}
	public void setEjStatus(String ejStatus) {
		this.ejStatus = ejStatus;
	}
	public String getoReconStatus() {
		return oReconStatus;
	}
	public void setoReconStatus(String oReconStatus) {
		this.oReconStatus = oReconStatus;
	}
	public String getdReconStatus() {
		return dReconStatus;
	}
	public void setdReconStatus(String dReconStatus) {
		this.dReconStatus = dReconStatus;
	}
	public String getOriginicid() {
		return originicid;
	}
	public void setOriginicid(String originicid) {
		this.originicid = originicid;
	}
	public String getDesticid() {
		return desticid;
	}
	public void setDesticid(String desticid) {
		this.desticid = desticid;
	}
	public String getTxnDateJulian() {
		return txnDateJulian;
	}
	public void setTxnDateJulian(String txnDateJulian) {
		this.txnDateJulian = txnDateJulian;
	}
	public String getCurRecDate() {
		return curRecDate;
	}
	public void setCurRecDate(String curRecDate) {
		this.curRecDate = curRecDate;
	}
	public String getdReconStatus2() {
		return dReconStatus2;
	}
	public void setdReconStatus2(String dReconStatus2) {
		this.dReconStatus2 = dReconStatus2;
	}
	public String getSettlementCurrCode() {
		return settlementCurrCode;
	}
	public void setSettlementCurrCode(String settlementCurrCode) {
		this.settlementCurrCode = settlementCurrCode;
	}
}
