package com.netz.ReconTxns.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Repository.TMBHOSTITRepository;


@RestController
@RequestMapping("/TMB")
public class TMBRupayPendingTxnController 
{
	@Autowired
	private TMBHOSTITRepository HostITRepo;
	
	//---------------------------------------------PENDING & MANUAL-----------------------------------------------------------
	
	@GetMapping("/getRupayPendingList/{frmdate}/{Todate}/{txntype}")
	public List<HostIT> getRupayPendingList(@PathVariable("frmdate") String frmdate,@PathVariable("Todate") String Todate
			,@PathVariable("txntype") String txntype) 
	{
		System.out.println(txntype);
		if (txntype.equals("UNMATCH"))
		{
			return HostITRepo.getRupayPendingList(frmdate,Todate);
		}
		else
		{
			return HostITRepo.getRupayRefundlist(frmdate,Todate);
		}
	}
	
	
	///////////////////////SAVE PENDING ENTRIES///////////////////////////////
	
	@GetMapping("/savePendingEntries/{destsno}/{username}/{setdate}/{markbutton}/{fmkey}")
	public void saveATMCDMEntries(@PathVariable("destsno") String destsno,@PathVariable("username") String username,
			@PathVariable("setdate") String setdate,@PathVariable("markbutton") String markbutton,@PathVariable("fmkey") String fmkey) 
	{

		switch(markbutton)
		{
		  case "SET MANUAL":
			
			HostIT host=HostITRepo.findOne(Integer.parseInt(destsno));
			host.setSettlementStatus("MANUAL CREDIT");
			host.setdReconStatus("8");
			host.setSettlementDate(setdate);
			host.setoReconday(setdate);
			host.setDum3(username+"| "+LocalDateTime.now().toString());
			//MARK.setMarktime(LocalDateTime.now().toString());
			HostITRepo.save(host);
			
			break;
			
		  default:
			break;
		}
		
	}
	
	@GetMapping("/getRupayRefundTTUMlist/{frmdate}/{Todate}/{txntype}")
	public List<Object[]> getRupayRefundTTUMlist(@PathVariable("frmdate") String frmdate,@PathVariable("Todate") String Todate
			,@PathVariable("txntype") String txntype) 
	{
		return HostITRepo.getRupayRefundTTUMlist(frmdate,Todate);
	}
	
	@GetMapping("/getRupayRefundTTUMCount/{frmdate}/{Todate}/{txntype}")
	public List<Object[]> getRupayRefundTTUMCountlist(@PathVariable("frmdate") String frmdate,@PathVariable("Todate") String Todate
			,@PathVariable("txntype") String txntype) 
	{
		return HostITRepo.getRupayRefundTTUMCountlist(frmdate,Todate);
	}
	
}
