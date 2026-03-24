package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.TMBRupayISSDisputeStatus;
import com.netz.ReconTxns.Repository.TMBRupayISSDisputeStatusRepository;



@RestController
@RequestMapping("/RupayIss")
public class TMBRupayISSDisputeStatusController 
{
	@Autowired
	public TMBRupayISSDisputeStatusRepository ISSstatusrepo;
	
	@RequestMapping(value = "/saveRupayISSDisputeStatus" , method = RequestMethod.POST)
	public void setlist (@RequestBody List<TMBRupayISSDisputeStatus> ISSStatuslist)
	{
		ISSstatusrepo.save(ISSStatuslist);
	}
		
	@RequestMapping(value = "/getAllRupayISSstatusList", method = RequestMethod.GET)
	public List<TMBRupayISSDisputeStatus> getList()
	{
		return (List<TMBRupayISSDisputeStatus>) ISSstatusrepo.findAll();
	}
	
	@RequestMapping(value = "/getUpdatedRupayListDate/{date}" , method = RequestMethod.GET)
	public List<TMBRupayISSDisputeStatus> getUpDateList (@PathVariable String date)
	{
		return ISSstatusrepo.getUpdatedRupayListDate(date);
	}
	
	@RequestMapping(value = "/getUpdatedRupayListRrn/{rrn}" , method = RequestMethod.GET)
	public List<TMBRupayISSDisputeStatus> getUpRrnList (@PathVariable String rrn)
	{
		return ISSstatusrepo.getUpdatedRupayListRrn(rrn);
	}
	
	@RequestMapping(value = "/getUpdatedRupayListDateAndRrn/{date}/{rrn}" , method = RequestMethod.GET)
	public List<TMBRupayISSDisputeStatus> getUpDateAndRrnList (@PathVariable String date, @PathVariable String rrn)
	{
		return ISSstatusrepo.getUpdatedRupayListDateAndRrn(date,rrn);
	}
}
