package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.loadOnlyOther2;
import com.netz.ReconTxns.Repository.SwitchLoadRepo;
import com.netz.ReconTxns.Service.SwitchLoadService;

@Service
public class SwitchLoadServiceImpl implements SwitchLoadService 
{
	@Autowired
	private SwitchLoadRepo switchLoadRepo;

	@Override
	public void save(loadOnlyOther2 loo2) 
	{
		switchLoadRepo.save(loo2);
	}
}
