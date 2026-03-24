package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RUPAYFT81_2")
public class RupayFT81 {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String filename="";
	private String filedate="";
	private String fileType="";
	private String msgSys="";
	private String remarks="";
	private String iOrA="";
	private String participantId="";
	private String binLowValue="";
	private String binHighValue="";
	private String panLength="";
	private String binMsgType="";
	private String cardType="";
	private String cardProduct="";
	private String cardVariant="";
	private String cardTechnology="";
	private String schemeCode="";
	private String domainUsage="";
	private String binCurrencyCode="";
	private String binCountryCode="";
	private String binActivationDate="";
	private String statusFlag="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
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
	public String getMsgSys() {
		return msgSys;
	}
	public void setMsgSys(String msgSys) {
		this.msgSys = msgSys;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getParticipantId() {
		return participantId;
	}
	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}
	public String getBinLowValue() {
		return binLowValue;
	}
	public void setBinLowValue(String binLowValue) {
		this.binLowValue = binLowValue;
	}
	public String getBinHighValue() {
		return binHighValue;
	}
	public void setBinHighValue(String binHighValue) {
		this.binHighValue = binHighValue;
	}
	public String getPanLength() {
		return panLength;
	}
	public void setPanLength(String panLength) {
		this.panLength = panLength;
	}
	public String getBinMsgType() {
		return binMsgType;
	}
	public void setBinMsgType(String binMsgType) {
		this.binMsgType = binMsgType;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getCardProduct() {
		return cardProduct;
	}
	public void setCardProduct(String cardProduct) {
		this.cardProduct = cardProduct;
	}
	public String getCardVariant() {
		return cardVariant;
	}
	public void setCardVariant(String cardVariant) {
		this.cardVariant = cardVariant;
	}
	public String getCardTechnology() {
		return cardTechnology;
	}
	public void setCardTechnology(String cardTechnology) {
		this.cardTechnology = cardTechnology;
	}
	public String getSchemeCode() {
		return schemeCode;
	}
	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}
	public String getDomainUsage() {
		return domainUsage;
	}
	public void setDomainUsage(String domainUsage) {
		this.domainUsage = domainUsage;
	}
	public String getBinCurrencyCode() {
		return binCurrencyCode;
	}
	public void setBinCurrencyCode(String binCurrencyCode) {
		this.binCurrencyCode = binCurrencyCode;
	}
	public String getBinCountryCode() {
		return binCountryCode;
	}
	public void setBinCountryCode(String binCountryCode) {
		this.binCountryCode = binCountryCode;
	}
	public String getBinActivationDate() {
		return binActivationDate;
	}
	public void setBinActivationDate(String binActivationDate) {
		this.binActivationDate = binActivationDate;
	}
	public String getStatusFlag() {
		return statusFlag;
	}
	public void setStatusFlag(String statusFlag) {
		this.statusFlag = statusFlag;
	}
}
