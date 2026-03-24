package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.DisputeTxns;

public interface DisputeService 
{
	public List<DisputeTxns> getList();
	public void saveTxns(DisputeTxns dt);
	public void savetxnUsingList(List<DisputeTxns> dtList);
	public DisputeTxns findOne(String id);
}
