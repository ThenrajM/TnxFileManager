package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BQRSWITCHIT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filename="";
	private String filedate="";
	private String originalTxnDate="";
	private String txntime="";
	private String externalTranId="";
	private String dc="";
	private String yapTxnRefNo="";
	private String merchantId="";
	private String merchantName="";
	private String cardNum="";
	private String txnCurrCode="";
	private String amount="";
	private String billamount="";
	private String txsource="";
	private String txstatus="";
	private String cbsRefNo="";
	private String npciRefNo="";
	private String stan="";
	private String actionCode="";
	private String respCode="";
	private String apprCode="";
	private String currValue="";
	private String issBin="";
	private String acqBin="";
	private String networkType="";
	private String pcode="";
	private String msgType="";
	private String location="";
	private String acctnum="";
	private String mcc="";
	private String acqId="";
	private String terminalId="";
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
	private String mplusstatus="";
	private String glstatus="";
	private String octstatus="";
	private String rupaystatus="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	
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
	public String getOriginalTxnDate() {
		return originalTxnDate;
	}
	public void setOriginalTxnDate(String originalTxnDate) {
		this.originalTxnDate = originalTxnDate;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getExternalTranId() {
		return externalTranId;
	}
	public void setExternalTranId(String externalTranId) {
		this.externalTranId = externalTranId;
	}
	public String getDc() {
		return dc;
	}
	public void setDc(String dc) {
		this.dc = dc;
	}
	public String getYapTxnRefNo() {
		return yapTxnRefNo;
	}
	public void setYapTxnRefNo(String yapTxnRefNo) {
		this.yapTxnRefNo = yapTxnRefNo;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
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
	public String getBillamount() {
		return billamount;
	}
	public void setBillamount(String billamount) {
		this.billamount = billamount;
	}
	public String getTxsource() {
		return txsource;
	}
	public void setTxsource(String txsource) {
		this.txsource = txsource;
	}
	public String getTxstatus() {
		return txstatus;
	}
	public void setTxstatus(String txstatus) {
		this.txstatus = txstatus;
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
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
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
	public String getApprCode() {
		return apprCode;
	}
	public void setApprCode(String apprCode) {
		this.apprCode = apprCode;
	}
	public String getCurrValue() {
		return currValue;
	}
	public void setCurrValue(String currValue) {
		this.currValue = currValue;
	}
	public String getIssBin() {
		return issBin;
	}
	public void setIssBin(String issBin) {
		this.issBin = issBin;
	}
	public String getAcqBin() {
		return acqBin;
	}
	public void setAcqBin(String acqBin) {
		this.acqBin = acqBin;
	}
	public String getNetworkType() {
		return networkType;
	}
	public void setNetworkType(String networkType) {
		this.networkType = networkType;
	}
	public String getPcode() {
		return pcode;
	}
	public void setPcode(String pcode) {
		this.pcode = pcode;
	}
	public String getMsgType() {
		return msgType;
	}
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAcctnum() {
		return acctnum;
	}
	public void setAcctnum(String acctnum) {
		this.acctnum = acctnum;
	}
	public String getMcc() {
		return mcc;
	}
	public void setMcc(String mcc) {
		this.mcc = mcc;
	}
	public String getAcqId() {
		return acqId;
	}
	public void setAcqId(String acqId) {
		this.acqId = acqId;
	}
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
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
	public String getMplusstatus() {
		return mplusstatus;
	}
	public void setMplusstatus(String mplusstatus) {
		this.mplusstatus = mplusstatus;
	}
	public String getGlstatus() {
		return glstatus;
	}
	public void setGlstatus(String glstatus) {
		this.glstatus = glstatus;
	}
	public String getOctstatus() {
		return octstatus;
	}
	public void setOctstatus(String octstatus) {
		this.octstatus = octstatus;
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
