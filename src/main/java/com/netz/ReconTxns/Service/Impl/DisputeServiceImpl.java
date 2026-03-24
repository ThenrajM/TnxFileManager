package com.netz.ReconTxns.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.DisputeTxns;
import com.netz.ReconTxns.Repository.DisputeRepository;
import com.netz.ReconTxns.Service.DisputeService;

@Service
public class DisputeServiceImpl implements DisputeService 
{
	@Autowired
	private DisputeRepository disputeRepo;

	@Override
	public List<DisputeTxns> getList() 
	{
		return (List<DisputeTxns>) disputeRepo.findAll();
	}

	@Override
	public void saveTxns(DisputeTxns dt) 
	{
		disputeRepo.save(dt);
	}

	@Override
	public DisputeTxns findOne(String id) 
	{
		return disputeRepo.findOne(id);
	}

	@Override
	public void savetxnUsingList(List<DisputeTxns> dtList) 
	{
		disputeRepo.save(dtList);
	}

}
