package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BQROCTIT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filename="";
	private String filedate="";
	private String mti="";
	private String itmProd="";
	private String txnType="";
	private String qrtg1val="";
	private String qrtg2val="";
	private String qrtg3val="";
	private String qrtg4val="";
	private String qrtg5val="";
	private String qrtg6val="";
	private String qrtg7val="";
	private String qrtg8val="";
	private String qrtg9val="";
	private String qrtg10val="";
	private String qrtg11val="";
	private String qrtg12val="";
	private String qrtg13val="";
	private String qrtg14val="";
	private String qrtg15val="";
	private String qrtg16val="";
	private String qrtg17val="";
	private String qrtg18val="";
	private String qrtg19val="";
	private String qrtg20val="";
	private String fromAcc="";
	private String toAcc="";
	private String actionCode="";
	private String respCode="";
	private String cardNum="";
	private String apprCode="";
	private String cbsRefNo="";
	private String npciRefNo="";
	private String txndate="";
	private String mcc="";
	private String cardAcceptorId="";
	private String terminalId="";
	private String cardAccepIdAddress="";
	private String acqId="";
	private String txnCurrCode="";
	private String amount="";
	private String cardholderbillccy="";
	private String cardholderbillingamount="";
	private String panentrymode="";
	private String pinentrycapability="";
	private String poscondcode="";
	private String acqcntrycode="";
	private String addamount="";
	private String rupayproduct="";
	private String cvdmatchresult="";
	private String cvdicvdmatchresult="";
	private String recurrpymtind="";
	private String eciind="";
	private String icsresultcd="";
	private String fraudscore="";
	private String emiamt="";
	private String aqrcauth="";
	private String txnid="";
	private String loyaltypt="";
	private String icssecondresultcode="";
	private String custmobno="";
	private String imagecode="";
	private String personalphase="";
	private String uidno="";
	private String carddatainputcapability="";
	private String cardholderauthcapability="";
	private String cardcapturecapability="";
	private String termoperenv="";
	private String cardholderpresentdata="";
	private String cardpresentdata="";
	private String carddatainputmode="";
	private String cardholderauthmode="";
	private String cardholderauthentity="";
	private String carddataoutcapability="";
	private String terminaldataoutcapability="";
	private String pincapturecapability="";
	private String zipcode="";
	private String advicereasoncode="";
	private String itpan="";
	private String intrauthntwrk="";
	private String otpind="";
	private String icstxnnid="";
	private String ntwrkdata="";
	private String servcode="";
	private String fdtrcc="";
	private String fdatr="";
	private String recondate="";
	private String receiveddate="";
	private String byWhom="";
	private String remarks="";
	private String oReconStatus="";
	private String dReconStatus="";
	private String oParammatch="";
	private String dParammatch="";
	private String originicid="";
	private String desticid="";
	private String key1="";
	private String key2="";
	private String key3="";
	private String switchstatus="";
	private String glstatus="";
	private String mplusstatus="";
	private String rupaystatus="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	private String txntime="";
	
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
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
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getItmProd() {
		return itmProd;
	}
	public void setItmProd(String itmProd) {
		this.itmProd = itmProd;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getQrtg1val() {
		return qrtg1val;
	}
	public void setQrtg1val(String qrtg1val) {
		this.qrtg1val = qrtg1val;
	}
	public String getQrtg2val() {
		return qrtg2val;
	}
	public void setQrtg2val(String qrtg2val) {
		this.qrtg2val = qrtg2val;
	}
	public String getQrtg3val() {
		return qrtg3val;
	}
	public void setQrtg3val(String qrtg3val) {
		this.qrtg3val = qrtg3val;
	}
	public String getQrtg4val() {
		return qrtg4val;
	}
	public void setQrtg4val(String qrtg4val) {
		this.qrtg4val = qrtg4val;
	}
	public String getQrtg5val() {
		return qrtg5val;
	}
	public void setQrtg5val(String qrtg5val) {
		this.qrtg5val = qrtg5val;
	}
	public String getQrtg6val() {
		return qrtg6val;
	}
	public void setQrtg6val(String qrtg6val) {
		this.qrtg6val = qrtg6val;
	}
	public String getQrtg7val() {
		return qrtg7val;
	}
	public void setQrtg7val(String qrtg7val) {
		this.qrtg7val = qrtg7val;
	}
	public String getQrtg8val() {
		return qrtg8val;
	}
	public void setQrtg8val(String qrtg8val) {
		this.qrtg8val = qrtg8val;
	}
	public String getQrtg9val() {
		return qrtg9val;
	}
	public void setQrtg9val(String qrtg9val) {
		this.qrtg9val = qrtg9val;
	}
	public String getQrtg10val() {
		return qrtg10val;
	}
	public void setQrtg10val(String qrtg10val) {
		this.qrtg10val = qrtg10val;
	}
	public String getQrtg11val() {
		return qrtg11val;
	}
	public void setQrtg11val(String qrtg11val) {
		this.qrtg11val = qrtg11val;
	}
	public String getQrtg12val() {
		return qrtg12val;
	}
	public void setQrtg12val(String qrtg12val) {
		this.qrtg12val = qrtg12val;
	}
	public String getQrtg13val() {
		return qrtg13val;
	}
	public void setQrtg13val(String qrtg13val) {
		this.qrtg13val = qrtg13val;
	}
	public String getQrtg14val() {
		return qrtg14val;
	}
	public void setQrtg14val(String qrtg14val) {
		this.qrtg14val = qrtg14val;
	}
	public String getQrtg15val() {
		return qrtg15val;
	}
	public void setQrtg15val(String qrtg15val) {
		this.qrtg15val = qrtg15val;
	}
	public String getQrtg16val() {
		return qrtg16val;
	}
	public void setQrtg16val(String qrtg16val) {
		this.qrtg16val = qrtg16val;
	}
	public String getQrtg17val() {
		return qrtg17val;
	}
	public void setQrtg17val(String qrtg17val) {
		this.qrtg17val = qrtg17val;
	}
	public String getQrtg18val() {
		return qrtg18val;
	}
	public void setQrtg18val(String qrtg18val) {
		this.qrtg18val = qrtg18val;
	}
	public String getQrtg19val() {
		return qrtg19val;
	}
	public void setQrtg19val(String qrtg19val) {
		this.qrtg19val = qrtg19val;
	}
	public String getQrtg20val() {
		return qrtg20val;
	}
	public void setQrtg20val(String qrtg20val) {
		this.qrtg20val = qrtg20val;
	}
	public String getFromAcc() {
		return fromAcc;
	}
	public void setFromAcc(String fromAcc) {
		this.fromAcc = fromAcc;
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
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getApprCode() {
		return apprCode;
	}
	public void setApprCode(String apprCode) {
		this.apprCode = apprCode;
	}
	public String getCbsRefNo() {
		return cbsRefNo;
	}
	public void setCbsRefNo(String cbsRefNo) {
		this.cbsRefNo = cbsRefNo;
	}
	public String getNpciRefNo() {
		return npciRefNo;
	}
	public void setNpciRefNo(String npciRefNo) {
		this.npciRefNo = npciRefNo;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getMcc() {
		return mcc;
	}
	public void setMcc(String mcc) {
		this.mcc = mcc;
	}
	public String getCardAcceptorId() {
		return cardAcceptorId;
	}
	public void setCardAcceptorId(String cardAcceptorId) {
		this.cardAcceptorId = cardAcceptorId;
	}
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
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
	public String getTxnCurrCode() {
		return txnCurrCode;
	}
	public void setTxnCurrCode(String txnCurrCode) {
		this.txnCurrCode = txnCurrCode;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getCardholderbillccy() {
		return cardholderbillccy;
	}
	public void setCardholderbillccy(String cardholderbillccy) {
		this.cardholderbillccy = cardholderbillccy;
	}
	public String getCardholderbillingamount() {
		return cardholderbillingamount;
	}
	public void setCardholderbillingamount(String cardholderbillingamount) {
		this.cardholderbillingamount = cardholderbillingamount;
	}
	public String getPanentrymode() {
		return panentrymode;
	}
	public void setPanentrymode(String panentrymode) {
		this.panentrymode = panentrymode;
	}
	public String getPinentrycapability() {
		return pinentrycapability;
	}
	public void setPinentrycapability(String pinentrycapability) {
		this.pinentrycapability = pinentrycapability;
	}
	public String getPoscondcode() {
		return poscondcode;
	}
	public void setPoscondcode(String poscondcode) {
		this.poscondcode = poscondcode;
	}
	public String getAcqcntrycode() {
		return acqcntrycode;
	}
	public void setAcqcntrycode(String acqcntrycode) {
		this.acqcntrycode = acqcntrycode;
	}
	public String getAddamount() {
		return addamount;
	}
	public void setAddamount(String addamount) {
		this.addamount = addamount;
	}
	public String getRupayproduct() {
		return rupayproduct;
	}
	public void setRupayproduct(String rupayproduct) {
		this.rupayproduct = rupayproduct;
	}
	public String getCvdmatchresult() {
		return cvdmatchresult;
	}
	public void setCvdmatchresult(String cvdmatchresult) {
		this.cvdmatchresult = cvdmatchresult;
	}
	public String getCvdicvdmatchresult() {
		return cvdicvdmatchresult;
	}
	public void setCvdicvdmatchresult(String cvdicvdmatchresult) {
		this.cvdicvdmatchresult = cvdicvdmatchresult;
	}
	public String getRecurrpymtind() {
		return recurrpymtind;
	}
	public void setRecurrpymtind(String recurrpymtind) {
		this.recurrpymtind = recurrpymtind;
	}
	public String getEciind() {
		return eciind;
	}
	public void setEciind(String eciind) {
		this.eciind = eciind;
	}
	public String getIcsresultcd() {
		return icsresultcd;
	}
	public void setIcsresultcd(String icsresultcd) {
		this.icsresultcd = icsresultcd;
	}
	public String getFraudscore() {
		return fraudscore;
	}
	public void setFraudscore(String fraudscore) {
		this.fraudscore = fraudscore;
	}
	public String getEmiamt() {
		return emiamt;
	}
	public void setEmiamt(String emiamt) {
		this.emiamt = emiamt;
	}
	public String getAqrcauth() {
		return aqrcauth;
	}
	public void setAqrcauth(String aqrcauth) {
		this.aqrcauth = aqrcauth;
	}
	public String getTxnid() {
		return txnid;
	}
	public void setTxnid(String txnid) {
		this.txnid = txnid;
	}
	public String getLoyaltypt() {
		return loyaltypt;
	}
	public void setLoyaltypt(String loyaltypt) {
		this.loyaltypt = loyaltypt;
	}
	public String getIcssecondresultcode() {
		return icssecondresultcode;
	}
	public void setIcssecondresultcode(String icssecondresultcode) {
		this.icssecondresultcode = icssecondresultcode;
	}
	public String getCustmobno() {
		return custmobno;
	}
	public void setCustmobno(String custmobno) {
		this.custmobno = custmobno;
	}
	public String getImagecode() {
		return imagecode;
	}
	public void setImagecode(String imagecode) {
		this.imagecode = imagecode;
	}
	public String getPersonalphase() {
		return personalphase;
	}
	public void setPersonalphase(String personalphase) {
		this.personalphase = personalphase;
	}
	public String getUidno() {
		return uidno;
	}
	public void setUidno(String uidno) {
		this.uidno = uidno;
	}
	public String getCarddatainputcapability() {
		return carddatainputcapability;
	}
	public void setCarddatainputcapability(String carddatainputcapability) {
		this.carddatainputcapability = carddatainputcapability;
	}
	public String getCardholderauthcapability() {
		return cardholderauthcapability;
	}
	public void setCardholderauthcapability(String cardholderauthcapability) {
		this.cardholderauthcapability = cardholderauthcapability;
	}
	public String getCardcapturecapability() {
		return cardcapturecapability;
	}
	public void setCardcapturecapability(String cardcapturecapability) {
		this.cardcapturecapability = cardcapturecapability;
	}
	public String getTermoperenv() {
		return termoperenv;
	}
	public void setTermoperenv(String termoperenv) {
		this.termoperenv = termoperenv;
	}
	public String getCardholderpresentdata() {
		return cardholderpresentdata;
	}
	public void setCardholderpresentdata(String cardholderpresentdata) {
		this.cardholderpresentdata = cardholderpresentdata;
	}
	public String getCardpresentdata() {
		return cardpresentdata;
	}
	public void setCardpresentdata(String cardpresentdata) {
		this.cardpresentdata = cardpresentdata;
	}
	public String getCarddatainputmode() {
		return carddatainputmode;
	}
	public void setCarddatainputmode(String carddatainputmode) {
		this.carddatainputmode = carddatainputmode;
	}
	public String getCardholderauthmode() {
		return cardholderauthmode;
	}
	public void setCardholderauthmode(String cardholderauthmode) {
		this.cardholderauthmode = cardholderauthmode;
	}
	public String getCardholderauthentity() {
		return cardholderauthentity;
	}
	public void setCardholderauthentity(String cardholderauthentity) {
		this.cardholderauthentity = cardholderauthentity;
	}
	public String getCarddataoutcapability() {
		return carddataoutcapability;
	}
	public void setCarddataoutcapability(String carddataoutcapability) {
		this.carddataoutcapability = carddataoutcapability;
	}
	public String getTerminaldataoutcapability() {
		return terminaldataoutcapability;
	}
	public void setTerminaldataoutcapability(String terminaldataoutcapability) {
		this.terminaldataoutcapability = terminaldataoutcapability;
	}
	public String getPincapturecapability() {
		return pincapturecapability;
	}
	public void setPincapturecapability(String pincapturecapability) {
		this.pincapturecapability = pincapturecapability;
	}
	public String getZipcode() {
		return zipcode;
	}
	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}
	public String getAdvicereasoncode() {
		return advicereasoncode;
	}
	public void setAdvicereasoncode(String advicereasoncode) {
		this.advicereasoncode = advicereasoncode;
	}
	public String getItpan() {
		return itpan;
	}
	public void setItpan(String itpan) {
		this.itpan = itpan;
	}
	public String getIntrauthntwrk() {
		return intrauthntwrk;
	}
	public void setIntrauthntwrk(String intrauthntwrk) {
		this.intrauthntwrk = intrauthntwrk;
	}
	public String getOtpind() {
		return otpind;
	}
	public void setOtpind(String otpind) {
		this.otpind = otpind;
	}
	public String getIcstxnnid() {
		return icstxnnid;
	}
	public void setIcstxnnid(String icstxnnid) {
		this.icstxnnid = icstxnnid;
	}
	public String getNtwrkdata() {
		return ntwrkdata;
	}
	public void setNtwrkdata(String ntwrkdata) {
		this.ntwrkdata = ntwrkdata;
	}
	public String getServcode() {
		return servcode;
	}
	public void setServcode(String servcode) {
		this.servcode = servcode;
	}
	public String getFdtrcc() {
		return fdtrcc;
	}
	public void setFdtrcc(String fdtrcc) {
		this.fdtrcc = fdtrcc;
	}
	public String getFdatr() {
		return fdatr;
	}
	public void setFdatr(String fdatr) {
		this.fdatr = fdatr;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getReceiveddate() {
		return receiveddate;
	}
	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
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
	public String getoParammatch() {
		return oParammatch;
	}
	public void setoParammatch(String oParammatch) {
		this.oParammatch = oParammatch;
	}
	public String getdParammatch() {
		return dParammatch;
	}
	public void setdParammatch(String dParammatch) {
		this.dParammatch = dParammatch;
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
	public String getKey1() {
		return key1;
	}
	public void setKey1(String key1) {
		this.key1 = key1;
	}
	public String getKey2() {
		return key2;
	}
	public void setKey2(String key2) {
		this.key2 = key2;
	}
	public String getKey3() {
		return key3;
	}
	public void setKey3(String key3) {
		this.key3 = key3;
	}
	public String getSwitchstatus() {
		return switchstatus;
	}
	public void setSwitchstatus(String switchstatus) {
		this.switchstatus = switchstatus;
	}
	public String getGlstatus() {
		return glstatus;
	}
	public void setGlstatus(String glstatus) {
		this.glstatus = glstatus;
	}
	public String getMplusstatus() {
		return mplusstatus;
	}
	public void setMplusstatus(String mplusstatus) {
		this.mplusstatus = mplusstatus;
	}
	public String getRupaystatus() {
		return rupaystatus;
	}
	public void setRupaystatus(String rupaystatus) {
		this.rupaystatus = rupaystatus;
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
