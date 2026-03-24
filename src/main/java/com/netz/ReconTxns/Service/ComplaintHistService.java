package com.netz.ReconTxns.Service;

import com.netz.ReconTxns.Model.ComplaintHistory;

public interface ComplaintHistService 
{
	public void saveAll(ComplaintHistory ch);
	public Iterable<ComplaintHistory> findAll();
}
