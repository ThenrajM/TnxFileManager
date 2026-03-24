package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.loadOnlyCRA;
import com.netz.ReconTxns.Repository.CLALoadRepo;
import com.netz.ReconTxns.Service.CLALoadService;

@Service
public class CLALoadServiceImpl implements CLALoadService 
{
	@Autowired
	private CLALoadRepo claLoadRepo;

	@Override
	public void save(loadOnlyCRA loo) 
	{
		claLoadRepo.save(loo);
	}
}
