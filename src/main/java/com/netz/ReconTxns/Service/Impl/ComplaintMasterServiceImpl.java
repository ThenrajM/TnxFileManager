package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.ComplaintMaster;
import com.netz.ReconTxns.Repository.ComplaintMasterRepository;
import com.netz.ReconTxns.Service.ComplaintMasterService;

@Service
public class ComplaintMasterServiceImpl implements ComplaintMasterService 
{
	@Autowired
	private ComplaintMasterRepository CompMasRepo;
	
	public void save(ComplaintMaster ct) 
	{
		CompMasRepo.save(ct);
	}

	public long getCount() 
	{
		return CompMasRepo.count();
	}

	public Iterable<ComplaintMaster> getallComp() 
	{
		return CompMasRepo.findAll();
	}

	public ComplaintMaster getOne(String cardNum) 
	{
		return CompMasRepo.findOne(cardNum);
	}

}
