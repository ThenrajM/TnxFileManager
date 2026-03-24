package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupaybqrtallysheet")
public class RupayBQRTallySheet 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String reportdate="";
	private String txntype="";
	private String npcibqrcount="";
	private String npcibqramount="";
	private String glcrcount="";
	private String glcramount="";
	private String glrrcount="";
	private String glrramount="";
	private String glnetcount="";
	private String glnetamount="";
	private String m2pswitchcount="";
	private String m2pswitchamount="";
	private String mplussucccount="";
	private String mplussuccamount="";
	private String mplusfailedcount="";
	private String mplusfailedamount="";
	private String bfwdcount="";
	private String bfwdamount="";
	private String carrovercount="";
	private String carroveramount="";
	private String bqrindmscount="";
	private String bqrindmsamount="";
	private String dmsinbqrcount="";
	private String dmsinbqramount="";
	private String succtxninm2pmplusnotinglcount="";
	private String succtxninm2pmplusnotinglamount="";
	private String succtxninm2pmplusglnotinnpcicount="";
	private String succtxninm2pmplusglnotinnpciamount="";
	private String apprtxnrevcount="";
	private String apprtxnrevamount="";
	private String ucsetlrevcount="";
	private String ucsetlrevamount="";
	private String ovgtxnscount="";
	private String ovgtxnsamount="";
	private String shtgtxnscount="";
	private String shtgtxnsamount="";
	private String custpaidcount="";
	private String custpaidamount="";
	private String custrecoverycount="";
	private String custrecoveryamount="";
	private String netdiffcount="";
	private String netdiffamount="";
	private String npcic2count="";
	private String npcic2amount="";
	private String npcic1count="";
	private String npcic1amount="";
	private String npcioctc2count="";
	private String npcioctc2amount="";
	private String npcioctc1count="";
	private String npcioctc1amount="";
	private String bywhom="";
	private String remarks="";
	private String txndate2="";
	private String glClosingBalance="";
	
	public String getGlClosingBalance() {
		return glClosingBalance;
	}
	public void setGlClosingBalance(String glClosingBalance) {
		this.glClosingBalance = glClosingBalance;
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
	public String getNpcibqrcount() {
		return npcibqrcount;
	}
	public void setNpcibqrcount(String npcibqrcount) {
		this.npcibqrcount = npcibqrcount;
	}
	public String getNpcibqramount() {
		return npcibqramount;
	}
	public void setNpcibqramount(String npcibqramount) {
		this.npcibqramount = npcibqramount;
	}
	public String getGlcrcount() {
		return glcrcount;
	}
	public void setGlcrcount(String glcrcount) {
		this.glcrcount = glcrcount;
	}
	public String getGlcramount() {
		return glcramount;
	}
	public void setGlcramount(String glcramount) {
		this.glcramount = glcramount;
	}
	public String getGlrrcount() {
		return glrrcount;
	}
	public void setGlrrcount(String glrrcount) {
		this.glrrcount = glrrcount;
	}
	public String getGlrramount() {
		return glrramount;
	}
	public void setGlrramount(String glrramount) {
		this.glrramount = glrramount;
	}
	public String getGlnetcount() {
		return glnetcount;
	}
	public void setGlnetcount(String glnetcount) {
		this.glnetcount = glnetcount;
	}
	public String getGlnetamount() {
		return glnetamount;
	}
	public void setGlnetamount(String glnetamount) {
		this.glnetamount = glnetamount;
	}
	public String getM2pswitchcount() {
		return m2pswitchcount;
	}
	public void setM2pswitchcount(String m2pswitchcount) {
		this.m2pswitchcount = m2pswitchcount;
	}
	public String getM2pswitchamount() {
		return m2pswitchamount;
	}
	public void setM2pswitchamount(String m2pswitchamount) {
		this.m2pswitchamount = m2pswitchamount;
	}
	public String getMplussucccount() {
		return mplussucccount;
	}
	public void setMplussucccount(String mplussucccount) {
		this.mplussucccount = mplussucccount;
	}
	public String getMplussuccamount() {
		return mplussuccamount;
	}
	public void setMplussuccamount(String mplussuccamount) {
		this.mplussuccamount = mplussuccamount;
	}
	public String getMplusfailedcount() {
		return mplusfailedcount;
	}
	public void setMplusfailedcount(String mplusfailedcount) {
		this.mplusfailedcount = mplusfailedcount;
	}
	public String getMplusfailedamount() {
		return mplusfailedamount;
	}
	public void setMplusfailedamount(String mplusfailedamount) {
		this.mplusfailedamount = mplusfailedamount;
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
	public String getBqrindmscount() {
		return bqrindmscount;
	}
	public void setBqrindmscount(String bqrindmscount) {
		this.bqrindmscount = bqrindmscount;
	}
	public String getBqrindmsamount() {
		return bqrindmsamount;
	}
	public void setBqrindmsamount(String bqrindmsamount) {
		this.bqrindmsamount = bqrindmsamount;
	}
	public String getDmsinbqrcount() {
		return dmsinbqrcount;
	}
	public void setDmsinbqrcount(String dmsinbqrcount) {
		this.dmsinbqrcount = dmsinbqrcount;
	}
	public String getDmsinbqramount() {
		return dmsinbqramount;
	}
	public void setDmsinbqramount(String dmsinbqramount) {
		this.dmsinbqramount = dmsinbqramount;
	}
	public String getSucctxninm2pmplusnotinglcount() {
		return succtxninm2pmplusnotinglcount;
	}
	public void setSucctxninm2pmplusnotinglcount(String succtxninm2pmplusnotinglcount) {
		this.succtxninm2pmplusnotinglcount = succtxninm2pmplusnotinglcount;
	}
	public String getSucctxninm2pmplusnotinglamount() {
		return succtxninm2pmplusnotinglamount;
	}
	public void setSucctxninm2pmplusnotinglamount(String succtxninm2pmplusnotinglamount) {
		this.succtxninm2pmplusnotinglamount = succtxninm2pmplusnotinglamount;
	}
	public String getSucctxninm2pmplusglnotinnpcicount() {
		return succtxninm2pmplusglnotinnpcicount;
	}
	public void setSucctxninm2pmplusglnotinnpcicount(String succtxninm2pmplusglnotinnpcicount) {
		this.succtxninm2pmplusglnotinnpcicount = succtxninm2pmplusglnotinnpcicount;
	}
	public String getSucctxninm2pmplusglnotinnpciamount() {
		return succtxninm2pmplusglnotinnpciamount;
	}
	public void setSucctxninm2pmplusglnotinnpciamount(String succtxninm2pmplusglnotinnpciamount) {
		this.succtxninm2pmplusglnotinnpciamount = succtxninm2pmplusglnotinnpciamount;
	}
	public String getApprtxnrevcount() {
		return apprtxnrevcount;
	}
	public void setApprtxnrevcount(String apprtxnrevcount) {
		this.apprtxnrevcount = apprtxnrevcount;
	}
	public String getApprtxnrevamount() {
		return apprtxnrevamount;
	}
	public void setApprtxnrevamount(String apprtxnrevamount) {
		this.apprtxnrevamount = apprtxnrevamount;
	}
	public String getUcsetlrevcount() {
		return ucsetlrevcount;
	}
	public void setUcsetlrevcount(String ucsetlrevcount) {
		this.ucsetlrevcount = ucsetlrevcount;
	}
	public String getUcsetlrevamount() {
		return ucsetlrevamount;
	}
	public void setUcsetlrevamount(String ucsetlrevamount) {
		this.ucsetlrevamount = ucsetlrevamount;
	}
	public String getOvgtxnscount() {
		return ovgtxnscount;
	}
	public void setOvgtxnscount(String ovgtxnscount) {
		this.ovgtxnscount = ovgtxnscount;
	}
	public String getOvgtxnsamount() {
		return ovgtxnsamount;
	}
	public void setOvgtxnsamount(String ovgtxnsamount) {
		this.ovgtxnsamount = ovgtxnsamount;
	}
	public String getShtgtxnscount() {
		return shtgtxnscount;
	}
	public void setShtgtxnscount(String shtgtxnscount) {
		this.shtgtxnscount = shtgtxnscount;
	}
	public String getShtgtxnsamount() {
		return shtgtxnsamount;
	}
	public void setShtgtxnsamount(String shtgtxnsamount) {
		this.shtgtxnsamount = shtgtxnsamount;
	}
	public String getCustpaidcount() {
		return custpaidcount;
	}
	public void setCustpaidcount(String custpaidcount) {
		this.custpaidcount = custpaidcount;
	}
	public String getCustpaidamount() {
		return custpaidamount;
	}
	public void setCustpaidamount(String custpaidamount) {
		this.custpaidamount = custpaidamount;
	}
	public String getCustrecoverycount() {
		return custrecoverycount;
	}
	public void setCustrecoverycount(String custrecoverycount) {
		this.custrecoverycount = custrecoverycount;
	}
	public String getCustrecoveryamount() {
		return custrecoveryamount;
	}
	public void setCustrecoveryamount(String custrecoveryamount) {
		this.custrecoveryamount = custrecoveryamount;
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
	public String getNpcic2count() {
		return npcic2count;
	}
	public void setNpcic2count(String npcic2count) {
		this.npcic2count = npcic2count;
	}
	public String getNpcic2amount() {
		return npcic2amount;
	}
	public void setNpcic2amount(String npcic2amount) {
		this.npcic2amount = npcic2amount;
	}
	public String getNpcic1count() {
		return npcic1count;
	}
	public void setNpcic1count(String npcic1count) {
		this.npcic1count = npcic1count;
	}
	public String getNpcic1amount() {
		return npcic1amount;
	}
	public void setNpcic1amount(String npcic1amount) {
		this.npcic1amount = npcic1amount;
	}
	public String getNpcioctc2count() {
		return npcioctc2count;
	}
	public void setNpcioctc2count(String npcioctc2count) {
		this.npcioctc2count = npcioctc2count;
	}
	public String getNpcioctc2amount() {
		return npcioctc2amount;
	}
	public void setNpcioctc2amount(String npcioctc2amount) {
		this.npcioctc2amount = npcioctc2amount;
	}
	public String getNpcioctc1count() {
		return npcioctc1count;
	}
	public void setNpcioctc1count(String npcioctc1count) {
		this.npcioctc1count = npcioctc1count;
	}
	public String getNpcioctc1amount() {
		return npcioctc1amount;
	}
	public void setNpcioctc1amount(String npcioctc1amount) {
		this.npcioctc1amount = npcioctc1amount;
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
	public String getTxndate2() {
		return txndate2;
	}
	public void setTxndate2(String txndate2) {
		this.txndate2 = txndate2;
	}
}
