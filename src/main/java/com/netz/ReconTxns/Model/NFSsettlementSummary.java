package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="nfssettlementsummary")
public class NFSsettlementSummary 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String filedate="";
	private String issacq="";
	private String txncycle="";
	private String txntype="";
	private String description="";
	private String txncount="";
	private String apprcount="";
	private String cord="";
	private String declcount="";
	private String appramt="";
	private String apprfee="";
	private String apprgst="";
	private String swfee="";
	private String swgst="";
	private String filename="";
	private String bywhom="";
	private String remarks="";
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getIssacq() {
		return issacq;
	}
	public void setIssacq(String issacq) {
		this.issacq = issacq;
	}
	public String getTxncycle() {
		return txncycle;
	}
	public void setTxncycle(String txncycle) {
		this.txncycle = txncycle;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTxncount() {
		return txncount;
	}
	public void setTxncount(String txncount) {
		this.txncount = txncount;
	}
	public String getApprcount() {
		return apprcount;
	}
	public void setApprcount(String apprcount) {
		this.apprcount = apprcount;
	}
	public String getDeclcount() {
		return declcount;
	}
	public void setDeclcount(String declcount) {
		this.declcount = declcount;
	}
	public String getCord() {
		return cord;
	}
	public void setCord(String cord) {
		this.cord = cord;
	}
	public String getAppramt() {
		return appramt;
	}
	public void setAppramt(String appramt) {
		this.appramt = appramt;
	}
	public String getApprfee() {
		return apprfee;
	}
	public void setApprfee(String apprfee) {
		this.apprfee = apprfee;
	}
	public String getApprgst() {
		return apprgst;
	}
	public void setApprgst(String apprgst) {
		this.apprgst = apprgst;
	}
	public String getSwfee() {
		return swfee;
	}
	public void setSwfee(String swfee) {
		this.swfee = swfee;
	}
	public String getSwgst() {
		return swgst;
	}
	public void setSwgst(String swgst) {
		this.swgst = swgst;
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
	
}

