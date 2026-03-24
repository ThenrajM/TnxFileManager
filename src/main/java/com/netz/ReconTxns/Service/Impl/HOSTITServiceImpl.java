package com.netz.ReconTxns.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Service.HOSTITService;

@Service
public class HOSTITServiceImpl implements HOSTITService 
{
	@Autowired
	private HOSTITRepository HostRepo;
	
	public void save(HostIT hoit) 
	{
		HostRepo.save(hoit);
	}
	public void save(List<HostIT> hoit) 
	{
		HostRepo.save(hoit);
	}
}
