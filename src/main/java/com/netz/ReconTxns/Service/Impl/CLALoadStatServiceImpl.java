package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.CRACLStatus;
import com.netz.ReconTxns.Repository.CLALoadStatRepo;
import com.netz.ReconTxns.Service.CLALoadStatService;

@Service
public class CLALoadStatServiceImpl implements CLALoadStatService 
{
	@Autowired
	private CLALoadStatRepo claLoadStatRepo;

	@Override
	public void save(CRACLStatus ccs) 
	{
		claLoadStatRepo.save(ccs);
	}
}
