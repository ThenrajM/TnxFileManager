package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="ALLLEDGERENTRIES.LIST")
@XmlAccessorType(XmlAccessType.FIELD)
public class ALLLEDGERENTRIES 
{
	public String LEDGERNAME;
	public String ISDEEMEDPOSITIVE;
	public String AMOUNT;
	
	public String getLEDGERNAME() {
		return LEDGERNAME;
	}
	public void setLEDGERNAME(String lEDGERNAME) {
		LEDGERNAME = lEDGERNAME;
	}
	public String getISDEEMEDPOSITIVE() {
		return ISDEEMEDPOSITIVE;
	}
	public void setISDEEMEDPOSITIVE(String iSDEEMEDPOSITIVE) {
		ISDEEMEDPOSITIVE = iSDEEMEDPOSITIVE;
	}
	public String getAMOUNT() {
		return AMOUNT;
	}
	public void setAMOUNT(String aMOUNT) {
		AMOUNT = aMOUNT;
	}
}
