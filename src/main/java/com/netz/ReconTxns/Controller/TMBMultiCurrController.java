package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.MASTERIT;
import com.netz.ReconTxns.Repository.TMBMultiCurrRepository;


@RestController
@RequestMapping("/getmultCurrIntFee")
public class TMBMultiCurrController 
{	
	@Autowired
	private TMBMultiCurrRepository mulcurrIntRepo;

	// 1. rcvdate & cardnum
	@GetMapping("/{rcvdate}")
	public List<MASTERIT> getMultCurr(@PathVariable("rcvdate") String rcvdate)
	{
		return mulcurrIntRepo.getDate(rcvdate);
	}
}