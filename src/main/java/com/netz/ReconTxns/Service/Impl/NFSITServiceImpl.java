package com.netz.ReconTxns.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.NFSIT;
import com.netz.ReconTxns.Repository.NFSITRepository;
import com.netz.ReconTxns.Service.NFSITService;

@Service
public class NFSITServiceImpl implements NFSITService 
{
	@Autowired
	private NFSITRepository NfsRepo;
	
	public void save(NFSIT nfit) 
	{
		NfsRepo.save(nfit);
	}
	public void save(List<NFSIT> nfit) 
	{
		NfsRepo.save(nfit);
	}
}
