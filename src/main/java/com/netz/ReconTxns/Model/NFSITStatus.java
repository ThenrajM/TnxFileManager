package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class NFSITStatus implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int    sno;
	private String reconStatus="";
	private String reconStage;
	private String remarks;
	private String receivedDate;
	private String reconDate;
	private String paramMatch;
	private String byWhom;
	private int    updCount;
	private String Channel;
	private String entityId;
	private String keyId;
	private String txnId;
	private String amount;
	private String txnDate;
	private String txnTime;
    private String reconday;
    private String revisedDate="";
    @Column(name="o_d")
	private String od;
    private String txnType="";
    private String settlementStatus="";
	private String settlementDate="";
	private String respCode="";
    private String revCode="";
	
	
	public String getRevCode() {
		return revCode;
	}
	public void setRevCode(String revCode) {
		this.revCode = revCode;
	}
	
	public String getRespCode() {
		return respCode;
	}

	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getOd() {
		return od;
	}
	public void setOd(String od) {
		this.od = od;
	}
	public String getRevisedDate() {
		return revisedDate;
	}
	public void setRevisedDate(String revisedDate) {
		this.revisedDate = revisedDate;
	}		
	public String getReconday() {
		return reconday;
	}
	public void setReconday(String reconday) {
		this.reconday = reconday;
	}
	public String getTxnDate() {
		return txnDate;
	}
	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}
	public String getTxnTime() {
		return txnTime;
	}
	public void setTxnTime(String txnTime) {
		this.txnTime = txnTime;
	}
	
	public String getTxnId() {
		return txnId;
	}
	public void setTxnId(String txnId) {
		this.txnId = txnId;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	/*@ManyToOne
	@JoinColumn(name="keyId" , referencedColumnName="KEYID")
	private NFSIT nfsEnt=new NFSIT();
	
	public NFSIT getNfsEnt() {
		return nfsEnt;
	}
	public void setNfsEnt(NFSIT nfsEnt) {
		this.nfsEnt = nfsEnt;
	}*/
	
	public int getSno() {
		return sno;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getReconStatus() {
		return reconStatus;
	}
	public void setReconStatus(String reconStatus) {
		this.reconStatus = reconStatus;
	}
	public String getReconStage() {
		return reconStage;
	}
	public void setReconStage(String reconStage) {
		this.reconStage = reconStage;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}
	public String getReconDate() {
		return reconDate;
	}
	public void setReconDate(String reconDate) {
		this.reconDate = reconDate;
	}
	public String getParamMatch() {
		return paramMatch;
	}
	public void setParamMatch(String paramMatch) {
		this.paramMatch = paramMatch;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public int getUpdCount() {
		return updCount;
	}
	public void setUpdCount(int updCount) {
		this.updCount = updCount;
	}
	public String getChannel() {
		return Channel;
	}
	public void setChannel(String channel) {
		Channel = channel;
	}
	public String getEntityId() {
		return entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}
	public String getSettlementStatus() {
		return settlementStatus;
	}
	public void setSettlementStatus(String settlementStatus) {
		this.settlementStatus = settlementStatus;
	}
	public String getSettlementDate() {
		return settlementDate;
	}
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}
}