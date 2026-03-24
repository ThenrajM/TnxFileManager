package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNATransactionStatusReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	@Column(name="UID1")
	private String uid="";
	private String txndate="";
	private String txntime="";
	private String iOrA="";
	private String pan="";
	private String creditAcc="";
	private String debitAcc="";
	private String refNo="";
	private String txnAmt="";
	private String txnType="";
	private String txnGroup="";
	private String atmid="";
	private String tranId="";
	private String glBalance="";
	private String icStatus="";
	private String switchStatus="";
	private String switchStatusRev="";
	private String ejStatus="";
	private String txnChannel="";
	private String byWhom="";
	private String remarks="";
	private String oReconStatus="";
	private String dReconStatus="";
	private String originicid="";
	private String desticid="";
	private String ejReceivedStatus="";
	private String lastStan="";
	private String currStan="";
	private String txnDateJulian="";
	private String curRecDate="";
	private String dReconStatus2="";
	private String revEntries="";
	private String swRevEntries="";
	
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
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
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
	public String getTxnGroup() {
		return txnGroup;
	}
	public void setTxnGroup(String txnGroup) {
		this.txnGroup = txnGroup;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getTranId() {
		return tranId;
	}
	public void setTranId(String tranId) {
		this.tranId = tranId;
	}
	public String getGlBalance() {
		return glBalance;
	}
	public void setGlBalance(String glBalance) {
		this.glBalance = glBalance;
	}
	public String getIcStatus() {
		return icStatus;
	}
	public void setIcStatus(String icStatus) {
		this.icStatus = icStatus;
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
	public String getTxnChannel() {
		return txnChannel;
	}
	public void setTxnChannel(String txnChannel) {
		this.txnChannel = txnChannel;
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
	public String getEjReceivedStatus() {
		return ejReceivedStatus;
	}
	public void setEjReceivedStatus(String ejReceivedStatus) {
		this.ejReceivedStatus = ejReceivedStatus;
	}
	public String getLastStan() {
		return lastStan;
	}
	public void setLastStan(String lastStan) {
		this.lastStan = lastStan;
	}
	public String getCurrStan() {
		return currStan;
	}
	public void setCurrStan(String currStan) {
		this.currStan = currStan;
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
	public String getRevEntries() {
		return revEntries;
	}
	public void setRevEntries(String revEntries) {
		this.revEntries = revEntries;
	}
	public String getSwRevEntries() {
		return swRevEntries;
	}
	public void setSwRevEntries(String swRevEntries) {
		this.swRevEntries = swRevEntries;
	}
}
