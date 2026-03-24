package com.netz.ReconTxns.Model;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayftfeeINT")
public class RupayFTFeeINT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String iOrA="NA";
	private String mti="NA";
	private String funCd="NA";
	private String recNum="NA";
	private String amtTxn="0";
	private String setDCInd="NA";
	private String amtSet="0";
	private String ccyCdSet="NA";
	private String feeTpCd="0";
	private String intrchngCtg="NA";
	private String feeAmt="0";
	private String feeDCInd="0";
	private String feeCcy="NA";
	private String cardNum="NA";
	private String crdAcptTrmId="NA";
	private String apprvlCd="NA";
	private String filedate="NA";
	private String fileType="NA";
	private String filename="NA";
	private String msgSys="NA";
	private String byWhom="NA";
	private String remarks="NA";
	private String acqInstCd="NA";
	private String panEntryMode="NA";
	
	public String getAcqInstCd() {
		return acqInstCd;
	}
	public void setAcqInstCd(String acqInstCd) {
		this.acqInstCd = acqInstCd;
	}
	public String getPanEntryMode() {
		return panEntryMode;
	}
	public void setPanEntryMode(String panEntryMode) {
		this.panEntryMode = panEntryMode;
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
	public String getAmtTxn() {
		return amtTxn;
	}
	public void setAmtTxn(String amtTxn) {
		this.amtTxn = amtTxn;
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
	public String getFeeTpCd() {
		return feeTpCd;
	}
	public void setFeeTpCd(String feeTpCd) {
		this.feeTpCd = feeTpCd;
	}
	public String getIntrchngCtg() {
		return intrchngCtg;
	}
	public void setIntrchngCtg(String intrchngCtg) {
		this.intrchngCtg = intrchngCtg;
	}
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
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getCrdAcptTrmId() {
		return crdAcptTrmId;
	}
	public void setCrdAcptTrmId(String crdAcptTrmId) {
		this.crdAcptTrmId = crdAcptTrmId;
	}
	public String getApprvlCd() {
		return apprvlCd;
	}
	public void setApprvlCd(String apprvlCd) {
		this.apprvlCd = apprvlCd;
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
