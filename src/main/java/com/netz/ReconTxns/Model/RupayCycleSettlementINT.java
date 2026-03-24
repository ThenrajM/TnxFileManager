package com.netz.ReconTxns.Model;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rupaycyclesettlementINT")
public class RupayCycleSettlementINT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String setldate="NA";
	private String txncycle="NA";
	private String iora="NA";
	private String crdr="NA";
	private String setlamount="000000000000000";
	private String setlccy="NA";
	private String bywhom="NA";
	private String remarks="NA";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getSetldate() {
		return setldate;
	}
	public void setSetldate(String setldate) {
		this.setldate = setldate;
	}
	public String getTxncycle() {
		return txncycle;
	}
	public void setTxncycle(String txncycle) {
		this.txncycle = txncycle;
	}
	public String getIora() {
		return iora;
	}
	public void setIora(String iora) {
		this.iora = iora;
	}
	public String getCrdr() {
		return crdr;
	}
	public void setCrdr(String crdr) {
		this.crdr = crdr;
	}
	public String getSetlamount() {
		return setlamount;
	}
	public void setSetlamount(String setlamount) {
		this.setlamount = setlamount;
	}
	public String getSetlccy() {
		return setlccy;
	}
	public void setSetlccy(String setlccy) {
		this.setlccy = setlccy;
	}
	public String getBywhom() {
		return bywhom;
	}
	public void setBywhom(String bywhom) {
		this.bywhom = bywhom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
