package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SwitchTransactionStatusReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	@Column(name="UID1")
	private String uid;
	private String txntime;
	private String txndate;
	private String iOrA;
	private String pan;
	private String refNo;
	private String txnAmt;
	private String txnType;
	private String atmid;
	private String switchStatus;
	private String switchStatusRev;
	private String glStatus;
	private String glStatusRev;
	private String icStatus;
	private String ejStatus;
	private String txnChannel;
	private String byWhom;
	private String remarks;
	private String oReconStatus;
	private String dReconStatus;
	private String originicid;
	private String desticid;
	private String txnDateJulian;
	private String curRecDate;
	private String dReconStatus2;
	private String revEntries;
	private String swRevEntries;
	private String creditacc;
	private String debitacc;
	private String rrn;
	private String accnum="";
	private String originalTxnType="";
	private String msgType="";
	private String reqAmt="";
	private String recAmt="";
	private String locationVal="";
	private String acqBin="";
	private String issBin="";
	private String networkVal="";
	private String pcode="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	  
	public String getCreditacc() {
		return creditacc;
	}
	public void setCreditacc(String creditacc) {
		this.creditacc = creditacc;
	}
	public String getDebitacc() {
		return debitacc;
	}
	public void setDebitacc(String debitacc) {
		this.debitacc = debitacc;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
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
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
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
	public String getIcStatus() {
		return icStatus;
	}
	public void setIcStatus(String icStatus) {
		this.icStatus = icStatus;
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
	public String getAccnum() {
		return accnum;
	}
	public void setAccnum(String accnum) {
		this.accnum = accnum;
	}
	public String getOriginalTxnType() {
		return originalTxnType;
	}
	public void setOriginalTxnType(String originalTxnType) {
		this.originalTxnType = originalTxnType;
	}
	public String getMsgType() {
		return msgType;
	}
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}
	public String getReqAmt() {
		return reqAmt;
	}
	public void setReqAmt(String reqAmt) {
		this.reqAmt = reqAmt;
	}
	public String getRecAmt() {
		return recAmt;
	}
	public void setRecAmt(String recAmt) {
		this.recAmt = recAmt;
	}
	public String getLocationVal() {
		return locationVal;
	}
	public void setLocationVal(String locationVal) {
		this.locationVal = locationVal;
	}
	public String getAcqBin() {
		return acqBin;
	}
	public void setAcqBin(String acqBin) {
		this.acqBin = acqBin;
	}
	public String getIssBin() {
		return issBin;
	}
	public void setIssBin(String issBin) {
		this.issBin = issBin;
	}
	public String getNetworkVal() {
		return networkVal;
	}
	public void setNetworkVal(String networkVal) {
		this.networkVal = networkVal;
	}
	public String getPcode() {
		return pcode;
	}
	public void setPcode(String pcode) {
		this.pcode = pcode;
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
