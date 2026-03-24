package com.netz.ReconTxns.Model;

import javax.persistence.Column;

public class DashBoard1Columns 
{
	@Column(name="DATE1")
	public String date;
	public int brinks;
	public int sis;
	public int secure;
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public int getBrinks() {
		return brinks;
	}
	public void setBrinks(int brinks) {
		this.brinks = brinks;
	}
	public int getSis() {
		return sis;
	}
	public void setSis(int sis) {
		this.sis = sis;
	}
	public int getSecure() {
		return secure;
	}
	public void setSecure(int secure) {
		this.secure = secure;
	}

}
