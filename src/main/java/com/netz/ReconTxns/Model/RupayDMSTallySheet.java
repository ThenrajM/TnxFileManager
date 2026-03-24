package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupaydmstallysheet")
public class RupayDMSTallySheet 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String reportdate="";
	private String txntype="";
	private String dmsc2count="";
	private String dmsc2amount="";
	private String dmsc1count="";
	private String dmsc1amount="";
	private String dmstotcount="";
	private String dmstotamount="";
	private String dmsapptotcount="";
	private String dmsapptotamount="";
	
	private String dmsprsc1count="";
	private String dmsprsc1amount="";
	private String dmsprsc2count="";
	private String dmsprsc2amount="";
	
	private String dmspresenttotcount="";
	private String dmspresenttotamount="";
	private String glcrcount="";
	private String glcramount="";
	private String glrrcount="";
	private String glrramount="";
	private String glnetcount="";
	private String glnetamount="";
	private String countdiff="";
	private String amountdiff="";
	private String presentgreaterthantxncount="";
	private String presentgreaterthantxnamount="";
	private String apprpresentaftertatcount="";
	private String apprpresentaftertatamount="";
	private String decpresentaftertatcount="";
	private String decpresentaftertatamount="";
	private String smsindmscount="";
	private String smsindmsamount="";
	private String txngreaterthanpresentcount="";
	private String txngreaterthanpresentamount="";
	private String apprnotpresentaftertatcount="";
	private String apprnotpresentaftertatamount="";
	private String decnotpresentaftertatcount="";
	private String decnotpresentaftertatamount="";
	private String dmsinsmscount="";
	private String dmsinsmsamount="";
	private String netdiffcount="";
	private String netdiffamount="";
	private String bywhom="";
	private String remarks="";
	private String txndate2="";
	
	private String custrecovery="";
	private String custpaid="";
	
	private String doublepresentcount="";
	private String doublepresentamount="";
	
	
	public String getDoublepresentcount() {
		return doublepresentcount;
	}
	public void setDoublepresentcount(String doublepresentcount) {
		this.doublepresentcount = doublepresentcount;
	}
	public String getDoublepresentamount() {
		return doublepresentamount;
	}
	public void setDoublepresentamount(String doublepresentamount) {
		this.doublepresentamount = doublepresentamount;
	}
	public String getCustrecovery() {
		return custrecovery;
	}
	public void setCustrecovery(String custrecovery) {
		this.custrecovery = custrecovery;
	}
	public String getCustpaid() {
		return custpaid;
	}
	public void setCustpaid(String custpaid) {
		this.custpaid = custpaid;
	}
	public String getDmsprsc1count() {
		return dmsprsc1count;
	}
	public void setDmsprsc1count(String dmsprsc1count) {
		this.dmsprsc1count = dmsprsc1count;
	}
	public String getDmsprsc1amount() {
		return dmsprsc1amount;
	}
	public void setDmsprsc1amount(String dmsprsc1amount) {
		this.dmsprsc1amount = dmsprsc1amount;
	}
	public String getDmsprsc2count() {
		return dmsprsc2count;
	}
	public void setDmsprsc2count(String dmsprsc2count) {
		this.dmsprsc2count = dmsprsc2count;
	}
	public String getDmsprsc2amount() {
		return dmsprsc2amount;
	}
	public void setDmsprsc2amount(String dmsprsc2amount) {
		this.dmsprsc2amount = dmsprsc2amount;
	}
	public String getTxndate2() {
		return txndate2;
	}
	public void setTxndate2(String txndate2) {
		this.txndate2 = txndate2;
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
	public String getDmsc2count() {
		return dmsc2count;
	}
	public void setDmsc2count(String dmsc2count) {
		this.dmsc2count = dmsc2count;
	}
	public String getDmsc2amount() {
		return dmsc2amount;
	}
	public void setDmsc2amount(String dmsc2amount) {
		this.dmsc2amount = dmsc2amount;
	}
	public String getDmsc1count() {
		return dmsc1count;
	}
	public void setDmsc1count(String dmsc1count) {
		this.dmsc1count = dmsc1count;
	}
	public String getDmsc1amount() {
		return dmsc1amount;
	}
	public void setDmsc1amount(String dmsc1amount) {
		this.dmsc1amount = dmsc1amount;
	}
	public String getDmstotcount() {
		return dmstotcount;
	}
	public void setDmstotcount(String dmstotcount) {
		this.dmstotcount = dmstotcount;
	}
	public String getDmstotamount() {
		return dmstotamount;
	}
	public void setDmstotamount(String dmstotamount) {
		this.dmstotamount = dmstotamount;
	}
	public String getDmsapptotcount() {
		return dmsapptotcount;
	}
	public void setDmsapptotcount(String dmsapptotcount) {
		this.dmsapptotcount = dmsapptotcount;
	}
	public String getDmsapptotamount() {
		return dmsapptotamount;
	}
	public void setDmsapptotamount(String dmsapptotamount) {
		this.dmsapptotamount = dmsapptotamount;
	}
	public String getDmspresenttotcount() {
		return dmspresenttotcount;
	}
	public void setDmspresenttotcount(String dmspresenttotcount) {
		this.dmspresenttotcount = dmspresenttotcount;
	}
	public String getDmspresenttotamount() {
		return dmspresenttotamount;
	}
	public void setDmspresenttotamount(String dmspresenttotamount) {
		this.dmspresenttotamount = dmspresenttotamount;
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
	public String getPresentgreaterthantxncount() {
		return presentgreaterthantxncount;
	}
	public void setPresentgreaterthantxncount(String presentgreaterthantxncount) {
		this.presentgreaterthantxncount = presentgreaterthantxncount;
	}
	public String getPresentgreaterthantxnamount() {
		return presentgreaterthantxnamount;
	}
	public void setPresentgreaterthantxnamount(String presentgreaterthantxnamount) {
		this.presentgreaterthantxnamount = presentgreaterthantxnamount;
	}
	public String getApprpresentaftertatcount() {
		return apprpresentaftertatcount;
	}
	public void setApprpresentaftertatcount(String apprpresentaftertatcount) {
		this.apprpresentaftertatcount = apprpresentaftertatcount;
	}
	public String getApprpresentaftertatamount() {
		return apprpresentaftertatamount;
	}
	public void setApprpresentaftertatamount(String apprpresentaftertatamount) {
		this.apprpresentaftertatamount = apprpresentaftertatamount;
	}
	public String getDecpresentaftertatcount() {
		return decpresentaftertatcount;
	}
	public void setDecpresentaftertatcount(String decpresentaftertatcount) {
		this.decpresentaftertatcount = decpresentaftertatcount;
	}
	public String getDecpresentaftertatamount() {
		return decpresentaftertatamount;
	}
	public void setDecpresentaftertatamount(String decpresentaftertatamount) {
		this.decpresentaftertatamount = decpresentaftertatamount;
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
	public String getTxngreaterthanpresentcount() {
		return txngreaterthanpresentcount;
	}
	public void setTxngreaterthanpresentcount(String txngreaterthanpresentcount) {
		this.txngreaterthanpresentcount = txngreaterthanpresentcount;
	}
	public String getTxngreaterthanpresentamount() {
		return txngreaterthanpresentamount;
	}
	public void setTxngreaterthanpresentamount(String txngreaterthanpresentamount) {
		this.txngreaterthanpresentamount = txngreaterthanpresentamount;
	}
	public String getApprnotpresentaftertatcount() {
		return apprnotpresentaftertatcount;
	}
	public void setApprnotpresentaftertatcount(String apprnotpresentaftertatcount) {
		this.apprnotpresentaftertatcount = apprnotpresentaftertatcount;
	}
	public String getApprnotpresentaftertatamount() {
		return apprnotpresentaftertatamount;
	}
	public void setApprnotpresentaftertatamount(String apprnotpresentaftertatamount) {
		this.apprnotpresentaftertatamount = apprnotpresentaftertatamount;
	}
	public String getDecnotpresentaftertatcount() {
		return decnotpresentaftertatcount;
	}
	public void setDecnotpresentaftertatcount(String decnotpresentaftertatcount) {
		this.decnotpresentaftertatcount = decnotpresentaftertatcount;
	}
	public String getDecnotpresentaftertatamount() {
		return decnotpresentaftertatamount;
	}
	public void setDecnotpresentaftertatamount(String decnotpresentaftertatamount) {
		this.decnotpresentaftertatamount = decnotpresentaftertatamount;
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
}
