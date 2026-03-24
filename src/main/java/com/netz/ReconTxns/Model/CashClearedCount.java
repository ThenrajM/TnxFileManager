package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class CashClearedCount 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String ccdate="";
	private String cctime="";
	private String atmId="";
	private String atmmake="";
	private String eodType="No Loading / No EOD";
	private String visitCount = "00000";
	private String stan="";
	private String cas0Deno="00000";
	private String cas0Init="00000";
	private String cas0Rej="00000";
	private String cas0Ret="00000";
	private String cas0Ovg="00000";
	private String cas0urjb="00000";
	private String cas0Disp="00000";
	private String cas0Depo="00000";
	private String cas0Cash="00000";
	private String cas0Rem="00000";
	private String cas0Evac="00000";
	private String cas0Add="00000";
	private String cas0End="00000";
	private String cas1Deno="00000";
	private String cas1Init="00000";
	private String cas1Rej="00000";
	private String cas1Ret="00000";
	private String cas1Ovg="00000";
	private String cas1urjb="00000";
	private String cas1Disp="00000";
	private String cas1Depo="00000";
	private String cas1Cash="00000";
	private String cas1Rem="00000";
	private String cas1Evac="00000";
	private String cas1Add="00000";
	private String cas1End="00000";
	private String cas2Deno="00000";
	private String cas2Init="00000";
	private String cas2Rej="00000";
	private String cas2Ret="00000";
	private String cas2Ovg="00000";
	private String cas2urjb="00000";
	private String cas2Disp="00000";
	private String cas2Depo="00000";
	private String cas2Cash="00000";
	private String cas2Rem="00000";
	private String cas2Evac="00000";
	private String cas2Add="00000";
	private String cas2End="00000";
	private String cas3Deno="00000";
	private String cas3Init="00000";
	private String cas3Rej="00000";
	private String cas3Ret="00000";
	private String cas3Ovg="00000";
	private String cas3urjb="00000";
	private String cas3Disp="00000";
	private String cas3Depo="00000";
	private String cas3Cash="00000";
	private String cas3Rem="00000";
	private String cas3Evac="00000";
	private String cas3Add="00000";
	private String cas3End="00000";
	private String cas4Deno="00000";
	private String cas4Init="00000";
	private String cas4Rej="00000";
	private String cas4Ret="00000";
	private String cas4Ovg="00000";
	private String cas4urjb="00000";
	private String cas4Disp="00000";
	private String cas4Depo="00000";
	private String cas4Cash="00000";
	private String cas4Rem="00000";
	private String cas4Evac="00000";
	private String cas4Add="00000";
	private String cas4End="00000";
	private String totRej="00000";
	private String totRetr="00000";
	private String totRetn="00000";
	private String totVoid="00000";
	private String serOpg="00000";
	private String h1Odisp="00000";
	private String h2Odisp="00000";
	private String h3Odisp="00000";
	private String h4Odisp="00000";
	private String h1Orem="00000";
	private String h2Orem="00000";
	private String h3Orem="00000";
	private String h4Orem="00000";
	private String serCls="00000";
	private String h1Edisp="00000";
	private String h2Edisp="00000";
	private String h3Edisp="00000";
	private String h4Edisp="00000";
	private String h1Erem="00000";
	private String h2Erem="00000";
	private String h3Erem="00000";
	private String h4Erem="00000";
	private String byWhom="";
	private String remarks="";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCcdate() {
		return ccdate;
	}
	public void setCcdate(String ccdate) {
		this.ccdate = ccdate;
	}
	public String getCctime() {
		return cctime;
	}
	public void setCctime(String cctime) {
		this.cctime = cctime;
	}
	public String getAtmId() {
		return atmId;
	}
	public void setAtmId(String atmId) {
		this.atmId = atmId;
	}
	public String getAtmmake() {
		return atmmake;
	}
	public void setAtmmake(String atmmake) {
		this.atmmake = atmmake;
	}
	public String getEodType() {
		return eodType;
	}
	public void setEodType(String eodType) {
		this.eodType = eodType;
	}
	public String getVisitCount() {
		return visitCount;
	}
	public void setVisitCount(String visitCount) {
		this.visitCount = visitCount;
	}	
	public String getCas1Deno() {
		return cas1Deno;
	}
	public void setCas1Deno(String cas1Deno) {
		this.cas1Deno = cas1Deno;
	}
	public String getStan() {
		return stan;
	}
	public void setStan(String stan) {
		this.stan = stan;
	}
	public String getCas1Init() {
		return cas1Init;
	}
	public void setCas1Init(String cas1Init) {
		this.cas1Init = cas1Init;
	}
	public String getCas1Rej() {
		return cas1Rej;
	}
	public void setCas1Rej(String cas1Rej) {
		this.cas1Rej = cas1Rej;
	}
	public String getCas1Ret() {
		return cas1Ret;
	}
	public void setCas1Ret(String cas1Ret) {
		this.cas1Ret = cas1Ret;
	}
	public String getCas1Disp() {
		return cas1Disp;
	}
	public void setCas1Disp(String cas1Disp) {
		this.cas1Disp = cas1Disp;
	}
	public String getCas1Depo() {
		return cas1Depo;
	}
	public void setCas1Depo(String cas1Depo) {
		this.cas1Depo = cas1Depo;
	}
	public String getCas1Rem() {
		return cas1Rem;
	}
	public void setCas1Rem(String cas1Rem) {
		this.cas1Rem = cas1Rem;
	}
	public String getCas1Evac() {
		return cas1Evac;
	}
	public void setCas1Evac(String cas1Evac) {
		this.cas1Evac = cas1Evac;
	}
	public String getCas1Add() {
		return cas1Add;
	}
	public void setCas1Add(String cas1Add) {
		this.cas1Add = cas1Add;
	}
	public String getCas1End() {
		return cas1End;
	}
	public void setCas1End(String cas1End) {
		this.cas1End = cas1End;
	}
	public String getCas2Deno() {
		return cas2Deno;
	}
	public void setCas2Deno(String cas2Deno) {
		this.cas2Deno = cas2Deno;
	}
	public String getCas2Init() {
		return cas2Init;
	}
	public void setCas2Init(String cas2Init) {
		this.cas2Init = cas2Init;
	}
	public String getCas2Rej() {
		return cas2Rej;
	}
	public void setCas2Rej(String cas2Rej) {
		this.cas2Rej = cas2Rej;
	}
	public String getCas2Ret() {
		return cas2Ret;
	}
	public void setCas2Ret(String cas2Ret) {
		this.cas2Ret = cas2Ret;
	}
	public String getCas2Disp() {
		return cas2Disp;
	}
	public void setCas2Disp(String cas2Disp) {
		this.cas2Disp = cas2Disp;
	}
	public String getCas2Depo() {
		return cas2Depo;
	}
	public void setCas2Depo(String cas2Depo) {
		this.cas2Depo = cas2Depo;
	}
	public String getCas2Rem() {
		return cas2Rem;
	}
	public void setCas2Rem(String cas2Rem) {
		this.cas2Rem = cas2Rem;
	}
	public String getCas2Evac() {
		return cas2Evac;
	}
	public void setCas2Evac(String cas2Evac) {
		this.cas2Evac = cas2Evac;
	}
	public String getCas2Add() {
		return cas2Add;
	}
	public void setCas2Add(String cas2Add) {
		this.cas2Add = cas2Add;
	}
	public String getCas2End() {
		return cas2End;
	}
	public void setCas2End(String cas2End) {
		this.cas2End = cas2End;
	}
	public String getCas3Deno() {
		return cas3Deno;
	}
	public void setCas3Deno(String cas3Deno) {
		this.cas3Deno = cas3Deno;
	}
	public String getCas3Init() {
		return cas3Init;
	}
	public void setCas3Init(String cas3Init) {
		this.cas3Init = cas3Init;
	}
	public String getCas3Rej() {
		return cas3Rej;
	}
	public void setCas3Rej(String cas3Rej) {
		this.cas3Rej = cas3Rej;
	}
	public String getCas3Ret() {
		return cas3Ret;
	}
	public void setCas3Ret(String cas3Ret) {
		this.cas3Ret = cas3Ret;
	}
	public String getCas3Disp() {
		return cas3Disp;
	}
	public void setCas3Disp(String cas3Disp) {
		this.cas3Disp = cas3Disp;
	}
	public String getCas3Depo() {
		return cas3Depo;
	}
	public void setCas3Depo(String cas3Depo) {
		this.cas3Depo = cas3Depo;
	}
	public String getCas3Rem() {
		return cas3Rem;
	}
	public void setCas3Rem(String cas3Rem) {
		this.cas3Rem = cas3Rem;
	}
	public String getCas3Evac() {
		return cas3Evac;
	}
	public void setCas3Evac(String cas3Evac) {
		this.cas3Evac = cas3Evac;
	}
	public String getCas3Add() {
		return cas3Add;
	}
	public void setCas3Add(String cas3Add) {
		this.cas3Add = cas3Add;
	}
	public String getCas3End() {
		return cas3End;
	}
	public void setCas3End(String cas3End) {
		this.cas3End = cas3End;
	}
	public String getCas4Init() {
		return cas4Init;
	}
	public void setCas4Init(String cas4Init) {
		this.cas4Init = cas4Init;
	}
	public String getCas4Rej() {
		return cas4Rej;
	}
	public void setCas4Rej(String cas4Rej) {
		this.cas4Rej = cas4Rej;
	}
	public String getCas4Ret() {
		return cas4Ret;
	}
	public void setCas4Ret(String cas4Ret) {
		this.cas4Ret = cas4Ret;
	}
	public String getCas4Deno() {
		return cas4Deno;
	}
	public void setCas4Deno(String cas4Deno) {
		this.cas4Deno = cas4Deno;
	}
	public String getCas4Rem() {
		return cas4Rem;
	}
	public void setCas4Rem(String cas4Rem) {
		this.cas4Rem = cas4Rem;
	}
	public String getCas4Disp() {
		return cas4Disp;
	}
	public void setCas4Disp(String cas4Disp) {
		this.cas4Disp = cas4Disp;
	}
	public String getCas4Depo() {
		return cas4Depo;
	}
	public void setCas4Depo(String cas4Depo) {
		this.cas4Depo = cas4Depo;
	}
	public String getCas4Evac() {
		return cas4Evac;
	}
	public void setCas4Evac(String cas4Evac) {
		this.cas4Evac = cas4Evac;
	}
	public String getCas4Add() {
		return cas4Add;
	}
	public void setCas4Add(String cas4Add) {
		this.cas4Add = cas4Add;
	}
	public String getCas4End() {
		return cas4End;
	}
	public void setCas4End(String cas4End) {
		this.cas4End = cas4End;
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
	public String getTotRej() {
		return totRej;
	}
	public void setTotRej(String totRej) {
		this.totRej = totRej;
	}
	public String getTotRetr() {
		return totRetr;
	}
	public void setTotRetr(String totRetr) {
		this.totRetr = totRetr;
	}
	public String getTotRetn() {
		return totRetn;
	}
	public void setTotRetn(String totRetn) {
		this.totRetn = totRetn;
	}
	public String getCas0Deno() {
		return cas0Deno;
	}
	public void setCas0Deno(String cas0Deno) {
		this.cas0Deno = cas0Deno;
	}
	public String getCas0Init() {
		return cas0Init;
	}
	public void setCas0Init(String cas0Init) {
		this.cas0Init = cas0Init;
	}
	public String getCas0Rej() {
		return cas0Rej;
	}
	public void setCas0Rej(String cas0Rej) {
		this.cas0Rej = cas0Rej;
	}
	public String getCas0Ret() {
		return cas0Ret;
	}
	public void setCas0Ret(String cas0Ret) {
		this.cas0Ret = cas0Ret;
	}
	public String getCas0Disp() {
		return cas0Disp;
	}
	public void setCas0Disp(String cas0Disp) {
		this.cas0Disp = cas0Disp;
	}
	public String getCas0Depo() {
		return cas0Depo;
	}
	public void setCas0Depo(String cas0Depo) {
		this.cas0Depo = cas0Depo;
	}
	public String getCas0Rem() {
		return cas0Rem;
	}
	public void setCas0Rem(String cas0Rem) {
		this.cas0Rem = cas0Rem;
	}
	public String getCas0Evac() {
		return cas0Evac;
	}
	public void setCas0Evac(String cas0Evac) {
		this.cas0Evac = cas0Evac;
	}
	public String getCas0Add() {
		return cas0Add;
	}
	public void setCas0Add(String cas0Add) {
		this.cas0Add = cas0Add;
	}
	public String getCas0End() {
		return cas0End;
	}
	public void setCas0End(String cas0End) {
		this.cas0End = cas0End;
	}
	public String getCas0Cash() {
		return cas0Cash;
	}
	public void setCas0Cash(String cas0Cash) {
		this.cas0Cash = cas0Cash;
	}
	public String getCas1Cash() {
		return cas1Cash;
	}
	public void setCas1Cash(String cas1Cash) {
		this.cas1Cash = cas1Cash;
	}
	public String getCas2Cash() {
		return cas2Cash;
	}
	public void setCas2Cash(String cas2Cash) {
		this.cas2Cash = cas2Cash;
	}
	public String getCas3Cash() {
		return cas3Cash;
	}
	public void setCas3Cash(String cas3Cash) {
		this.cas3Cash = cas3Cash;
	}
	public String getCas4Cash() {
		return cas4Cash;
	}
	public void setCas4Cash(String cas4Cash) {
		this.cas4Cash = cas4Cash;
	}
	public String getTotVoid() {
		return totVoid;
	}
	public void setTotVoid(String totVoid) {
		this.totVoid = totVoid;
	}
	public String getCas0Ovg() {
		return cas0Ovg;
	}
	public void setCas0Ovg(String cas0Ovg) {
		this.cas0Ovg = cas0Ovg;
	}
	public String getCas0urjb() {
		return cas0urjb;
	}
	public void setCas0urjb(String cas0urjb) {
		this.cas0urjb = cas0urjb;
	}
	public String getCas1Ovg() {
		return cas1Ovg;
	}
	public void setCas1Ovg(String cas1Ovg) {
		this.cas1Ovg = cas1Ovg;
	}
	public String getCas1urjb() {
		return cas1urjb;
	}
	public void setCas1urjb(String cas1urjb) {
		this.cas1urjb = cas1urjb;
	}
	public String getCas2Ovg() {
		return cas2Ovg;
	}
	public void setCas2Ovg(String cas2Ovg) {
		this.cas2Ovg = cas2Ovg;
	}
	public String getCas2urjb() {
		return cas2urjb;
	}
	public void setCas2urjb(String cas2urjb) {
		this.cas2urjb = cas2urjb;
	}
	public String getCas3Ovg() {
		return cas3Ovg;
	}
	public void setCas3Ovg(String cas3Ovg) {
		this.cas3Ovg = cas3Ovg;
	}
	public String getCas3urjb() {
		return cas3urjb;
	}
	public void setCas3urjb(String cas3urjb) {
		this.cas3urjb = cas3urjb;
	}
	public String getCas4Ovg() {
		return cas4Ovg;
	}
	public void setCas4Ovg(String cas4Ovg) {
		this.cas4Ovg = cas4Ovg;
	}
	public String getCas4urjb() {
		return cas4urjb;
	}
	public void setCas4urjb(String cas4urjb) {
		this.cas4urjb = cas4urjb;
	}
	
	public String getSerOpg() {
		return serOpg;
	}
	public void setSerOpg(String serOpg) {
		this.serOpg = serOpg;
	}
	public String getH1Odisp() {
		return h1Odisp;
	}
	public void setH1Odisp(String h1Odisp) {
		this.h1Odisp = h1Odisp;
	}
	public String getH2Odisp() {
		return h2Odisp;
	}
	public void setH2Odisp(String h2Odisp) {
		this.h2Odisp = h2Odisp;
	}
	public String getH3Odisp() {
		return h3Odisp;
	}
	public void setH3Odisp(String h3Odisp) {
		this.h3Odisp = h3Odisp;
	}
	public String getH4Odisp() {
		return h4Odisp;
	}
	public void setH4Odisp(String h4Odisp) {
		this.h4Odisp = h4Odisp;
	}
	public String getH1Orem() {
		return h1Orem;
	}
	public void setH1Orem(String h1Orem) {
		this.h1Orem = h1Orem;
	}
	public String getH2Orem() {
		return h2Orem;
	}
	public void setH2Orem(String h2Orem) {
		this.h2Orem = h2Orem;
	}
	public String getH3Orem() {
		return h3Orem;
	}
	public void setH3Orem(String h3Orem) {
		this.h3Orem = h3Orem;
	}
	public String getH4Orem() {
		return h4Orem;
	}
	public void setH4Orem(String h4Orem) {
		this.h4Orem = h4Orem;
	}
	public String getSerCls() {
		return serCls;
	}
	public void setSerCls(String serCls) {
		this.serCls = serCls;
	}
	public String getH1Edisp() {
		return h1Edisp;
	}
	public void setH1Edisp(String h1Edisp) {
		this.h1Edisp = h1Edisp;
	}
	public String getH2Edisp() {
		return h2Edisp;
	}
	public void setH2Edisp(String h2Edisp) {
		this.h2Edisp = h2Edisp;
	}
	public String getH3Edisp() {
		return h3Edisp;
	}
	public void setH3Edisp(String h3Edisp) {
		this.h3Edisp = h3Edisp;
	}
	public String getH4Edisp() {
		return h4Edisp;
	}
	public void setH4Edisp(String h4Edisp) {
		this.h4Edisp = h4Edisp;
	}
	public String getH1Erem() {
		return h1Erem;
	}
	public void setH1Erem(String h1Erem) {
		this.h1Erem = h1Erem;
	}
	public String getH2Erem() {
		return h2Erem;
	}
	public void setH2Erem(String h2Erem) {
		this.h2Erem = h2Erem;
	}
	public String getH3Erem() {
		return h3Erem;
	}
	public void setH3Erem(String h3Erem) {
		this.h3Erem = h3Erem;
	}
	public String getH4Erem() {
		return h4Erem;
	}
	public void setH4Erem(String h4Erem) {
		this.h4Erem = h4Erem;
	}
	public String toShortString(String splitter)
	{
		return (
		Integer.toString(this.sno)+splitter+
		this.ccdate+splitter+
		this.cctime+splitter+
		this.atmId+splitter+
		this.atmmake+splitter+
		this.eodType+splitter+
		this.visitCount+splitter+
		this.stan+splitter+
		this.cas0Deno+splitter+
		this.cas0Init+splitter+
		this.cas0Rej+splitter+
		this.cas0Ret+splitter+
		this.cas0Ovg+splitter+
		this.cas0urjb+splitter+	
		this.cas0Disp+splitter+
		this.cas0Depo+splitter+
		this.cas0Cash+splitter+
		this.cas0Rem+splitter+
		this.cas0Evac+splitter+
		this.cas0Add+splitter+
		this.cas0End+splitter+
		this.cas1Deno+splitter+
		this.cas1Init+splitter+
		this.cas1Rej+splitter+
		this.cas1Ret+splitter+
		this.cas1Ovg+splitter+
		this.cas1urjb+splitter+	
		this.cas1Disp+splitter+
		this.cas1Depo+splitter+
		this.cas1Cash+splitter+
		this.cas1Rem+splitter+
		this.cas1Evac+splitter+
		this.cas1Add+splitter+
		this.cas1End+splitter+
		this.cas2Deno+splitter+
		this.cas2Init+splitter+
		this.cas2Rej+splitter+
		this.cas2Ret+splitter+
		this.cas2Ovg+splitter+
		this.cas2urjb+splitter+	
		this.cas2Disp+splitter+
		this.cas2Depo+splitter+
		this.cas2Cash+splitter+
		this.cas2Rem+splitter+
		this.cas2Evac+splitter+
		this.cas2Add+splitter+
		this.cas2End+splitter+
		this.cas3Deno+splitter+
		this.cas3Init+splitter+
		this.cas3Rej+splitter+
		this.cas3Ret+splitter+
		this.cas3Ovg+splitter+
		this.cas3urjb+splitter+	
		this.cas3Disp+splitter+
		this.cas3Depo+splitter+
		this.cas3Cash+splitter+
		this.cas3Rem+splitter+
		this.cas3Evac+splitter+
		this.cas3Add+splitter+
		this.cas3End+splitter+
		this.cas4Deno+splitter+
		this.cas4Init+splitter+
		this.cas4Rej+splitter+
		this.cas4Ret+splitter+
		this.cas4Ovg+splitter+
		this.cas4urjb+splitter+	
		this.cas4Disp+splitter+
		this.cas4Depo+splitter+	
		this.cas4Cash+splitter+
		this.cas4Rem+splitter+
		this.cas4Evac+splitter+
		this.cas4Add+splitter+
		this.cas4End+splitter+
		this.totRej+splitter+
		this.totRetr+splitter+
		this.totRetn+splitter+
		this.totVoid+splitter+
		this.serOpg+splitter+
		this.h1Odisp+splitter+
		this.h2Odisp+splitter+
		this.h3Odisp+splitter+
		this.h4Odisp+splitter+
		this.h1Orem+splitter+
		this.h2Orem+splitter+
		this.h3Orem+splitter+
		this.h4Orem+splitter+
		this.serCls+splitter+
		this.h1Edisp+splitter+
		this.h2Edisp+splitter+
		this.h3Edisp+splitter+
		this.h4Edisp+splitter+
		this.h1Erem+splitter+
		this.h2Erem+splitter+
		this.h3Erem+splitter+
		this.h4Erem+splitter+
		this.byWhom+splitter+
		this.remarks);
	}
}
