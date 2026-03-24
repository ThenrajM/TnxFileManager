package com.netz.ReconTxns.Model;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupayvalidationreportINT")
public class RupayValidationINT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String summaryDate="NA";
	private String txnCycle="NA";
	private String bin="NA";
	private String inwOrOut="NA";
	private String txnStatus="NA";
	private String transactionStage="NA";
	private String transactionType="NA";
	private String txnChannel="NA";
	private String funcCode="NA";
	private String dsrCount="NA";
	private String dsrAmountDR="NA";
	private String dsrAmountCR="NA";
	private String rawDataCount="NA";
	private String rawDataAmountDR="NA";
	private String rawDataAmountCR="NA";
	private String diffCount="NA";
	private String diffAmountDR="NA";
	private String diffAmountCR="NA";
	private String filedate="NA";
	private String filename="NA";
	private String bywhom="NA";
	private String remarks="NA";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTxnCycle() {
		return txnCycle;
	}
	public void setTxnCycle(String txnCycle) {
		this.txnCycle = txnCycle;
	}
	public String getBin() {
		return bin;
	}
	public void setBin(String bin) {
		this.bin = bin;
	}
	public String getInwOrOut() {
		return inwOrOut;
	}
	public void setInwOrOut(String inwOrOut) {
		this.inwOrOut = inwOrOut;
	}
	public String getTxnStatus() {
		return txnStatus;
	}
	public void setTxnStatus(String txnStatus) {
		this.txnStatus = txnStatus;
	}
	public String getTransactionStage() {
		return transactionStage;
	}
	public void setTransactionStage(String transactionStage) {
		this.transactionStage = transactionStage;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public String getTxnChannel() {
		return txnChannel;
	}
	public void setTxnChannel(String txnChannel) {
		this.txnChannel = txnChannel;
	}
	public String getFuncCode() {
		return funcCode;
	}
	public void setFuncCode(String funcCode) {
		this.funcCode = funcCode;
	}
	public String getDsrCount() {
		return dsrCount;
	}
	public void setDsrCount(String dsrCount) {
		this.dsrCount = dsrCount;
	}
	public String getDsrAmountDR() {
		return dsrAmountDR;
	}
	public void setDsrAmountDR(String dsrAmountDR) {
		this.dsrAmountDR = dsrAmountDR;
	}
	public String getDsrAmountCR() {
		return dsrAmountCR;
	}
	public void setDsrAmountCR(String dsrAmountCR) {
		this.dsrAmountCR = dsrAmountCR;
	}
	public String getRawDataCount() {
		return rawDataCount;
	}
	public void setRawDataCount(String rawDataCount) {
		this.rawDataCount = rawDataCount;
	}
	public String getRawDataAmountDR() {
		return rawDataAmountDR;
	}
	public void setRawDataAmountDR(String rawDataAmountDR) {
		this.rawDataAmountDR = rawDataAmountDR;
	}
	public String getRawDataAmountCR() {
		return rawDataAmountCR;
	}
	public void setRawDataAmountCR(String rawDataAmountCR) {
		this.rawDataAmountCR = rawDataAmountCR;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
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
	public String getSummaryDate() {
		return summaryDate;
	}
	public void setSummaryDate(String summaryDate) {
		this.summaryDate = summaryDate;
	}
	public String getDiffCount() {
		return diffCount;
	}
	public void setDiffCount(String diffCount) {
		this.diffCount = diffCount;
	}
	public String getDiffAmountDR() {
		return diffAmountDR;
	}
	public void setDiffAmountDR(String diffAmountDR) {
		this.diffAmountDR = diffAmountDR;
	}
	public String getDiffAmountCR() {
		return diffAmountCR;
	}
	public void setDiffAmountCR(String diffAmountCR) {
		this.diffAmountCR = diffAmountCR;
	}
}
