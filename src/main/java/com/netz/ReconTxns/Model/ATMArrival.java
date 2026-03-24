package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="atmarrival")
public class ATMArrival 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno ;
	private String txndate="NA";
	private String termid="NA";
	private String opgbal="0";
	private String cashevac="0";
	private String cashload="0";
	private String clsbal="0";
	private String succ_atm="0";
	private String succ_mis="0";
	private String diff="0";
	
	private String hostevac="0";
	private String hostload="0";	
	private String atmevac="0";
	private String atmload="0";
	private String swnfswdl="0";
	private String swwdl="0";
	private String swdep="0";
	private String nettsw="0";
	private String ejnfs="0";
	private String ejwdl="0";
	private String ejdep="0";
	private String nettej="0";
	private String nfswdl="0";
	private String glwdl="0";
	private String gldep="0";
	private String nettgl="0";
	private String ejrecdstatus="EJNR";
	private String atmmake="NA";
	private String loadtype="TOPUP";
	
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
	public String getTermid() {
		return termid;
	}
	public void setTermid(String termid) {
		this.termid = termid;
	}
	public String getOpgbal() {
		return opgbal;
	}
	public void setOpgbal(String opgbal) {
		this.opgbal = opgbal;
	}
	public String getHostevac() {
		return hostevac;
	}
	public void setHostevac(String hostevac) {
		this.hostevac = hostevac;
	}
	public String getHostload() {
		return hostload;
	}
	public void setHostload(String hostload) {
		this.hostload = hostload;
	}
	public String getCashevac() {
		return cashevac;
	}
	public void setCashevac(String cashevac) {
		this.cashevac = cashevac;
	}
	public String getCashload() {
		return cashload;
	}
	public void setCashload(String cashload) {
		this.cashload = cashload;
	}
	public String getClsbal() {
		return clsbal;
	}
	public void setClsbal(String clsbal) {
		this.clsbal = clsbal;
	}
	public String getNfswdl() {
		return nfswdl;
	}
	public void setNfswdl(String nfswdl) {
		this.nfswdl = nfswdl;
	}
	public String getGlwdl() {
		return glwdl;
	}
	public void setGlwdl(String glwdl) {
		this.glwdl = glwdl;
	}
	public String getGldep() {
		return gldep;
	}
	public void setGldep(String gldep) {
		this.gldep = gldep;
	}
	public String getNettgl() {
		return nettgl;
	}
	public void setNettgl(String nettgl) {
		this.nettgl = nettgl;
	}
	public String getSwwdl() {
		return swwdl;
	}
	public String getSwnfswdl() {
		return swnfswdl;
	}
	public void setSwnfswdl(String swnfswdl) {
		this.swnfswdl = swnfswdl;
	}
	public void setSwwdl(String swwdl) {
		this.swwdl = swwdl;
	}
	public String getSwdep() {
		return swdep;
	}
	public void setSwdep(String swdep) {
		this.swdep = swdep;
	}
	public String getNettsw() {
		return nettsw;
	}
	public void setNettsw(String nettsw) {
		this.nettsw = nettsw;
	}
	public String getDiff() {
		return diff;
	}
	public void setDiff(String diff) {
		this.diff = diff;
	}
	public String getEjnfs() {
		return ejnfs;
	}
	public void setEjnfs(String ejnfs) {
		this.ejnfs = ejnfs;
	}
	public String getEjwdl() {
		return ejwdl;
	}
	public void setEjwdl(String ejwdl) {
		this.ejwdl = ejwdl;
	}
	public String getEjdep() {
		return ejdep;
	}
	public void setEjdep(String ejdep) {
		this.ejdep = ejdep;
	}
	public String getEjrecdstatus() {
		return ejrecdstatus;
	}
	public void setEjrecdstatus(String ejrecdstatus) {
		this.ejrecdstatus = ejrecdstatus;
	}
	public String getAtmmake() {
		return atmmake;
	}
	public void setAtmmake(String atmmake) {
		this.atmmake = atmmake;
	}
	public String getLoadtype() {
		return loadtype;
	}
	public void setLoadtype(String loadtype) {
		this.loadtype = loadtype;
	}
	public String getAtmevac() {
		return atmevac;
	}
	public void setAtmevac(String atmevac) {
		this.atmevac = atmevac;
	}
	public String getAtmload() {
		return atmload;
	}
	public void setAtmload(String atmload) {
		this.atmload = atmload;
	}
	public String getSucc_atm() {
		return succ_atm;
	}
	public void setSucc_atm(String succ_atm) {
		this.succ_atm = succ_atm;
	}
	public String getSucc_mis() {
		return succ_mis;
	}
	public void setSucc_mis(String succ_mis) {
		this.succ_mis = succ_mis;
	}
	public String getNettej() {
		return nettej;
	}
	public void setNettej(String nettej) {
		this.nettej = nettej;
	}
	
	/*
	public AtmArrival(){}
	
	public AtmArrival(TempATMdailyCbrTMB cbr,String tdate)
	{
		DecimalFormat amtFormat = new DecimalFormat("0000000000");
		this.txndate  = tdate;
		this.termid   = cbr.getTermid();
		this.opgbal   = amtFormat.format(cbr.getOpgbal());
		this.hostevac = amtFormat.format(0);
		this.hostload = amtFormat.format(0);		
		this.cashevac = amtFormat.format(cbr.getCashevac());
		this.cashload = amtFormat.format(cbr.getCashload());
		this.atmevac  = amtFormat.format(0);
		this.ejnfs    = amtFormat.format(0);
		this.ejwdl    = amtFormat.format(0);
		this.ejdep    = amtFormat.format(0);
		this.nfswdl   = amtFormat.format(cbr.getNfswdl());
		this.glwdl    = amtFormat.format(cbr.getGlwdl());
		this.gldep    = amtFormat.format(cbr.getGldep());
		this.nettgl   = amtFormat.format(0);
		this.clsbal   = amtFormat.format(0);
		this.swnfswdl = amtFormat.format(cbr.getSwnfswdl());
		this.swwdl    = amtFormat.format(cbr.getSwwdl());
		this.swdep    = amtFormat.format(cbr.getSwdep());
		this.nettsw   = amtFormat.format(0);
		this.diff     = amtFormat.format(0);
		this.ejrecdstatus = "EJNR";
		this.atmmake  = "NA";
		this.loadtype = "TOPUP";
	}
*/
}
