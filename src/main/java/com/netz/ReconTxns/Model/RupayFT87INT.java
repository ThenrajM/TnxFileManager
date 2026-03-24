package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayft87INT")
public class RupayFT87INT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String iOrA="NA";
	private String mti="NA";
	private String funCd="NA";
	private String recNum="NA";
	private String dtTmLcTxn="NA";
	private String pan="NA";
	private String rrn="NA";
	private String acqInstCd="NA";
	private String apprvlCd="NA";
	private String crdAcptTrmId="NA";
	private String amtTxn="000000000000000";
	private String ccyCdTxn="NA";
	private String amtAdd="000000000000000";
	private String txnOrgInstCd="NA";
	private String txnDesInstCd="NA";
	private String unFlNm="NA";
	private String dtSet="NA";
	private String setDCInd="NA";
	private String amtSet="NA";
	private String ccyCdSet="NA";
	private String convRtSet="NA";
	private String amtBil="NA";
	private String convRtBil="NA";
	private String ccyCdBil="NA";
	private String rgcsRcvdDt="NA";
	private String atd="NA";
	private String filedate="NA";
	private String fileType="NA";
	private String filename="NA";
	private String msgSys="NA";
	private String byWhom="NA";
	private String remarks="NA";
	private String feeAmt="NA";
	private String feeDCInd="NA";
	private String feeCcy="NA";
	private String feeTpCd="NA";
	
	
	
	public String getFeeAmt() {
		return feeAmt;
	}
	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}
	public String getFeeDCInd() {
		return feeDCInd;
	}
	public void setFeeDCInd(String feeDCInd) {
		this.feeDCInd = feeDCInd;
	}
	public String getFeeCcy() {
		return feeCcy;
	}
	public void setFeeCcy(String feeCcy) {
		this.feeCcy = feeCcy;
	}
	public String getFeeTpCd() {
		return feeTpCd;
	}
	public void setFeeTpCd(String feeTpCd) {
		this.feeTpCd = feeTpCd;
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
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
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
	public String getAmtAdd() {
		return amtAdd;
	}
	public void setAmtAdd(String amtAdd) {
		this.amtAdd = amtAdd;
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
	public String getAmtBil() {
		return amtBil;
	}
	public void setAmtBil(String amtBil) {
		this.amtBil = amtBil;
	}
	public String getConvRtBil() {
		return convRtBil;
	}
	public void setConvRtBil(String convRtBil) {
		this.convRtBil = convRtBil;
	}
	public String getCcyCdBil() {
		return ccyCdBil;
	}
	public void setCcyCdBil(String ccyCdBil) {
		this.ccyCdBil = ccyCdBil;
	}
	public String getRgcsRcvdDt() {
		return rgcsRcvdDt;
	}
	public void setRgcsRcvdDt(String rgcsRcvdDt) {
		this.rgcsRcvdDt = rgcsRcvdDt;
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