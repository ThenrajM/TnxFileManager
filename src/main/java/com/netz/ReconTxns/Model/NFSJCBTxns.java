package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class NFSJCBTxns implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Column(name="KEYID")
	private String keyId="NA";
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String txnid="NA";
	private String txndate="NA";
	private String txntime="NA";
	private String amount="000000000000000";
	private String defaultcurr="INR";
	private String stan="NA";
	private String rrn="NA";
	private String cardNum="NA";
	private String entityId="NA";
	private String instid="1";
	private String originicid="NA";
	private String desticid="NA";
	private String txntype="NA";
	private String recondate="NA";
	private String receiveddate="NA";
	private String extractedFrom="NA";
	private int oUpdCount=0;
	private int dUpdCount=0;
	private String i_a="NA";
	private String receivedFrm="NA";
	private String forwardTo="NA";
	private String remarks="NA";
	private String reconStage="NA";
	private String byWhom="NA";
	private String oReconStatus="0";
	private String dReconStatus="0";
	private String dParamMatch="NA";
	private String oParamMatch="NA";
	private String oReconday="00000";
	private String dReconday="00000";
    private String correction="NA";
    private String Maker="NA";
	private String Checker="NA";
	private String MDecDate="NA";
	private String CDecDate="NANA";
	private String revisedDate="NA";
	private String settlementStatus="NA";
	private String settlementDate="NA";
	private String respCode="NA";
    private String revCode="NA";
    private String originalTxnType="NA";
	private String originalRespCode="NA";
	private String originalRevCode="NA";
	private String cassette="NA";
	private String aOrD="NA";
	private String acquirerId="NA";
	private String dum1="NA";
	private String dum2="NA";
	private String dum3="NA";
	private String dum4="NA";
	private String dum5="NA";
	private String sourceAmount="000000000000000";
	private String destinationAmount="000000000000000";
	private String sourceCurr="NA";
	private String destinationCurr="NA";
	private String fee="0";
	private String encPan="NA";
	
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
	public String getAcquirerId() {
		return acquirerId;
	}
	public void setAcquirerId(String acquirerId) {
		this.acquirerId = acquirerId;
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
	public String getOriginalTxnType() {
		return originalTxnType;
	}
	public void setOriginalTxnType(String originalTxnType) {
		this.originalTxnType = originalTxnType;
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
	
	public String getRevCode() {
		return revCode;
	}
	public void setRevCode(String revCode) {
		this.revCode = revCode;
	}
	
	public String getRespCode() {
		return respCode;
	}

	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	public String getMaker() {
		return Maker;
	}
	public void setMaker(String maker) {
		Maker = maker;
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
	public String getCDecDate() {
		return CDecDate;
	}
	public void setCDecDate(String cDecDate) {
		CDecDate = cDecDate;
	}
	public String getRevisedDate() {
		return revisedDate;
	}
	public void setRevisedDate(String revisedDate) {
		this.revisedDate = revisedDate;
	}
	
	public String getCorrection() {
		return correction;
	}
	public void setCorrection(String correction) {
		this.correction = correction;
	}
	public String getoReconday() {
		return oReconday;
	}
	public void setoReconday(String oReconday) {
		this.oReconday = oReconday;
	}
	public String getdReconday() {
		return dReconday;
	}
	public void setdReconday(String dReconday) {
		this.dReconday = dReconday;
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
	public String getKeyId() {
		return keyId;
	}
	
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getEntityId() {
		return entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}
	public String getInstid() {
		return instid;
	}
	public void setInstid(String instid) {
		this.instid = instid;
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
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTxnid() {
		return txnid;
	}
	public void setTxnid(String txnid) {
		this.txnid = txnid;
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
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getDefaultcurr() {
		return defaultcurr;
	}
	public void setDefaultcurr(String defaultcurr) {
		this.defaultcurr = defaultcurr;
	}
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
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
	public String getExtractedFrom() {
		return extractedFrom;
	}
	public void setExtractedFrom(String extractedFrom) {
		this.extractedFrom = extractedFrom;
	}
	public int getoUpdCount() {
		return oUpdCount;
	}
	public void setoUpdCount(int oUpdCount) {
		this.oUpdCount = oUpdCount;
	}
	public int getdUpdCount() {
		return dUpdCount;
	}
	public void setdUpdCount(int dUpdCount) {
		this.dUpdCount = dUpdCount;
	}
	public String getI_a() {
		return i_a;
	}
	public void setI_a(String i_a) {
		this.i_a = i_a;
	}
	public String getReceivedFrm() {
		return receivedFrm;
	}
	public void setReceivedFrm(String receivedFrm) {
		this.receivedFrm = receivedFrm;
	}
	public String getForwardTo() {
		return forwardTo;
	}
	public void setForwardTo(String forwardTo) {
		this.forwardTo = forwardTo;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getReconStage() {
		return reconStage;
	}
	public void setReconStage(String reconStage) {
		this.reconStage = reconStage;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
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
}