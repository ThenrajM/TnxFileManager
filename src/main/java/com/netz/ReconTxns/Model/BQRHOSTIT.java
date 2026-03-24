package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BQRHOSTIT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String filename="";
	private String filedate="";
	private String originalTxnDate="";
	private String txntime="";
	private String cbsTranId="";
	private String dc="";
	private String tranType="";
	private String externalTranId="";
	private String cbsRefNo="";
	private String npciRefNo="";
	private String amount="";
	private String merchantId="";
	private String cardNum="";
	private String debitAcc="";
	private String creditAcc="";
	private String entryType="";
	private String narration="";
	private String runningBal="";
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
	private String switchstatus="";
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
	public String getCbsTranId() {
		return cbsTranId;
	}
	public void setCbsTranId(String cbsTranId) {
		this.cbsTranId = cbsTranId;
	}
	public String getDc() {
		return dc;
	}
	public void setDc(String dc) {
		this.dc = dc;
	}
	public String getTranType() {
		return tranType;
	}
	public void setTranType(String tranType) {
		this.tranType = tranType;
	}
	public String getExternalTranId() {
		return externalTranId;
	}
	public void setExternalTranId(String externalTranId) {
		this.externalTranId = externalTranId;
	}
	public String getNpciRefNo() {
		return npciRefNo;
	}
	public void setNpciRefNo(String npciRefNo) {
		this.npciRefNo = npciRefNo;
	}
	public String getCbsRefNo() {
		return cbsRefNo;
	}
	public void setCbsRefNo(String cbsRefNo) {
		this.cbsRefNo = cbsRefNo;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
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
	public String getEntryType() {
		return entryType;
	}
	public void setEntryType(String entryType) {
		this.entryType = entryType;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getRunningBal() {
		return runningBal;
	}
	public void setRunningBal(String runningBal) {
		this.runningBal = runningBal;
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
	public String getSwitchstatus() {
		return switchstatus;
	}
	public void setSwitchstatus(String switchstatus) {
		this.switchstatus = switchstatus;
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
