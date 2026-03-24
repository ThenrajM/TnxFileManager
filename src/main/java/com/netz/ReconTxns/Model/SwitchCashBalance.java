package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SwitchCashBalance 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String atmid="";
	private String location="";
	private String fileDate="";
	@Column(name="DATE1")
	private String date="";
	private String aa="";
	private String opg2000="";
	private String opg500="";
	private String opg100="";
	private String opg200="";
	private String opgTot="";
	private String load2000="";
	private String load500="";
	private String load100="";
	private String load200="";
	private String loadTot="";
	private String disp2000="";
	private String disp500="";
	private String disp100="";
	private String disp200="";
	private String dispTot="";
	private String close2000="";
	private String close500="";
	private String close100="";
	private String close200="";
	private String closeTot="";
	 
	public String getFileDate() {
		return fileDate;
	}
	public void setFileDate(String fileDate) {
		this.fileDate = fileDate;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getAa() {
		return aa;
	}
	public void setAa(String aa) {
		this.aa = aa;
	}
	public String getOpg2000() {
		return opg2000;
	}
	public void setOpg2000(String opg2000) {
		this.opg2000 = opg2000;
	}
	public String getOpg500() {
		return opg500;
	}
	public void setOpg500(String opg500) {
		this.opg500 = opg500;
	}
	public String getOpg100() {
		return opg100;
	}
	public void setOpg100(String opg100) {
		this.opg100 = opg100;
	}
	public String getOpg200() {
		return opg200;
	}
	public void setOpg200(String opg200) {
		this.opg200 = opg200;
	}
	public String getOpgTot() {
		return opgTot;
	}
	public void setOpgTot(String opgTot) {
		this.opgTot = opgTot;
	}
	public String getLoad2000() {
		return load2000;
	}
	public void setLoad2000(String load2000) {
		this.load2000 = load2000;
	}
	public String getLoad500() {
		return load500;
	}
	public void setLoad500(String load500) {
		this.load500 = load500;
	}
	public String getLoad100() {
		return load100;
	}
	public void setLoad100(String load100) {
		this.load100 = load100;
	}
	public String getLoad200() {
		return load200;
	}
	public void setLoad200(String load200) {
		this.load200 = load200;
	}
	public String getLoadTot() {
		return loadTot;
	}
	public void setLoadTot(String loadTot) {
		this.loadTot = loadTot;
	}
	public String getDisp2000() {
		return disp2000;
	}
	public void setDisp2000(String disp2000) {
		this.disp2000 = disp2000;
	}
	public String getDisp500() {
		return disp500;
	}
	public void setDisp500(String disp500) {
		this.disp500 = disp500;
	}
	public String getDisp100() {
		return disp100;
	}
	public void setDisp100(String disp100) {
		this.disp100 = disp100;
	}
	public String getDisp200() {
		return disp200;
	}
	public void setDisp200(String disp200) {
		this.disp200 = disp200;
	}
	public String getDispTot() {
		return dispTot;
	}
	public void setDispTot(String dispTot) {
		this.dispTot = dispTot;
	}
	public String getClose2000() {
		return close2000;
	}
	public void setClose2000(String close2000) {
		this.close2000 = close2000;
	}
	public String getClose500() {
		return close500;
	}
	public void setClose500(String close500) {
		this.close500 = close500;
	}
	public String getClose100() {
		return close100;
	}
	public void setClose100(String close100) {
		this.close100 = close100;
	}
	public String getClose200() {
		return close200;
	}
	public void setClose200(String close200) {
		this.close200 = close200;
	}
	public String getCloseTot() {
		return closeTot;
	}
	public void setCloseTot(String closeTot) {
		this.closeTot = closeTot;
	}
}
