package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.SwitchCLStatus;
import com.netz.ReconTxns.Repository.SwitchLoadStatRepo;
import com.netz.ReconTxns.Service.SwitchLoadStatService;

@Service
public class SwitchLoadStatServiceImpl implements SwitchLoadStatService 
{
	@Autowired
	private SwitchLoadStatRepo switchLoadStatRepo;

	@Override
	public void save(SwitchCLStatus scs) 
	{
		switchLoadStatRepo.save(scs);
	}
}
