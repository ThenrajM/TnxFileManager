package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity 
@Table(name="rupayovgstg")
public class rupayovgstg 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String reportdate="";
	private String txntype="";
	private String c2count="";
	private String c2amount="";
	private String c1count="";
	private String c1amount="";
	private String totcount="";
	private String totamount="";
	private String glcount="";
	private String glamount="";
	private String countdiff="";
	private String amountdiff="";
	private String bfwdcount="";
	private String bfwdamount="";
	private String carrovercount="";
	private String carroveramount="";
	private String rupaycarrovercount="";
	private String rupaycarroveramount="";
	private String totalcarrovercount="";
	private String totalcarroveramount="";
	private String wrngroutecount="";
	private String wrngrouteamount="";
	private String ovgcount="";
	private String ovgamount="";
	private String shtgcount="";
	private String shtgamount="";
	private String netdiffcount="";
	private String netdiffamount="";
	private String bywhom="";
	private String remarks="";
	private String smsindmscount="";
	private String smsindmsamount="";
	private String dmsinsmscount="";
	private String dmsinsmsamount="";
	private String carrOverCompCount="";
	private String carrOverCompAmount="";
	private String glovgcount="";
	private String glovgamount="";
	private String glshtgcount="";
	private String glshtgamount="";
	private String totalovgcount="";
	private String totalovgamount="";
	private String totalshtgcount="";
	private String totalshtgamount="";
	private String txndate2="";
	private String todayoverageonnextdaycount="";
	private String todayoverageonnextdayamount="";
	private String todayshortageonnextdaycount="";
	private String todayshortageonnextdayamount="";
	private String glclosingbalance="";

	
	public String getGlclosingbalance() {
		return glclosingbalance;
	}
	public void setGlclosingbalance(String glclosingbalance) {
		this.glclosingbalance = glclosingbalance;
	}
	public String getTodayoverageonnextdaycount() {
		return todayoverageonnextdaycount;
	}
	public void setTodayoverageonnextdaycount(String todayoverageonnextdaycount) {
		this.todayoverageonnextdaycount = todayoverageonnextdaycount;
	}
	public String getTodayoverageonnextdayamount() {
		return todayoverageonnextdayamount;
	}
	public void setTodayoverageonnextdayamount(String todayoverageonnextdayamount) {
		this.todayoverageonnextdayamount = todayoverageonnextdayamount;
	}
	public String getTodayshortageonnextdaycount() {
		return todayshortageonnextdaycount;
	}
	public void setTodayshortageonnextdaycount(String todayshortageonnextdaycount) {
		this.todayshortageonnextdaycount = todayshortageonnextdaycount;
	}
	public String getTodayshortageonnextdayamount() {
		return todayshortageonnextdayamount;
	}
	public void setTodayshortageonnextdayamount(String todayshortageonnextdayamount) {
		this.todayshortageonnextdayamount = todayshortageonnextdayamount;
	}
	public String getTxndate2() {
		return txndate2;
	}
	public void setTxndate2(String txndate2) {
		this.txndate2 = txndate2;
	}
	public String getTotalovgcount() {
		return totalovgcount;
	}
	public void setTotalovgcount(String totalovgcount) {
		this.totalovgcount = totalovgcount;
	}
	public String getTotalovgamount() {
		return totalovgamount;
	}
	public void setTotalovgamount(String totalovgamount) {
		this.totalovgamount = totalovgamount;
	}
	public String getTotalshtgcount() {
		return totalshtgcount;
	}
	public void setTotalshtgcount(String totalshtgcount) {
		this.totalshtgcount = totalshtgcount;
	}
	public String getTotalshtgamount() {
		return totalshtgamount;
	}
	public void setTotalshtgamount(String totalshtgamount) {
		this.totalshtgamount = totalshtgamount;
	}
	public String getGlovgcount() {
		return glovgcount;
	}
	public void setGlovgcount(String glovgcount) {
		this.glovgcount = glovgcount;
	}
	public String getGlovgamount() {
		return glovgamount;
	}
	public void setGlovgamount(String glovgamount) {
		this.glovgamount = glovgamount;
	}
	public String getGlshtgcount() {
		return glshtgcount;
	}
	public void setGlshtgcount(String glshtgcount) {
		this.glshtgcount = glshtgcount;
	}
	public String getGlshtgamount() {
		return glshtgamount;
	}
	public void setGlshtgamount(String glshtgamount) {
		this.glshtgamount = glshtgamount;
	}
	public String getCarrOverCompCount() {
		return carrOverCompCount;
	}
	public void setCarrOverCompCount(String carrOverCompCount) {
		this.carrOverCompCount = carrOverCompCount;
	}
	public String getCarrOverCompAmount() {
		return carrOverCompAmount;
	}
	public void setCarrOverCompAmount(String carrOverCompAmount) {
		this.carrOverCompAmount = carrOverCompAmount;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getReportdate() {
		return reportdate;
	}
	public void setReportdate(String reportdate) {
		this.reportdate = reportdate;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getC2count() {
		return c2count;
	}
	public void setC2count(String c2count) {
		this.c2count = c2count;
	}
	public String getC2amount() {
		return c2amount;
	}
	public void setC2amount(String c2amount) {
		this.c2amount = c2amount;
	}
	public String getC1count() {
		return c1count;
	}
	public void setC1count(String c1count) {
		this.c1count = c1count;
	}
	public String getC1amount() {
		return c1amount;
	}
	public void setC1amount(String c1amount) {
		this.c1amount = c1amount;
	}
	public String getTotcount() {
		return totcount;
	}
	public void setTotcount(String totcount) {
		this.totcount = totcount;
	}
	public String getTotamount() {
		return totamount;
	}
	public void setTotamount(String totamount) {
		this.totamount = totamount;
	}
	public String getGlcount() {
		return glcount;
	}
	public void setGlcount(String glcount) {
		this.glcount = glcount;
	}
	public String getGlamount() {
		return glamount;
	}
	public void setGlamount(String glamount) {
		this.glamount = glamount;
	}
	public String getCountdiff() {
		return countdiff;
	}
	public void setCountdiff(String countdiff) {
		this.countdiff = countdiff;
	}
	public String getAmountdiff() {
		return amountdiff;
	}
	public void setAmountdiff(String amountdiff) {
		this.amountdiff = amountdiff;
	}
	public String getBfwdcount() {
		return bfwdcount;
	}
	public void setBfwdcount(String bfwdcount) {
		this.bfwdcount = bfwdcount;
	}
	public String getBfwdamount() {
		return bfwdamount;
	}
	public void setBfwdamount(String bfwdamount) {
		this.bfwdamount = bfwdamount;
	}
	public String getCarrovercount() {
		return carrovercount;
	}
	public void setCarrovercount(String carrovercount) {
		this.carrovercount = carrovercount;
	}
	public String getCarroveramount() {
		return carroveramount;
	}
	public void setCarroveramount(String carroveramount) {
		this.carroveramount = carroveramount;
	}
	public String getRupaycarrovercount() {
		return rupaycarrovercount;
	}
	public void setRupaycarrovercount(String rupaycarrovercount) {
		this.rupaycarrovercount = rupaycarrovercount;
	}
	public String getRupaycarroveramount() {
		return rupaycarroveramount;
	}
	public void setRupaycarroveramount(String rupaycarroveramount) {
		this.rupaycarroveramount = rupaycarroveramount;
	}
	public String getTotalcarrovercount() {
		return totalcarrovercount;
	}
	public void setTotalcarrovercount(String totalcarrovercount) {
		this.totalcarrovercount = totalcarrovercount;
	}
	public String getTotalcarroveramount() {
		return totalcarroveramount;
	}
	public void setTotalcarroveramount(String totalcarroveramount) {
		this.totalcarroveramount = totalcarroveramount;
	}
	public String getWrngroutecount() {
		return wrngroutecount;
	}
	public void setWrngroutecount(String wrngroutecount) {
		this.wrngroutecount = wrngroutecount;
	}
	public String getWrngrouteamount() {
		return wrngrouteamount;
	}
	public void setWrngrouteamount(String wrngrouteamount) {
		this.wrngrouteamount = wrngrouteamount;
	}
	public String getOvgcount() {
		return ovgcount;
	}
	public void setOvgcount(String ovgcount) {
		this.ovgcount = ovgcount;
	}
	public String getOvgamount() {
		return ovgamount;
	}
	public void setOvgamount(String ovgamount) {
		this.ovgamount = ovgamount;
	}
	public String getShtgcount() {
		return shtgcount;
	}
	public void setShtgcount(String shtgcount) {
		this.shtgcount = shtgcount;
	}
	public String getShtgamount() {
		return shtgamount;
	}
	public void setShtgamount(String shtgamount) {
		this.shtgamount = shtgamount;
	}
	public String getNetdiffcount() {
		return netdiffcount;
	}
	public void setNetdiffcount(String netdiffcount) {
		this.netdiffcount = netdiffcount;
	}
	public String getNetdiffamount() {
		return netdiffamount;
	}
	public void setNetdiffamount(String netdiffamount) {
		this.netdiffamount = netdiffamount;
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
	public String getSmsindmscount() {
		return smsindmscount;
	}
	public void setSmsindmscount(String smsindmscount) {
		this.smsindmscount = smsindmscount;
	}
	public String getSmsindmsamount() {
		return smsindmsamount;
	}
	public void setSmsindmsamount(String smsindmsamount) {
		this.smsindmsamount = smsindmsamount;
	}
	public String getDmsinsmscount() {
		return dmsinsmscount;
	}
	public void setDmsinsmscount(String dmsinsmscount) {
		this.dmsinsmscount = dmsinsmscount;
	}
	public String getDmsinsmsamount() {
		return dmsinsmsamount;
	}
	public void setDmsinsmsamount(String dmsinsmsamount) {
		this.dmsinsmsamount = dmsinsmsamount;
	}
}
