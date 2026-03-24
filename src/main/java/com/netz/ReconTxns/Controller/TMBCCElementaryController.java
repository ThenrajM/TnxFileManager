package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.CreditCardElementary;
import com.netz.ReconTxns.Repository.TMBCCElementaryRepository;



@RestController
@RequestMapping("/TMBCC")
public class TMBCCElementaryController 
{
	@Autowired
	private TMBCCElementaryRepository ccRepo;
	
	
	@PostMapping("/saveAllCreditCard")
	public ResponseEntity<CreditCardElementary> saveAllccTrans(@RequestBody List<CreditCardElementary> list) 
	{
		ccRepo.save(list);
		return new ResponseEntity<CreditCardElementary>(HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getTxnTotal/{txndate}/{txntype}", method = RequestMethod.GET)
	public List<Object[]> CCElementaryReports(@PathVariable("txndate") String txndate,@PathVariable("txntype") String txntype)
	{
		System.out.println(txndate+"  "+txntype);
		if(txntype.equals("TOTAL"))
		{
			return ccRepo.getDayTransAllTotalList(txndate);
		}
		else
		{
			return ccRepo.getDayTransTotalList(txndate, txntype);
		}
	}
	
}