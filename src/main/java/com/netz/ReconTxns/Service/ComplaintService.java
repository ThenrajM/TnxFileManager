package com.netz.ReconTxns.Service;

import com.netz.ReconTxns.Model.ComplaintTxns;

public interface ComplaintService 
{
	//public void save(ATMIT atit);
	public void save(ComplaintTxns ct);
	public ComplaintTxns getOne(String id);
	public long getCount();
	public Iterable<ComplaintTxns> getallComp();
}
