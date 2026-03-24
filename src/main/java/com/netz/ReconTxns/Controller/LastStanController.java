package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.LastStanReport;
import com.netz.ReconTxns.Repository.LastStanReportRepository;

@RestController
public class LastStanController 
{
	@Autowired
	private LastStanReportRepository lastStanRepo;

	@RequestMapping(value = "/laststanDelete/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchglDelete(@PathVariable String txdate) 
	{
		lastStanRepo.lastStanDelete(txdate);
	}
	
	@RequestMapping(value = "/laststanInsert/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void lastStanInsert(@PathVariable String txdate) 
	{
		lastStanRepo.lastStanInsert(txdate);
	}
	
	@RequestMapping(value = "/laststanUpdate1/{txdate}/{txdate1}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void lastStanUpdate1(@PathVariable String txdate,@PathVariable String txdate1) 
	{
		lastStanRepo.lastStanUpdate1(txdate,txdate1);
	}
	
	@RequestMapping(value = "/laststanUpdate2/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void lastStanUpdate2(@PathVariable String txdate) 
	{
		lastStanRepo.lastStanUpdate2(txdate);
	}
	
	@RequestMapping(value = "/laststanUpdate4/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void lastStanUpdate4(@PathVariable String txdate) 
	{
		lastStanRepo.lastStanUpdate4(txdate);
	}
	
	@RequestMapping(value = "/laststanUpdate3", method = RequestMethod.GET, headers = "Accept=application/json")
	public void lastStanUpdate3() 
	{
		lastStanRepo.lastStanUpdate3();
	}
	
	@RequestMapping(value = "/getLastStan")
	public List<LastStanReport> getLastStanReport()
	{
		return lastStanRepo.getLastStan();
	}
	
	@RequestMapping(value = "/getLastStanDateRange/{fromstan}/{tostan}")
	public List<LastStanReport> getLastStanDateRange(@PathVariable String fromstan,@PathVariable String tostan)
	{
		return lastStanRepo.getLastStanDateRange(fromstan,tostan);
	}
	
	@RequestMapping(value = "/getLastStanDateRangeATMID/{fromstan}/{tostan}/{atmid}")
	public List<LastStanReport> getLastStanDateRangeATMID(@PathVariable String fromstan,@PathVariable String tostan,@PathVariable String atmid)
	{
		return lastStanRepo.getLastStanDateRangeATMID(fromstan,tostan,atmid);
	}
	
	@RequestMapping(value = "/getOldImg/{atmId}/{tDate}/{lastStan}")
	public LastStanReport getOldStan(@PathVariable String atmId,@PathVariable String tDate,@PathVariable String lastStan) {
		return lastStanRepo.getOldImg(atmId, tDate, lastStan);
	}
	
	@RequestMapping(value = "/laststanNewImg", method = RequestMethod.POST, headers = "Accept=application/json")
	public void lastStanUpdate1(@RequestBody LastStanReport lsr) 
	{
		lastStanRepo.save(lsr);
	}
}
