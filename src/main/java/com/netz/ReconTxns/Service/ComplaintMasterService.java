package com.netz.ReconTxns.Service;

import com.netz.ReconTxns.Model.ComplaintMaster;


public interface ComplaintMasterService 
{
	public void save(ComplaintMaster ct);
	public long getCount();
	public Iterable<ComplaintMaster> getallComp();
	public ComplaintMaster getOne(String cardNum);
}
