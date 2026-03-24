package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity 
@Table(name="dsrcontroltotalsfileINT")
public class DSRcontrolTotalsFileINT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String setlDate="NA";
	private String txnCycle="NA";
	private String prodName="NA";
	private String bankName="NA";
	private String setlBin="NA";
	private String issBin="NA";
	private String inwOut="NA";
	private String apprDec="NA";
	private String txnStage="NA";
	private String txnType="NA";
	private String txnchannel="NA";
	private String funcCode="NA";
	private String txnCount="0";
	private String txnCcy="NA";
	private String amtDr="0";
	private String amtCr="0";
	private String setlCcy="NA";
	private String setlAmtDr="0";
	private String setlAmtCr="0";
	private String icFeeDr="0";
	private String icFeeCr="0";
	private String memFeeDr="0";
	private String memFeeCr="0";
	private String othFeeDr="0";
	private String othFeeCr="0";
	private String gstDr="0";
	private String gstCr="0";
	private String finalCr="0";
	private String finalDr="0";
	private String finalNet="0";
	private String typekey="NA";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getSetlDate() {
		return setlDate;
	}
	public void setSetlDate(String setlDate) {
		this.setlDate = setlDate;
	}
	public String getTxnCycle() {
		return txnCycle;
	}
	public void setTxnCycle(String txnCycle) {
		this.txnCycle = txnCycle;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getSetlBin() {
		return setlBin;
	}
	public void setSetlBin(String setlBin) {
		this.setlBin = setlBin;
	}
	public String getIssBin() {
		return issBin;
	}
	public void setIssBin(String issBin) {
		this.issBin = issBin;
	}
	public String getInwOut() {
		return inwOut;
	}
	public void setInwOut(String inwOut) {
		this.inwOut = inwOut;
	}
	public String getApprDec() {
		return apprDec;
	}
	public void setApprDec(String apprDec) {
		this.apprDec = apprDec;
	}
	public String getTxnType() {
		return txnType;
	}
	public String getTxnStage() {
		return txnStage;
	}
	public void setTxnStage(String txnStage) {
		this.txnStage = txnStage;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getTxnchannel() {
		return txnchannel;
	}
	public void setTxnchannel(String txnchannel) {
		this.txnchannel = txnchannel;
	}
	public String getFuncCode() {
		return funcCode;
	}
	public void setFuncCode(String funcCode) {
		this.funcCode = funcCode;
	}
	public String getTxnCount() {
		return txnCount;
	}
	public void setTxnCount(String txnCount) {
		this.txnCount = txnCount;
	}
	public String getTxnCcy() {
		return txnCcy;
	}
	public void setTxnCcy(String txnCcy) {
		this.txnCcy = txnCcy;
	}
	public String getAmtDr() {
		return amtDr;
	}
	public void setAmtDr(String amtDr) {
		this.amtDr = amtDr;
	}
	public String getAmtCr() {
		return amtCr;
	}
	public void setAmtCr(String amtCr) {
		this.amtCr = amtCr;
	}
	public String getSetlCcy() {
		return setlCcy;
	}
	public void setSetlCcy(String setlCcy) {
		this.setlCcy = setlCcy;
	}
	public String getSetlAmtDr() {
		return setlAmtDr;
	}
	public void setSetlAmtDr(String setlAmtDr) {
		this.setlAmtDr = setlAmtDr;
	}
	public String getSetlAmtCr() {
		return setlAmtCr;
	}
	public void setSetlAmtCr(String setlAmtCr) {
		this.setlAmtCr = setlAmtCr;
	}
	public String getIcFeeDr() {
		return icFeeDr;
	}
	public void setIcFeeDr(String icFeeDr) {
		this.icFeeDr = icFeeDr;
	}
	public String getIcFeeCr() {
		return icFeeCr;
	}
	public void setIcFeeCr(String icFeeCr) {
		this.icFeeCr = icFeeCr;
	}
	public String getMemFeeDr() {
		return memFeeDr;
	}
	public void setMemFeeDr(String memFeeDr) {
		this.memFeeDr = memFeeDr;
	}
	public String getMemFeeCr() {
		return memFeeCr;
	}
	public void setMemFeeCr(String memFeeCr) {
		this.memFeeCr = memFeeCr;
	}
	public String getOthFeeDr() {
		return othFeeDr;
	}
	public void setOthFeeDr(String othFeeDr) {
		this.othFeeDr = othFeeDr;
	}
	public String getOthFeeCr() {
		return othFeeCr;
	}
	public void setOthFeeCr(String othFeeCr) {
		this.othFeeCr = othFeeCr;
	}
	public String getGstDr() {
		return gstDr;
	}
	public void setGstDr(String gstDr) {
		this.gstDr = gstDr;
	}
	public String getGstCr() {
		return gstCr;
	}
	public void setGstCr(String gstCr) {
		this.gstCr = gstCr;
	}
	public String getFinalCr() {
		return finalCr;
	}
	public void setFinalCr(String finalCr) {
		this.finalCr = finalCr;
	}
	public String getFinalDr() {
		return finalDr;
	}
	public void setFinalDr(String finalDr) {
		this.finalDr = finalDr;
	}
	public String getFinalNet() {
		return finalNet;
	}
	public void setFinalNet(String finalNet) {
		this.finalNet = finalNet;
	}
	public String getTypekey() {
		return typekey;
	}
	public void setTypekey(String typekey) {
		this.typekey = typekey;
	}
	
}
