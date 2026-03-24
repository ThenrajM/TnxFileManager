package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RUPAYNCMC")
public class RupayNCMC {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sno; // Primary key
    private String filedate = "NA"; 
    private String iora = "NA";
    private String reportdate = "NA";
    private String mti = "NA";
    private String funcode = "NA";
    private String pan = "NA";
    private String txndate = "NA";
    private String txntime = "NA";
    private String rrn = "NA";
    private String txntype = "NA";
    private String arn = "NA";
    private String acqinstid = "NA";
    private String appcode = "NA";
    private String termid = "NA";
    private String txnamt = "NA";
    private String origininstid = "NA";
    private String destinstid = "NA";
    private String settledate = "NA";
    private String settleamt = "NA";
    private String cord = "NA";
    private String procfeecode = "NA";
    private String procfeeamt = "NA";
    private String procfeeind = "NA";
    private String assfeecode = "NA";
    private String assfeeamt = "NA";
    private String assfeeind = "NA";
    private String icfeecode = "NA";
    private String icfeeamt = "NA";
    private String icfeeind = "NA";
    private String iccode = "NA";
    private String tokenind = "NA";
    private String glamount = "NA";
    private String glamountdiff = "NA";
    private String glcreditacc = "NA";
    private String gldebitacc = "NA";
    private String glcardnum = "NA";
    private String dreconstatus = "0";
    private int dupdcount = 0; // Default to 0 for numeric fields
    private String dparammatch = "NA";
    private String dreconday = "NA";
    private String oreconstatus = "0";
    private int oupdcount = 0; // Default to 0 for numeric fields
    private String oparammatch = "NA";
    private String oreconday = "NA";
    private String originaltxntype = "NA";
    private String originaltxndate = "NA";
    private String bywhom = "NA";
    private String remarks = "NA";
    private String filename = "NA";
    private String tatdate = "NA";
    private String dum1 = "NA";
    private String dum2 = "NA";
    private String dum3 = "NA";
    private String dum4 = "NA";
    private String dum5 = "NA";
    private String dum6 = "NA";
    private String dum7 = "NA";
    private String dum8 = "NA";
    private String dum9 = "NA";
    private String receiveddate = "NA";
    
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
	public String getIora() {
		return iora;
	}
	public void setIora(String iora) {
		this.iora = iora;
	}
	public String getReportdate() {
		return reportdate;
	}
	public void setReportdate(String reportdate) {
		this.reportdate = reportdate;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getFuncode() {
		return funcode;
	}
	public void setFuncode(String funcode) {
		this.funcode = funcode;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getTxndate() {
		return txndate;
	}
	public void setTxndate(String txndate) {
		this.txndate = txndate;
	}
	public String getTxntime() {
		return txntime;
	}
	public void setTxntime(String txntime) {
		this.txntime = txntime;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public String getArn() {
		return arn;
	}
	public void setArn(String arn) {
		this.arn = arn;
	}
	public String getAcqinstid() {
		return acqinstid;
	}
	public void setAcqinstid(String acqinstid) {
		this.acqinstid = acqinstid;
	}
	public String getAppcode() {
		return appcode;
	}
	public void setAppcode(String appcode) {
		this.appcode = appcode;
	}
	public String getTermid() {
		return termid;
	}
	public void setTermid(String termid) {
		this.termid = termid;
	}
	public String getTxnamt() {
		return txnamt;
	}
	public void setTxnamt(String txnamt) {
		this.txnamt = txnamt;
	}
	public String getOrigininstid() {
		return origininstid;
	}
	public void setOrigininstid(String origininstid) {
		this.origininstid = origininstid;
	}
	public String getDestinstid() {
		return destinstid;
	}
	public void setDestinstid(String destinstid) {
		this.destinstid = destinstid;
	}
	public String getSettledate() {
		return settledate;
	}
	public void setSettledate(String settledate) {
		this.settledate = settledate;
	}
	public String getSettleamt() {
		return settleamt;
	}
	public void setSettleamt(String settleamt) {
		this.settleamt = settleamt;
	}
	public String getCord() {
		return cord;
	}
	public void setCord(String cord) {
		this.cord = cord;
	}
	public String getProcfeecode() {
		return procfeecode;
	}
	public void setProcfeecode(String procfeecode) {
		this.procfeecode = procfeecode;
	}
	public String getProcfeeamt() {
		return procfeeamt;
	}
	public void setProcfeeamt(String procfeeamt) {
		this.procfeeamt = procfeeamt;
	}
	public String getProcfeeind() {
		return procfeeind;
	}
	public void setProcfeeind(String procfeeind) {
		this.procfeeind = procfeeind;
	}
	public String getAssfeecode() {
		return assfeecode;
	}
	public void setAssfeecode(String assfeecode) {
		this.assfeecode = assfeecode;
	}
	public String getAssfeeamt() {
		return assfeeamt;
	}
	public void setAssfeeamt(String assfeeamt) {
		this.assfeeamt = assfeeamt;
	}
	public String getAssfeeind() {
		return assfeeind;
	}
	public void setAssfeeind(String assfeeind) {
		this.assfeeind = assfeeind;
	}
	public String getIcfeecode() {
		return icfeecode;
	}
	public void setIcfeecode(String icfeecode) {
		this.icfeecode = icfeecode;
	}
	public String getIcfeeamt() {
		return icfeeamt;
	}
	public void setIcfeeamt(String icfeeamt) {
		this.icfeeamt = icfeeamt;
	}
	public String getIcfeeind() {
		return icfeeind;
	}
	public void setIcfeeind(String icfeeind) {
		this.icfeeind = icfeeind;
	}
	public String getIccode() {
		return iccode;
	}
	public void setIccode(String iccode) {
		this.iccode = iccode;
	}
	public String getTokenind() {
		return tokenind;
	}
	public void setTokenind(String tokenind) {
		this.tokenind = tokenind;
	}
	public String getGlamount() {
		return glamount;
	}
	public void setGlamount(String glamount) {
		this.glamount = glamount;
	}
	public String getGlamountdiff() {
		return glamountdiff;
	}
	public void setGlamountdiff(String glamountdiff) {
		this.glamountdiff = glamountdiff;
	}
	public String getGlcreditacc() {
		return glcreditacc;
	}
	public void setGlcreditacc(String glcreditacc) {
		this.glcreditacc = glcreditacc;
	}
	public String getGldebitacc() {
		return gldebitacc;
	}
	public void setGldebitacc(String gldebitacc) {
		this.gldebitacc = gldebitacc;
	}
	public String getGlcardnum() {
		return glcardnum;
	}
	public void setGlcardnum(String glcardnum) {
		this.glcardnum = glcardnum;
	}
	public String getDreconstatus() {
		return dreconstatus;
	}
	public void setDreconstatus(String dreconstatus) {
		this.dreconstatus = dreconstatus;
	}
	public int getDupdcount() {
		return dupdcount;
	}
	public void setDupdcount(int dupdcount) {
		this.dupdcount = dupdcount;
	}
	public String getDparammatch() {
		return dparammatch;
	}
	public void setDparammatch(String dparammatch) {
		this.dparammatch = dparammatch;
	}
	public String getDreconday() {
		return dreconday;
	}
	public void setDreconday(String dreconday) {
		this.dreconday = dreconday;
	}
	public String getOreconstatus() {
		return oreconstatus;
	}
	public void setOreconstatus(String oreconstatus) {
		this.oreconstatus = oreconstatus;
	}
	public int getOupdcount() {
		return oupdcount;
	}
	public void setOupdcount(int oupdcount) {
		this.oupdcount = oupdcount;
	}
	public String getOparammatch() {
		return oparammatch;
	}
	public void setOparammatch(String oparammatch) {
		this.oparammatch = oparammatch;
	}
	public String getOreconday() {
		return oreconday;
	}
	public void setOreconday(String oreconday) {
		this.oreconday = oreconday;
	}
	public String getOriginaltxntype() {
		return originaltxntype;
	}
	public void setOriginaltxntype(String originaltxntype) {
		this.originaltxntype = originaltxntype;
	}
	public String getOriginaltxndate() {
		return originaltxndate;
	}
	public void setOriginaltxndate(String originaltxndate) {
		this.originaltxndate = originaltxndate;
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
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getTatdate() {
		return tatdate;
	}
	public void setTatdate(String tatdate) {
		this.tatdate = tatdate;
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
	public String getDum7() {
		return dum7;
	}
	public void setDum7(String dum7) {
		this.dum7 = dum7;
	}
	public String getDum8() {
		return dum8;
	}
	public void setDum8(String dum8) {
		this.dum8 = dum8;
	}
	public String getDum9() {
		return dum9;
	}
	public void setDum9(String dum9) {
		this.dum9 = dum9;
	}
	
	public String getReceiveddate() {
		return receiveddate;
	}
	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
	}
	

}