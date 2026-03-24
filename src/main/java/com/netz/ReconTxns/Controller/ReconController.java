package com.netz.ReconTxns.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.ATMIT;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.NFSIT;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Repository.ATMPageRepository;
import com.netz.ReconTxns.Repository.HOSTPageRepository;
import com.netz.ReconTxns.Repository.NFSPageRepository;
import com.netz.ReconTxns.Repository.SWITCHPageRepository;


@RestController
@RequestMapping("/recon")
public class ReconController 
{
	@Autowired
	private ATMPageRepository atmPageRepo;
	
	@Autowired
	private HOSTPageRepository hostPageRepo;
	
	@Autowired
	private NFSPageRepository nfsPageRepo;
	
	@Autowired
	private SWITCHPageRepository switchPageRepo;
	
	@RequestMapping(value="/getORGATMIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getORGATMIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<ATMIT> atmPages=atmPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<ATMIT> atmList=atmPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getoReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return atmList;
	}
	
	@RequestMapping(value="/getDESTATMIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getDESTATMIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<ATMIT> atmPages=atmPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<ATMIT> atmList=atmPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getdReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return atmList;
	}
	
	@RequestMapping(value="/getORGHostIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getORGHostIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<HostIT> hostPages=hostPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<HostIT> hostList=hostPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getoReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return hostList;
	}
	
	@RequestMapping(value="/getDESTHostIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDESTHostIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<HostIT> hostPages=hostPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<HostIT> hostList=hostPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getdReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return hostList;
	}
	
	@RequestMapping(value="/getORGNFSIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getORGNFSIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<NFSIT> nfsPages=nfsPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<NFSIT> nfsList=nfsPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getoReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return nfsList;
	}
	
	@RequestMapping(value="/getDESTNFSIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDESTNFSIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<NFSIT> nfsPages=nfsPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<NFSIT> nfsList=nfsPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getdReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return nfsList;
	}
	
	@RequestMapping(value="/getORGSwitchIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getORGSwitchIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<SwitchIT> switchPages=switchPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<SwitchIT> switchList=switchPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getoReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return switchList;
	}
	
	@RequestMapping(value="/getDESTSwitchIT/{pageNum}/{totalCountInPage}/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDESTSwitchIT(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		Page<SwitchIT> switchPages=switchPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<SwitchIT> switchList=switchPages.getContent().stream().filter(u -> u.getOriginicid().equals(org) 
				&&  u.getDesticid().equals(dest)
				&& (u.getdReconday().equals("0000") | u.getRecondate().equals(curRecDate))).collect(Collectors.toList());
		return switchList;
	}
}
