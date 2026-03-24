package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.loadOnlyATM;
import com.netz.ReconTxns.Repository.ATMLoadRepo;
import com.netz.ReconTxns.Service.ATMLoadService;

@Service
public class ATMLoadServiceImpl implements ATMLoadService 
{
	@Autowired
	private ATMLoadRepo atmLoadRepo;

	public void save(loadOnlyATM loo3) 
	{
		atmLoadRepo.save(loo3);
	}
}
