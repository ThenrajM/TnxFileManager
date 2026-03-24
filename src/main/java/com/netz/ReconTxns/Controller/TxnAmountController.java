package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.StateWiseTxnDetailsRepository;

@RestController
public class TxnAmountController 
{
	@Autowired
	public StateWiseTxnDetailsRepository stateWiseRepo;
	
	@RequestMapping("/txnAmountAll/allzone/{zone}/{entity}")
	public String txnAmountAll(@PathVariable String zone,@PathVariable String entity)
	{	
		return stateWiseRepo.txnAmount(zone,entity);
	}
	
	@RequestMapping("/txnAmountAll/{zone}/{entity}")
	public List<?> txnAmountOne(@PathVariable String zone,@PathVariable String entity)
	{	
		List<?> initlist=stateWiseRepo.txnCountForOne(zone,entity);
		return initlist;
	}
}
