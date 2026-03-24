package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupaySwitch 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filename="";
	private String filedate="";
	private String bywhom="";
	private String remarks="";
	private String bankId="";
	private String association="";
	private String merchantId="";
	private String terminalId="";
	private String merchantLoc="";
	private String reqDate="";
	private String reqTime="";
	private String msgType="";
	private String pan="";
	private String postype="";
	private String respCode="";
	private String aOrD="";
	private String txnAmt="";
	private String authCode="";
	private String rrn="";
	private String stan="";
	private String terminalBatchNo="";
	private String txnStatus="";
	private String cardType="";
	private String cardProduct="";
	private String plasticType="";
	private String msgReasonCode="";
	private String txnCountryCode="";
	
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
	public String getBywhom() {
		return bywhom;
	}
	public void setBywhom(String bywhom) {
		this.bywhom = bywhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getBankId() {
		return bankId;
	}
	public void setBankId(String bankId) {
		this.bankId = bankId;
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
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}
	public String getMerchantLoc() {
		return merchantLoc;
	}
	public void setMerchantLoc(String merchantLoc) {
		this.merchantLoc = merchantLoc;
	}
	public String getReqDate() {
		return reqDate;
	}
	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}
	public String getReqTime() {
		return reqTime;
	}
	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}
	public String getMsgType() {
		return msgType;
	}
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getPostype() {
		return postype;
	}
	public void setPostype(String postype) {
		this.postype = postype;
	}
	public String getRespCode() {
		return respCode;
	}
	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}
	public String getaOrD() {
		return aOrD;
	}
	public void setaOrD(String aOrD) {
		this.aOrD = aOrD;
	}
	public String getTxnAmt() {
		return txnAmt;
	}
	public void setTxnAmt(String txnAmt) {
		this.txnAmt = txnAmt;
	}
	public String getAuthCode() {
		return authCode;
	}
	public void setAuthCode(String authCode) {
		this.authCode = authCode;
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
	public String getTerminalBatchNo() {
		return terminalBatchNo;
	}
	public void setTerminalBatchNo(String terminalBatchNo) {
		this.terminalBatchNo = terminalBatchNo;
	}
	public String getTxnStatus() {
		return txnStatus;
	}
	public void setTxnStatus(String txnStatus) {
		this.txnStatus = txnStatus;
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
	public String getTxnCountryCode() {
		return txnCountryCode;
	}
	public void setTxnCountryCode(String txnCountryCode) {
		this.txnCountryCode = txnCountryCode;
	}
}
