package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBNFSsettlementRepository;

@RestController
@RequestMapping("/getnfssettlement")
public class TMBNFSsettlementController 
{	
	@Autowired
	private TMBNFSsettlementRepository nfsstlmrepo;
	

	// 1. date month year
	@GetMapping("/date/{issacq}/{filedate}/{amttype}/{txnstats}")
	public List<Object[]> getPg(@PathVariable("issacq") String issacq, @PathVariable("filedate") String filedate,
			@PathVariable("amttype") String amttype, @PathVariable("txnstats") String txnstats) {
		return nfsstlmrepo.getDate(issacq, filedate, amttype, txnstats);
	}
	
	@GetMapping("/month/{issacq}/{monthly}/{amttype}/{txnstats}")
	public List<Object[]> getPg1(@PathVariable("issacq") String issacq, @PathVariable("monthly") String monthly,
			@PathVariable("amttype") String amttype, @PathVariable("txnstats") String txnstats) {
		return nfsstlmrepo.getmonth(issacq, monthly, amttype, txnstats);
	}
	
	@GetMapping("/year/{issacq}/{yearly}/{amttype}/{txnstats}")
	public List<Object[]> getPg2(@PathVariable("issacq") String issacq, @PathVariable("yearly") String yearly,
			@PathVariable("amttype") String amttype, @PathVariable("txnstats") String txnstats) {
		return nfsstlmrepo.getyear(issacq, yearly, amttype, txnstats);
	}

	
	@GetMapping("/week/{issacq}/{weekno}/{amttype}/{txnstats}")
	public List<Object[]> getPg3(@PathVariable("issacq") String issacq, @PathVariable("weekno") String weekno,
			@PathVariable("amttype") String amttype, @PathVariable("txnstats") String txnstats) {
		return nfsstlmrepo.getweekly(issacq, weekno, amttype, txnstats);
	}

	@GetMapping("/qtr/{issacq}/{qtrno}/{amttype}/{txnstats}")
	public List<Object[]> getPg4(@PathVariable("issacq") String issacq, @PathVariable("qtrno") String qtrno,
			@PathVariable("amttype") String amttype, @PathVariable("txnstats") String txnstats) {
		return nfsstlmrepo.getqtr(issacq, qtrno, amttype, txnstats);
	}
	
	@GetMapping("/dateAll/{issacq}/{filedate}/{amttype}")
	public List<Object[]> getPg(@PathVariable("issacq") String issacq, @PathVariable("filedate") String filedate,
			@PathVariable("amttype") String amttype) {
		return nfsstlmrepo.getDateAll(issacq, filedate, amttype);
	}
	
	@GetMapping("/monthAll/{issacq}/{monthly}/{amttype}")
	public List<Object[]> getPg1(@PathVariable("issacq") String issacq, @PathVariable("monthly") String monthly,
			@PathVariable("amttype") String amttype) {
		return nfsstlmrepo.getmonthAll(issacq, monthly, amttype);
	}
	
	@GetMapping("/yearAll/{issacq}/{yearly}/{amttype}")
	public List<Object[]> getPg2(@PathVariable("issacq") String issacq, @PathVariable("yearly") String yearly,
			@PathVariable("amttype") String amttype) {
		return nfsstlmrepo.getyearAll(issacq, yearly, amttype);
	}

	@GetMapping("/weekAll/{issacq}/{weekno}/{amttype}")
	public List<Object[]> getPg3(@PathVariable("issacq") String issacq, @PathVariable("weekno") String weekno,
			@PathVariable("amttype") String amttype) {
		return nfsstlmrepo.getweeklyAll(issacq, weekno, amttype);
	}

	@GetMapping("/qtrAll/{issacq}/{qtrno}/{amttype}")
	public List<Object[]> getPg4(@PathVariable("issacq") String issacq, @PathVariable("qtrno") String qtrno,
			@PathVariable("amttype") String amttype) {
		return nfsstlmrepo.getqtrAll(issacq, qtrno, amttype);
	}
   
	}

