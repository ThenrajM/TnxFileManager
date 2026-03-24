package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class FeeAmount 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String sno;
	private String txnType;
	private String feeType;
	private String ic;
	private String rate;
	private String amtOrPer;
	private String flatOrSlab;
	private String appliedOn;
	private String iOrA;
	private String slabTop;
	private String slabBottom;
	private String currency;
	
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getFeeType() {
		return feeType;
	}
	public void setFeeType(String feeType) {
		this.feeType = feeType;
	}
	public String getIc() {
		return ic;
	}
	public void setIc(String ic) {
		this.ic = ic;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getAmtOrPer() {
		return amtOrPer;
	}
	public void setAmtOrPer(String amtOrPer) {
		this.amtOrPer = amtOrPer;
	}
	public String getFlatOrSlab() {
		return flatOrSlab;
	}
	public void setFlatOrSlab(String flatOrSlab) {
		this.flatOrSlab = flatOrSlab;
	}
	public String getAppliedOn() {
		return appliedOn;
	}
	public void setAppliedOn(String appliedOn) {
		this.appliedOn = appliedOn;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getSlabTop() {
		return slabTop;
	}
	public void setSlabTop(String slabTop) {
		this.slabTop = slabTop;
	}
	public String getSlabBottom() {
		return slabBottom;
	}
	public void setSlabBottom(String slabBottom) {
		this.slabBottom = slabBottom;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
}
