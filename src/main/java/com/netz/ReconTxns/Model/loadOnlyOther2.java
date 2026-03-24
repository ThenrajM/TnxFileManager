package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="loadOnlySwitch")
public class loadOnlyOther2 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	private String atmid="";
	@Column(name="DATE1")
	private String date="";
	private String byWhom="";
	private String time="";
	private String typeOfVisit="";
	private String opngTotal="0";
	private String dispTotal="0";
	private String purgeTotal="0";
	private String bclsTotal="0";
	private String loadTotal="0";
	private String clsTotal="0";
	private String ovrgTotal="0";
	private String shtgTotal="0";
	private String prvTotal="0";
	private String messagesCount="";
	private String terminalDebit="";
	private String terminalCredit="";
	private String keyID="";
	
	public String getKeyID() {
		return keyID;
	}

	public void setKeyID(String keyID) {
		this.keyID = keyID;
	}

	public String getAtmid() {
		return atmid;
	}

	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}

	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getByWhom() {
		return byWhom;
	}

	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getTypeOfVisit() {
		return typeOfVisit;
	}

	public void setTypeOfVisit(String typeOfVisit) {
		this.typeOfVisit = typeOfVisit;
	}

	public String getMessagesCount() {
		return messagesCount;
	}

	public void setMessagesCount(String messagesCount) {
		this.messagesCount = messagesCount;
	}
	public String getTerminalDebit() {
		return terminalDebit;
	}

	public void setTerminalDebit(String terminalDebit) {
		this.terminalDebit = terminalDebit;
	}

	public String getTerminalCredit() {
		return terminalCredit;
	}

	public void setTerminalCredit(String terminalCredit) {
		this.terminalCredit = terminalCredit;
	}

	public String getOpngTotal() {
		return opngTotal;
	}

	public void setOpngTotal(String opngTotal) {
		this.opngTotal = opngTotal;
	}

	public String getDispTotal() {
		return dispTotal;
	}

	public void setDispTotal(String dispTotal) {
		this.dispTotal = dispTotal;
	}

	public String getPurgeTotal() {
		return purgeTotal;
	}

	public void setPurgeTotal(String purgeTotal) {
		this.purgeTotal = purgeTotal;
	}

	public String getBclsTotal() {
		return bclsTotal;
	}

	public void setBclsTotal(String bclsTotal) {
		this.bclsTotal = bclsTotal;
	}

	public String getLoadTotal() {
		return loadTotal;
	}

	public void setLoadTotal(String loadTotal) {
		this.loadTotal = loadTotal;
	}

	public String getClsTotal() {
		return clsTotal;
	}

	public void setClsTotal(String clsTotal) {
		this.clsTotal = clsTotal;
	}

	public String getOvrgTotal() {
		return ovrgTotal;
	}

	public void setOvrgTotal(String ovrgTotal) {
		this.ovrgTotal = ovrgTotal;
	}

	public String getShtgTotal() {
		return shtgTotal;
	}

	public void setShtgTotal(String shtgTotal) {
		this.shtgTotal = shtgTotal;
	}

	public String getPrvTotal() {
		return prvTotal;
	}

	public void setPrvTotal(String prvTotal) {
		this.prvTotal = prvTotal;
	}

}
