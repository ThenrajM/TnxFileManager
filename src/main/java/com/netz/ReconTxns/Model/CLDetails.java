package com.netz.ReconTxns.Model;

public class CLDetails 
{
	private String sno;
	private String Bank="NA";
	private String zone="NA";
	private String CLA="NA";
	private String branchName="NA";
	private String atmID="NA";
	private String atmLocation="NA";
	private String cbrStatus="NA";
	private String eodTime="00:00:00";
	private String cashEnvelopes="0";
	private String chqEnvelopes="0";
	private String cardsCaptured="0";
	private String traceno="";
	private String tdate="00:00:00";
	private String cardNo="NA";
	private int prvCas1Dnm=0;
	private int prvCas2Dnm=0;
	private int prvCas3Dnm=0;
	private int prvCas4Dnm=0;
	private int opgCas1Tot=0;
	private int opgCas2Tot=0;
	private int opgCas3Tot=0;
	private int opgCas4Tot=0;
	private int opgCas1Dsp=0;
	private int opgCas2Dsp=0;
	private int opgCas3Dsp=0;
	private int opgCas4Dsp=0;
	private int opgCas1Rmn=0;
	private int opgCas2Rmn=0;
	private int opgCas3Rmn=0;
	private int opgCas4Rmn=0;
	private int opgCas1Rej=0;
	private int opgCas2Rej=0;
	private int opgCas3Rej=0;
	private int opgCas4Rej=0;
	private int opgCas1Bal=0;
	private int opgCas2Bal=0;
	private int opgCas3Bal=0;
	private int opgCas4Bal=0;
	private int clsCas1Dnm=0;
	private int clsCas2Dnm=0;
	private int clsCas3Dnm=0;
	private int clsCas4Dnm=0;
	private int claCas1Inc=0;
	private int claCas2Inc=0;
	private int claCas3Inc=0;
	private int claCas4Inc=0;
	private int claCas1Dec=0;
	private int claCas2Dec=0;
	private int claCas3Dec=0;
	private int claCas4Dec=0;
	private int claCas1Dsp=0;
	private int claCas2Dsp=0;
	private int claCas3Dsp=0;
	private int claCas4Dsp=0;
	private int claCas1Rmn=0;
	private int claCas2Rmn=0;
	private int claCas3Rmn=0;
	private int claCas4Rmn=0;
	private int claCas1Add=0;
	private int claCas2Add=0;
	private int claCas3Add=0;
	private int claCas4Add=0;
	private int ovrgCas1=0;
	private int ovrgCas2=0;
	private int ovrgCas3=0;
	private int ovrgCas4=0;
	private int shtgCas1=0;
	private int shtgCas2=0;
	private int shtgCas3=0;
	private int shtgCas4=0;
	private int clsCas1Tot=0;
	private int clsCas2Tot=0;
	private int clsCas3Tot=0;
	private int clsCas4Tot=0;
	private int clsCas1Dsp=0;
	private int clsCas2Dsp=0;
	private int clsCas3Dsp=0;
	private int clsCas4Dsp=0;
	private int clsCas1Rmn=0;
	private int clsCas2Rmn=0;
	private int clsCas3Rmn=0;
	private int clsCas4Rmn=0;
	private int clsCas1Rej=0;
	private int clsCas2Rej=0;
	private int clsCas3Rej=0;
	private int clsCas4Rej=0;
	private int clsCas1Bal=0;
	private int clsCas2Bal=0;
	private int clsCas3Bal=0;
	private int clsCas4Bal=0;
	private int totalReplAmt=0;
	private String lastSuccTxnNo="0"; 
	private String lastSuccTxnTime="00:00:00";
	private String Remarks="NA";
	private int Cas1Dnm=0;
	private int Cas2Dnm=0;
	private int Cas3Dnm=0;
	private int Cas4Dnm=0;
	private int CashIncrease=0;
	private int CashDecrease=0;
	private int CashOverage=0;
	private int CashShortage=0;
	private int CashFinalBalance=0;
	private String respCode="";
	private String filename="";
	private String activityCount="";
	
