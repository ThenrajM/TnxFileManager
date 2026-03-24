package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.StateWiseTxnDetailsRepository;

@RestController
public class TxnCountController 
{
	@Autowired
	public StateWiseTxnDetailsRepository stateWiseRepo;
	
	@RequestMapping("/txnCountAll/allzone/{zone}/{entity}")
	public String txnCountAll(@PathVariable String zone,@PathVariable String entity)
	{	
		return stateWiseRepo.txnCount(zone,entity);
	}
	
	@RequestMapping("/txnCountAll/{zone}/{entity}")
	public List<?> txnCountOne(@PathVariable String zone,@PathVariable String entity)
	{	
		List<?> initlist=stateWiseRepo.txnCountForOne(zone,entity);
		return initlist;
	}
}
