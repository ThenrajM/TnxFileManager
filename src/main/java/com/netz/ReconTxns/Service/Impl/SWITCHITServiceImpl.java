package com.netz.ReconTxns.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Service.SWITCHITService;

@Service
public class SWITCHITServiceImpl implements SWITCHITService 
{
	
	@Autowired
	private SWITCHITRepository SwitchRepo;
	
	public void save(SwitchIT swit) 
	{
		SwitchRepo.save(swit);
	}
	public void save(List<SwitchIT> swit) 
	{
		SwitchRepo.save(swit);
	}
	public Iterable<SwitchIT> getSwitTxn() 
	{
		return SwitchRepo.findAll();
	}
}
