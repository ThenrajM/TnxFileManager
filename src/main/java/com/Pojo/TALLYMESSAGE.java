package com.Pojo;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="TALLYMESSAGE")
@XmlAccessorType(XmlAccessType.FIELD)
public class TALLYMESSAGE 
{
	public List<VOUCHER> VOUCHER;

	public List<VOUCHER> getVOUCHER() {
		return VOUCHER;
	}

	public void setVOUCHER(List<VOUCHER> vOUCHER) {
		VOUCHER = vOUCHER;
	}
}
