package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.CBREJReport;
import com.netz.ReconTxns.Repository.CBREJReportRepository;

@RestController
public class CBREJController 
{
	@Autowired
	private CBREJReportRepository cbrejRepo;

	@RequestMapping(value = "/cbrejDelete/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void cbrejDelete(@PathVariable String txdate) 
	{
		cbrejRepo.cbrejDelete(txdate);
	}
	
	@RequestMapping(value = "/cbrejInsert/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void cbrejInsert(@PathVariable String txdate) 
	{
		cbrejRepo.cbrejInsert(txdate);
	}
	
	@RequestMapping(value = "/getCBREJReport",method = RequestMethod.GET,headers="Accept=application/json")
	public List<CBREJReport> getCBREJReport()
	{
		return cbrejRepo.getCBREJ();
	}
	
	@RequestMapping(value = "/getCBREJREPORT00/{fromdate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<CBREJReport> getCBREJREPORT00(@PathVariable("fromdate") String fromdate)
	{
		return cbrejRepo.getCBREJREPORT00(fromdate);
	}
	
	@RequestMapping(value = "/getCBREJREPORT01/{fromdate}/{todate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<CBREJReport> getCBREJREPORT01(@PathVariable("fromdate") String fromdate,
			@PathVariable("todate") String todate)
	{
		return cbrejRepo.getCBREJREPORT01(fromdate,todate);
	}
	@RequestMapping(value = "/getCBREJREPORT10/{fromdate}/{termid}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<CBREJReport> getCBREJREPORT10(@PathVariable("fromdate") String fromdate,
			@PathVariable("termid") String termid)
	{
		return cbrejRepo.getCBREJREPORT10(fromdate,termid);
	}
	@RequestMapping(value = "/getCBREJREPORT11/{fromdate}/{todate}/{termid}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<CBREJReport> getCBREJREPORT11(@PathVariable("fromdate") String fromdate,@PathVariable("todate") String todate
			,@PathVariable("termid") String termid)
	{
		return cbrejRepo.getCBREJREPORT11(fromdate,todate,termid);
	}
}
