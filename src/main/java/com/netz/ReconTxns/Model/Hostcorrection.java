package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Hostcorrection implements Serializable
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
	private String forwardTo="S01";
	private String remarks="";
	private String reconStage="";
	private String byWhom="";
	private String oReconStatus="";
	private String dReconStatus="";
	private String oParamMatch="";
	private String dParamMatch="";
	private String oReconDay="";
	private String dReconDay="";
	private String correction="";
	private String approval="";
	private String Maker="";
	private String Checker="";
	private String MDecDate="";
	private String CDecDate="";
	private String revisedDate="";
	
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
	
	public String getApproval() {
		return approval;
	}
	public void setApproval(String approval) {
		this.approval = approval;
	}
	public String getCorrection() {
		return correction;
	}
	public void setCorrection(String correction) {
		this.correction = correction;
	}
	public String getoReconDay() {
		return oReconDay;
	}
	public void setoReconDay(String oReconDay) {
		this.oReconDay = oReconDay;
	}
	public String getdReconDay() {
		return dReconDay;
	}
	public void setdReconDay(String dReconDay) {
		this.dReconDay = dReconDay;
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
	public void setdReconStatus(String dReconStatus) 
	{
		this.dReconStatus = dReconStatus;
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
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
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
	
	public Hostcorrection(temphost ho)
	{
		this.sno=ho.getSno();
		this.keyId=ho.getKeyId();
		this.txnid=ho.getTxnid();
		this.txndate=ho.getTxndate();
		this.txntime=ho.getTxntime();
		this.amount=ho.getAmount();
		this.defaultcurr=ho.getDefaultcurr();
		this.stan=ho.getStan();
		this.rrn=ho.getRrn();
		this.cardNum=ho.getCardNum();
		this.entityId=ho.getEntityId();
		this.instid=ho.getInstid();
		this.originicid=ho.getOriginicid();
		this.desticid=ho.getDesticid();
		this.txntype=ho.getTxntype();
		this.recondate=ho.getRecondate();
		this.receiveddate=ho.getReceiveddate();
		this.extractedFrom=ho.getExtractedFrom();
		this.oUpdCount=ho.getoUpdCount();
		this.dUpdCount=ho.getdUpdCount();
		this.i_a=ho.getI_a();
		this.receivedFrm=ho.getReceivedFrm();
		this.forwardTo=ho.getForwardTo();
		this.remarks=ho.getRemarks();
		this.reconStage=ho.getReconStage();
		this.byWhom=ho.getByWhom();
		this.oReconStatus=ho.getoReconStatus();
		this.dReconStatus=ho.getdReconStatus();
		this.oParamMatch=ho.getoParamMatch();
		this.dParamMatch=ho.getdParamMatch();
		this.oReconDay=ho.getoReconDay();
		this.dReconDay=ho.getdReconDay();
		this.correction=ho.getCorrection();	
		this.approval=ho.getApproval();
		this.MDecDate=ho.getMDecDate();
		this.Maker=ho.getMaker();
	    this.CDecDate=ho.getCDecDate();
	    this.Checker=ho.getChecker();
	    this.revisedDate=ho.getRevisedDate();
	}
}
