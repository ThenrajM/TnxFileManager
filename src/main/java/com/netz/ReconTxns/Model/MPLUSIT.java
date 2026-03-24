package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity

public class MPLUSIT implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Column(name="KEYID")
	private String keyId="";
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String txnid;
	private String txndate;
	private String txntime;
	private String amount;
	private String defaultcurr="INR";
	private String stan;
	private String rrn;
	private String cardNum;
	private String entityId;
	private String instid="1";
	private String originicid="NA";
	private String desticid;
	private String txntype;
	private String recondate;
	private String receiveddate;
	private String extractedFrom;
	private int oUpdCount=0;
	private int dUpdCount=0;
	private String i_a;
	private String receivedFrm="";
	private String forwardTo="";
	private String remarks="";
	private String reconStage="";
	private String byWhom="";
	private String oReconStatus="";
	private String dReconStatus="";
	private String dParamMatch="";
	private String oParamMatch="";
	private String oReconday="";
	private String dReconday="";
    private String correction="";
    private String Maker="";
	private String Checker="";
	private String MDecDate="";
	private String CDecDate="";
	private String revisedDate="";
	private String settlementStatus="";
	private String settlementDate="";
	private String respCode="";
    private String revCode="";
    private String manualEntry="";
    private String originalTxnType="";
	private String originalRespCode="";
	private String originalRevCode="";
	private String narration="";
	private String atmRunningBal="";
	private String settlementRunningBal="";
	private String cassette="";
	private String aOrD="";
	private String cOrD="";
	private String cbsTranId="";
	private String originalTxnDate="";
	private String debitAcc="";
	private String creditAcc="";
	private String txnGroup="";
	private String cbsFileDate="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	private String sourceAmount="";
	private String destinationAmount="";
	private String sourceCurr="";
	private String destinationCurr="";
	private String dum6="";
	private String dum7="";
	private String dum8="";
	private String dum9="";
	private String dum10="";
	

	public String getDum6() {
		return dum6;
	}
	public void setDum6(String dum6) {
		this.dum6 = dum6;
	}
	public String getDum7() {
		return dum7;
	}
	public void setDum7(String dum7) {
		this.dum7 = dum7;
	}
	public String getDum8() {
		return dum8;
	}
	public void setDum8(String dum8) {
		this.dum8 = dum8;
	}
	public String getDum9() {
		return dum9;
	}
	public void setDum9(String dum9) {
		this.dum9 = dum9;
	}
	public String getDum10() {
		return dum10;
	}
	public void setDum10(String dum10) {
		this.dum10 = dum10;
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
	public String getcOrD() {
		return cOrD;
	}
	public void setcOrD(String cOrD) {
		this.cOrD = cOrD;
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
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getAtmRunningBal() {
		return atmRunningBal;
	}
	public void setAtmRunningBal(String atmRunningBal) {
		this.atmRunningBal = atmRunningBal;
	}
	public String getSettlementRunningBal() {
		return settlementRunningBal;
	}
	public void setSettlementRunningBal(String settlementRunningBal) {
		this.settlementRunningBal = settlementRunningBal;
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
	public String getManualEntry() {
		return manualEntry;
	}
	public void setManualEntry(String manualEntry) {
		this.manualEntry = manualEntry;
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
	public String getCbsTranId() {
		return cbsTranId;
	}
	public void setCbsTranId(String cbsTranId) {
		this.cbsTranId = cbsTranId;
	}
	public String getOriginalTxnDate() {
		return originalTxnDate;
	}
	public void setOriginalTxnDate(String originalTxnDate) {
		this.originalTxnDate = originalTxnDate;
	}
	public String getDebitAcc() {
		return debitAcc;
	}
	public void setDebitAcc(String debitAcc) {
		this.debitAcc = debitAcc;
	}
	public String getCreditAcc() {
		return creditAcc;
	}
	public void setCreditAcc(String creditAcc) {
		this.creditAcc = creditAcc;
	}
	public String getTxnGroup() {
		return txnGroup;
	}
	public void setTxnGroup(String txnGroup) {
		this.txnGroup = txnGroup;
	}
	public String getCbsFileDate() {
		return cbsFileDate;
	}
	public void setCbsFileDate(String cbsFileDate) {
		this.cbsFileDate = cbsFileDate;
	}
}