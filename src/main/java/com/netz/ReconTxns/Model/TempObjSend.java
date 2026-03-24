package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class TempObjSend implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	private String objEntKey;
	private String objParentFile;
	private String objChildFile;
	private String objOrigin;
	private String objDest;
	private String objOorD;
	private String objCurRecDate;
	private String objCompValue;
	private String starttime;
	private String endtime;
	private String acktime;
	
	
	public String getStarttime() {
		return starttime;
	}
	public void setStarttime(String starttime) {
		this.starttime = starttime;
	}
	public String getEndtime() {
		return endtime;
	}
	public void setEndtime(String endtime) {
		this.endtime = endtime;
	}
	public String getObjParentFile() {
		return objParentFile;
	}
	public void setObjParentFile(String objParentFile) {
		this.objParentFile = objParentFile;
	}
	public String getObjOrigin() {
		return objOrigin;
	}
	public void setObjOrigin(String objOrigin) {
		this.objOrigin = objOrigin;
	}
	public String getObjDest() {
		return objDest;
	}
	public void setObjDest(String objDest) {
		this.objDest = objDest;
	}
	public String getObjOorD() {
		return objOorD;
	}
	public void setObjOorD(String objOorD) {
		this.objOorD = objOorD;
	}
	public String getObjCurRecDate() {
		return objCurRecDate;
	}
	public void setObjCurRecDate(String objCurRecDate) {
		this.objCurRecDate = objCurRecDate;
	}
	public String getObjCompValue() {
		return objCompValue;
	}
	public void setObjCompValue(String objCompValue) {
		this.objCompValue = objCompValue;
	}
	public String getObjEntKey() {
		return objEntKey;
	}
	public void setObjEntKey(String objEntKey) {
		this.objEntKey = objEntKey;
	}
	public String getAcktime() {
		return acktime;
	}
	public void setAcktime(String acktime) {
		this.acktime = acktime;
	}
	public String getObjChildFile() {
		return objChildFile;
	}
	public void setObjChildFile(String objChildFile) {
		this.objChildFile = objChildFile;
	}
}
