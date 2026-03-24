package com.netz.ReconTxns.Model;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity

public class AccountingEntries 
{	
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String channel;
	private String objct;
	private String o_d;
	private String reconStatus;
	private String updCount;
	private String cOrD;
	private String accountHead;
	private String acHead;
	private String acSubHead;
	private String remarks;
	private String txnType;

	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getChannel() {
		return channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public String getObjct() {
		return objct;
	}
	public void setObjct(String objct) {
		this.objct = objct;
	}
	public String getO_d() {
		return o_d;
	}
	public void setO_d(String o_d) {
		this.o_d = o_d;
	}
	public String getReconStatus() {
		return reconStatus;
	}
	public void setReconStatus(String reconStatus) {
		this.reconStatus = reconStatus;
	}
	public String getUpdCount() {
		return updCount;
	}
	public void setUpdCount(String updCount) {
		this.updCount = updCount;
	}
	public String getcOrD() {
		return cOrD;
	}
	public void setcOrD(String cOrD) {
		this.cOrD = cOrD;
	}
	public String getAccountHead() {
		return accountHead;
	}
	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}
	public String getAcHead() {
		return acHead;
	}
	public void setAcHead(String acHead) {
		this.acHead = acHead;
	}
	public String getAcSubHead() {
		return acSubHead;
	}
	public void setAcSubHead(String acSubHead) {
		this.acSubHead = acSubHead;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	public String toString()
    {
		String deli="|";
        return sno+deli+channel+deli+objct+deli+o_d+deli+reconStatus+
        		deli+updCount+deli+accountHead+deli+acHead+deli+acSubHead+deli+remarks+"\r\n";
    }
}
