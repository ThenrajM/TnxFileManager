package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class TransactionStatusReport 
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
	private String accNo="";
	private String refNo="";
	private String txnAmt="";
	private String txnType="";
	private String txnGroup="";
	private String atmid="";
	private String tranId="";
	private String glBalance="";
	private String glStatus="";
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
	private String dispdate="NA";
	private String dispstatus="PENDING";
	private String desc1="NA";
	private String desc2="NA";
	private String desc3="NA";
	private String errdesc1="NA";
	private String errdesc2="NA";
	private String errdesc3="NA";
	private String narration1="NA";
	private String narration2="NA";
	private String narration3="NA";
	private String dum1="NA";
	private String dum2="NA";
	private String dum3="NA";
	private String dum4="NA";
	private String dum5="NA";
	
	
	public String getRevEntries() {
		return revEntries;
	}
	public void setRevEntries(String revEntries) {
		this.revEntries = revEntries;
	}
	public String getSwitchStatusRev() {
		return switchStatusRev;
	}
	public void setSwitchStatusRev(String switchStatusRev) {
		this.switchStatusRev = switchStatusRev;
	}
	public String getdReconStatus2() {
		return dReconStatus2;
	}
	public void setdReconStatus2(String dReconStatus2) {
		this.dReconStatus2 = dReconStatus2;
	}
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
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getAccNo() {
		return accNo;
	}
	public void setAccNo(String accNo) {
		this.accNo = accNo;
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

	public String getGlStatus() {
		return glStatus;
	}
	public void setGlStatus(String glStatus) {
		this.glStatus = glStatus;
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
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getSwRevEntries() {
		return swRevEntries;
	}
	public void setSwRevEntries(String swRevEntries) {
		this.swRevEntries = swRevEntries;
	}
	
	public String getDispdate() {
		return dispdate;
	}
	public void setDispdate(String dispdate) {
		this.dispdate = dispdate;
	}
	public String getDispstatus() {
		return dispstatus;
	}
	public void setDispstatus(String dispstatus) {
		this.dispstatus = dispstatus;
	}
	
	public String getDesc1() {
		return desc1;
	}
	public void setDesc1(String desc1) {
		this.desc1 = desc1;
	}
	public String getDesc2() {
		return desc2;
	}
	public void setDesc2(String desc2) {
		this.desc2 = desc2;
	}
	public String getDesc3() {
		return desc3;
	}
	public void setDesc3(String desc3) {
		this.desc3 = desc3;
	}
	public String getErrdesc1() {
		return errdesc1;
	}
	public void setErrdesc1(String errdesc1) {
		this.errdesc1 = errdesc1;
	}
	public String getErrdesc2() {
		return errdesc2;
	}
	public void setErrdesc2(String errdesc2) {
		this.errdesc2 = errdesc2;
	}
	public String getErrdesc3() {
		return errdesc3;
	}
	public void setErrdesc3(String errdesc3) {
		this.errdesc3 = errdesc3;
	}
	public String getNarration1() {
		return narration1;
	}
	public void setNarration1(String narration1) {
		this.narration1 = narration1;
	}
	public String getNarration2() {
		return narration2;
	}
	public void setNarration2(String narration2) {
		this.narration2 = narration2;
	}
	public String getNarration3() {
		return narration3;
	}
	public void setNarration3(String narration3) {
		this.narration3 = narration3;
	}
	public String getDum1() {
		return dum1;
	}
	public void setDum1(String dum1) {
		this.dum1 = dum1;
	}
	public String getDum2() {
		return dum2;
	}
	public void setDum2(String dum2) {
		this.dum2 = dum2;
	}
	public String getDum3() {
		return dum3;
	}
	public void setDum3(String dum3) {
		this.dum3 = dum3;
	}
	public String getDum4() {
		return dum4;
	}
	public void setDum4(String dum4) {
		this.dum4 = dum4;
	}
	public String getDum5() {
		return dum5;
	}
	public void setDum5(String dum5) {
		this.dum5 = dum5;
	}
	
}