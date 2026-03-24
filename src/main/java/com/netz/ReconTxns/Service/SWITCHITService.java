package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.SwitchIT;

public interface SWITCHITService 
{
	public void save(SwitchIT swit);
	public void save(List<SwitchIT> swit);
	public Iterable<SwitchIT> getSwitTxn();
}
