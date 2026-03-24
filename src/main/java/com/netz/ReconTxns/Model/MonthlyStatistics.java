package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Entity
@Table(name="MONTHLY_STATS")
@Immutable
public class MonthlyStatistics 
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int sno;
	private String receiveddate = "NA";
	private String originaldate = "NA";
    public String txncount      = "0";
    public String txnamount     = "000000000000000";
    public String txnfee        = "000000000000000";
    public String txnchannel    = "NA";
    public String iora          = "NA";
    public String dum1          = "NA";
    public String dum2          = "NA";
    public String dum3          = "NA";
    public String dum4          = "NA";
    public String dum5          = "NA";
    
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getReceiveddate() {
		return receiveddate;
	}
	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
	}
	public String getOriginaldate() {
		return originaldate;
	}
	public void setOriginaldate(String originaldate) {
		this.originaldate = originaldate;
	}
	public String getTxncount() {
		return txncount;
	}
	public void setTxncount(String txncount) {
		this.txncount = txncount;
	}
	public String getTxnamount() {
		return txnamount;
	}
	public void setTxnamount(String txnamount) {
		this.txnamount = txnamount;
	}
	public String getTxnfee() {
		return txnfee;
	}
	public void setTxnfee(String txnfee) {
		this.txnfee = txnfee;
	}
	public String getTxnchannel() {
		return txnchannel;
	}
	public void setTxnchannel(String txnchannel) {
		this.txnchannel = txnchannel;
	}
	public String getIora() {
		return iora;
	}
	public void setIora(String iora) {
		this.iora = iora;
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
	public String getDum4() {
		return dum4;
	}
	public void setDum4(String dum4) {
		this.dum4 = dum4;
	}
	public String getDum5() {
		return dum5;
	}
	public void setDum5(String dum5) {
		this.dum5 = dum5;
	}
    
}