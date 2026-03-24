package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="STATICVARIABLES")
@XmlAccessorType(XmlAccessType.FIELD)
public class STATICVARIABLES 
{
	public String IMPORTDUPS;

	public String getIMPORTDUPS() {
		return IMPORTDUPS;
	}

	public void setIMPORTDUPS(String iMPORTDUPS) {
		IMPORTDUPS = iMPORTDUPS;
	}
}
