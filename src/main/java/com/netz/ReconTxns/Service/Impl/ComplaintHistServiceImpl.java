package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.ComplaintHistory;
import com.netz.ReconTxns.Repository.ComplaintHistRepository;
import com.netz.ReconTxns.Service.ComplaintHistService;

@Service
public class ComplaintHistServiceImpl implements ComplaintHistService 
{

	@Autowired
	private ComplaintHistRepository CompHisRepo;
	
	public void saveAll(ComplaintHistory ch) 
	{
		CompHisRepo.save(ch);
	}

	public Iterable<ComplaintHistory> findAll() 
	{
		return CompHisRepo.findAll();
	}

}
