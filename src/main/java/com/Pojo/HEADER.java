package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="HEADER")
@XmlAccessorType(XmlAccessType.FIELD)
public class HEADER 
{
	public String VERSION;
	public String TALLYREQUEST;
	public String TYPE;
	public String ID;
	
	public String getVERSION() {
		return VERSION;
	}
	public void setVERSION(String vERSION) {
		VERSION = vERSION;
	}
	public String getTALLYREQUEST() {
		return TALLYREQUEST;
	}
	public void setTALLYREQUEST(String tALLYREQUEST) {
		TALLYREQUEST = tALLYREQUEST;
	}
	public String getTYPE() {
		return TYPE;
	}
	public void setTYPE(String tYPE) {
		TYPE = tYPE;
	}
	public String getID() {
		return ID;
	}
	public void setID(String iD) {
		ID = iD;
	}
}
