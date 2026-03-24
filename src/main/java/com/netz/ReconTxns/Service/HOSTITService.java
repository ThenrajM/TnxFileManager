package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.HostIT;

public interface HOSTITService 
{
	public void save(HostIT hoit);
	public void save(List<HostIT> hoit);

}
