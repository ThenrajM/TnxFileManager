package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayft02")
public class RupayFT02 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String iOrA="";
	private String mti="";
	private String funCd="";
	private String recNum="";
	private String dtTmLcTxn="";
	private String pan="";
	private String ard="";
	private String acqInstCd="";
	private String apprvlCd="";
	private String crdAcptTrmId="";
	private String amtTxn="";
	private String ccyCdTxn="";
	private String txnOrgInstCd="";
	private String txnDesInstCd="";
	private String crdAcpAddAdrs="";
	private String crdAcpZipCd="";
	private String merTelNum="";
	private String contNum="";
	private String dtTmTrns="";
	private String procCd="";
	private String crdAcpBussCd="";
	private String msgRsnCd="";
	private String memMsgTxt="";
	private String docInd="";
	private String fulParInd="";
	private String caseNum="";
	private String unFlNm="";
	private String dtSet="";
	private String setDCInd="";
	private String amtSet="";
	private String ccyCdSet="";
	private String convRtSet="";
	private String ltPrsntInd="";
	private String rgcsRcvdDt="";
	private String orgSetDt="";
	private String procSts="";
	private String addData="";
	private String atd="";
	private String filedate="";
	private String fileType="";
	private String filename="";
	private String msgSys="";
	private String byWhom="";
	private String remarks="";
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String dum4="";
	private String dum5="";
	private String dum6="";
	private String dum7="";
	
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
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getFunCd() {
		return funCd;
	}
	public void setFunCd(String funCd) {
		this.funCd = funCd;
	}
	public String getRecNum() {
		return recNum;
	}
	public void setRecNum(String recNum) {
		this.recNum = recNum;
	}
	public String getDtTmLcTxn() {
		return dtTmLcTxn;
	}
	public void setDtTmLcTxn(String dtTmLcTxn) {
		this.dtTmLcTxn = dtTmLcTxn;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getArd() {
		return ard;
	}
	public void setArd(String ard) {
		this.ard = ard;
	}
	public String getAcqInstCd() {
		return acqInstCd;
	}
	public void setAcqInstCd(String acqInstCd) {
		this.acqInstCd = acqInstCd;
	}
	public String getApprvlCd() {
		return apprvlCd;
	}
	public void setApprvlCd(String apprvlCd) {
		this.apprvlCd = apprvlCd;
	}
	public String getCrdAcptTrmId() {
		return crdAcptTrmId;
	}
	public void setCrdAcptTrmId(String crdAcptTrmId) {
		this.crdAcptTrmId = crdAcptTrmId;
	}
	public String getAmtTxn() {
		return amtTxn;
	}
	public void setAmtTxn(String amtTxn) {
		this.amtTxn = amtTxn;
	}
	public String getCcyCdTxn() {
		return ccyCdTxn;
	}
	public void setCcyCdTxn(String ccyCdTxn) {
		this.ccyCdTxn = ccyCdTxn;
	}
	public String getTxnOrgInstCd() {
		return txnOrgInstCd;
	}
	public void setTxnOrgInstCd(String txnOrgInstCd) {
		this.txnOrgInstCd = txnOrgInstCd;
	}
	public String getTxnDesInstCd() {
		return txnDesInstCd;
	}
	public void setTxnDesInstCd(String txnDesInstCd) {
		this.txnDesInstCd = txnDesInstCd;
	}
	public String getCrdAcpAddAdrs() {
		return crdAcpAddAdrs;
	}
	public void setCrdAcpAddAdrs(String crdAcpAddAdrs) {
		this.crdAcpAddAdrs = crdAcpAddAdrs;
	}
	public String getCrdAcpZipCd() {
		return crdAcpZipCd;
	}
	public void setCrdAcpZipCd(String crdAcpZipCd) {
		this.crdAcpZipCd = crdAcpZipCd;
	}
	public String getMerTelNum() {
		return merTelNum;
	}
	public void setMerTelNum(String merTelNum) {
		this.merTelNum = merTelNum;
	}
	public String getContNum() {
		return contNum;
	}
	public void setContNum(String contNum) {
		this.contNum = contNum;
	}
	public String getDtTmTrns() {
		return dtTmTrns;
	}
	public void setDtTmTrns(String dtTmTrns) {
		this.dtTmTrns = dtTmTrns;
	}
	public String getProcCd() {
		return procCd;
	}
	public void setProcCd(String procCd) {
		this.procCd = procCd;
	}
	public String getCrdAcpBussCd() {
		return crdAcpBussCd;
	}
	public void setCrdAcpBussCd(String crdAcpBussCd) {
		this.crdAcpBussCd = crdAcpBussCd;
	}
	public String getMsgRsnCd() {
		return msgRsnCd;
	}
	public void setMsgRsnCd(String msgRsnCd) {
		this.msgRsnCd = msgRsnCd;
	}
	public String getMemMsgTxt() {
		return memMsgTxt;
	}
	public void setMemMsgTxt(String memMsgTxt) {
		this.memMsgTxt = memMsgTxt;
	}
	public String getDocInd() {
		return docInd;
	}
	public void setDocInd(String docInd) {
		this.docInd = docInd;
	}
	public String getFulParInd() {
		return fulParInd;
	}
	public void setFulParInd(String fulParInd) {
		this.fulParInd = fulParInd;
	}
	public String getCaseNum() {
		return caseNum;
	}
	public void setCaseNum(String caseNum) {
		this.caseNum = caseNum;
	}
	public String getUnFlNm() {
		return unFlNm;
	}
	public void setUnFlNm(String unFlNm) {
		this.unFlNm = unFlNm;
	}
	public String getDtSet() {
		return dtSet;
	}
	public void setDtSet(String dtSet) {
		this.dtSet = dtSet;
	}
	public String getSetDCInd() {
		return setDCInd;
	}
	public void setSetDCInd(String setDCInd) {
		this.setDCInd = setDCInd;
	}
	public String getAmtSet() {
		return amtSet;
	}
	public void setAmtSet(String amtSet) {
		this.amtSet = amtSet;
	}
	public String getCcyCdSet() {
		return ccyCdSet;
	}
	public void setCcyCdSet(String ccyCdSet) {
		this.ccyCdSet = ccyCdSet;
	}
	public String getConvRtSet() {
		return convRtSet;
	}
	public void setConvRtSet(String convRtSet) {
		this.convRtSet = convRtSet;
	}
	public String getLtPrsntInd() {
		return ltPrsntInd;
	}
	public void setLtPrsntInd(String ltPrsntInd) {
		this.ltPrsntInd = ltPrsntInd;
	}
	public String getRgcsRcvdDt() {
		return rgcsRcvdDt;
	}
	public void setRgcsRcvdDt(String rgcsRcvdDt) {
		this.rgcsRcvdDt = rgcsRcvdDt;
	}
	public String getOrgSetDt() {
		return orgSetDt;
	}
	public void setOrgSetDt(String orgSetDt) {
		this.orgSetDt = orgSetDt;
	}
	public String getProcSts() {
		return procSts;
	}
	public void setProcSts(String procSts) {
		this.procSts = procSts;
	}
	public String getAddData() {
		return addData;
	}
	public void setAddData(String addData) {
		this.addData = addData;
	}
	public String getAtd() {
		return atd;
	}
	public void setAtd(String atd) {
		this.atd = atd;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getMsgSys() {
		return msgSys;
	}
	public void setMsgSys(String msgSys) {
		this.msgSys = msgSys;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}