package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.POSITRepository;
import com.netz.ReconTxns.Repository.RupayFT02Repository;
import com.netz.ReconTxns.Repository.RupayFT83Repository;

@RestController
@RequestMapping("/recon")
public class RupayACQController 
{	
	@Autowired
	private RupayFT02Repository rp02Repo;
	
	@Autowired
	private RupayFT83Repository rp83Repo;
		
	@Autowired
	private POSITRepository positRepo;

	@RequestMapping(value="/getRUPAYACQSMSSD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQSMSSD
		(@PathVariable String fromdate) throws Exception
	{
		return rp83Repo.getSetldateWise(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQDMSSD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQDMSSD
		(@PathVariable String fromdate) throws Exception
	{
		return rp02Repo.getSetldateWiseDOM(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQIDMSSD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQIDMSSD
		(@PathVariable String fromdate) throws Exception
	{
		return rp02Repo.getSetldateWiseINT(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQMRLSD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQMRLSD
		(@PathVariable String fromdate) throws Exception
	{
		return positRepo.getSetldateWise(fromdate);	
	}
	
	
	@RequestMapping(value="/getRUPAYACQSMSTD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQSMSTD
		(@PathVariable String fromdate) throws Exception
	{
		return rp83Repo.getTxndateWise(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQDMSTD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQDMSTD
		(@PathVariable String fromdate) throws Exception
	{
		return rp02Repo.getTxndateWiseDOM(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQIDMSTD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQIDMSTD
		(@PathVariable String fromdate) throws Exception
	{
		return rp02Repo.getTxndateWiseINT(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQMRLTD/{fromdate}",method=RequestMethod.GET)
	public Object[] getRUPAYACQMRLTD
		(@PathVariable String fromdate) throws Exception
	{
		return positRepo.getTxndateWise(fromdate);	
	}
	
	
	@RequestMapping(value="/getRUPAYACQSMSOVG/{fromdate}",method=RequestMethod.GET)
	public List<Object[]> getRUPAYACQSMSOVG
		(@PathVariable String fromdate) throws Exception
	{
		return rp83Repo.getOvgShgList(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQDMSOVG/{fromdate}",method=RequestMethod.GET)
	public List<Object[]> getRUPAYACQDMSOVG
		(@PathVariable String fromdate) throws Exception
	{
		return rp02Repo.getOvgShgListDOM(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQIDMSOVG/{fromdate}",method=RequestMethod.GET)
	public List<Object[]> getRUPAYACQIDMSOVG
		(@PathVariable String fromdate) throws Exception
	{
		return rp02Repo.getOvgShgListINT(fromdate);	
	}
	
	@RequestMapping(value="/getRUPAYACQMRLSHG/{fromdate}",method=RequestMethod.GET)
	public List<Object[]> getRUPAYACQMRLSHG
		(@PathVariable String fromdate) throws Exception
	{
		return positRepo.getOvgShgList(fromdate);	
	}
	
	
	@RequestMapping(value="/genACQTALLYREPORT1",method=RequestMethod.GET)
	public void genACQTALLYREPORT1() throws Exception
	{
		rp83Repo.genACQTALLYREPORT1();	
	}
	
	@RequestMapping(value="/genACQTALLYREPORT2",method=RequestMethod.GET)
	public void genACQTALLYREPORT2() throws Exception
	{
		rp02Repo.genACQTALLYREPORT2();	
	}
	
	@RequestMapping(value="/genACQTALLYREPORT3",method=RequestMethod.GET)
	public void genACQTALLYREPORT3() throws Exception
	{
		rp02Repo.genACQTALLYREPORT3();	
	}
	
	@RequestMapping(value="/genACQTALLYREPORT4",method=RequestMethod.GET)
	public void genACQTALLYREPORT4() throws Exception
	{
		rp02Repo.genACQTALLYREPORT4();	
	}
	
	@RequestMapping(value="/genACQTALLYREPORT5",method=RequestMethod.GET)
	public void genACQTALLYREPORT5() throws Exception
	{
		rp83Repo.genACQTALLYREPORT5();	
	}
	
	@RequestMapping(value="/genACQTALLYREPORT6",method=RequestMethod.GET)
	public void genACQTALLYREPORT6() throws Exception
	{
		positRepo.genACQTALLYREPORT6();	
	}
	
	
}