package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class POSIT implements Serializable
{
	private static final long serialVersionUID = 1L;
	@Column(name="KEYID")
	private String keyId=""; 
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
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
	private String i_a;
	private String receivedFrm="";
	private String forwardTo="";
	private String remarks="";
	private String reconStage="";
	private String byWhom="";
	private int    oUpdCount=0;
	private int    dUpdCount=0;
	private String oReconStatus="";
	private String dReconStatus="";
	private String oParamMatch="";
	private String dParamMatch="";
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
    private String originalTxnType="";
    private String tSource="";
    private String tDestination="";
    private String pcode="";
	private String originalRespCode="";
	private String originalRevCode="";
	private String cassette="";
	private String aOrD="";
	private String msgType="";
	private String fee="";
	private String dReconStatus2="";
	private String dParamMatch2="";
	private String dReconday2="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	private String dum6="";
	private String dum7="";
	private String sourceAmount="";
	private String destinationAmount="";
	private String sourceCurr="";
	private String destinationCurr="";
	private String association="";
	private String merchantId="";
	private String merchantLoc="";
	private String originalTxnStatus="";
	private String stanNum="";
	private String apprOrDec="";
	private String terminalBatchNo="";
	private String cardType="";
	private String cardProduct="";
	private String plasticType="";
	private String msgReasonCode="";
	private String merchantName="";
	private String accountNo="";
	private String mdr="";
	private String serviceTax="";
	private String mdrServiceTax="";
	private String netAmt="";
	private String paidDate="";
	private String mdrType="";
	private String mdrPercent="";
	private String paymentType="";
	private String billingName="";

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
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getMdr() {
		return mdr;
	}
	public void setMdr(String mdr) {
		this.mdr = mdr;
	}
	public String getServiceTax() {
		return serviceTax;
	}
	public void setServiceTax(String serviceTax) {
		this.serviceTax = serviceTax;
	}
	public String getMdrServiceTax() {
		return mdrServiceTax;
	}
	public void setMdrServiceTax(String mdrServiceTax) {
		this.mdrServiceTax = mdrServiceTax;
	}
	public String getNetAmt() {
		return netAmt;
	}
	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
	}
	public String getPaidDate() {
		return paidDate;
	}
	public void setPaidDate(String paidDate) {
		this.paidDate = paidDate;
	}
	public String getMdrType() {
		return mdrType;
	}
	public void setMdrType(String mdrType) {
		this.mdrType = mdrType;
	}
	public String getMdrPercent() {
		return mdrPercent;
	}
	public void setMdrPercent(String mdrPercent) {
		this.mdrPercent = mdrPercent;
	}
	public String getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getBillingName() {
		return billingName;
	}
	public void setBillingName(String billingName) {
		this.billingName = billingName;
	}
	public String getAssociation() {
		return association;
	}
	public void setAssociation(String association) {
		this.association = association;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getMerchantLoc() {
		return merchantLoc;
	}
	public void setMerchantLoc(String merchantLoc) {
		this.merchantLoc = merchantLoc;
	}
	public String getOriginalTxnStatus() {
		return originalTxnStatus;
	}
	public void setOriginalTxnStatus(String originalTxnStatus) {
		this.originalTxnStatus = originalTxnStatus;
	}
	public String getStanNum() {
		return stanNum;
	}
	public void setStanNum(String stanNum) {
		this.stanNum = stanNum;
	}
	public String getApprOrDec() {
		return apprOrDec;
	}
	public void setApprOrDec(String apprOrDec) {
		this.apprOrDec = apprOrDec;
	}
	public String getTerminalBatchNo() {
		return terminalBatchNo;
	}
	public void setTerminalBatchNo(String terminalBatchNo) {
		this.terminalBatchNo = terminalBatchNo;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getCardProduct() {
		return cardProduct;
	}
	public void setCardProduct(String cardProduct) {
		this.cardProduct = cardProduct;
	}
	public String getPlasticType() {
		return plasticType;
	}
	public void setPlasticType(String plasticType) {
		this.plasticType = plasticType;
	}
	public String getMsgReasonCode() {
		return msgReasonCode;
	}
	public void setMsgReasonCode(String msgReasonCode) {
		this.msgReasonCode = msgReasonCode;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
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
	public String getFee() {
		return fee;
	}
	public void setFee(String fee) {
		this.fee = fee;
	}
	public String getMsgType() {
		return msgType;
	}
	public void setMsgType(String msgType) {
		this.msgType = msgType;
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
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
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
	public String getoParamMatch() {
		return oParamMatch;
	}
	public void setoParamMatch(String oParamMatch) {
		this.oParamMatch = oParamMatch;
	}
	public String getdParamMatch() {
		return dParamMatch;
	}
	public void setdParamMatch(String dParamMatch) {
		this.dParamMatch = dParamMatch;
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