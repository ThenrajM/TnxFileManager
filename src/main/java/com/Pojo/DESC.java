package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="DESC")
@XmlAccessorType(XmlAccessType.FIELD)
public class DESC 
{
	public STATICVARIABLES STATICVARIABLES;

	public STATICVARIABLES getSTATICVARIABLES() {
		return STATICVARIABLES;
	}

	public void setSTATICVARIABLES(STATICVARIABLES sTATICVARIABLES) {
		STATICVARIABLES = sTATICVARIABLES;
	}
}
