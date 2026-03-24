package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RUPAYFT86_1")
public class RupayFT86 
{

	@Id
	private String sno;
	private String byWhom="";
	private String filename="";
	private String filedate="";
	private String fileType="";
	private String msgSys="";
	private String remarks="";
	private String iOrA="";
	private String mti="";
	private String prodId="";
	private String txnType="";
	private String frmAcc="";
	private String toAcc="";
	private String actionCode="";
	private String respCode="";
	private String pan="";
	private String apprCode="";
	private String rrn="";
	private String txndate="";
	private String txntime="";
	private String mcc="";
	private String cardAccepId="";
	private String termId="";
	private String cardAccepIdAddress="";
	private String acqId="";
	private String txnCcy="";
	private String txnAmt="";
	private String cardHolderBillCcy="";
	private String cardHolderTxnAmt="";
	private String panEntryMode="";
	private String pinEntryCapability="";
	private String posCondCode="";
	private String acqCntryCode="";
	private String addAmount="";
	private String rupayProd="";
	private String cvd2MatchResult="";
	private String cvdIcvdMatchResult="";
	private String recurrPymtInd="";
	private String eciInd="";
	private String ics1ResultCd="";
	private String fraudScore="";
	private String emiAmt="";
	private String aqrcAuth="";
	private String txnId="";
	private String loyaltyPt="";
	private String ics2ResultCode="";
	private String custMobNo="";
	private String imageCode="";
	private String personalPhase="";
	private String uidNo="";
	private String cardDataInputCapability="";
	private String cardHolderAuthCapability="";
	private String cardCaptureCapability="";
	private String termOperEnv="";
	private String cardHolderPresentData="";
	private String cardPresentData="";
	private String cardDataInputMode="";
	private String cardHolderAuthMode="";
	private String cardHolderAuthEntity="";
	private String cardDataOPCapability="";
	private String terminalDataOpCapability="";
	private String pinCaptureCapability="";
	private String zipCode="";
	private String adviceReasonCode="";
	private String itPan="";
	private String intrAuthNW="";
	private String otpInd="";
	private String icsTxnnId="";
	private String nwData="";
	private String servCode="";
	private String ccyCdActTxnAmt="";
	private String ActTxnAmt="";
	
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
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getProdId() {
		return prodId;
	}
	public void setProdId(String prodId) {
		this.prodId = prodId;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getFrmAcc() {
		return frmAcc;
	}
	public void setFrmAcc(String frmAcc) {
		this.frmAcc = frmAcc;
	}
	public String getToAcc() {
		return toAcc;
	}
	public void setToAcc(String toAcc) {
		this.toAcc = toAcc;
	}
	public String getActionCode() {
		return actionCode;
	}
	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}
	public String getRespCode() {
		return respCode;
	}
	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getApprCode() {
		return apprCode;
	}
	public void setApprCode(String apprCode) {
		this.apprCode = apprCode;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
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
	public String getMcc() {
		return mcc;
	}
	public void setMcc(String mcc) {
		this.mcc = mcc;
	}
	public String getCardAccepId() {
		return cardAccepId;
	}
	public void setCardAccepId(String cardAccepId) {
		this.cardAccepId = cardAccepId;
	}
	public String getTermId() {
		return termId;
	}
	public void setTermId(String termId) {
		this.termId = termId;
	}
	public String getCardAccepIdAddress() {
		return cardAccepIdAddress;
	}
	public void setCardAccepIdAddress(String cardAccepIdAddress) {
		this.cardAccepIdAddress = cardAccepIdAddress;
	}
	public String getAcqId() {
		return acqId;
	}
	public void setAcqId(String acqId) {
		this.acqId = acqId;
	}
	public String getTxnCcy() {
		return txnCcy;
	}
	public void setTxnCcy(String txnCcy) {
		this.txnCcy = txnCcy;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getCardHolderBillCcy() {
		return cardHolderBillCcy;
	}
	public void setCardHolderBillCcy(String cardHolderBillCcy) {
		this.cardHolderBillCcy = cardHolderBillCcy;
	}
	public String getCardHolderTxnAmt() {
		return cardHolderTxnAmt;
	}
	public void setCardHolderTxnAmt(String cardHolderTxnAmt) {
		this.cardHolderTxnAmt = cardHolderTxnAmt;
	}
	public String getPanEntryMode() {
		return panEntryMode;
	}
	public void setPanEntryMode(String panEntryMode) {
		this.panEntryMode = panEntryMode;
	}
	public String getPinEntryCapability() {
		return pinEntryCapability;
	}
	public void setPinEntryCapability(String pinEntryCapability) {
		this.pinEntryCapability = pinEntryCapability;
	}
	public String getPosCondCode() {
		return posCondCode;
	}
	public void setPosCondCode(String posCondCode) {
		this.posCondCode = posCondCode;
	}
	public String getAcqCntryCode() {
		return acqCntryCode;
	}
	public void setAcqCntryCode(String acqCntryCode) {
		this.acqCntryCode = acqCntryCode;
	}
	public String getAddAmount() {
		return addAmount;
	}
	public void setAddAmount(String addAmount) {
		this.addAmount = addAmount;
	}
	public String getRupayProd() {
		return rupayProd;
	}
	public void setRupayProd(String rupayProd) {
		this.rupayProd = rupayProd;
	}
	public String getCvd2MatchResult() {
		return cvd2MatchResult;
	}
	public void setCvd2MatchResult(String cvd2MatchResult) {
		this.cvd2MatchResult = cvd2MatchResult;
	}
	public String getCvdIcvdMatchResult() {
		return cvdIcvdMatchResult;
	}
	public void setCvdIcvdMatchResult(String cvdIcvdMatchResult) {
		this.cvdIcvdMatchResult = cvdIcvdMatchResult;
	}
	public String getRecurrPymtInd() {
		return recurrPymtInd;
	}
	public void setRecurrPymtInd(String recurrPymtInd) {
		this.recurrPymtInd = recurrPymtInd;
	}
	public String getEciInd() {
		return eciInd;
	}
	public void setEciInd(String eciInd) {
		this.eciInd = eciInd;
	}
	public String getIcs1ResultCd() {
		return ics1ResultCd;
	}
	public void setIcs1ResultCd(String ics1ResultCd) {
		this.ics1ResultCd = ics1ResultCd;
	}
	public String getFraudScore() {
		return fraudScore;
	}
	public void setFraudScore(String fraudScore) {
		this.fraudScore = fraudScore;
	}
	public String getEmiAmt() {
		return emiAmt;
	}
	public void setEmiAmt(String emiAmt) {
		this.emiAmt = emiAmt;
	}
	public String getAqrcAuth() {
		return aqrcAuth;
	}
	public void setAqrcAuth(String aqrcAuth) {
		this.aqrcAuth = aqrcAuth;
	}
	public String getTxnId() {
		return txnId;
	}
	public void setTxnId(String txnId) {
		this.txnId = txnId;
	}
	public String getLoyaltyPt() {
		return loyaltyPt;
	}
	public void setLoyaltyPt(String loyaltyPt) {
		this.loyaltyPt = loyaltyPt;
	}
	public String getIcs2ResultCode() {
		return ics2ResultCode;
	}
	public void setIcs2ResultCode(String ics2ResultCode) {
		this.ics2ResultCode = ics2ResultCode;
	}
	public String getCustMobNo() {
		return custMobNo;
	}
	public void setCustMobNo(String custMobNo) {
		this.custMobNo = custMobNo;
	}
	public String getImageCode() {
		return imageCode;
	}
	public void setImageCode(String imageCode) {
		this.imageCode = imageCode;
	}
	public String getPersonalPhase() {
		return personalPhase;
	}
	public void setPersonalPhase(String personalPhase) {
		this.personalPhase = personalPhase;
	}
	public String getUidNo() {
		return uidNo;
	}
	public void setUidNo(String uidNo) {
		this.uidNo = uidNo;
	}
	public String getCardDataInputCapability() {
		return cardDataInputCapability;
	}
	public void setCardDataInputCapability(String cardDataInputCapability) {
		this.cardDataInputCapability = cardDataInputCapability;
	}
	public String getCardHolderAuthCapability() {
		return cardHolderAuthCapability;
	}
	public void setCardHolderAuthCapability(String cardHolderAuthCapability) {
		this.cardHolderAuthCapability = cardHolderAuthCapability;
	}
	public String getCardCaptureCapability() {
		return cardCaptureCapability;
	}
	public void setCardCaptureCapability(String cardCaptureCapability) {
		this.cardCaptureCapability = cardCaptureCapability;
	}
	public String getTermOperEnv() {
		return termOperEnv;
	}
	public void setTermOperEnv(String termOperEnv) {
		this.termOperEnv = termOperEnv;
	}
	public String getCardHolderPresentData() {
		return cardHolderPresentData;
	}
	public void setCardHolderPresentData(String cardHolderPresentData) {
		this.cardHolderPresentData = cardHolderPresentData;
	}
	public String getCardPresentData() {
		return cardPresentData;
	}
	public void setCardPresentData(String cardPresentData) {
		this.cardPresentData = cardPresentData;
	}
	public String getCardDataInputMode() {
		return cardDataInputMode;
	}
	public void setCardDataInputMode(String cardDataInputMode) {
		this.cardDataInputMode = cardDataInputMode;
	}
	public String getCardHolderAuthMode() {
		return cardHolderAuthMode;
	}
	public void setCardHolderAuthMode(String cardHolderAuthMode) {
		this.cardHolderAuthMode = cardHolderAuthMode;
	}
	public String getCardHolderAuthEntity() {
		return cardHolderAuthEntity;
	}
	public void setCardHolderAuthEntity(String cardHolderAuthEntity) {
		this.cardHolderAuthEntity = cardHolderAuthEntity;
	}
	public String getCardDataOPCapability() {
		return cardDataOPCapability;
	}
	public void setCardDataOPCapability(String cardDataOPCapability) {
		this.cardDataOPCapability = cardDataOPCapability;
	}
	public String getTerminalDataOpCapability() {
		return terminalDataOpCapability;
	}
	public void setTerminalDataOpCapability(String terminalDataOpCapability) {
		this.terminalDataOpCapability = terminalDataOpCapability;
	}
	public String getPinCaptureCapability() {
		return pinCaptureCapability;
	}
	public void setPinCaptureCapability(String pinCaptureCapability) {
		this.pinCaptureCapability = pinCaptureCapability;
	}
	public String getZipCode() {
		return zipCode;
	}
	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
	public String getAdviceReasonCode() {
		return adviceReasonCode;
	}
	public void setAdviceReasonCode(String adviceReasonCode) {
		this.adviceReasonCode = adviceReasonCode;
	}
	public String getItPan() {
		return itPan;
	}
	public void setItPan(String itPan) {
		this.itPan = itPan;
	}
	public String getIntrAuthNW() {
		return intrAuthNW;
	}
	public void setIntrAuthNW(String intrAuthNW) {
		this.intrAuthNW = intrAuthNW;
	}
	public String getOtpInd() {
		return otpInd;
	}
	public void setOtpInd(String otpInd) {
		this.otpInd = otpInd;
	}
	public String getIcsTxnnId() {
		return icsTxnnId;
	}
	public void setIcsTxnnId(String icsTxnnId) {
		this.icsTxnnId = icsTxnnId;
	}
	public String getNwData() {
		return nwData;
	}
	public void setNwData(String nwData) {
		this.nwData = nwData;
	}
	public String getServCode() {
		return servCode;
	}
	public void setServCode(String servCode) {
		this.servCode = servCode;
	}
	public String getCcyCdActTxnAmt() {
		return ccyCdActTxnAmt;
	}
	public void setCcyCdActTxnAmt(String ccyCdActTxnAmt) {
		this.ccyCdActTxnAmt = ccyCdActTxnAmt;
	}
	public String getActTxnAmt() {
		return ActTxnAmt;
	}
	public void setActTxnAmt(String actTxnAmt) {
		ActTxnAmt = actTxnAmt;
	}
}
