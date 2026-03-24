package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.EJIT;

public interface EJITService 
{
	//public void save(EJIT atit);
	public List<EJIT> getTxn(String date,int timeFrm,int timeTo);
	public void save(List<EJIT> atit);
	public long getCount();
	public List<EJIT> getAtitTxn(String origin,String dest,String curRecDate,String oOrD);
	public EJIT getOne(int id);
}
