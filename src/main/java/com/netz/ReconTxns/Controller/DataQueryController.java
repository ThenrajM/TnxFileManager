package com.netz.ReconTxns.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.NFSIT;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Repository.EJITRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.NFSITRepository;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.VISAITRepository;

@RestController
public class DataQueryController 
{
	@Autowired
	private EJITRepository ejRepo;
	
	@Autowired
	private SWITCHITRepository swRepo;
	
	@Autowired
	private HOSTITRepository hostRepo;
	
	@Autowired
	private NFSITRepository nfsRepo;
	
	@Autowired
	private VISAITRepository visaRepo;

	@RequestMapping(value = "/getDataQuery1/EJIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery1(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate,@PathVariable String stan) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream().map(u->
			{
				u.setStan(u.getStan().substring(1,u.getStan().length()));
				u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
				return u;
			}
			).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream().map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					})
					.filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery2/EJIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery2(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery3/EJIT/{frmDate}/{network}/{succfail}/{termid}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery3(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String stan) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery4/EJIT/{frmDate}/{network}/{succfail}/{termid}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery4(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery5/EJIT/{frmDate}/{network}/{succfail}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery5(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate,@PathVariable String stan) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery6/EJIT/{frmDate}/{network}/{succfail}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery6(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery7/EJIT/{frmDate}/{network}/{succfail}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery7(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			    @PathVariable String stan) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery8/EJIT/{frmDate}/{network}/{succfail}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getDataQuery8(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail) 
	{
		List<EJIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<EJIT> list = ejRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<EJIT> list = ejRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<EJIT> list = ejRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	///=========================================SWITCHIT===============================================///
	@RequestMapping(value = "/getDataQuery1/SwitchIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery11(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate,@PathVariable String stan) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery2/SwitchIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery21(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery3/SwitchIT/{frmDate}/{network}/{succfail}/{termid}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery31(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String stan) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery4/SwitchIT/{frmDate}/{network}/{succfail}/{termid}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery41(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery5/SwitchIT/{frmDate}/{network}/{succfail}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery51(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate,@PathVariable String stan) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery6/SwitchIT/{frmDate}/{network}/{succfail}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery61(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery7/SwitchIT/{frmDate}/{network}/{succfail}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery71(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			    @PathVariable String stan) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery8/SwitchIT/{frmDate}/{network}/{succfail}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getDataQuery81(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail) 
	{
		List<SwitchIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<SwitchIT> list = swRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	@RequestMapping(value = "/getDataQuery1/NFSIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery12(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate,@PathVariable String stan) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery2/NFSIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery22(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery3/NFSIT/{frmDate}/{network}/{succfail}/{termid}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery32(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String stan) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery4/NFSIT/{frmDate}/{network}/{succfail}/{termid}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery42(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery5/NFSIT/{frmDate}/{network}/{succfail}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery52(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate,@PathVariable String stan) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery6/NFSIT/{frmDate}/{network}/{succfail}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery62(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery7/NFSIT/{frmDate}/{network}/{succfail}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery72(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			    @PathVariable String stan) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery8/NFSIT/{frmDate}/{network}/{succfail}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getDataQuery82(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail) 
	{
		List<NFSIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<NFSIT> list = nfsRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	@RequestMapping(value = "/getDataQuery1/HostIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery13(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate,@PathVariable String stan) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery2/HostIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery23(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery3/HostIT/{frmDate}/{network}/{succfail}/{termid}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery33(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String stan) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery4/HostIT/{frmDate}/{network}/{succfail}/{termid}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery43(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery5/HostIT/{frmDate}/{network}/{succfail}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery53(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate,@PathVariable String stan) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery6/HostIT/{frmDate}/{network}/{succfail}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery63(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery7/HostIT/{frmDate}/{network}/{succfail}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery73(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			    @PathVariable String stan) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery8/HostIT/{frmDate}/{network}/{succfail}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getDataQuery83(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail) 
	{
		List<HostIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<HostIT> list = hostRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<HostIT> list = hostRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<HostIT> list = hostRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery1/VISAIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery14(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate,@PathVariable String stan) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery1(termid, stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery2/VISAIT/{frmDate}/{network}/{succfail}/{termid}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery24(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String toDate) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery2(termid, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery3/VISAIT/{frmDate}/{network}/{succfail}/{termid}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery34(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid,@PathVariable String stan) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery3(termid, stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery4/VISAIT/{frmDate}/{network}/{succfail}/{termid}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery44(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String termid) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery4(termid, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery5/VISAIT/{frmDate}/{network}/{succfail}/{toDate}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery54(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate,@PathVariable String stan) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery5( stan, frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery6/VISAIT/{frmDate}/{network}/{succfail}/{toDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery64(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			@PathVariable String toDate) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery6(frmDate, toDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery7/VISAIT/{frmDate}/{network}/{succfail}/{stan}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery74(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail,
			    @PathVariable String stan) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery7( stan, frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
	
	@RequestMapping(value = "/getDataQuery8/VISAIT/{frmDate}/{network}/{succfail}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getDataQuery84(@PathVariable String frmDate,@PathVariable String network,@PathVariable String succfail) 
	{
		List<VISAIT> newlist=null;
		if(succfail.equals("ALL"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).collect(Collectors.toList());
			return list;
		}
		else if(succfail.equals("SUCCESS"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		else if(succfail.equals("FAILED"))
		{
			List<VISAIT> list = visaRepo.ejDataQuery8(frmDate);
			newlist = list.stream()
					.map(u->
					{
						u.setStan(u.getStan().substring(1,u.getStan().length()));
						u.setAmount(String.valueOf(Integer.parseInt(u.getAmount().substring(0,u.getAmount().length()-2))));
						return u;
					}).filter
				    (u -> !u.getRespCode().equals("0")
					    	  ).collect(Collectors.toList());
		}
		return newlist;
	}
}
