package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="BODY")
@XmlAccessorType(XmlAccessType.FIELD)
public class BODY 
{
	public DESC DESC;
	public DATA DATA;
	public DESC getDESC() {
		return DESC;
	}
	public void setDESC(DESC dESC) {
		DESC = dESC;
	}
	public DATA getDATA() {
		return DATA;
	}
	public void setDATA(DATA dATA) {
		DATA = dATA;
	}
}
