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

import com.netz.ReconTxns.Consolidate.SwitchConsolidate;
import com.netz.ReconTxns.Consolidate.SwitchConsolidateIss;
import com.netz.ReconTxns.Model.ATMITStatus;
import com.netz.ReconTxns.Model.AccountingEntries;
import com.netz.ReconTxns.Model.HostITStatus;
import com.netz.ReconTxns.Model.JournalByChannel;
import com.netz.ReconTxns.Model.NFSITStatus;
import com.netz.ReconTxns.Model.SwiTestTable;
import com.netz.ReconTxns.Model.SwitchITStatus;
import com.netz.ReconTxns.Model.TcTcrObject0;
import com.netz.ReconTxns.Model.TcTcrObject1;
import com.netz.ReconTxns.Model.VisaAcqFile;
import com.netz.ReconTxns.Repository.ATMITStatusPageRepository;
import com.netz.ReconTxns.Repository.AccountingEntriesRepository;
import com.netz.ReconTxns.Repository.HOSTITStatusPageRepository;
import com.netz.ReconTxns.Repository.JournalByChannelRepository;
import com.netz.ReconTxns.Repository.NFSITStatusPageRepository;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.SWITCHITStatusPageRepository;
import com.netz.ReconTxns.Repository.SwitchTestRepository;
import com.netz.ReconTxns.Repository.TcTcrObject0Repository;
import com.netz.ReconTxns.Repository.TcTcrObject1Repository;
import com.netz.ReconTxns.Repository.VisaAcqFileRepository;

@RestController
@RequestMapping("/recon")
public class MainController2 
{	
	@Autowired
	private JournalByChannelRepository journalChannelRepo;
	
	@Autowired
	private ATMITStatusPageRepository atmStatPageRepo;
	
	@Autowired
	private HOSTITStatusPageRepository hostStatPageRepo;
	
	@Autowired
	private NFSITStatusPageRepository nfsStatPageRepo;
	
	@Autowired
	private SWITCHITStatusPageRepository switchStatPageRepo;
	
	@Autowired
	private AccountingEntriesRepository accountingRepo;
	
	@Autowired
	private SwitchTestRepository swiTestRepo;

	@Autowired
	private TcTcrObject0Repository object0Repo;
	
	@Autowired
	private TcTcrObject1Repository object1Repo;

	@Autowired
	private VisaAcqFileRepository visaAcqRepo;
	
	@Autowired
	private SWITCHITRepository switRepo;
	
		
	@RequestMapping(value = "/getAllSwitchTxns", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwiTestTable> getAllSwitch()
	{
		return (List<SwiTestTable>) swiTestRepo.findAll();
	}
	
	@RequestMapping(value = "/saveJournal", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getJournalForChannelSave(@RequestBody List<JournalByChannel> jbc) throws Exception
	{
		journalChannelRepo.save(jbc);
	}
	
	@RequestMapping(value="/getATMITStatusPages/{pageNum}/{totalCountInPage}/{rDay}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMITStatus> getATMITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay)
	{
		Page<ATMITStatus> atmPages=atmStatPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"channel","od","reconStatus","updCount")));
		List<ATMITStatus> atmList=atmPages.getContent().stream().filter(u -> (!u.getTxnType().equals("E") && !u.getTxnType().equals("C"))  
				&& (u.getReconday().equals(rDay) | u.getReconday().equals("0000"))
				&& (Integer.parseInt(u.getReconDate())<=Integer.parseInt(rDay))).collect(Collectors.toList());
		return atmList;
	}
	
