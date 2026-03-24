package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.NFSAcqTally;
import com.netz.ReconTxns.Repository.NFSAcqTallyRepository;
import com.netz.ReconTxns.Repository.NFSAllDisputesRepository;

@RestController
public class NFSAcqTallyReportController 
{
	@Autowired
	private NFSAcqTallyRepository nfsacqtallyRepo;
	
	@Autowired
	private NFSAllDisputesRepository nfsDispRepo;
	
	@RequestMapping(value="/saveNFSACQTally",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllNFSBulkClaimRepo(@RequestBody List<NFSAcqTally> list)
	{
		nfsacqtallyRepo.save(list);
	}
	
	@RequestMapping(value="/saveNFSACQTallyOne",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveNFSACQTallyOne(@RequestBody NFSAcqTally list)
	{
		nfsacqtallyRepo.save(list);
	}
	
	@RequestMapping(value = "/getNFSACQTallyReport/{curRecDate}/{txntype}", method = RequestMethod.GET, headers = "Accept=application/json")
	public NFSAcqTally glatmInsert(@PathVariable String curRecDate,@PathVariable String txntype) 
	{
		if(nfsacqtallyRepo.getACQTallyReport(curRecDate,txntype)==null)
		{
			NFSAcqTally ros=new NFSAcqTally();
			ros.setTxndate("EMPTY");
			return ros;
		}
		else
		{
			return nfsacqtallyRepo.getACQTallyReport(curRecDate,txntype);
		}
	}
	
	@RequestMapping(value="/NFSCustCreditUpdate1/{chbDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void NFSCustCreditUpdate1(@PathVariable String chbDate)
	{
		nfsDispRepo.NFSCustCreditUpdate1(chbDate);
	}
	
	@RequestMapping(value="/NFSCustCreditUpdate2/{chbDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<String> NFSCustCreditUpdate2(@PathVariable String chbDate)
	{
		return nfsDispRepo.NFSCustCreditUpdate2(chbDate);
	}
	
	@RequestMapping(value="/NFSCustCreditUpdate3/{chbDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<String> NFSCustCreditUpdate3(@PathVariable String chbDate)
	{
		return nfsDispRepo.NFSCustCreditUpdate3(chbDate);
	}
	
	@RequestMapping(value="/NFSCustCreditUpdate1a/{chbDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void NFSCustCreditUpdate1a(@PathVariable String chbDate)
	{
		nfsDispRepo.NFSCustCreditUpdate1a(chbDate);
	}
	
	@RequestMapping(value="/NFSCustCreditUpdate4/{chbDate}/{adjdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<String> NFSCustCreditUpdate4(@PathVariable String chbDate,@PathVariable String adjdate)
	{
		return nfsDispRepo.NFSCustCreditUpdate4(chbDate,adjdate);
	}
	
	@RequestMapping(value="/NFSCustCreditUpdate5/{chbDate}/{adjdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<String> NFSCustCreditUpdate5(@PathVariable String chbDate,@PathVariable String adjdate)
	{
		return nfsDispRepo.NFSCustCreditUpdate5(chbDate,adjdate);
	}
}
