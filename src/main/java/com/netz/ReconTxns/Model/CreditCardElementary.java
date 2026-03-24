package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="ccelementary")
public class CreditCardElementary
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int sno;
	private String cardnum="NA";
	private String cmsaccnum="NA";
	private String txnrefnum="NA";
	private String altrefnum="NA";
	private String txnamount="000000000000000";
	private String txncurr="NA";
	private String setlamt="000000000000000";
	private String originaltxndate="NA";
	private String setldate="NA";
	private String txncode="NA";
	private String txncode1="NA";
	private String txncode2="NA";
	private String txntype="NA";
	private String crdr="NA";
	private String txndesc="NA";
	private String mcc="NA";
	private String apprcode="NA";
	private String stmtdate="NA";
	private String duedate="NA";
	private String intdate="NA";
	private String chqno="NA";
	private String balance="000000000000000";
	private String gldesc="NA";
	private String drtxnamt="000000000000000";
	private String crtxnamt="000000000000000";
	private String drsetlamt="000000000000000";
	private String crsetlamt="000000000000000";
	private String txnkey="NA";
	private String txnkey2="NA";
	private String matchstat="UNMATCH";
	private String revstatus="NA";
	private String dupstatus="NA";
	private String txndate="NA";
	private String recondate="NA";
	private String receiveddate="NA";
	private String oreconstatus="0";
	private String dreconstatus="0";
	private String oparammatch="NA";
	private String dparammatch="NA";
	private String oreconday="NA";
	private String dreconday="NA";
	private String oupdcount="0";
	private String dupdcount="0";
	private String originicid="NA";
	private String desticid="NA";
	private String filename="NA";
	private String setldatejulian="NA";	
	private String icount="NA";
	private String totcount="NA";
	private String sori="NA";
	private String atosdesc="NA";
	private String recdfrom="NA";
	private String bywhom="NA";
	private String remarks="NA";
	private String bankid="NA";
	private String forcematchstatus="NA";
	private String fmdoneby="NA";
	private String fmdate="NA";
	private String fmkey="NA";
	private String fmchkdoneby="NA";
	private String fmchkdate="NA";
	private String fmchkkey="NA";
	private String fmremarks="NA";
	private String fmchkremarks="NA";
	
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCardnum() {
		return cardnum;
	}
	public void setCardnum(String cardnum) {
		this.cardnum = cardnum;
	}
	public String getCmsaccnum() {
		return cmsaccnum;
	}
	public void setCmsaccnum(String cmsaccnum) {
		this.cmsaccnum = cmsaccnum;
	}
	public String getTxnrefnum() {
		return txnrefnum;
	}
	public void setTxnrefnum(String txnrefnum) {
		this.txnrefnum = txnrefnum;
	}
	public String getAltrefnum() {
		return altrefnum;
	}
	public void setAltrefnum(String altrefnum) {
		this.altrefnum = altrefnum;
	}
	public String getTxnamount() {
		return txnamount;
	}
	public void setTxnamount(String txnamount) {
		this.txnamount = txnamount;
	}
	public String getTxncurr() {
		return txncurr;
	}
	public void setTxncurr(String txncurr) {
		this.txncurr = txncurr;
	}
	public String getSetlamt() {
		return setlamt;
	}
	public void setSetlamt(String setlamt) {
		this.setlamt = setlamt;
	}
	public String getOriginaltxndate() {
		return originaltxndate;
	}
	public void setOriginaltxndate(String originaltxndate) {
		this.originaltxndate = originaltxndate;
	}
	public String getSetldate() {
		return setldate;
	}
	public void setSetldate(String setldate) {
		this.setldate = setldate;
	}
	public String getTxncode() {
		return txncode;
	}
	public void setTxncode(String txncode) {
		this.txncode = txncode;
	}
	public String getTxncode1() {
		return txncode1;
	}
	public void setTxncode1(String txncode1) {
		this.txncode1 = txncode1;
	}
	public String getTxncode2() {
		return txncode2;
	}
	public void setTxncode2(String txncode2) {
		this.txncode2 = txncode2;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getCrdr() {
		return crdr;
	}
	public void setCrdr(String crdr) {
		this.crdr = crdr;
	}
	public String getTxndesc() {
		return txndesc;
	}
	public void setTxndesc(String txndesc) {
		this.txndesc = txndesc;
	}
	public String getMcc() {
		return mcc;
	}
	public void setMcc(String mcc) {
		this.mcc = mcc;
	}
	public String getApprcode() {
		return apprcode;
	}
	public void setApprcode(String apprcode) {
		this.apprcode = apprcode;
	}
	public String getStmtdate() {
		return stmtdate;
	}
	public void setStmtdate(String stmtdate) {
		this.stmtdate = stmtdate;
	}
	public String getDuedate() {
		return duedate;
	}
	public void setDuedate(String duedate) {
		this.duedate = duedate;
	}
	public String getIntdate() {
		return intdate;
	}
	public void setIntdate(String intdate) {
		this.intdate = intdate;
	}
	public String getChqno() {
		return chqno;
	}
	public void setChqno(String chqno) {
		this.chqno = chqno;
	}
	public String getBalance() {
		return balance;
	}
	public void setBalance(String balance) {
		this.balance = balance;
	}
	public String getGldesc() {
		return gldesc;
	}
	public void setGldesc(String gldesc) {
		this.gldesc = gldesc;
	}
	public String getDrtxnamt() {
		return drtxnamt;
	}
	public void setDrtxnamt(String drtxnamt) {
		this.drtxnamt = drtxnamt;
	}
	public String getCrtxnamt() {
		return crtxnamt;
	}
	public void setCrtxnamt(String crtxnamt) {
		this.crtxnamt = crtxnamt;
	}
	public String getDrsetlamt() {
		return drsetlamt;
	}
	public void setDrsetlamt(String drsetlamt) {
		this.drsetlamt = drsetlamt;
	}
	public String getCrsetlamt() {
		return crsetlamt;
	}
	public void setCrsetlamt(String crsetlamt) {
		this.crsetlamt = crsetlamt;
	}
	public String getTxnkey() {
		return txnkey;
	}
	public void setTxnkey(String txnkey) {
		this.txnkey = txnkey;
	}
	public String getTxnkey2() {
		return txnkey2;
	}
	public void setTxnkey2(String txnkey2) {
		this.txnkey2 = txnkey2;
	}
	public String getMatchstat() {
		return matchstat;
	}
	public void setMatchstat(String matchstat) {
		this.matchstat = matchstat;
	}
	public String getRevstatus() {
		return revstatus;
	}
	public void setRevstatus(String revstatus) {
		this.revstatus = revstatus;
	}
	public String getDupstatus() {
		return dupstatus;
	}
	public void setDupstatus(String dupstatus) {
		this.dupstatus = dupstatus;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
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
	public String getOreconstatus() {
		return oreconstatus;
	}
	public void setOreconstatus(String oreconstatus) {
		this.oreconstatus = oreconstatus;
	}
	public String getDreconstatus() {
		return dreconstatus;
	}
	public void setDreconstatus(String dreconstatus) {
		this.dreconstatus = dreconstatus;
	}
	public String getOparammatch() {
		return oparammatch;
	}
	public void setOparammatch(String oparammatch) {
		this.oparammatch = oparammatch;
	}
	public String getDparammatch() {
		return dparammatch;
	}
	public void setDparammatch(String dparammatch) {
		this.dparammatch = dparammatch;
	}
	public String getOreconday() {
		return oreconday;
	}
	public void setOreconday(String oreconday) {
		this.oreconday = oreconday;
	}
	public String getDreconday() {
		return dreconday;
	}
	public void setDreconday(String dreconday) {
		this.dreconday = dreconday;
	}
	public String getOupdcount() {
		return oupdcount;
	}
	public void setOupdcount(String oupdcount) {
		this.oupdcount = oupdcount;
	}
	public String getDupdcount() {
		return dupdcount;
	}
	public void setDupdcount(String dupdcount) {
		this.dupdcount = dupdcount;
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
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getSetldatejulian() {
		return setldatejulian;
	}
	public void setSetldatejulian(String setldatejulian) {
		this.setldatejulian = setldatejulian;
	}
	public String getIcount() {
		return icount;
	}
	public void setIcount(String icount) {
		this.icount = icount;
	}
	public String getTotcount() {
		return totcount;
	}
	public void setTotcount(String totcount) {
		this.totcount = totcount;
	}
	public String getSori() {
		return sori;
	}
	public void setSori(String sori) {
		this.sori = sori;
	}
	public String getAtosdesc() {
		return atosdesc;
	}
	public void setAtosdesc(String atosdesc) {
		this.atosdesc = atosdesc;
	}
	public String getRecdfrom() {
		return recdfrom;
	}
	public void setRecdfrom(String recdfrom) {
		this.recdfrom = recdfrom;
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
	public String getBankid() {
		return bankid;
	}
	public void setBankid(String bankid) {
		this.bankid = bankid;
	}
	public String getForcematchstatus() {
		return forcematchstatus;
	}
	public void setForcematchstatus(String forcematchstatus) {
		this.forcematchstatus = forcematchstatus;
	}
	public String getFmdoneby() {
		return fmdoneby;
	}
	public void setFmdoneby(String fmdoneby) {
		this.fmdoneby = fmdoneby;
	}
	public String getFmdate() {
		return fmdate;
	}
	public void setFmdate(String fmdate) {
		this.fmdate = fmdate;
	}
	public String getFmkey() {
		return fmkey;
	}
	public void setFmkey(String fmkey) {
		this.fmkey = fmkey;
	}
	public String getFmchkdoneby() {
		return fmchkdoneby;
	}
	public void setFmchkdoneby(String fmchkdoneby) {
		this.fmchkdoneby = fmchkdoneby;
	}
	public String getFmchkdate() {
		return fmchkdate;
	}
	public void setFmchkdate(String fmchkdate) {
		this.fmchkdate = fmchkdate;
	}
	public String getFmchkkey() {
		return fmchkkey;
	}
	public void setFmchkkey(String fmchkkey) {
		this.fmchkkey = fmchkkey;
	}
	public String getFmremarks() {
		return fmremarks;
	}
	public void setFmremarks(String fmremarks) {
		this.fmremarks = fmremarks;
	}
	public String getFmchkremarks() {
		return fmchkremarks;
	}
	public void setFmchkremarks(String fmchkremarks) {
		this.fmchkremarks = fmchkremarks;
	}
	
	public String toString(String splitter) 
	{
		return (Integer.toString(this.sno)+splitter+
		this.cardnum+splitter+
		this.cmsaccnum+splitter+
		this.txnrefnum+splitter+
		this.altrefnum+splitter+
		this.txnamount+splitter+
		this.txncurr+splitter+
		this.setlamt+splitter+
		this.originaltxndate+splitter+
		this.setldate+splitter+
		this.txncode+splitter+
		this.txncode1+splitter+
		this.txncode2+splitter+
		this.txntype+splitter+
		this.crdr+splitter+
		this.txndesc+splitter+
		this.mcc+splitter+
		this.apprcode+splitter+
		this.stmtdate+splitter+
		this.duedate+splitter+
		this.intdate+splitter+
		this.chqno+splitter+
		this.balance+splitter+
		this.gldesc+splitter+
		this.drtxnamt+splitter+
		this.crtxnamt+splitter+
		this.drsetlamt+splitter+
		this.crsetlamt+splitter+
		this.txnkey+splitter+
		this.txnkey2+splitter+
		this.matchstat+splitter+
		this.revstatus+splitter+
		this.dupstatus+splitter+
		this.txndate+splitter+
		this.recondate+splitter+
		this.receiveddate+splitter+
		this.oreconstatus+splitter+
		this.dreconstatus+splitter+
		this.oparammatch+splitter+
		this.dparammatch+splitter+
		this.oreconday+splitter+
		this.dreconday+splitter+
		this.oupdcount+splitter+
		this.dupdcount+splitter+
		this.originicid+splitter+
		this.desticid+splitter+
		this.filename+splitter+
		this.setldatejulian+splitter+
		this.icount+splitter+
		this.totcount+splitter+
		this.sori+splitter+
		this.atosdesc+splitter+
		this.bywhom+splitter+
		this.remarks+splitter+
		this.bankid+splitter+
		this.forcematchstatus+splitter+
		this.fmdoneby+splitter+
		this.fmdate+splitter+
		this.fmkey+splitter+
		this.fmchkdoneby+splitter+
		this.fmchkdate+splitter+
		this.fmchkkey+splitter+
		this.fmremarks+splitter+
		this.fmchkremarks);
	}
}
