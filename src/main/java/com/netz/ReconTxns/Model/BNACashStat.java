package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bnacashstat")
public class BNACashStat
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Sno;
	private String ATMID="";
	private String Stan="";
	private String Date1="";
	private String Time="";
	private String txnType="";
	private String txnamt="";
	private String C1Deno="";
	private String C2Deno="";
	private String C3Deno="";
	private String C4Deno="";
	private String C1cass="";
	private String C2Cass="";
	private String C3Cass="";
	private String C4Cass="";
	
	private String Rej1="";
	private String Rej2="";
	private String Rej3="";
	private String Rej4="";
	private String C1REM="";
	private String C2REM="";
	private String C3REM="";
	private String C4REM="";
	private String C1Disp="";
	private String C2Disp="";
	private String C3Disp="";
	private String C4Disp="";
	
	private String C1Tot="";
	private String C2Tot="";
	private String C3Tot="";
	private String C4Tot="";
	private String initCash="";
	private String dispCash="";
	private String rejCash="";
	private String RemCash="";
	
	private String CReject="";
	private String Retract="";
	private String Retain="";
	private String TotRej="";
	
	private String dum1="";
	private String dum2="";
	private String dum3="";
	private String byWhom="";
	private String remarks="";
	private String atmmake="";
	
	public String getAtmmake() {
		return atmmake;
	}
	public void setAtmmake(String atmmake) {
		this.atmmake = atmmake;
	}
	public String getCReject() {
		return CReject;
	}
	public void setCReject(String cReject) {
		CReject = cReject;
	}
	public int getSno() {
		return Sno;
	}
	public void setSno(int sno) {
		Sno = sno;
	}
	public String getATMID() {
		return ATMID;
	}
	public void setATMID(String aTMID) {
		ATMID = aTMID;
	}
	public String getStan() {
		return Stan;
	}
	public void setStan(String stan) {
		Stan = stan;
	}
	public String getDate1() {
		return Date1;
	}
	public void setDate1(String date1) {
		Date1 = date1;
	}
	public String getTime() {
		return Time;
	}
	public void setTime(String time) {
		Time = time;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getTxnamt() {
		return txnamt;
	}
	public void setTxnamt(String txnamt) {
		this.txnamt = txnamt;
	}
	public String getC1Disp() {
		return C1Disp;
	}
	public void setC1Disp(String c1Disp) {
		C1Disp = c1Disp;
	}
	public String getC2Disp() {
		return C2Disp;
	}
	public void setC2Disp(String c2Disp) {
		C2Disp = c2Disp;
	}
	public String getC3Disp() {
		return C3Disp;
	}
	public void setC3Disp(String c3Disp) {
		C3Disp = c3Disp;
	}
	public String getC4Disp() {
		return C4Disp;
	}
	public void setC4Disp(String c4Disp) {
		C4Disp = c4Disp;
	}
	public String getC1REM() {
		return C1REM;
	}
	public void setC1REM(String c1rem) {
		C1REM = c1rem;
	}
	public String getC2REM() {
		return C2REM;
	}
	public void setC2REM(String c2rem) {
		C2REM = c2rem;
	}
	public String getC3REM() {
		return C3REM;
	}
	public void setC3REM(String c3rem) {
		C3REM = c3rem;
	}
	public String getC4REM() {
		return C4REM;
	}
	public void setC4REM(String c4rem) {
		C4REM = c4rem;
	}
	public String getTotRej() {
		return TotRej;
	}
	public void setTotRej(String totRej) {
		TotRej = totRej;
	}
	public String getRetract() {
		return Retract;
	}
	public void setRetract(String retract) {
		Retract = retract;
	}
	public String getRetain() {
		return Retain;
	}
	public void setRetain(String retain) {
		Retain = retain;
	}
	public String getRej1() {
		return Rej1;
	}
	public void setRej1(String rej1) {
		Rej1 = rej1;
	}
	public String getRej2() {
		return Rej2;
	}
	public void setRej2(String rej2) {
		Rej2 = rej2;
	}
	public String getRej3() {
		return Rej3;
	}
	public void setRej3(String rej3) {
		Rej3 = rej3;
	}
	public String getRej4() {
		return Rej4;
	}
	public void setRej4(String rej4) {
		Rej4 = rej4;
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
	public String getDum1() {
		return dum1;
	}
	public void setDum1(String dum1) {
		this.dum1 = dum1;
	}
	public String getDum2() {
		return dum2;
	}
	public void setDum2(String dum2) {
		this.dum2 = dum2;
	}
	public String getDum3() {
		return dum3;
	}
	public void setDum3(String dum3) {
		this.dum3 = dum3;
	}
	public String getC1Deno() {
		return C1Deno;
	}
	public void setC1Deno(String c1Deno) {
		C1Deno = c1Deno;
	}
	public String getC2Deno() {
		return C2Deno;
	}
	public void setC2Deno(String c2Deno) {
		C2Deno = c2Deno;
	}
	public String getC3Deno() {
		return C3Deno;
	}
	public void setC3Deno(String c3Deno) {
		C3Deno = c3Deno;
	}
	public String getC4Deno() {
		return C4Deno;
	}
	public void setC4Deno(String c4Deno) {
		C4Deno = c4Deno;
	}
	public String getC1cass() {
		return C1cass;
	}
	public void setC1cass(String c1cass) {
		C1cass = c1cass;
	}
	public String getC2Cass() {
		return C2Cass;
	}
	public void setC2Cass(String c2Cass) {
		C2Cass = c2Cass;
	}
	public String getC3Cass() {
		return C3Cass;
	}
	public void setC3Cass(String c3Cass) {
		C3Cass = c3Cass;
	}
	public String getC4Cass() {
		return C4Cass;
	}
	public void setC4Cass(String c4Cass) {
		C4Cass = c4Cass;
	}
	public String getC1Tot() {
		return C1Tot;
	}
	public void setC1Tot(String c1Tot) {
		C1Tot = c1Tot;
	}
	public String getC2Tot() {
		return C2Tot;
	}
	public void setC2Tot(String c2Tot) {
		C2Tot = c2Tot;
	}
	public String getC3Tot() {
		return C3Tot;
	}
	public void setC3Tot(String c3Tot) {
		C3Tot = c3Tot;
	}
	public String getC4Tot() {
		return C4Tot;
	}
	public void setC4Tot(String c4Tot) {
		C4Tot = c4Tot;
	}
	public String getInitCash() {
		return initCash;
	}
	public void setInitCash(String initCash) {
		this.initCash = initCash;
	}
	public String getDispCash() {
		return dispCash;
	}
	public void setDispCash(String dispCash) {
		this.dispCash = dispCash;
	}
	public String getRejCash() {
		return rejCash;
	}
	public void setRejCash(String rejCash) {
		this.rejCash = rejCash;
	}
	public String getRemCash() {
		return RemCash;
	}
	public void setRemCash(String remCash) {
		RemCash = remCash;
	}
	public String toShortString(String splitter)
	{
		return (
		Integer.toString(this.Sno)+splitter+
			this.ATMID+splitter+
			this.Stan+splitter+
			this.Date1+splitter+
			this.Time+splitter+
			this.C1Deno+splitter+
			this.C2Deno+splitter+
			this.C3Deno+splitter+
			this.C4Deno+splitter+
			this.C1cass+splitter+
			this.C2Cass+splitter+
			this.C3Cass+splitter+
			this.C4Cass+splitter+
			this.Rej1+splitter+
			this.Rej2+splitter+
			this.Rej3+splitter+
			this.Rej4+splitter+
			this.C1REM+splitter+
			this.C2REM+splitter+
			this.C3REM+splitter+
			this.C4REM+splitter+
			this.C1Disp+splitter+
			this.C2Disp+splitter+
			this.C3Disp+splitter+
			this.C4Disp+splitter+
			this.C1Tot+splitter+
			this.C2Tot+splitter+
			this.C3Tot+splitter+
			this.C4Tot+splitter+
			this.initCash+splitter+
			this.dispCash+splitter+
			this.rejCash+splitter+
			this.RemCash+splitter+
			this.CReject+splitter+
			this.Retract+splitter+
			this.Retain+splitter+
			this.TotRej+splitter+
			this.dum1+splitter+
			this.dum2+splitter+
			this.dum3+splitter+
			this.byWhom+splitter+
			this.remarks+splitter+
			this.atmmake);
	}
}
