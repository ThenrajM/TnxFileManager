package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PENDINGTXNISS")
public class PENDINGTXNISS 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String cardNum        = "NA";
	private String accNum         = "NA";
	private String txndate        = "NA";
	private String txntime        = "NA";
	private String channaltype    = "NA";
	private String stan           = "NA";
	private String entityId       = "NA";
	private String cbstranId      = "NA";
	private String merchantType   = "NA";
	private String settlementDate = "NA";
	private String settlementStatus= "PENDING";
	private String coreTxnAmount  = "000000000000000";
	private String swfee          = "0";
	private String swtxnAmt       = "000000000000000";
	private String destinationAmt = "000000000000000";
	private String reconstatus    = "UNMATCH";
	private String hoststatus     = "NA";
	private String switchstatus   = "NA";
	private String receiveddate   = "NA";
	private String recondate      = "NA";
	private String reconday       = "00000";
	private String remarks        = "NA";
	private String originicid     = "NA";
	private String desticid       = "NA";
	private String dum2 = "NA";
	private String dum3 = "NA";
	private String dum4 = "NA";
	private String dum5 = "NA";
	private String dum6 = "NA";
	private String dum7 = "NA";
	private String dum8 = "NA";
	private String dum9 = "NA";
	private String dum10 = "NA";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getAccNum() {
		return accNum;
	}
	public void setAccNum(String accNum) {
		this.accNum = accNum;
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
	public String getChannaltype() {
		return channaltype;
	}
	public void setChannaltype(String channaltype) {
		this.channaltype = channaltype;
	}
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
	}
	public String getEntityId() {
		return entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}
	public String getCbstranId() {
		return cbstranId;
	}
	public void setCbstranId(String cbstranId) {
		this.cbstranId = cbstranId;
	}
	public String getMerchantType() {
		return merchantType;
	}
	public void setMerchantType(String merchantType) {
		this.merchantType = merchantType;
	}
	public String getSettlementDate() {
		return settlementDate;
	}
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}
	public String getSettlementStatus() {
		return settlementStatus;
	}
	public void setSettlementStatus(String settlementStatus) {
		this.settlementStatus = settlementStatus;
	}
	public String getCoreTxnAmount() {
		return coreTxnAmount;
	}
	public void setCoreTxnAmount(String coreTxnAmount) {
		this.coreTxnAmount = coreTxnAmount;
	}
	public String getSwfee() {
		return swfee;
	}
	public void setSwfee(String swfee) {
		this.swfee = swfee;
	}
	public String getSwtxnAmt() {
		return swtxnAmt;
	}
	public void setSwtxnAmt(String swtxnAmt) {
		this.swtxnAmt = swtxnAmt;
	}
	public String getDestinationAmt() {
		return destinationAmt;
	}
	public void setDestinationAmt(String destinationAmt) {
		this.destinationAmt = destinationAmt;
	}
	public String getReconstatus() {
		return reconstatus;
	}
	public void setReconstatus(String reconstatus) {
		this.reconstatus = reconstatus;
	}
	public String getHoststatus() {
		return hoststatus;
	}
	public void setHoststatus(String hoststatus) {
		this.hoststatus = hoststatus;
	}
	public String getSwitchstatus() {
		return switchstatus;
	}
	public void setSwitchstatus(String switchstatus) {
		this.switchstatus = switchstatus;
	}
	public String getReceiveddate() {
		return receiveddate;
	}
	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getReconday() {
		return reconday;
	}
	public void setReconday(String reconday) {
		this.reconday = reconday;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	
}