	@RequestMapping(value="/getHostITStatusPages/{pageNum}/{totalCountInPage}/{rDay}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostITStatus> getHostITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay)
	{
		Page<HostITStatus> hostPages=hostStatPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"channel","od","reconStatus","updCount")));
		List<HostITStatus> hostList=hostPages.getContent().stream().filter(u -> (!u.getTxnType().equals("E") && !u.getTxnType().equals("C"))  
				&& (u.getReconday().equals(rDay) | u.getReconday().equals("0000"))
				&& (Integer.parseInt(u.getReconDate())<=Integer.parseInt(rDay))).collect(Collectors.toList());
		return hostList;
	}
	
	@RequestMapping(value="/getSwitchITStatusPages/{pageNum}/{totalCountInPage}/{rDay}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchITStatus> getSwitchITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay)
	{
		Page<SwitchITStatus> switchPages=switchStatPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"channel","od","reconStatus","updCount")));
		List<SwitchITStatus> switchList=switchPages.getContent().stream().filter(u -> (!u.getTxnType().equals("E") && !u.getTxnType().equals("C"))  
				&& (u.getReconday().equals(rDay) | u.getReconday().equals("0000"))
				&& (Integer.parseInt(u.getReconDate())<=Integer.parseInt(rDay))).collect(Collectors.toList());
		return switchList;
	}
	
	@RequestMapping(value="/getNFSITStatusPages/{pageNum}/{totalCountInPage}/{rDay}",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSITStatus> getNFSITPages(@PathVariable int pageNum,@PathVariable int totalCountInPage,@PathVariable String rDay)
	{
		Page<NFSITStatus> nfsPages=nfsStatPageRepo.findAll(new PageRequest(pageNum,totalCountInPage,new Sort(Sort.Direction.ASC,"channel","od","reconStatus","updCount")));
		List<NFSITStatus> nfsList=nfsPages.getContent().stream().filter(u -> (!u.getTxnType().equals("E") && !u.getTxnType().equals("C"))  
				&& (u.getReconday().equals(rDay) | u.getReconday().equals("0000"))
				&& (Integer.parseInt(u.getReconDate())<=Integer.parseInt(rDay))).collect(Collectors.toList());
		return nfsList;
	}
	
	@RequestMapping(value="/getATMITStatusCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getATMITStatusCount()
	{
		return atmStatPageRepo.count();
	}
	
	@RequestMapping(value="/getHostITStatusCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getHOSITStatusCount()
	{
		return hostStatPageRepo.count();
	}

	@RequestMapping(value="/getNFSITStatusCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getNFSITStatusCount()
	{
		return nfsStatPageRepo.count();
	}
	
	@RequestMapping(value="/getSwitchITStatusCount",method = RequestMethod.GET, headers = "Accept=application/json")
	public long getSwitchITStatusCount()
	{
		return switchStatPageRepo.count();
	}
	
	@RequestMapping(value="/getAllAccountingEntries",method = RequestMethod.GET, headers = "Accept=application/json")
	public List<AccountingEntries> getAllAccoutingEntries()
	{
		return (List<AccountingEntries>) accountingRepo.findAll();
	}
	
	@RequestMapping(value = "/getAllEmvData", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<String> getAllEmvData()
	{
		return (List<String>) swiTestRepo.getAllEmv();
	}
	
	@RequestMapping(value = "/saveSwitchFile", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveSwitchFile(@RequestBody List<SwiTestTable> stt)
	{
		swiTestRepo.save(stt);
	}
	
	@RequestMapping(value = "/truncateDayEnd", method = RequestMethod.GET, headers = "Accept=application/json")
	public String truncateALL()
	{
		swiTestRepo.switestmc();
		swiTestRepo.visaIssFile();
		swiTestRepo.visaIssControlFile();
		swiTestRepo.visaIssControlFileTotals();
		swiTestRepo.visaAcqFile();
		swiTestRepo.mcAcqFile();
		swiTestRepo.mcIssFile();
		swiTestRepo.mcIssControlFile();
		return "DONE";
	}
	
	@RequestMapping(value = "/switchConsolidate/{name}/{inst}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void consolidatesSwitch(@PathVariable String name,@PathVariable String inst) throws Exception
	{
		SwitchConsolidate sc=new SwitchConsolidate();
		sc.convert(name,inst,swiTestRepo,switRepo);
		
		SwitchConsolidateIss sci=new SwitchConsolidateIss();
		sci.convert(name,inst,swiTestRepo,switRepo);
	}
	
	@RequestMapping(value = "/saveVisaAcqObject", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveObject0(@RequestBody VisaAcqFile obj)
	{
		visaAcqRepo.save(obj);
	}
	
	@RequestMapping(value = "/getAllObject0/{date}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<TcTcrObject0> getObject0(@PathVariable String date)
	{
		return object0Repo.getObj0(date);
	}
	
	@RequestMapping(value = "/getAllVisaAcq", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VisaAcqFile> getAllVisaAcq()
	{
		return (List<VisaAcqFile>) visaAcqRepo.findAll();
	}
	
	@RequestMapping(value = "/getAllObject1/{date}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<TcTcrObject1> getObject1(@PathVariable String date)
	{
		return object1Repo.getObj1(date);
	}
}
