package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.PGHostIT;
import com.netz.ReconTxns.Model.PGNetworkIT;
import com.netz.ReconTxns.Model.PGSwitchIT;
import com.netz.ReconTxns.Repository.PGHostITRepository;
import com.netz.ReconTxns.Repository.PGNetworkITRepository;
import com.netz.ReconTxns.Repository.PGSwitchITRepository;

@RestController
@RequestMapping("/pg")
public class PGController 
{	
	@Autowired
	private PGHostITRepository pghostrepo;
	
	@Autowired
	private PGNetworkITRepository pgnetrepo;
	
	@Autowired
	private PGSwitchITRepository pgswrepo;

	
	@RequestMapping(value="/savePGHostIT",method=RequestMethod.POST)
	public void savePGHostIT(@RequestBody List<PGHostIT> list)
	{
		pghostrepo.save(list);
	}
	
	@RequestMapping(value="/savePGNetworkIT",method=RequestMethod.POST)
	public void savePGNetworkIT(@RequestBody List<PGNetworkIT> list)
	{
		pgnetrepo.save(list);
	}
	
	@RequestMapping(value="/savePGSwitchIT",method=RequestMethod.POST)
	public void savePGSwitchIT(@RequestBody List<PGSwitchIT> list)
	{
		pgswrepo.save(list);
	}	
}