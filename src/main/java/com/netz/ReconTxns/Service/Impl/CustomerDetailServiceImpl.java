package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.CBCustomerDetail;
import com.netz.ReconTxns.Repository.CustomerDetailRepository;
import com.netz.ReconTxns.Service.CustomerDetailService;

@Service
public class CustomerDetailServiceImpl implements CustomerDetailService
{
	@Autowired
	private CustomerDetailRepository CustomerDetailRepo;

	public void cusSave(CBCustomerDetail cbcd) 
	{
		CustomerDetailRepo.save(cbcd);
	}

	public CBCustomerDetail getAttachment(String complaintId) 
	{
		return CustomerDetailRepo.findOne(complaintId);
	}

	public boolean check(String complaintId) 
	{
		return CustomerDetailRepo.exists(complaintId);
	}
}
