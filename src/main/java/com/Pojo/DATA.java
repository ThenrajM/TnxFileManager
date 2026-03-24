package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="DATA")
@XmlAccessorType(XmlAccessType.FIELD)
public class DATA 
{
	public TALLYMESSAGE TALLYMESSAGE;

	public TALLYMESSAGE getTALLYMESSAGE() {
		return TALLYMESSAGE;
	}

	public void setTALLYMESSAGE(TALLYMESSAGE tALLYMESSAGE) {
		TALLYMESSAGE = tALLYMESSAGE;
	}
}
