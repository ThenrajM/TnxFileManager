package com.netz.ReconTxns.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.ATMIT;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.NFSIT;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Model.TempChildIT;
import com.netz.ReconTxns.Model.TempObjSend;
import com.netz.ReconTxns.Model.TempParentIT;
import com.netz.ReconTxns.Repository.ATMPageRepository;
import com.netz.ReconTxns.Repository.HOSTPageRepository;
import com.netz.ReconTxns.Repository.NFSPageRepository;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.SWITCHPageRepository;
import com.netz.ReconTxns.Repository.TempChildRepository;
import com.netz.ReconTxns.Repository.TempObjRepository;
import com.netz.ReconTxns.Repository.TempParentRepository;

@RestController
public class TempController 
{
	@Autowired
	private TempObjRepository TempObjRepo;
	
	@Autowired
	private TempParentRepository TempParentRepo;
	
	@Autowired
	private TempChildRepository TempChildRepo;
	
	@Autowired
	private ATMPageRepository atmPageRepo;
	
	@Autowired
	private HOSTPageRepository hostPageRepo;
	
	@Autowired
	private NFSPageRepository nfsPageRepo;
	
	@Autowired
	private SWITCHPageRepository switchPageRepo;
	
	@Autowired
	private SWITCHITRepository swRepo;
	

	@RequestMapping(value="/tempsave",method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveTemp(@RequestBody TempObjSend tos)
	{
		TempObjRepo.save(tos);
	}
	
	@RequestMapping(value="/tempfind/{entKey}",method = RequestMethod.GET, headers = "Accept=application/json")
	public TempObjSend findTemp(@PathVariable String entKey)
	{
		TempObjSend tos = TempObjRepo.findOne(entKey);
		return tos;
	}
	
	@RequestMapping(value="/tempChildGetAll",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<TempChildIT> tempChildGetAll()
	{
		return (List<TempChildIT>) TempChildRepo.findAll();
	}
	
	@RequestMapping(value="/tempParentGetAll",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<TempParentIT> tempParentGetAll()
	{
		return (List<TempParentIT>) TempParentRepo.findAll();
	}
	
	@RequestMapping(value="/getATMITCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getATMITCount()
	{
		return atmPageRepo.count();
	}
	
	@RequestMapping(value="/getHostITCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getHOSITCount()
	{
		return hostPageRepo.count();
	}
	
	@RequestMapping(value="/getNFSITCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getNFSITCount()
	{
		return nfsPageRepo.count();
	}
	
	@RequestMapping(value="/getSwitchITCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getSWITCHITCount()
	{
		return switchPageRepo.count();
	}
	
	@RequestMapping(value="/getSwitchITChannelCount/{org}/{dest}/{curRecDate}",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getSWITCHITChannelCount(@PathVariable String org,@PathVariable String dest,@PathVariable String curRecDate)
	{
		return swRepo.getORGCount(org, dest, curRecDate);
	}
	
	
	@RequestMapping(value="/getATMITPages/{pageNum}/{totalCountInPage}/{rDay}/{ent}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getATMITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay,@PathVariable String ent)
	{
		Page<ATMIT> atmPages=atmPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<ATMIT> atmList=atmPages.getContent().stream().filter(u -> (u.getoReconday().equals(rDay) | u.getoReconday().equals("0000")) 
				&& (Integer.parseInt(u.getRecondate())<=Integer.parseInt(rDay)) && u.getOriginicid().equals("A01") 
				&& u.getDesticid().equals(ent)).collect(Collectors.toList());
		return atmList;
	}

	@RequestMapping(value="/getHOSTITPages/{pageNum}/{totalCountInPage}/{rDay}/{ent}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getHOSTITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay,@PathVariable String ent)
	{
		Page<HostIT> hsotPages=hostPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<HostIT> hostList=hsotPages.getContent().stream().filter(u -> (u.getdReconday().equals(rDay) | u.getdReconday().equals("0000")) 
				&& (Integer.parseInt(u.getRecondate())<=Integer.parseInt(rDay)) && u.getDesticid().equals("H01") 
				&& u.getOriginicid().equals(ent)).collect(Collectors.toList());
		return hostList;
	}
	
	@RequestMapping(value="/getORGNFSITPages/{pageNum}/{totalCountInPage}/{rDay}/{ent}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getORGNFSITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay,@PathVariable String ent)
	{
		Page<NFSIT> nfsPages=nfsPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<NFSIT> nfsList=nfsPages.getContent().stream().filter(u -> (u.getoReconday().equals(rDay) | u.getoReconday().equals("0000")) 
				&& (Integer.parseInt(u.getRecondate())<=Integer.parseInt(rDay)) && u.getOriginicid().equals("NF1") 
				&& u.getDesticid().equals(ent)).collect(Collectors.toList());
		return nfsList;
	}
	
	@RequestMapping(value="/getDESTNFSITPages/{pageNum}/{totalCountInPage}/{rDay}/{ent}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDESTNFSITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay,@PathVariable String ent)
	{
		Page<NFSIT> nfsPages=nfsPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<NFSIT> nfsList=nfsPages.getContent().stream().filter(u -> (u.getdReconday().equals(rDay) | u.getdReconday().equals("0000")) 
				&& (Integer.parseInt(u.getRecondate())<=Integer.parseInt(rDay)) && u.getDesticid().equals("NF1") 
				&& u.getOriginicid().equals(ent)).collect(Collectors.toList());
		return nfsList;
	}
	
	@RequestMapping(value="/getORGSWITCHITPages/{pageNum}/{totalCountInPage}/{rDay}/{org}/{dest}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getORGSWITCHITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay,@PathVariable String org,@PathVariable String dest)
	{
		Page<SwitchIT> swPages=switchPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<SwitchIT> swList=swPages.getContent().stream().filter(u -> (u.getoReconday().equals(rDay) | u.getoReconday().equals("0000")) 
				&& ((Integer.parseInt(u.getRecondate())<=Integer.parseInt(rDay)) | (u.getRevisedDate().equals(rDay)|u.getoReconday().equals(rDay)))
				&& u.getOriginicid().equals(org) 
				&& u.getDesticid().equals(dest)).collect(Collectors.toList());
		return swList;
	}
	
	@RequestMapping(value="/getDESTSWITCHITPages/{pageNum}/{totalCountInPage}/{rDay}/{org}/{dest}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDESTSWITCHITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay,@PathVariable String org,@PathVariable String dest)
	{
		Page<SwitchIT> swPages=switchPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"entityId","txndate","txntime")));
		List<SwitchIT> swList=swPages.getContent().stream().filter(u -> (u.getdReconday().equals(rDay) | u.getdReconday().equals("0000")) 
				&& ((Integer.parseInt(u.getRecondate())<=Integer.parseInt(rDay)) |(u.getRevisedDate().equals(rDay)|u.getdReconday().equals(rDay)))
				&& u.getDesticid().equals(dest) 
				&& u.getOriginicid().equals(org)).collect(Collectors.toList());
		return swList;
	}
}