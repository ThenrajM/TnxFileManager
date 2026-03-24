package com.Pojo;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="VOUCHER")
@XmlAccessorType(XmlAccessType.FIELD)
public class VOUCHER 
{
	public String DATE;
	public String NARRATION;
	public String VOUCHERTYPENAME;
	public String VOUCHERNUMBER;
	
	@XmlElement(name="ALLLEDGERENTRIES.LIST")
	public List<ALLLEDGERENTRIES> ALLLEDGERENTRIES;

	public String getDATE() {
		return DATE;
	}

	public void setDATE(String dATE) {
		DATE = dATE;
	}

	public String getNARRATION() {
		return NARRATION;
	}

	public void setNARRATION(String nARRATION) {
		NARRATION = nARRATION;
	}

	public String getVOUCHERTYPENAME() {
		return VOUCHERTYPENAME;
	}

	public void setVOUCHERTYPENAME(String vOUCHERTYPENAME) {
		VOUCHERTYPENAME = vOUCHERTYPENAME;
	}

	public String getVOUCHERNUMBER() {
		return VOUCHERNUMBER;
	}

	public void setVOUCHERNUMBER(String vOUCHERNUMBER) {
		VOUCHERNUMBER = vOUCHERNUMBER;
	}

	public List<ALLLEDGERENTRIES> getALLLEDGERENTRIES() {
		return ALLLEDGERENTRIES;
	}

	public void setALLLEDGERENTRIES(List<ALLLEDGERENTRIES> aLLLEDGERENTRIES) {
		ALLLEDGERENTRIES = aLLLEDGERENTRIES;
	}
}
