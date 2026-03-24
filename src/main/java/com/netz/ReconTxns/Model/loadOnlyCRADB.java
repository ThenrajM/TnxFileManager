package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="loadOnlyCRADB")
public class loadOnlyCRADB 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno=0;
	private String atmid="";
	@Column(name="DATE1")
	private String date="";
	private String byWhom="";
	private String time="";
	private String typeOfVisit="";
	private String opngTotal="";
	private String dispTotal="";
	private String purgeTotal="";
	private String bclsTotal="";
	private String loadTotal="";
	private String clsTotal="";
	private String ovrgTotal="";
	private String shtgTotal="";
	private String prvTotal="";
	private String keyID="";
	private String cra="";
	private String remarks="";
	private String bankName="";
	private String atmLocation="";
	private String zone="";
	private String oReconStatus="";
    private String dReconStatus="";
    private int oUpdCount=0;
    private int dUpdCount=0;
    private String oParamMatch="";
    private String dParamMatch="";
    private String oReconday="";
    private String dReconday="";
    private String revisedDate="";
	private String recondate="";
	private String desticid="";
	private String originicid="";
	private String receiveddate="";
	
	public String getReceiveddate() {
		return receiveddate;
	}
	public void setReceiveddate(String receiveddate) {
		this.receiveddate = receiveddate;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getAtmid() {
		return atmid;
	}
	public void setAtmid(String atmid) {
		this.atmid = atmid;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public String getTypeOfVisit() {
		return typeOfVisit;
	}
	public void setTypeOfVisit(String typeOfVisit) {
		this.typeOfVisit = typeOfVisit;
	}
	public String getOpngTotal() {
		return opngTotal;
	}
	public void setOpngTotal(String opngTotal) {
		this.opngTotal = opngTotal;
	}
	public String getDispTotal() {
		return dispTotal;
	}
	public void setDispTotal(String dispTotal) {
		this.dispTotal = dispTotal;
	}
	public String getPurgeTotal() {
		return purgeTotal;
	}
	public void setPurgeTotal(String purgeTotal) {
		this.purgeTotal = purgeTotal;
	}
	public String getBclsTotal() {
		return bclsTotal;
	}
	public void setBclsTotal(String bclsTotal) {
		this.bclsTotal = bclsTotal;
	}
	public String getLoadTotal() {
		return loadTotal;
	}
	public void setLoadTotal(String loadTotal) {
		this.loadTotal = loadTotal;
	}
	public String getClsTotal() {
		return clsTotal;
	}
	public void setClsTotal(String clsTotal) {
		this.clsTotal = clsTotal;
	}
	public String getOvrgTotal() {
		return ovrgTotal;
	}
	public void setOvrgTotal(String ovrgTotal) {
		this.ovrgTotal = ovrgTotal;
	}
	public String getShtgTotal() {
		return shtgTotal;
	}
	public void setShtgTotal(String shtgTotal) {
		this.shtgTotal = shtgTotal;
	}
	public String getPrvTotal() {
		return prvTotal;
	}
	public void setPrvTotal(String prvTotal) {
		this.prvTotal = prvTotal;
	}
	public String getKeyID() {
		return keyID;
	}
	public void setKeyID(String keyID) {
		this.keyID = keyID;
	}
	public String getCra() {
		return cra;
	}
	public void setCra(String cra) {
		this.cra = cra;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getAtmLocation() {
		return atmLocation;
	}
	public void setAtmLocation(String atmLocation) {
		this.atmLocation = atmLocation;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getoReconStatus() {
		return oReconStatus;
	}
	public void setoReconStatus(String oReconStatus) {
		this.oReconStatus = oReconStatus;
	}
	public String getdReconStatus() {
		return dReconStatus;
	}
	public void setdReconStatus(String dReconStatus) {
		this.dReconStatus = dReconStatus;
	}
	public int getoUpdCount() {
		return oUpdCount;
	}
	public void setoUpdCount(int oUpdCount) {
		this.oUpdCount = oUpdCount;
	}
	public int getdUpdCount() {
		return dUpdCount;
	}
	public void setdUpdCount(int dUpdCount) {
		this.dUpdCount = dUpdCount;
	}
	public String getoParamMatch() {
		return oParamMatch;
	}
	public void setoParamMatch(String oParamMatch) {
		this.oParamMatch = oParamMatch;
	}
	public String getdParamMatch() {
		return dParamMatch;
	}
	public void setdParamMatch(String dParamMatch) {
		this.dParamMatch = dParamMatch;
	}
	public String getoReconday() {
		return oReconday;
	}
	public void setoReconday(String oReconday) {
		this.oReconday = oReconday;
	}
	public String getdReconday() {
		return dReconday;
	}
	public void setdReconday(String dReconday) {
		this.dReconday = dReconday;
	}
	public String getRevisedDate() {
		return revisedDate;
	}
	public void setRevisedDate(String revisedDate) {
		this.revisedDate = revisedDate;
	}
	public String getRecondate() {
		return recondate;
	}
	public void setRecondate(String recondate) {
		this.recondate = recondate;
	}
	public String getDesticid() {
		return desticid;
	}
	public void setDesticid(String desticid) {
		this.desticid = desticid;
	}
	public String getOriginicid() {
		return originicid;
	}
	public void setOriginicid(String originicid) {
		this.originicid = originicid;
	}
	
	
	
	
}
