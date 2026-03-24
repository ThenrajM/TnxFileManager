package com.netz.ReconTxns.Service.Impl;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.ComplaintTxns;
import com.netz.ReconTxns.Repository.ComplaintRepository;
import com.netz.ReconTxns.Service.ComplaintService;

@Service
public class ComplaintServiceImpl implements ComplaintService 
{
	@Autowired
	private ComplaintRepository complaintRepo;

	public void save(ComplaintTxns ct) 
	{
		complaintRepo.save(ct);		
	}

	public long getCount() 
	{
		return complaintRepo.count();
	}

	public Iterable<ComplaintTxns> getallComp() 
	{
		return complaintRepo.findAll();
	}

	public ComplaintTxns getOne(String id) 
	{
		List<ComplaintTxns> list=(List<ComplaintTxns>) complaintRepo.findAll();
		Iterator<ComplaintTxns> itr=list.listIterator();
		ComplaintTxns ct=null;
		ComplaintTxns cts=null;
		while(itr.hasNext())
		{
			ct=(ComplaintTxns) itr.next();
			if(ct.getCompTxns().getComplaintId().equals(id))
			{
				cts=ct;
			}
		}
		return cts;
	}
	
	
}
