package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.ATMIT;

public interface ATMITService 
{
	//public void save(ATMIT atit);
	public List<ATMIT> getTxn(String date,int timeFrm,int timeTo);
	public void save(List<ATMIT> atit);
	public long getCount();
	public List<ATMIT> getAtitTxn(String origin,String dest,String curRecDate,String oOrD);
	public ATMIT getOne(int id);
}
