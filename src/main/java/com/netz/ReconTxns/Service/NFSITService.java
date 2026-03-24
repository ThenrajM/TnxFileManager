package com.netz.ReconTxns.Service;

import java.util.List;

import com.netz.ReconTxns.Model.NFSIT;

public interface NFSITService 
{
	public void save(NFSIT nfit);
	public void save(List<NFSIT> nfit);

}
