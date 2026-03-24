package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="nfssettlement")
public class nfssettlement 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno ;
	private String filedate="NA";
	private String txncycle="NA";
	private String issacq="NA";
	private String atmtype="NA";
	private String cardtype="NA";
	private String description="NA";
	private String txntype="NA";
	private String refno="NA";
	private String amttype="NA";
	private String acchead="NA";
	private String txncount="NA";
	private String txnstats="NA";
	private String cord="NA";
	private String amount="000000000000000";
	private String amtdebit="000000000000000";
	private String amtcredit="000000000000000";
	private String glname="NA";
	private String glnum="NA";
	private String filename="NA";
	private String bywhom="NA";
	private String remarks="NA";
	private String weekno="NA";
	private String qtrno="NA";
	
	public String getWeekno() {
		return weekno;
	}
	public void setWeekno(String weekno) {
		this.weekno = weekno;
	}
	public String getQtrno() {
		return qtrno;
	}
	public void setQtrno(String qtrno) {
		this.qtrno = qtrno;
	}
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getTxncycle() {
		return txncycle;
	}
	public void setTxncycle(String txncycle) {
		this.txncycle = txncycle;
	}
	public String getIssacq() {
		return issacq;
	}
	public void setIssacq(String issacq) {
		this.issacq = issacq;
	}
	public String getAtmtype() {
		return atmtype;
	}
	public void setAtmtype(String atmtype) {
		this.atmtype = atmtype;
	}
	public String getDescription() {
		return description;
	}
	public String getCardtype() {
		return cardtype;
	}
	public void setCardtype(String cardtype) {
		this.cardtype = cardtype;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getRefno() {
		return refno;
	}
	public void setRefno(String refno) {
		this.refno = refno;
	}
	public String getAmttype() {
		return amttype;
	}
	public void setAmttype(String amttype) {
		this.amttype = amttype;
	}
	public String getAcchead() {
		return acchead;
	}
	public void setAcchead(String acchead) {
		this.acchead = acchead;
	}
	public String getTxncount() {
		return txncount;
	}
	public void setTxncount(String txncount) {
		this.txncount = txncount;
	}
	public String getTxnstats() {
		return txnstats;
	}
	public void setTxnstats(String txnstats) {
		this.txnstats = txnstats;
	}
	public String getCord() {
		return cord;
	}
	public void setCord(String cord) {
		this.cord = cord;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAmtdebit() {
		return amtdebit;
	}
	public void setAmtdebit(String amtdebit) {
		this.amtdebit = amtdebit;
	}
	public String getAmtcredit() {
		return amtcredit;
	}
	public void setAmtcredit(String amtcredit) {
		this.amtcredit = amtcredit;
	}
	public String getGlname() {
		return glname;
	}
	public void setGlname(String glname) {
		this.glname = glname;
	}
	public String getGlnum() {
		return glnum;
	}
	public void setGlnum(String glnum) {
		this.glnum = glnum;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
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

	public String toString(String splitter)
	{
		return (Integer.toString(this.sno)+splitter+
		this.filedate+splitter+
		this.txncycle+splitter+
		this.issacq+splitter+
		this.atmtype+splitter+
		this.cardtype+splitter+
		this.description+splitter+
		this.txntype+splitter+
		this.refno+splitter+
		this.amttype+splitter+
		this.acchead+splitter+
		this.txncount+splitter+
		this.txnstats+splitter+
		this.cord+splitter+
		this.amount+splitter+
		this.amtdebit+splitter+
		this.amtcredit+splitter+
		this.glname+splitter+
		this.glnum+splitter+
		this.filename+splitter+
		this.bywhom+splitter+
		this.remarks+
		this.weekno+splitter+
		this.qtrno+splitter);
	}
}
