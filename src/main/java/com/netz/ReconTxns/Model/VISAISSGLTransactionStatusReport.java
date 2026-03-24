package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class VISAISSGLTransactionStatusReport 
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
	private String dum1;
	private String dum2;
	private String msgType;
	private String actionTaken;
	private String actionDate;
	private String actionBy;
	private String txnStatus;
	private String hostRev;
	private String uctime;
	private String isskey;
	
	private String sourceAmount="";
	private String destinationAmount="";
	private String sourceCurr="";
	private String destinationCurr="";
	private String arn="";
	private String mcc="";
	private String merchantName="";
	private String merchantCity="";
	private String merchantCountryCode="";
	private String merchantZipCode="";
	private String merchantState="";
	private String postermcap="";
	private String posentrymode="";
	private String reimbursementAttr="";
	private String specialCondInd="";
	private String settlementFlag="";
	private String chargebackReasonCode="";
	private String centralProcDate="";
	
	
	
	public String getSourceAmount() {
		return sourceAmount;
	}
	public void setSourceAmount(String sourceAmount) {
		this.sourceAmount = sourceAmount;
	}
	public String getDestinationAmount() {
		return destinationAmount;
	}
	public void setDestinationAmount(String destinationAmount) {
		this.destinationAmount = destinationAmount;
	}
	public String getSourceCurr() {
		return sourceCurr;
	}
	public void setSourceCurr(String sourceCurr) {
		this.sourceCurr = sourceCurr;
	}
	public String getDestinationCurr() {
		return destinationCurr;
	}
	public void setDestinationCurr(String destinationCurr) {
		this.destinationCurr = destinationCurr;
	}
	public String getArn() {
		return arn;
	}
	public void setArn(String arn) {
		this.arn = arn;
	}
	public String getMcc() {
		return mcc;
	}
	public void setMcc(String mcc) {
		this.mcc = mcc;
	}
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getMerchantCity() {
		return merchantCity;
	}
	public void setMerchantCity(String merchantCity) {
		this.merchantCity = merchantCity;
	}
	public String getMerchantCountryCode() {
		return merchantCountryCode;
	}
	public void setMerchantCountryCode(String merchantCountryCode) {
		this.merchantCountryCode = merchantCountryCode;
	}
	public String getMerchantZipCode() {
		return merchantZipCode;
	}
	public void setMerchantZipCode(String merchantZipCode) {
		this.merchantZipCode = merchantZipCode;
	}
	public String getMerchantState() {
		return merchantState;
	}
	public void setMerchantState(String merchantState) {
		this.merchantState = merchantState;
	}
	public String getPostermcap() {
		return postermcap;
	}
	public void setPostermcap(String postermcap) {
		this.postermcap = postermcap;
	}
	public String getPosentrymode() {
		return posentrymode;
	}
	public void setPosentrymode(String posentrymode) {
		this.posentrymode = posentrymode;
	}
	public String getReimbursementAttr() {
		return reimbursementAttr;
	}
	public void setReimbursementAttr(String reimbursementAttr) {
		this.reimbursementAttr = reimbursementAttr;
	}
	public String getSpecialCondInd() {
		return specialCondInd;
	}
	public void setSpecialCondInd(String specialCondInd) {
		this.specialCondInd = specialCondInd;
	}
	public String getSettlementFlag() {
		return settlementFlag;
	}
	public void setSettlementFlag(String settlementFlag) {
		this.settlementFlag = settlementFlag;
	}
	public String getChargebackReasonCode() {
		return chargebackReasonCode;
	}
	public void setChargebackReasonCode(String chargebackReasonCode) {
		this.chargebackReasonCode = chargebackReasonCode;
	}
	public String getCentralProcDate() {
		return centralProcDate;
	}
	public void setCentralProcDate(String centralProcDate) {
		this.centralProcDate = centralProcDate;
	}
	public String getTxnStatus() {
		return txnStatus;
	}
	public void setTxnStatus(String txnStatus) {
		this.txnStatus = txnStatus;
	}
	public String getHostRev() {
		return hostRev;
	}
	public void setHostRev(String hostRev) {
		this.hostRev = hostRev;
	}
	public String getUctime() {
		return uctime;
	}
	public void setUctime(String uctime) {
		this.uctime = uctime;
	}
	public String getIsskey() {
		return isskey;
	}
	public void setIsskey(String isskey) {
		this.isskey = isskey;
	}
	public String getActionBy() {
		return actionBy;
	}
	public void setActionBy(String actionBy) {
		this.actionBy = actionBy;
	}
	public String getActionTaken() {
		return actionTaken;
	}
	public void setActionTaken(String actionTaken) {
		this.actionTaken = actionTaken;
	}
	public String getActionDate() {
		return actionDate;
	}
	public void setActionDate(String actionDate) {
		this.actionDate = actionDate;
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
	public String getMsgType() {
		return msgType;
	}
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}
}
