package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupayTxnDateAcqRecon 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String txndate="";
	private String smstxncount="";
	private String smstxnamount="";
	private String smssettleamount="";
	private String smsdiffamount="";
	private String dmstxncount="";
	private String dmstxnamount="";
	private String dmssettleamount="";
	private String dmsdiffamount="";
	private String idmstxncount="";
	private String idmstxnamount="";
	private String idmssettleamount="";
	private String idmsdiffamount="";
	private String tstxncount="";
	private String tstxnamount="";
	private String tssettleamount="";
	private String tsdiffamount="";
	private String totalcount="";
	private String totalamount="";
	private String totalsettleamount="";
	private String totaldiffamount="";
	private String mrltxncount="";
	private String mrltxnamount="";
	private String mrlsettleamount="";
	private String mrldiffamount="";
	private String switchtxncount="";
	private String switchtxnamount="";
	private String switchsettleamount="";
	private String switchdiffamount="";
	private String difftxncount="";
	private String difftxnamount="";
	private String diffsettleamount="";
	private String txnstatus="";
	private String bywhom="";
	private String remarks="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getSmstxncount() {
		return smstxncount;
	}
	public void setSmstxncount(String smstxncount) {
		this.smstxncount = smstxncount;
	}
	public String getSmstxnamount() {
		return smstxnamount;
	}
	public void setSmstxnamount(String smstxnamount) {
		this.smstxnamount = smstxnamount;
	}
	public String getSmssettleamount() {
		return smssettleamount;
	}
	public void setSmssettleamount(String smssettleamount) {
		this.smssettleamount = smssettleamount;
	}
	public String getSmsdiffamount() {
		return smsdiffamount;
	}
	public void setSmsdiffamount(String smsdiffamount) {
		this.smsdiffamount = smsdiffamount;
	}
	public String getDmstxncount() {
		return dmstxncount;
	}
	public void setDmstxncount(String dmstxncount) {
		this.dmstxncount = dmstxncount;
	}
	public String getDmstxnamount() {
		return dmstxnamount;
	}
	public void setDmstxnamount(String dmstxnamount) {
		this.dmstxnamount = dmstxnamount;
	}
	public String getDmssettleamount() {
		return dmssettleamount;
	}
	public void setDmssettleamount(String dmssettleamount) {
		this.dmssettleamount = dmssettleamount;
	}
	public String getDmsdiffamount() {
		return dmsdiffamount;
	}
	public void setDmsdiffamount(String dmsdiffamount) {
		this.dmsdiffamount = dmsdiffamount;
	}
	public String getIdmstxncount() {
		return idmstxncount;
	}
	public void setIdmstxncount(String idmstxncount) {
		this.idmstxncount = idmstxncount;
	}
	public String getIdmstxnamount() {
		return idmstxnamount;
	}
	public void setIdmstxnamount(String idmstxnamount) {
		this.idmstxnamount = idmstxnamount;
	}
	public String getIdmssettleamount() {
		return idmssettleamount;
	}
	public void setIdmssettleamount(String idmssettleamount) {
		this.idmssettleamount = idmssettleamount;
	}
	public String getIdmsdiffamount() {
		return idmsdiffamount;
	}
	public void setIdmsdiffamount(String idmsdiffamount) {
		this.idmsdiffamount = idmsdiffamount;
	}
	public String getTstxncount() {
		return tstxncount;
	}
	public void setTstxncount(String tstxncount) {
		this.tstxncount = tstxncount;
	}
	public String getTstxnamount() {
		return tstxnamount;
	}
	public void setTstxnamount(String tstxnamount) {
		this.tstxnamount = tstxnamount;
	}
	public String getTssettleamount() {
		return tssettleamount;
	}
	public void setTssettleamount(String tssettleamount) {
		this.tssettleamount = tssettleamount;
	}
	public String getTsdiffamount() {
		return tsdiffamount;
	}
	public void setTsdiffamount(String tsdiffamount) {
		this.tsdiffamount = tsdiffamount;
	}
	public String getTotalcount() {
		return totalcount;
	}
	public void setTotalcount(String totalcount) {
		this.totalcount = totalcount;
	}
	public String getTotalamount() {
		return totalamount;
	}
	public void setTotalamount(String totalamount) {
		this.totalamount = totalamount;
	}
	public String getTotalsettleamount() {
		return totalsettleamount;
	}
	public void setTotalsettleamount(String totalsettleamount) {
		this.totalsettleamount = totalsettleamount;
	}
	public String getTotaldiffamount() {
		return totaldiffamount;
	}
	public void setTotaldiffamount(String totaldiffamount) {
		this.totaldiffamount = totaldiffamount;
	}
	public String getMrltxncount() {
		return mrltxncount;
	}
	public void setMrltxncount(String mrltxncount) {
		this.mrltxncount = mrltxncount;
	}
	public String getMrltxnamount() {
		return mrltxnamount;
	}
	public void setMrltxnamount(String mrltxnamount) {
		this.mrltxnamount = mrltxnamount;
	}
	public String getMrlsettleamount() {
		return mrlsettleamount;
	}
	public void setMrlsettleamount(String mrlsettleamount) {
		this.mrlsettleamount = mrlsettleamount;
	}
	public String getMrldiffamount() {
		return mrldiffamount;
	}
	public void setMrldiffamount(String mrldiffamount) {
		this.mrldiffamount = mrldiffamount;
	}
	public String getSwitchtxncount() {
		return switchtxncount;
	}
	public void setSwitchtxncount(String switchtxncount) {
		this.switchtxncount = switchtxncount;
	}
	public String getSwitchtxnamount() {
		return switchtxnamount;
	}
	public void setSwitchtxnamount(String switchtxnamount) {
		this.switchtxnamount = switchtxnamount;
	}
	public String getSwitchsettleamount() {
		return switchsettleamount;
	}
	public void setSwitchsettleamount(String switchsettleamount) {
		this.switchsettleamount = switchsettleamount;
	}
	public String getSwitchdiffamount() {
		return switchdiffamount;
	}
	public void setSwitchdiffamount(String switchdiffamount) {
		this.switchdiffamount = switchdiffamount;
	}
	public String getDifftxncount() {
		return difftxncount;
	}
	public void setDifftxncount(String difftxncount) {
		this.difftxncount = difftxncount;
	}
	public String getDifftxnamount() {
		return difftxnamount;
	}
	public void setDifftxnamount(String difftxnamount) {
		this.difftxnamount = difftxnamount;
	}
	public String getDiffsettleamount() {
		return diffsettleamount;
	}
	public void setDiffsettleamount(String diffsettleamount) {
		this.diffsettleamount = diffsettleamount;
	}
	public String getTxnstatus() {
		return txnstatus;
	}
	public void setTxnstatus(String txnstatus) {
		this.txnstatus = txnstatus;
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
}