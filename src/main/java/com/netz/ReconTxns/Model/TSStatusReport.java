package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class TSStatusReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String recondate="";
	private String txncycle="";
	private String disputeAmt="";
	private String dsrAmt="";
	private String ttumAmt="";
	private String slipsPassed="";
	private String entriesPending="";
	private String entriesAlreadyCredited="";
	private String netDiff="";
	private String narration="";
	private String prcrCreditCount="";
	private String prcrCreditAmt="";
	private String prcrDebitCount="";
	private String prcrDebitAmt="";
	private String byWhom="";
	private String remarks="";
	private String recondate2="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	private String dum6="";
	private String curRecDate="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getTxncycle() {
		return txncycle;
	}
	public void setTxncycle(String txncycle) {
		this.txncycle = txncycle;
	}
	public String getDisputeAmt() {
		return disputeAmt;
	}
	public void setDisputeAmt(String disputeAmt) {
		this.disputeAmt = disputeAmt;
	}
	public String getDsrAmt() {
		return dsrAmt;
	}
	public void setDsrAmt(String dsrAmt) {
		this.dsrAmt = dsrAmt;
	}
	public String getTtumAmt() {
		return ttumAmt;
	}
	public void setTtumAmt(String ttumAmt) {
		this.ttumAmt = ttumAmt;
	}
	public String getSlipsPassed() {
		return slipsPassed;
	}
	public void setSlipsPassed(String slipsPassed) {
		this.slipsPassed = slipsPassed;
	}
	public String getEntriesPending() {
		return entriesPending;
	}
	public void setEntriesPending(String entriesPending) {
		this.entriesPending = entriesPending;
	}
	public String getEntriesAlreadyCredited() {
		return entriesAlreadyCredited;
	}
	public void setEntriesAlreadyCredited(String entriesAlreadyCredited) {
		this.entriesAlreadyCredited = entriesAlreadyCredited;
	}
	public String getNetDiff() {
		return netDiff;
	}
	public void setNetDiff(String netDiff) {
		this.netDiff = netDiff;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getPrcrCreditCount() {
		return prcrCreditCount;
	}
	public void setPrcrCreditCount(String prcrCreditCount) {
		this.prcrCreditCount = prcrCreditCount;
	}
	public String getPrcrCreditAmt() {
		return prcrCreditAmt;
	}
	public void setPrcrCreditAmt(String prcrCreditAmt) {
		this.prcrCreditAmt = prcrCreditAmt;
	}
	public String getPrcrDebitCount() {
		return prcrDebitCount;
	}
	public void setPrcrDebitCount(String prcrDebitCount) {
		this.prcrDebitCount = prcrDebitCount;
	}
	public String getPrcrDebitAmt() {
		return prcrDebitAmt;
	}
	public void setPrcrDebitAmt(String prcrDebitAmt) {
		this.prcrDebitAmt = prcrDebitAmt;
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
	public String getRecondate2() {
		return recondate2;
	}
	public void setRecondate2(String recondate2) {
		this.recondate2 = recondate2;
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
	public String getDum6() {
		return dum6;
	}
	public void setDum6(String dum6) {
		this.dum6 = dum6;
	}
	public String getCurRecDate() {
		return curRecDate;
	}
	public void setCurRecDate(String curRecDate) {
		this.curRecDate = curRecDate;
	}
}
