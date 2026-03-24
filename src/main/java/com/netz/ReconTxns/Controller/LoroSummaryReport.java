package com.netz.ReconTxns.Controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.LastStanReport;
import com.netz.ReconTxns.Repository.LastStanReportRepository;

@RestController
public class LoroSummaryReport 
{
	@Autowired
	private LastStanReportRepository lastStanRepo;
	
	@RequestMapping(value="/genLOROsummaryReportATM/{curRecDate}/{curRecDateConv}",method=RequestMethod.GET)
	public String frmStanToStan(@PathVariable String curRecDate,@PathVariable String curRecDateConv) throws IOException
	{
		String dateInYF=curRecDate.substring(6,10)+curRecDate.substring(3,5)+curRecDate.substring(0,2);
		List<LastStanReport> lstan=lastStanRepo.getLastStanReport(dateInYF);
		HashMap<String,String> fromStan=new HashMap<String,String>();
		
		for(int i=0;i<lstan.size();i++)
		{
			LastStanReport ls=lstan.get(i);
			fromStan.put(ls.getAtmid(),ls.getLastStan());
		}
		
		System.out.println(fromStan.size());
		return "JOB DONE";
	}
}