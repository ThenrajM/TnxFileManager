package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.ATMCLStatus;
import com.netz.ReconTxns.Repository.ATMLoadStatRepo;
import com.netz.ReconTxns.Service.ATMLoadStatService;

@Service
public class ATMLoadStatServiceImpl implements ATMLoadStatService 
{
	@Autowired
	private ATMLoadStatRepo atmLoadStatRepo;

	public void save(ATMCLStatus acs) 
	{
		atmLoadStatRepo.save(acs);
	}
}
