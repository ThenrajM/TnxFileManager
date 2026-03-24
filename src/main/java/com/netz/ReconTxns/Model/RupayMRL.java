package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupayMRL 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filename="";
	private String filedate="";
	private String bywhom="";
	private String remarks="";
	private String settlementDate="";
	private String merchantName="";
	private String branchName="";
	private String stateName="";
	private String merchantId="";
	private String terminalId="";
	private String branchCode="";
	private String accNum="";
	private String txnamt="";
	private String mdrAmt="";
	private String mdrTax="";
	private String totalMdrAmt="";
	private String netAmt="";
	private String authCode="";
	private String cardNum="";
	private String txndate="";
	private String txntime="";
	private String paidDate="";
	private String rrn="";
	private String mdrType="";
	private String mdrRate="";
	private String cardType="";
	private String network="";
	private String cardVariant="";
	private String domOrInt="";
	
	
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
	public String getSettlementDate() {
		return settlementDate;
	}
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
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
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public String getAccNum() {
		return accNum;
	}
	public void setAccNum(String accNum) {
		this.accNum = accNum;
	}
	public String getTxnamt() {
		return txnamt;
	}
	public void setTxnamt(String txnamt) {
		this.txnamt = txnamt;
	}
	public String getMdrAmt() {
		return mdrAmt;
	}
	public void setMdrAmt(String mdrAmt) {
		this.mdrAmt = mdrAmt;
	}
	public String getMdrTax() {
		return mdrTax;
	}
	public void setMdrTax(String mdrTax) {
		this.mdrTax = mdrTax;
	}
	public String getTotalMdrAmt() {
		return totalMdrAmt;
	}
	public void setTotalMdrAmt(String totalMdrAmt) {
		this.totalMdrAmt = totalMdrAmt;
	}
	public String getNetAmt() {
		return netAmt;
	}
	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
	}
	public String getAuthCode() {
		return authCode;
	}
	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getPaidDate() {
		return paidDate;
	}
	public void setPaidDate(String paidDate) {
		this.paidDate = paidDate;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getMdrType() {
		return mdrType;
	}
	public void setMdrType(String mdrType) {
		this.mdrType = mdrType;
	}
	public String getMdrRate() {
		return mdrRate;
	}
	public void setMdrRate(String mdrRate) {
		this.mdrRate = mdrRate;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getNetwork() {
		return network;
	}
	public void setNetwork(String network) {
		this.network = network;
	}
	public String getCardVariant() {
		return cardVariant;
	}
	public void setCardVariant(String cardVariant) {
		this.cardVariant = cardVariant;
	}
	public String getDomOrInt() {
		return domOrInt;
	}
	public void setDomOrInt(String domOrInt) {
		this.domOrInt = domOrInt;
	}
}
