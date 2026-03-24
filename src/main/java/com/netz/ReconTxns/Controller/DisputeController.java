package com.netz.ReconTxns.Controller;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.DisputeTxns;
import com.netz.ReconTxns.Model.SwitchITHist;
import com.netz.ReconTxns.Repository.SWITCHITHistRepository;
import com.netz.ReconTxns.Service.DisputeService;

@RestController
@RequestMapping("/dispute")
public class DisputeController 
{
	private Logger log=Logger.getLogger(DisputeController.class);
	
	@Autowired
	private DisputeService dispServ;
	
	
	@Autowired
	private SWITCHITHistRepository switchHistRepo;
	
	@RequestMapping(value = "/getTxn/{date}/{timeFrm}/{timeTo}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchITHist> getTxn(@PathVariable String date,@PathVariable int timeFrm,@PathVariable int timeTo) throws IOException 
	{
		List<SwitchITHist> list=(List<SwitchITHist>) switchHistRepo.findAll();
		List<SwitchITHist> filteredList=list.stream().filter(u-> u.getTxndate().equals(date) & Integer.parseInt(u.getTxntime())>=timeFrm & Integer.parseInt(u.getTxntime())<=timeTo).collect(Collectors.toList());
		return filteredList;
	}
	
	@RequestMapping(value="/getList",method=RequestMethod.GET,headers="Accept=application/json")
	public List<DisputeTxns> getList()
	{
		log.warn("dispute getList api");
		return dispServ.getList();
	}
	
	@RequestMapping(value="/saveTxns",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveTxns(@RequestBody DisputeTxns dt)
	{
		log.warn("dispute saveTxns api");
		dispServ.saveTxns(dt);
	}
	
	@RequestMapping(value="/saveTxnsUsingList",method=RequestMethod.POST,headers="Accept=application/json")
	public String saveTxnsUsingList(@RequestBody List<DisputeTxns> dt)
	{
		dispServ.savetxnUsingList(dt);
		return "DONE";
	}
	
	@RequestMapping(value="/getOne/{id}",method=RequestMethod.GET,headers="Accept=application/json")
	public void saveTxns(@PathVariable String id)
	{
		log.warn("dispute getOne api");
		dispServ.findOne(id);
	}

}
