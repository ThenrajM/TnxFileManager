package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.VISAIT;

public interface VISAITService 
{
	//public void save(VISAIT atit);
	public List<VISAIT> getTxn(String date,int timeFrm,int timeTo);
	public void save(List<VISAIT> atit);
	public long getCount();
	public List<VISAIT> getAtitTxn(String origin,String dest,String curRecDate,String oOrD);
	public VISAIT getOne(int id);
}
