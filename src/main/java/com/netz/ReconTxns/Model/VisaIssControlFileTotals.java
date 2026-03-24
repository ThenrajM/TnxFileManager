package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="visaIssControlFileTotals")
public class VisaIssControlFileTotals 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public int sno;
	public String fileName;
	public String tcTcr;
	public String monTxnCount;
	public String txnCount;
	public String batchCount;
	public String amountCount;
	public String tcrCount;
	public String computedFrom;
	public String remarks;
	public String fileDate;
    public String byWhom;
	
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getFileDate() {
		return fileDate;
	}
	public void setFileDate(String fileDate) {
		this.fileDate = fileDate;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getTcTcr() {
		return tcTcr;
	}
	public void setTcTcr(String tcTcr) {
		this.tcTcr = tcTcr;
	}
	public String getMonTxnCount() {
		return monTxnCount;
	}
	public void setMonTxnCount(String monTxnCount) {
		this.monTxnCount = monTxnCount;
	}
	public String getTxnCount() {
		return txnCount;
	}
	public void setTxnCount(String txnCount) {
		this.txnCount = txnCount;
	}
	public String getBatchCount() {
		return batchCount;
	}
	public void setBatchCount(String batchCount) {
		this.batchCount = batchCount;
	}
	public String getAmountCount() {
		return amountCount;
	}
	public void setAmountCount(String amountCount) {
		this.amountCount = amountCount;
	}
	public String getTcrCount() {
		return tcrCount;
	}
	public void setTcrCount(String tcrCount) {
		this.tcrCount = tcrCount;
	}
	public String getComputedFrom() {
		return computedFrom;
	}
	public void setComputedFrom(String computedFrom) {
		this.computedFrom = computedFrom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
}
