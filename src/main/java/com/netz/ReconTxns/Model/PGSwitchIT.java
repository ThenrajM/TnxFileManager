package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="pgswitchit")
public class PGSwitchIT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String originaltxndate="";
	private String txntime="";
	private String txnamt="";
	private String accountnum="";
	private String pgrefno="";
	private String txnrefno="";
	private String cbsrefno="";
	private String txncategory="";
	private String cbsstatus="";
	private String networkstatus="";
	private String switchstatus="";
	private String recondate="";
	private String receiveddate="";
	private String filename="";
	private String bywhom="";
	private String remarks="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String txnkey1="";
	private String txnkey2="";
	private String cbsamount="";
	private String networkamount="";
	private String switchamount="";
	private String oreconstatus="";
	private String dreconstatus="";
	private String oreconday="";
	private String dreconday="";
	private String originicid="";
	private String desticid="";
	private String txndate="";
	private String txntype="";
	private String pgtype="";
	private String terminalid="";
	
	
	public String getTerminalid() {
		return terminalid;
	}
	public void setTerminalid(String terminalid) {
		this.terminalid = terminalid;
	}
	
	
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getPgtype() {
		return pgtype;
	}
	public void setPgtype(String pgtype) {
		this.pgtype = pgtype;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getOriginaltxndate() {
		return originaltxndate;
	}
	public void setOriginaltxndate(String originaltxndate) {
		this.originaltxndate = originaltxndate;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getTxnamt() {
		return txnamt;
	}
	public void setTxnamt(String txnamt) {
		this.txnamt = txnamt;
	}
	public String getAccountnum() {
		return accountnum;
	}
	public void setAccountnum(String accountnum) {
		this.accountnum = accountnum;
	}
	public String getPgrefno() {
		return pgrefno;
	}
	public void setPgrefno(String pgrefno) {
		this.pgrefno = pgrefno;
	}
	public String getTxnrefno() {
		return txnrefno;
	}
	public void setTxnrefno(String txnrefno) {
		this.txnrefno = txnrefno;
	}
	public String getCbsrefno() {
		return cbsrefno;
	}
	public void setCbsrefno(String cbsrefno) {
		this.cbsrefno = cbsrefno;
	}
	public String getTxncategory() {
		return txncategory;
	}
	public void setTxncategory(String txncategory) {
		this.txncategory = txncategory;
	}
	public String getCbsstatus() {
		return cbsstatus;
	}
	public void setCbsstatus(String cbsstatus) {
		this.cbsstatus = cbsstatus;
	}
	public String getNetworkstatus() {
		return networkstatus;
	}
	public void setNetworkstatus(String networkstatus) {
		this.networkstatus = networkstatus;
	}
	public String getSwitchstatus() {
		return switchstatus;
	}
	public void setSwitchstatus(String switchstatus) {
		this.switchstatus = switchstatus;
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
	public String getTxnkey1() {
		return txnkey1;
	}
	public void setTxnkey1(String txnkey1) {
		this.txnkey1 = txnkey1;
	}
	public String getTxnkey2() {
		return txnkey2;
	}
	public void setTxnkey2(String txnkey2) {
		this.txnkey2 = txnkey2;
	}
	public String getCbsamount() {
		return cbsamount;
	}
	public void setCbsamount(String cbsamount) {
		this.cbsamount = cbsamount;
	}
	public String getNetworkamount() {
		return networkamount;
	}
	public void setNetworkamount(String networkamount) {
		this.networkamount = networkamount;
	}
	public String getSwitchamount() {
		return switchamount;
	}
	public void setSwitchamount(String switchamount) {
		this.switchamount = switchamount;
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
	
}