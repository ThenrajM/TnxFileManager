package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BNADenominationCount 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="";
	private String remarks="";
	private String atmId="";
	@Column(name="DATE1")
	private String date="";
	private String time="";
	private String cas1Deno="";
	private String cas2Deno="";
	private String cas3Deno="";
	private String cas4Deno="";
	private String cas5Deno="";
	private String cas6Deno="";
	private String cas7Deno="";
	private String cas8Deno="";
	private String totalAmt="";
	private String cas1Init="";
	private String cas2Init="";
	private String cas3Init="";
	private String cas4Init="";
	private String cas5Init="";
	private String cas6Init="";
	private String cas7Init="";
	private String cas8Init="";
	private String totalInit="";
	private String cas1Disp="";
	private String cas2Disp="";
	private String cas3Disp="";
	private String cas4Disp="";
	private String cas5Disp="";
	private String cas6Disp="";
	private String cas7Disp="";
	private String cas8Disp="";
	private String totalDisp="";
	private String cas1Depo="";
	private String cas2Depo="";
	private String cas3Depo="";
	private String cas4Depo="";
	private String cas5Depo="";
	private String cas6Depo="";
	private String cas7Depo="";
	private String cas8Depo="";
	private String totalDepo="";
	private String cas1Rem="";
	private String cas2Rem="";
	private String cas3Rem="";
	private String cas4Rem="";
	private String cas5Rem="";
	private String cas6Rem="";
	private String cas7Rem="";
	private String cas8Rem="";
	private String totalRem="";
	private String cas1Retract="";
	private String cas2Retract="";
	private String cas3Retract="";
	private String cas4Retract="";
	private String cas5Retract="";
	private String cas6Retract="";
	private String cas7Retract="";
	private String cas8Retract="";
	private String totalRetract="";
	private String cas1Retain="";
	private String cas2Retain="";
	private String cas3Retain="";
	private String cas4Retain="";
	private String cas5Retain="";
	private String cas6Retain="";
	private String cas7Retain="";
	private String cas8Retain="";
	private String totalRetain="";
	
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
	public String getAtmId() {
		return atmId;
	}
	public void setAtmId(String atmId) {
		this.atmId = atmId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public String getCas1Deno() {
		return cas1Deno;
	}
	public void setCas1Deno(String cas1Deno) {
		this.cas1Deno = cas1Deno;
	}
	public String getCas2Deno() {
		return cas2Deno;
	}
	public void setCas2Deno(String cas2Deno) {
		this.cas2Deno = cas2Deno;
	}
	public String getCas3Deno() {
		return cas3Deno;
	}
	public void setCas3Deno(String cas3Deno) {
		this.cas3Deno = cas3Deno;
	}
	public String getCas4Deno() {
		return cas4Deno;
	}
	public void setCas4Deno(String cas4Deno) {
		this.cas4Deno = cas4Deno;
	}
	public String getCas5Deno() {
		return cas5Deno;
	}
	public void setCas5Deno(String cas5Deno) {
		this.cas5Deno = cas5Deno;
	}
	public String getCas6Deno() {
		return cas6Deno;
	}
	public void setCas6Deno(String cas6Deno) {
		this.cas6Deno = cas6Deno;
	}
	public String getCas7Deno() {
		return cas7Deno;
	}
	public void setCas7Deno(String cas7Deno) {
		this.cas7Deno = cas7Deno;
	}
	public String getCas8Deno() {
		return cas8Deno;
	}
	public void setCas8Deno(String cas8Deno) {
		this.cas8Deno = cas8Deno;
	}
	public String getTotalAmt() {
		return totalAmt;
	}
	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}
	public String getCas1Init() {
		return cas1Init;
	}
	public void setCas1Init(String cas1Init) {
		this.cas1Init = cas1Init;
	}
	public String getCas2Init() {
		return cas2Init;
	}
	public void setCas2Init(String cas2Init) {
		this.cas2Init = cas2Init;
	}
	public String getCas3Init() {
		return cas3Init;
	}
	public void setCas3Init(String cas3Init) {
		this.cas3Init = cas3Init;
	}
	public String getCas4Init() {
		return cas4Init;
	}
	public void setCas4Init(String cas4Init) {
		this.cas4Init = cas4Init;
	}
	public String getCas5Init() {
		return cas5Init;
	}
	public void setCas5Init(String cas5Init) {
		this.cas5Init = cas5Init;
	}
	public String getCas6Init() {
		return cas6Init;
	}
	public void setCas6Init(String cas6Init) {
		this.cas6Init = cas6Init;
	}
	public String getCas7Init() {
		return cas7Init;
	}
	public void setCas7Init(String cas7Init) {
		this.cas7Init = cas7Init;
	}
	public String getCas8Init() {
		return cas8Init;
	}
	public void setCas8Init(String cas8Init) {
		this.cas8Init = cas8Init;
	}
	public String getTotalInit() {
		return totalInit;
	}
	public void setTotalInit(String totalInit) {
		this.totalInit = totalInit;
	}
	public String getCas1Disp() {
		return cas1Disp;
	}
	public void setCas1Disp(String cas1Disp) {
		this.cas1Disp = cas1Disp;
	}
	public String getCas2Disp() {
		return cas2Disp;
	}
	public void setCas2Disp(String cas2Disp) {
		this.cas2Disp = cas2Disp;
	}
	public String getCas3Disp() {
		return cas3Disp;
	}
	public void setCas3Disp(String cas3Disp) {
		this.cas3Disp = cas3Disp;
	}
	public String getCas4Disp() {
		return cas4Disp;
	}
	public void setCas4Disp(String cas4Disp) {
		this.cas4Disp = cas4Disp;
	}
	public String getCas5Disp() {
		return cas5Disp;
	}
	public void setCas5Disp(String cas5Disp) {
		this.cas5Disp = cas5Disp;
	}
	public String getCas6Disp() {
		return cas6Disp;
	}
	public void setCas6Disp(String cas6Disp) {
		this.cas6Disp = cas6Disp;
	}
	public String getCas7Disp() {
		return cas7Disp;
	}
	public void setCas7Disp(String cas7Disp) {
		this.cas7Disp = cas7Disp;
	}
	public String getCas8Disp() {
		return cas8Disp;
	}
	public void setCas8Disp(String cas8Disp) {
		this.cas8Disp = cas8Disp;
	}
	public String getTotalDisp() {
		return totalDisp;
	}
	public void setTotalDisp(String totalDisp) {
		this.totalDisp = totalDisp;
	}
	public String getCas1Depo() {
		return cas1Depo;
	}
	public void setCas1Depo(String cas1Depo) {
		this.cas1Depo = cas1Depo;
	}
	public String getCas2Depo() {
		return cas2Depo;
	}
	public void setCas2Depo(String cas2Depo) {
		this.cas2Depo = cas2Depo;
	}
	public String getCas3Depo() {
		return cas3Depo;
	}
	public void setCas3Depo(String cas3Depo) {
		this.cas3Depo = cas3Depo;
	}
	public String getCas4Depo() {
		return cas4Depo;
	}
	public void setCas4Depo(String cas4Depo) {
		this.cas4Depo = cas4Depo;
	}
	public String getCas5Depo() {
		return cas5Depo;
	}
	public void setCas5Depo(String cas5Depo) {
		this.cas5Depo = cas5Depo;
	}
	public String getCas6Depo() {
		return cas6Depo;
	}
	public void setCas6Depo(String cas6Depo) {
		this.cas6Depo = cas6Depo;
	}
	public String getCas7Depo() {
		return cas7Depo;
	}
	public void setCas7Depo(String cas7Depo) {
		this.cas7Depo = cas7Depo;
	}
	public String getCas8Depo() {
		return cas8Depo;
	}
	public void setCas8Depo(String cas8Depo) {
		this.cas8Depo = cas8Depo;
	}
	public String getTotalDepo() {
		return totalDepo;
	}
	public void setTotalDepo(String totalDepo) {
		this.totalDepo = totalDepo;
	}
	public String getCas1Rem() {
		return cas1Rem;
	}
	public void setCas1Rem(String cas1Rem) {
		this.cas1Rem = cas1Rem;
	}
	public String getCas2Rem() {
		return cas2Rem;
	}
	public void setCas2Rem(String cas2Rem) {
		this.cas2Rem = cas2Rem;
	}
	public String getCas3Rem() {
		return cas3Rem;
	}
	public void setCas3Rem(String cas3Rem) {
		this.cas3Rem = cas3Rem;
	}
	public String getCas4Rem() {
		return cas4Rem;
	}
	public void setCas4Rem(String cas4Rem) {
		this.cas4Rem = cas4Rem;
	}
	public String getCas5Rem() {
		return cas5Rem;
	}
	public void setCas5Rem(String cas5Rem) {
		this.cas5Rem = cas5Rem;
	}
	public String getCas6Rem() {
		return cas6Rem;
	}
	public void setCas6Rem(String cas6Rem) {
		this.cas6Rem = cas6Rem;
	}
	public String getCas7Rem() {
		return cas7Rem;
	}
	public void setCas7Rem(String cas7Rem) {
		this.cas7Rem = cas7Rem;
	}
	public String getCas8Rem() {
		return cas8Rem;
	}
	public void setCas8Rem(String cas8Rem) {
		this.cas8Rem = cas8Rem;
	}
	public String getTotalRem() {
		return totalRem;
	}
	public void setTotalRem(String totalRem) {
		this.totalRem = totalRem;
	}
	public String getCas1Retract() {
		return cas1Retract;
	}
	public void setCas1Retract(String cas1Retract) {
		this.cas1Retract = cas1Retract;
	}
	public String getCas2Retract() {
		return cas2Retract;
	}
	public void setCas2Retract(String cas2Retract) {
		this.cas2Retract = cas2Retract;
	}
	public String getCas3Retract() {
		return cas3Retract;
	}
	public void setCas3Retract(String cas3Retract) {
		this.cas3Retract = cas3Retract;
	}
	public String getCas4Retract() {
		return cas4Retract;
	}
	public void setCas4Retract(String cas4Retract) {
		this.cas4Retract = cas4Retract;
	}
	public String getCas5Retract() {
		return cas5Retract;
	}
	public void setCas5Retract(String cas5Retract) {
		this.cas5Retract = cas5Retract;
	}
	public String getCas6Retract() {
		return cas6Retract;
	}
	public void setCas6Retract(String cas6Retract) {
		this.cas6Retract = cas6Retract;
	}
	public String getCas7Retract() {
		return cas7Retract;
	}
	public void setCas7Retract(String cas7Retract) {
		this.cas7Retract = cas7Retract;
	}
	public String getCas8Retract() {
		return cas8Retract;
	}
	public void setCas8Retract(String cas8Retract) {
		this.cas8Retract = cas8Retract;
	}
	public String getTotalRetract() {
		return totalRetract;
	}
	public void setTotalRetract(String totalRetract) {
		this.totalRetract = totalRetract;
	}
	public String getCas1Retain() {
		return cas1Retain;
	}
	public void setCas1Retain(String cas1Retain) {
		this.cas1Retain = cas1Retain;
	}
	public String getCas2Retain() {
		return cas2Retain;
	}
	public void setCas2Retain(String cas2Retain) {
		this.cas2Retain = cas2Retain;
	}
	public String getCas3Retain() {
		return cas3Retain;
	}
	public void setCas3Retain(String cas3Retain) {
		this.cas3Retain = cas3Retain;
	}
	public String getCas4Retain() {
		return cas4Retain;
	}
	public void setCas4Retain(String cas4Retain) {
		this.cas4Retain = cas4Retain;
	}
	public String getCas5Retain() {
		return cas5Retain;
	}
	public void setCas5Retain(String cas5Retain) {
		this.cas5Retain = cas5Retain;
	}
	public String getCas6Retain() {
		return cas6Retain;
	}
	public void setCas6Retain(String cas6Retain) {
		this.cas6Retain = cas6Retain;
	}
	public String getCas7Retain() {
		return cas7Retain;
	}
	public void setCas7Retain(String cas7Retain) {
		this.cas7Retain = cas7Retain;
	}
	public String getCas8Retain() {
		return cas8Retain;
	}
	public void setCas8Retain(String cas8Retain) {
		this.cas8Retain = cas8Retain;
	}
	public String getTotalRetain() {
		return totalRetain;
	}
	public void setTotalRetain(String totalRetain) {
		this.totalRetain = totalRetain;
	}
}