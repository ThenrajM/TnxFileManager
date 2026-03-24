package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.StateWiseTxnDetails;
import com.netz.ReconTxns.Repository.StateWiseTxnDetailsRepository;

@RestController
public class EntityController 
{
	@Autowired
	public StateWiseTxnDetailsRepository stateWiseRepo;
	
	@RequestMapping("/entityCountAll")
	public List<StateWiseTxnDetails> entityCountAll()
	{	
		List<StateWiseTxnDetails> list=(List<StateWiseTxnDetails>) stateWiseRepo.findAll();
		return list;
	}
}
