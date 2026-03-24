package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.CBCLAStat;
import com.netz.ReconTxns.Repository.CBCLAStatRepo;
import com.netz.ReconTxns.Service.CBCLAStatService;

@Service
public class CBCLAStatServiceImpl implements CBCLAStatService 
{
	@Autowired
	private CBCLAStatRepo cbCLAStatRepo;

	public void save(CBCLAStat cbcs) 
	{
		cbCLAStatRepo.save(cbcs);
	}
}
