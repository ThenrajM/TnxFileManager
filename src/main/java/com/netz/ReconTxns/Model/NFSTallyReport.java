package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class NFSTallyReport 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String remarks="";
	private String fileDate="";
	private String filename="";
	private String cycle="";
	private String iOrA="";
	private String txndate="";
	private String txntime="";
	private String nfsCount="";
	private String nfsAmount="";
	private String nfsRevCount="";
	private String nfsRevAmount="";
	private String glCreditCount="";
	private String glCreditAmount="";
	private String glDebitCount="";
	private String glDebitAmount="";
	private String glPrvBalCount="";
	private String glPrvBalAmount="";
	private String glNextBalCount="";
	private String glNextBalAmount="";
	private String diff="";
	private String diffAmount="";
	private String overageCount="";
	private String overageAmount="";
	private String shortageCount="";
	private String shortageAmount="";
	private String diff2="";
	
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
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFileDate() {
		return fileDate;
	}
	public void setFileDate(String fileDate) {
		this.fileDate = fileDate;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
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
	public String getNfsCount() {
		return nfsCount;
	}
	public void setNfsCount(String nfsCount) {
		this.nfsCount = nfsCount;
	}
	public String getNfsAmount() {
		return nfsAmount;
	}
	public void setNfsAmount(String nfsAmount) {
		this.nfsAmount = nfsAmount;
	}
	public String getNfsRevCount() {
		return nfsRevCount;
	}
	public void setNfsRevCount(String nfsRevCount) {
		this.nfsRevCount = nfsRevCount;
	}
	public String getNfsRevAmount() {
		return nfsRevAmount;
	}
	public void setNfsRevAmount(String nfsRevAmount) {
		this.nfsRevAmount = nfsRevAmount;
	}
	public String getGlCreditCount() {
		return glCreditCount;
	}
	public void setGlCreditCount(String glCreditCount) {
		this.glCreditCount = glCreditCount;
	}
	public String getGlCreditAmount() {
		return glCreditAmount;
	}
	public void setGlCreditAmount(String glCreditAmount) {
		this.glCreditAmount = glCreditAmount;
	}
	public String getGlDebitCount() {
		return glDebitCount;
	}
	public void setGlDebitCount(String glDebitCount) {
		this.glDebitCount = glDebitCount;
	}
	public String getGlDebitAmount() {
		return glDebitAmount;
	}
	public void setGlDebitAmount(String glDebitAmount) {
		this.glDebitAmount = glDebitAmount;
	}
	public String getGlPrvBalCount() {
		return glPrvBalCount;
	}
	public void setGlPrvBalCount(String glPrvBalCount) {
		this.glPrvBalCount = glPrvBalCount;
	}
	public String getGlPrvBalAmount() {
		return glPrvBalAmount;
	}
	public void setGlPrvBalAmount(String glPrvBalAmount) {
		this.glPrvBalAmount = glPrvBalAmount;
	}
	public String getGlNextBalCount() {
		return glNextBalCount;
	}
	public void setGlNextBalCount(String glNextBalCount) {
		this.glNextBalCount = glNextBalCount;
	}
	public String getGlNextBalAmount() {
		return glNextBalAmount;
	}
	public void setGlNextBalAmount(String glNextBalAmount) {
		this.glNextBalAmount = glNextBalAmount;
	}
	public String getDiff() {
		return diff;
	}
	public void setDiff(String diff) {
		this.diff = diff;
	}
	public String getDiffAmount() {
		return diffAmount;
	}
	public void setDiffAmount(String diffAmount) {
		this.diffAmount = diffAmount;
	}
	public String getOverageCount() {
		return overageCount;
	}
	public void setOverageCount(String overageCount) {
		this.overageCount = overageCount;
	}
	public String getOverageAmount() {
		return overageAmount;
	}
	public void setOverageAmount(String overageAmount) {
		this.overageAmount = overageAmount;
	}
	public String getShortageCount() {
		return shortageCount;
	}
	public void setShortageCount(String shortageCount) {
		this.shortageCount = shortageCount;
	}
	public String getShortageAmount() {
		return shortageAmount;
	}
	public void setShortageAmount(String shortageAmount) {
		this.shortageAmount = shortageAmount;
	}
	public String getDiff2() {
		return diff2;
	}
	public void setDiff2(String diff2) {
		this.diff2 = diff2;
	}
}
