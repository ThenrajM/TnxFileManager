package com.netz.ReconTxns.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.PersonDetails;
import com.netz.ReconTxns.Repository.PersonDetailsRepository;
@Service
public class PersonDetailsService 
{
	@Autowired
	private PersonDetailsRepository repo;
	
	
	public List<PersonDetails>getAllData()
	{
		System.out.println("entry to service");
		return(List<PersonDetails>) repo.findAll();
	}
}
