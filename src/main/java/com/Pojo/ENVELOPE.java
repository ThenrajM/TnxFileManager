package com.Pojo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="ENVELOPE")
@XmlAccessorType(XmlAccessType.FIELD)
public class ENVELOPE 
{
	public HEADER HEADER;
	public BODY BODY;
	
	public HEADER getHEADER() {
		return HEADER;
	}
	public void setHEADER(HEADER hEADER) {
		HEADER = hEADER;
	}
	public BODY getBODY() {
		return BODY;
	}
	public void setBODY(BODY bODY) {
		BODY = bODY;
	}
}