	public String getActivityCount() {
		return activityCount;
	}
	public void setActivityCount(String activityCount) {
		this.activityCount = activityCount;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getBank() {
		return Bank;
	}
	public void setBank(String bank) {
		Bank = bank;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getCLA() {
		return CLA;
	}
	public void setCLA(String cLA) {
		CLA = cLA;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getAtmID() {
		return atmID;
	}
	public void setAtmID(String atmID) {
		this.atmID = atmID;
	}
	public String getAtmLocation() {
		return atmLocation;
	}
	public void setAtmLocation(String atmLocation) {
		this.atmLocation = atmLocation;
	}
	public String getCbrStatus() {
		return cbrStatus;
	}
	public void setCbrStatus(String cbrStatus) {
		this.cbrStatus = cbrStatus;
	}
	public String getEodTime() {
		return eodTime;
	}
	public void setEodTime(String eodTime) {
		this.eodTime = eodTime;
	}
	public String getCashEnvelopes() {
		return cashEnvelopes;
	}
	public void setCashEnvelopes(String cashEnvelopes) {
		this.cashEnvelopes = cashEnvelopes;
	}
	public String getChqEnvelopes() {
		return chqEnvelopes;
	}
	public void setChqEnvelopes(String chqEnvelopes) {
		this.chqEnvelopes = chqEnvelopes;
	}
	public String getCardsCaptured() {
		return cardsCaptured;
	}
	public void setCardsCaptured(String cardsCaptured) {
		this.cardsCaptured = cardsCaptured;
	}
	public String getTraceno() {
		return traceno;
	}
	public void setTraceno(String traceno) {
		this.traceno = traceno;
	}
	public int getPrvCas1Dnm() {
		return prvCas1Dnm;
	}
	public void setPrvCas1Dnm(int prvCas1Dnm) {
		this.prvCas1Dnm = prvCas1Dnm;
	}
	public int getPrvCas2Dnm() {
		return prvCas2Dnm;
	}
	public void setPrvCas2Dnm(int prvCas2Dnm) {
		this.prvCas2Dnm = prvCas2Dnm;
	}
	public int getPrvCas3Dnm() {
		return prvCas3Dnm;
	}
	public void setPrvCas3Dnm(int prvCas3Dnm) {
		this.prvCas3Dnm = prvCas3Dnm;
	}
	public int getPrvCas4Dnm() {
		return prvCas4Dnm;
	}
	public void setPrvCas4Dnm(int prvCas4Dnm) {
		this.prvCas4Dnm = prvCas4Dnm;
	}
	public int getOpgCas1Tot() {
		return opgCas1Tot;
	}
	public void setOpgCas1Tot(int opgCas1Tot) {
		this.opgCas1Tot = opgCas1Tot;
	}
	public int getOpgCas2Tot() {
		return opgCas2Tot;
	}
	public void setOpgCas2Tot(int opgCas2Tot) {
		this.opgCas2Tot = opgCas2Tot;
	}
	public int getOpgCas3Tot() {
		return opgCas3Tot;
	}
	public void setOpgCas3Tot(int opgCas3Tot) {
		this.opgCas3Tot = opgCas3Tot;
	}
	public int getOpgCas4Tot() {
		return opgCas4Tot;
	}
	public void setOpgCas4Tot(int opgCas4Tot) {
		this.opgCas4Tot = opgCas4Tot;
	}
	public int getOpgCas1Dsp() {
		return opgCas1Dsp;
	}
	public void setOpgCas1Dsp(int opgCas1Dsp) {
		this.opgCas1Dsp = opgCas1Dsp;
	}
	public int getOpgCas2Dsp() {
		return opgCas2Dsp;
	}
	public void setOpgCas2Dsp(int opgCas2Dsp) {
		this.opgCas2Dsp = opgCas2Dsp;
	}
	public int getOpgCas3Dsp() {
		return opgCas3Dsp;
	}
	public void setOpgCas3Dsp(int opgCas3Dsp) {
		this.opgCas3Dsp = opgCas3Dsp;
	}
	public int getOpgCas4Dsp() {
		return opgCas4Dsp;
	}
	public void setOpgCas4Dsp(int opgCas4Dsp) {
		this.opgCas4Dsp = opgCas4Dsp;
	}
	public int getOpgCas1Rmn() {
		return opgCas1Rmn;
	}
	public void setOpgCas1Rmn(int opgCas1Rmn) {
		this.opgCas1Rmn = opgCas1Rmn;
	}
	public int getOpgCas2Rmn() {
		return opgCas2Rmn;
	}
	public void setOpgCas2Rmn(int opgCas2Rmn) {
		this.opgCas2Rmn = opgCas2Rmn;
	}
	public int getOpgCas3Rmn() {
		return opgCas3Rmn;
	}
	public void setOpgCas3Rmn(int opgCas3Rmn) {
		this.opgCas3Rmn = opgCas3Rmn;
	}
	public int getOpgCas4Rmn() {
		return opgCas4Rmn;
	}
	public void setOpgCas4Rmn(int opgCas4Rmn) {
		this.opgCas4Rmn = opgCas4Rmn;
	}
	public int getOpgCas1Rej() {
		return opgCas1Rej;
	}
	public void setOpgCas1Rej(int opgCas1Rej) {
		this.opgCas1Rej = opgCas1Rej;
	}
	public int getOpgCas2Rej() {
		return opgCas2Rej;
	}
	public void setOpgCas2Rej(int opgCas2Rej) {
		this.opgCas2Rej = opgCas2Rej;
	}
	public int getOpgCas3Rej() {
		return opgCas3Rej;
	}
	public void setOpgCas3Rej(int opgCas3Rej) {
		this.opgCas3Rej = opgCas3Rej;
	}
	public int getOpgCas4Rej() {
		return opgCas4Rej;
	}
	public void setOpgCas4Rej(int opgCas4Rej) {
		this.opgCas4Rej = opgCas4Rej;
	}
	public int getOpgCas1Bal() {
		return opgCas1Bal;
	}
	public void setOpgCas1Bal(int opgCas1Bal) {
		this.opgCas1Bal = opgCas1Bal;
	}
	public int getOpgCas2Bal() {
		return opgCas2Bal;
	}
	public void setOpgCas2Bal(int opgCas2Bal) {
		this.opgCas2Bal = opgCas2Bal;
	}
	public int getOpgCas3Bal() {
		return opgCas3Bal;
	}
	public void setOpgCas3Bal(int opgCas3Bal) {
		this.opgCas3Bal = opgCas3Bal;
	}
	public int getOpgCas4Bal() {
		return opgCas4Bal;
	}
	public void setOpgCas4Bal(int opgCas4Bal) {
		this.opgCas4Bal = opgCas4Bal;
	}
	public int getClsCas1Dnm() {
		return clsCas1Dnm;
	}
	public void setClsCas1Dnm(int clsCas1Dnm) {
		this.clsCas1Dnm = clsCas1Dnm;
	}
	public int getClsCas2Dnm() {
		return clsCas2Dnm;
	}
	public void setClsCas2Dnm(int clsCas2Dnm) {
		this.clsCas2Dnm = clsCas2Dnm;
	}
	public int getClsCas3Dnm() {
		return clsCas3Dnm;
	}
	public void setClsCas3Dnm(int clsCas3Dnm) {
		this.clsCas3Dnm = clsCas3Dnm;
	}
	public int getClsCas4Dnm() {
		return clsCas4Dnm;
	}
	public void setClsCas4Dnm(int clsCas4Dnm) {
		this.clsCas4Dnm = clsCas4Dnm;
	}
	public int getClaCas1Inc() {
		return claCas1Inc;
	}
	public void setClaCas1Inc(int claCas1Inc) {
		this.claCas1Inc = claCas1Inc;
	}
	public int getClaCas2Inc() {
		return claCas2Inc;
	}
	public void setClaCas2Inc(int claCas2Inc) {
		this.claCas2Inc = claCas2Inc;
	}
	public int getClaCas3Inc() {
		return claCas3Inc;
	}
	public void setClaCas3Inc(int claCas3Inc) {
		this.claCas3Inc = claCas3Inc;
	}
	public int getClaCas4Inc() {
		return claCas4Inc;
	}
	public void setClaCas4Inc(int l) {
		this.claCas4Inc = l;
	}
	public int getClaCas1Dec() {
		return claCas1Dec;
	}
	public void setClaCas1Dec(int claCas1Dec) {
		this.claCas1Dec = claCas1Dec;
	}
	public int getClaCas2Dec() {
		return claCas2Dec;
	}
	public void setClaCas2Dec(int claCas2Dec) {
		this.claCas2Dec = claCas2Dec;
	}
	public int getClaCas3Dec() {
		return claCas3Dec;
	}
	public void setClaCas3Dec(int claCas3Dec) {
		this.claCas3Dec = claCas3Dec;
	}
	public int getClaCas4Dec() {
		return claCas4Dec;
	}
	public void setClaCas4Dec(int claCas4Dec) {
		this.claCas4Dec = claCas4Dec;
	}
	public int getClaCas1Dsp() {
		return claCas1Dsp;
	}
	public void setClaCas1Dsp(int claCas1Dsp) {
		this.claCas1Dsp = claCas1Dsp;
	}
	public int getClaCas2Dsp() {
		return claCas2Dsp;
	}
	public void setClaCas2Dsp(int claCas2Dsp) {
		this.claCas2Dsp = claCas2Dsp;
	}
	public int getClaCas3Dsp() {
		return claCas3Dsp;
	}
	public void setClaCas3Dsp(int claCas3Dsp) {
		this.claCas3Dsp = claCas3Dsp;
	}
	public int getClaCas4Dsp() {
		return claCas4Dsp;
	}
	public void setClaCas4Dsp(int claCas4Dsp) {
		this.claCas4Dsp = claCas4Dsp;
	}
	public int getClaCas1Rmn() {
		return claCas1Rmn;
	}
	public void setClaCas1Rmn(int claCas1Rmn) {
		this.claCas1Rmn = claCas1Rmn;
	}
	public int getClaCas2Rmn() {
		return claCas2Rmn;
	}
	public void setClaCas2Rmn(int claCas2Rmn) {
		this.claCas2Rmn = claCas2Rmn;
	}
	public int getClaCas3Rmn() {
		return claCas3Rmn;
	}
	public void setClaCas3Rmn(int claCas3Rmn) {
		this.claCas3Rmn = claCas3Rmn;
	}
	public int getClaCas4Rmn() {
		return claCas4Rmn;
	}
	public void setClaCas4Rmn(int claCas4Rmn) {
		this.claCas4Rmn = claCas4Rmn;
	}
	public int getClaCas1Add() {
		return claCas1Add;
	}
	public void setClaCas1Add(int claCas1Add) {
		this.claCas1Add = claCas1Add;
	}
	public int getClaCas2Add() {
		return claCas2Add;
	}
	public void setClaCas2Add(int claCas2Add) {
		this.claCas2Add = claCas2Add;
	}
	public int getClaCas3Add() {
		return claCas3Add;
	}
	public void setClaCas3Add(int claCas3Add) {
		this.claCas3Add = claCas3Add;
	}
	public int getClaCas4Add() {
		return claCas4Add;
	}
	public void setClaCas4Add(int claCas4Add) {
		this.claCas4Add = claCas4Add;
	}
	public int getOvrgCas1() {
		return ovrgCas1;
	}
	public void setOvrgCas1(int ovrgCas1) {
		this.ovrgCas1 = ovrgCas1;
	}
	public int getOvrgCas2() {
		return ovrgCas2;
	}
	public void setOvrgCas2(int ovrgCas2) {
		this.ovrgCas2 = ovrgCas2;
	}
	public int getOvrgCas3() {
		return ovrgCas3;
	}
	public void setOvrgCas3(int ovrgCas3) {
		this.ovrgCas3 = ovrgCas3;
	}
	public int getOvrgCas4() {
		return ovrgCas4;
	}
	public void setOvrgCas4(int ovrgCas4) {
		this.ovrgCas4 = ovrgCas4;
	}
	public int getShtgCas1() {
		return shtgCas1;
	}
	public void setShtgCas1(int shtgCas1) {
		this.shtgCas1 = shtgCas1;
	}
	public int getShtgCas2() {
		return shtgCas2;
	}
	public void setShtgCas2(int shtgCas2) {
		this.shtgCas2 = shtgCas2;
	}
	public int getShtgCas3() {
		return shtgCas3;
	}
	public void setShtgCas3(int shtgCas3) {
		this.shtgCas3 = shtgCas3;
	}
	public int getShtgCas4() {
		return shtgCas4;
	}
	public void setShtgCas4(int shtgCas4) {
		this.shtgCas4 = shtgCas4;
	}
	public int getClsCas1Tot() {
		return clsCas1Tot;
	}
	public void setClsCas1Tot(int clsCas1Tot) {
		this.clsCas1Tot = clsCas1Tot;
	}
	public int getClsCas2Tot() {
		return clsCas2Tot;
	}
	public void setClsCas2Tot(int clsCas2Tot) {
		this.clsCas2Tot = clsCas2Tot;
	}
	public int getClsCas3Tot() {
		return clsCas3Tot;
	}
	public void setClsCas3Tot(int clsCas3Tot) {
		this.clsCas3Tot = clsCas3Tot;
	}
	public int getClsCas4Tot() {
		return clsCas4Tot;
	}
	public void setClsCas4Tot(int clsCas4Tot) {
		this.clsCas4Tot = clsCas4Tot;
	}
	public int getClsCas1Dsp() {
		return clsCas1Dsp;
	}
	public void setClsCas1Dsp(int clsCas1Dsp) {
		this.clsCas1Dsp = clsCas1Dsp;
	}
	public int getClsCas2Dsp() {
		return clsCas2Dsp;
	}
	public void setClsCas2Dsp(int clsCas2Dsp) {
		this.clsCas2Dsp = clsCas2Dsp;
	}
	public int getClsCas3Dsp() {
		return clsCas3Dsp;
	}
	public void setClsCas3Dsp(int clsCas3Dsp) {
		this.clsCas3Dsp = clsCas3Dsp;
	}
	public int getClsCas4Dsp() {
		return clsCas4Dsp;
	}
	public void setClsCas4Dsp(int clsCas4Dsp) {
		this.clsCas4Dsp = clsCas4Dsp;
	}
	public int getClsCas1Rmn() {
		return clsCas1Rmn;
	}
	public void setClsCas1Rmn(int clsCas1Rmn) {
		this.clsCas1Rmn = clsCas1Rmn;
	}
	public int getClsCas2Rmn() {
		return clsCas2Rmn;
	}
	public void setClsCas2Rmn(int clsCas2Rmn) {
		this.clsCas2Rmn = clsCas2Rmn;
	}
	public int getClsCas3Rmn() {
		return clsCas3Rmn;
	}
	public void setClsCas3Rmn(int clsCas3Rmn) {
		this.clsCas3Rmn = clsCas3Rmn;
	}
	public int getClsCas4Rmn() {
		return clsCas4Rmn;
	}
	public void setClsCas4Rmn(int clsCas4Rmn) {
		this.clsCas4Rmn = clsCas4Rmn;
	}
	public int getClsCas1Rej() {
		return clsCas1Rej;
	}
	public void setClsCas1Rej(int clsCas1Rej) {
		this.clsCas1Rej = clsCas1Rej;
	}
	public int getClsCas2Rej() {
		return clsCas2Rej;
	}
	public void setClsCas2Rej(int clsCas2Rej) {
		this.clsCas2Rej = clsCas2Rej;
	}
	public int getClsCas3Rej() {
		return clsCas3Rej;
	}
	public void setClsCas3Rej(int clsCas3Rej) {
		this.clsCas3Rej = clsCas3Rej;
	}
	public int getClsCas4Rej() {
		return clsCas4Rej;
	}
	public void setClsCas4Rej(int clsCas4Rej) {
		this.clsCas4Rej = clsCas4Rej;
	}
	public int getClsCas1Bal() {
		return clsCas1Bal;
	}
	public void setClsCas1Bal(int clsCas1Bal) {
		this.clsCas1Bal = clsCas1Bal;
	}
	public int getClsCas2Bal() {
		return clsCas2Bal;
	}
	public void setClsCas2Bal(int clsCas2Bal) {
		this.clsCas2Bal = clsCas2Bal;
	}
	public int getClsCas3Bal() {
		return clsCas3Bal;
	}
	public void setClsCas3Bal(int clsCas3Bal) {
		this.clsCas3Bal = clsCas3Bal;
	}
	public int getClsCas4Bal() {
		return clsCas4Bal;
	}
	public void setClsCas4Bal(int clsCas4Bal) {
		this.clsCas4Bal = clsCas4Bal;
	}
	public int getTotalReplAmt() {
		return totalReplAmt;
	}
	public void setTotalReplAmt(int totalReplAmt) {
		this.totalReplAmt = totalReplAmt;
	}
	public String getLastSuccTxnNo() {
		return lastSuccTxnNo;
	}
	public void setLastSuccTxnNo(String lastSuccTxnNo) {
		this.lastSuccTxnNo = lastSuccTxnNo;
	}
	public String getLastSuccTxnTime() {
		return lastSuccTxnTime;
	}
	public void setLastSuccTxnTime(String lastSuccTxnTime) {
		this.lastSuccTxnTime = lastSuccTxnTime;
	}
	public String getRemarks() {
		return Remarks;
	}
	public void setRemarks(String remarks) {
		Remarks = remarks;
	}
	public int getCas1Dnm() {
		return Cas1Dnm;
	}
	public void setCas1Dnm(int cas1Dnm) {
		Cas1Dnm = cas1Dnm;
	}
	public int getCas2Dnm() {
		return Cas2Dnm;
	}
	public void setCas2Dnm(int cas2Dnm) {
		Cas2Dnm = cas2Dnm;
	}
	public int getCas3Dnm() {
		return Cas3Dnm;
	}
	public void setCas3Dnm(int cas3Dnm) {
		Cas3Dnm = cas3Dnm;
	}
	public int getCas4Dnm() {
		return Cas4Dnm;
	}
	public void setCas4Dnm(int cas4Dnm) {
		Cas4Dnm = cas4Dnm;
	}
	public int getCashIncrease() {
		return CashIncrease;
	}
	public void setCashIncrease(int csinc) {
		CashIncrease = csinc;
	}
	public int getCashDecrease() {
		return CashDecrease;
	}
	public void setCashDecrease(int cashDecrease) {
		CashDecrease = cashDecrease;
	}
	public int getCashOverage() {
		return CashOverage;
	}
	public void setCashOverage(int cashOverage) {
		CashOverage = cashOverage;
	}
	public int getCashShortage() {
		return CashShortage;
	}
	public void setCashShortage(int cashShortage) {
		CashShortage = cashShortage;
	}
	public int getCashFinalBalance() {
		return CashFinalBalance;
	}
	public void setCashFinalBalance(int cashFinalBalance) {
		CashFinalBalance = cashFinalBalance;
	}
	public String getTdate() {
		return tdate;
	}
	public void setTdate(String tdate) {
		this.tdate = tdate;
	}
	public String getCardNo() {
		return cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}
	public String getRespCode() {
		return respCode;
	}
	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}
}
