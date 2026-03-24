package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity

public class ATMSwitchIT implements Serializable
{
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String amount = "000000000000000";
	private String byWhom = "NA";
	private String cardNum = "NA";
	private String dReconStatus = "0";
	private int dUpdCount = 0;
	private String defaultcurr = "NA";
	private String desticid = "NA";
	private String entityId = "NA";
	private String extractedFrom = "NA";
	private String forwardTo = "NA";
	private String i_a = "NA";
	private String instid = "NA";
	private String KEYID = "NA";
	private String oReconStatus = "0";
	private int oUpdCount = 0;
	private String originicid = "NA";
	private String receivedFrm = "NA";
	private String receiveddate = "NA";
	private String reconStage = "NA";
	private String recondate = "NA";
	private String remarks = "NA";
	private String rrn = "NA";
	private String stan = "NA";
	private String txndate = "NA";
	private String txnid = "NA";
	private String txntime = "NA";
	private String txntype = "NA";
	private String dParamMatch = "NA";
	private String oParamMatch = "NA";
	private String dReconday = "00000";
	private String oReconday = "00000";
	private String correction = "NA";
	private String CDecDate = "NA";
	private String Checker = "NA";
	private String MDecDate = "NA";
	private String Maker = "NA";
	private String revisedDate = "NA";
	private String fee = "NA";
	private String encPan = "NA";
	private String settlementStatus = "NA";
	private String settlementDate = "NA";
	private String respCode = "NA";
	private String revCode = "NA";
	private String originalTxnType = "NA";
	private String tSource = "NA";
	private String tDestination = "NA";
	private String pcode = "NA";
	private String originalRespCode = "NA";
	private String originalRevCode = "NA";
	private String cassette = "NA";
	private String aOrD = "NA";
	private String msgType = "NA";
	private String dReconStatus2 = "NA";
	private String dParamMatch2 = "NA";
	private String dReconday2 = "NA";
	private String dum1 = "NA";
	private String dum2 = "NA";
	private String dum3 = "NA";
	private String dum4 = "NA";
	private String dum5 = "NA";
	private String sourceAmount = "0";
	private String sourceCurr = "NA";
	private String destinationAmount = "0";
	private String destinationCurr = "NA";

	

	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getByWhom() {
		return byWhom;
	}

	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}

	public String getCardNum() {
		return cardNum;
	}

	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}

	public String getdReconStatus() {
		return dReconStatus;
	}

	public void setdReconStatus(String dReconStatus) {
		this.dReconStatus = dReconStatus;
	}

	public int getdUpdCount() {
		return dUpdCount;
	}

	public void setdUpdCount(int dUpdCount) {
		this.dUpdCount = dUpdCount;
	}

	public String getDefaultcurr() {
		return defaultcurr;
	}

	public void setDefaultcurr(String defaultcurr) {
		this.defaultcurr = defaultcurr;
	}

	public String getDesticid() {
		return desticid;
	}

	public void setDesticid(String desticid) {
		this.desticid = desticid;
	}

	public String getEntityId() {
		return entityId;
	}

	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}

	public String getExtractedFrom() {
		return extractedFrom;
	}

	public void setExtractedFrom(String extractedFrom) {
		this.extractedFrom = extractedFrom;
	}

	public String getForwardTo() {
		return forwardTo;
	}

	public void setForwardTo(String forwardTo) {
		this.forwardTo = forwardTo;
	}

	public String getI_a() {
		return i_a;
	}

	public void setI_a(String i_a) {
		this.i_a = i_a;
	}

	public String getInstid() {
		return instid;
	}

	public void setInstid(String instid) {
		this.instid = instid;
	}

	public String getKEYID() {
		return KEYID;
	}

	public void setKEYID(String kEYID) {
		KEYID = kEYID;
	}

	public String getoReconStatus() {
		return oReconStatus;
	}

	public void setoReconStatus(String oReconStatus) {
		this.oReconStatus = oReconStatus;
	}

	public int getoUpdCount() {
		return oUpdCount;
	}

	public void setoUpdCount(int oUpdCount) {
		this.oUpdCount = oUpdCount;
	}

	public String getOriginicid() {
		return originicid;
	}

	public void setOriginicid(String originicid) {
		this.originicid = originicid;
	}

	public String getReceivedFrm() {
		return receivedFrm;
	}

	public void setReceivedFrm(String receivedFrm) {
		this.receivedFrm = receivedFrm;
	}

	public String getReceiveddate() {
		return receiveddate;
	}

	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
	}

	public String getReconStage() {
		return reconStage;
	}

	public void setReconStage(String reconStage) {
		this.reconStage = reconStage;
	}

	public String getRecondate() {
		return recondate;
	}

	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getRrn() {
		return rrn;
	}

	public void setRrn(String rrn) {
		this.rrn = rrn;
	}

	public String getStan() {
		return stan;
	}

	public void setStan(String stan) {
		this.stan = stan;
	}

	public String getTxndate() {
		return txndate;
	}

	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}

	public String getTxnid() {
		return txnid;
	}

	public void setTxnid(String txnid) {
		this.txnid = txnid;
	}

	public String getTxntime() {
		return txntime;
	}

	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}

	public String getTxntype() {
		return txntype;
	}

	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}

	public String getdParamMatch() {
		return dParamMatch;
	}

	public void setdParamMatch(String dParamMatch) {
		this.dParamMatch = dParamMatch;
	}

	public String getoParamMatch() {
		return oParamMatch;
	}

	public void setoParamMatch(String oParamMatch) {
		this.oParamMatch = oParamMatch;
	}

	public String getdReconday() {
		return dReconday;
	}

	public void setdReconday(String dReconday) {
		this.dReconday = dReconday;
	}

	public String getoReconday() {
		return oReconday;
	}

	public void setoReconday(String oReconday) {
		this.oReconday = oReconday;
	}

	public String getCorrection() {
		return correction;
	}

	public void setCorrection(String correction) {
		this.correction = correction;
	}

	public String getCDecDate() {
		return CDecDate;
	}

	public void setCDecDate(String cDecDate) {
		CDecDate = cDecDate;
	}

	public String getChecker() {
		return Checker;
	}

	public void setChecker(String checker) {
		Checker = checker;
	}

	public String getMDecDate() {
		return MDecDate;
	}

	public void setMDecDate(String mDecDate) {
		MDecDate = mDecDate;
	}

	public String getMaker() {
		return Maker;
	}

	public void setMaker(String maker) {
		Maker = maker;
	}

	public String getRevisedDate() {
		return revisedDate;
	}

	public void setRevisedDate(String revisedDate) {
		this.revisedDate = revisedDate;
	}

	public String getFee() {
		return fee;
	}

	public void setFee(String fee) {
		this.fee = fee;
	}

	public String getEncPan() {
		return encPan;
	}

	public void setEncPan(String encPan) {
		this.encPan = encPan;
	}

	public String getSettlementStatus() {
		return settlementStatus;
	}

	public void setSettlementStatus(String settlementStatus) {
		this.settlementStatus = settlementStatus;
	}

	public String getSettlementDate() {
		return settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getRespCode() {
		return respCode;
	}

	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	public String getRevCode() {
		return revCode;
	}

	public void setRevCode(String revCode) {
		this.revCode = revCode;
	}

	public String getOriginalTxnType() {
		return originalTxnType;
	}

	public void setOriginalTxnType(String originalTxnType) {
		this.originalTxnType = originalTxnType;
	}

	public String gettSource() {
		return tSource;
	}

	public void settSource(String tSource) {
		this.tSource = tSource;
	}

	public String gettDestination() {
		return tDestination;
	}

	public void settDestination(String tDestination) {
		this.tDestination = tDestination;
	}

	public String getPcode() {
		return pcode;
	}

	public void setPcode(String pcode) {
		this.pcode = pcode;
	}

	public String getOriginalRespCode() {
		return originalRespCode;
	}

	public void setOriginalRespCode(String originalRespCode) {
		this.originalRespCode = originalRespCode;
	}

	public String getOriginalRevCode() {
		return originalRevCode;
	}

	public void setOriginalRevCode(String originalRevCode) {
		this.originalRevCode = originalRevCode;
	}

	public String getCassette() {
		return cassette;
	}

	public void setCassette(String cassette) {
		this.cassette = cassette;
	}

	public String getaOrD() {
		return aOrD;
	}

	public void setaOrD(String aOrD) {
		this.aOrD = aOrD;
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getdReconStatus2() {
		return dReconStatus2;
	}

	public void setdReconStatus2(String dReconStatus2) {
		this.dReconStatus2 = dReconStatus2;
	}

	public String getdParamMatch2() {
		return dParamMatch2;
	}

	public void setdParamMatch2(String dParamMatch2) {
		this.dParamMatch2 = dParamMatch2;
	}

	public String getdReconday2() {
		return dReconday2;
	}

	public void setdReconday2(String dReconday2) {
		this.dReconday2 = dReconday2;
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

	public String getSourceAmount() {
		return sourceAmount;
	}

	public void setSourceAmount(String sourceAmount) {
		this.sourceAmount = sourceAmount;
	}

	public String getSourceCurr() {
		return sourceCurr;
	}

	public void setSourceCurr(String sourceCurr) {
		this.sourceCurr = sourceCurr;
	}

	public String getDestinationAmount() {
		return destinationAmount;
	}

	public void setDestinationAmount(String destinationAmount) {
		this.destinationAmount = destinationAmount;
	}

	public String getDestinationCurr() {
		return destinationCurr;
	}

	public void setDestinationCurr(String destinationCurr) {
		this.destinationCurr = destinationCurr;
	}

	public String toString(String splitter)
	{
	  return (Integer.toString(this.sno)+splitter+
			  this.amount+splitter+
			  this.byWhom+splitter+
			  this.cardNum+splitter+
			  this.dReconStatus+splitter+
			  Integer.toString(this.dUpdCount)+splitter+
			  this.defaultcurr+splitter+
			  this.desticid+splitter+
			  this.entityId+splitter+
			  this.extractedFrom+splitter+
			  this.forwardTo+splitter+
			  this.i_a+splitter+
			  this.instid+splitter+
			  this.KEYID+splitter+
			  this.oReconStatus+splitter+
			  Integer.toString(this.oUpdCount)+splitter+
			  this.originicid+splitter+
			  this.receivedFrm+splitter+
			  this.receiveddate+splitter+
			  this.reconStage+splitter+
			  this.recondate+splitter+
			  this.remarks+splitter+
			  this.rrn+splitter+
			  this.stan+splitter+
			  this.txndate+splitter+
			  this.txnid+splitter+
			  this.txntime+splitter+
			  this.txntype+splitter+
			  this.dParamMatch+splitter+
			  this.oParamMatch+splitter+
			  this.dReconday+splitter+
			  this.oReconday+splitter+
			  this.correction+splitter+
			  this.CDecDate+splitter+
			  this.Checker+splitter+
			  this.MDecDate+splitter+
			  this.Maker+splitter+
			  this.revisedDate+splitter+
			  this.fee+splitter+
			  this.encPan+splitter+
			  this.settlementStatus+splitter+
			  this.settlementDate+splitter+
			  this.respCode+splitter+
			  this.revCode+splitter+
			  this.originalTxnType+splitter+
			  this.tSource+splitter+
			  this.tDestination+splitter+
			  this.pcode+splitter+
			  this.originalRespCode+splitter+
			  this.originalRevCode+splitter+
			  this.cassette+splitter+
			  this.aOrD+splitter+
			  this.msgType+splitter+
			  this.dReconStatus2+splitter+
			  this.dParamMatch2+splitter+
			  this.dReconday2+splitter+
			  this.dum1+splitter+
			  this.dum2+splitter+
			  this.dum3+splitter+
			  this.dum4+splitter+
			  this.dum5+splitter+
			  this.sourceAmount+splitter+
			  this.sourceCurr+splitter+
			  this.destinationAmount+splitter+
			  this.destinationCurr	  
			  );
	}
	
	
	
}