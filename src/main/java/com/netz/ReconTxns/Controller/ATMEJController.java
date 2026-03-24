package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.ATMCLStatus;
import com.netz.ReconTxns.Model.ATMLastStan;
import com.netz.ReconTxns.Model.AtmActivityCount;
import com.netz.ReconTxns.Model.AtmCasIncr;
import com.netz.ReconTxns.Model.AtmCashStatus;
import com.netz.ReconTxns.Model.AtmEJData;
import com.netz.ReconTxns.Model.AtmNotesCount;
import com.netz.ReconTxns.Model.BNACashCount;
import com.netz.ReconTxns.Model.BNACashStat;
import com.netz.ReconTxns.Model.BNADenominationCount;
import com.netz.ReconTxns.Model.CashClearedCount;
import com.netz.ReconTxns.Model.CashLoadSummary;
import com.netz.ReconTxns.Model.EjCashLoad;
import com.netz.ReconTxns.Model.LastStanReport;
import com.netz.ReconTxns.Model.SwitchCashStatus;
import com.netz.ReconTxns.Model.SwitchMidPointAdj;
import com.netz.ReconTxns.Repository.ATMEJDataRepository;
import com.netz.ReconTxns.Repository.ATMLastStanRepository;
import com.netz.ReconTxns.Repository.ATMLoadStatRepo;
import com.netz.ReconTxns.Repository.AtmActivityCountRepository;
import com.netz.ReconTxns.Repository.AtmCasIncrRepository;
import com.netz.ReconTxns.Repository.AtmCashStatusRepository;
import com.netz.ReconTxns.Repository.AtmNotesCountRepository;
import com.netz.ReconTxns.Repository.BNACashCountRepository;
import com.netz.ReconTxns.Repository.BNACashStatRepository;
import com.netz.ReconTxns.Repository.BNADenominationCountRepository;
import com.netz.ReconTxns.Repository.CashClearedCountRepository;
import com.netz.ReconTxns.Repository.CashLoadSummaryRepository;
import com.netz.ReconTxns.Repository.EjCashLoadRepository;
import com.netz.ReconTxns.Repository.LastStanReportRepository;
import com.netz.ReconTxns.Repository.SwitchCashStatusRepository;
import com.netz.ReconTxns.Repository.SwitchMidPointAdjRepository;

@RestController
@RequestMapping("/ATMEJ")
public class ATMEJController 
{	
	@Autowired
	private ATMEJDataRepository atmEjRepo;
	
	@Autowired
	private CashLoadSummaryRepository cashloadRepo;
	
	@Autowired
	private EjCashLoadRepository ejCashloadRepo;
	
	@Autowired
	private AtmActivityCountRepository atmAcRepo;
	
	@Autowired
	private AtmCashStatusRepository atmCashStatusRepo;
	
	@Autowired
	private AtmNotesCountRepository atmNotesCountRepo;
	
	@Autowired
	private SwitchCashStatusRepository switchCashStatusRepo;
	
	@Autowired
	private CashClearedCountRepository cashClearedCountRepo;
	
	@Autowired
	private SwitchMidPointAdjRepository switchMidPointAdjRepo;
	
	@Autowired
	private AtmCasIncrRepository atmCasIncrRepo;
	
	@Autowired
	private ATMLoadStatRepo atmclStatRepo;
	
	@Autowired
	private BNACashCountRepository bnaCashCountRepo;
	
	@Autowired
	private BNADenominationCountRepository bnaDenoCountRepo;
	
	@Autowired
	private BNACashStatRepository bnaCashStatRepo;
	
	@Autowired
	private ATMLastStanRepository atmLastStanRepo;
	
	@Autowired
	private LastStanReportRepository lastStanRepo;
	
	
	@RequestMapping(value="/saveAllLastStanReport",method=RequestMethod.POST)
	public void saveAllLastStanReport(@RequestBody List<LastStanReport> list)
	{
		lastStanRepo.save(list);
	}
	
	@RequestMapping(value="/saveAtmclStatList",method=RequestMethod.POST)
	public void saveAtmclStatList(@RequestBody List<ATMCLStatus> list)
	{
		atmclStatRepo.save(list);
	}

	@RequestMapping(value="/saveAllAtmLastStanList",method=RequestMethod.POST)
	public void saveAtmLastStanList(@RequestBody List<ATMLastStan> list)
	{
		atmLastStanRepo.save(list);
	}
	
	@RequestMapping(value="/saveATMEJData",method=RequestMethod.POST)
	public void saveATMEJData(@RequestBody List<AtmEJData> list)
	{
		atmEjRepo.save(list);
	}
	
	@RequestMapping(value="/saveCashloadSummary",method=RequestMethod.POST)
	public void saveCashloadSummary(@RequestBody List<CashLoadSummary> list)
	{
		cashloadRepo.save(list);
	}
	
	@RequestMapping(value="/saveEjCashLoad",method=RequestMethod.POST)
	public void saveEjCashLoad(@RequestBody List<EjCashLoad> list)
	{
		ejCashloadRepo.save(list);
	}
	
	@RequestMapping(value="/saveAtmAc",method=RequestMethod.POST)
	public void saveAtmAc(@RequestBody List<AtmActivityCount> list)
	{
		atmAcRepo.save(list);
	}
	
	@RequestMapping(value="/saveOneAtmAc",method=RequestMethod.POST)
	public void saveOneAtmAc(@RequestBody AtmActivityCount list)
	{
		atmAcRepo.save(list);
	}
	
	@RequestMapping(value="/saveAtmCasIncr",method=RequestMethod.POST)
	public void saveOneAtmCasIncr(@RequestBody List<AtmCasIncr> list)
	{
		atmCasIncrRepo.save(list);
	}
	
	@RequestMapping(value="/getEjCashLoadList",method=RequestMethod.GET)
	public List<EjCashLoad> getEjCashLoadList()
	{
		return (List<EjCashLoad>) ejCashloadRepo.findAll();
	}
	
	
	@RequestMapping(value="/saveAtmCashStatus",method=RequestMethod.POST)
	public void saveAtmCashStatus(@RequestBody List<AtmCashStatus> list)
	{
		atmCashStatusRepo.save(list);
	}
	
	@RequestMapping(value="/saveAtmNotesCount",method=RequestMethod.POST)
	public void saveAtmNotesCount(@RequestBody List<AtmNotesCount> list)
	{
		atmNotesCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveSwitchCashStatus",method=RequestMethod.POST)
	public void saveSwtichCashStatus(@RequestBody List<SwitchCashStatus> list)
	{
		switchCashStatusRepo.save(list);
	}
	
	@RequestMapping(value="/saveCashClearedCount",method=RequestMethod.POST)
	public void saveCashClearedCount(@RequestBody List<CashClearedCount> list)
	{
		cashClearedCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveSwitchMidPointAdj",method=RequestMethod.POST)
	public void saveSwitchMidPointAdj(@RequestBody List<SwitchMidPointAdj> list)
	{
		switchMidPointAdjRepo.save(list);
	}
	
	
	@RequestMapping(value="/saveOneAtmCashStatus",method=RequestMethod.POST)
	public void saveOneAtmCashStatus(@RequestBody AtmCashStatus list)
	{
		atmCashStatusRepo.save(list);
	}
	
	@RequestMapping(value="/saveOneAtmNotesCount",method=RequestMethod.POST)
	public void saveOneAtmNotesCount(@RequestBody AtmNotesCount list)
	{
		atmNotesCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveOneSwitchCashStatus",method=RequestMethod.POST)
	public void saveOneSwitchCashStatus(@RequestBody SwitchCashStatus list)
	{
		switchCashStatusRepo.save(list);
	}
	
	@RequestMapping(value="/saveOneCashClearedCount",method=RequestMethod.POST)
	public void saveOneCashClearedCount(@RequestBody CashClearedCount list)
	{
		cashClearedCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveOneSwitchMidPointAdj",method=RequestMethod.POST)
	public void saveOneSwitchMidPointAdj(@RequestBody SwitchMidPointAdj list)
	{
		switchMidPointAdjRepo.save(list);
	}
	
	@RequestMapping(value="/getAllAtmCashStatus",method=RequestMethod.GET)
	public List<AtmCashStatus> getAllAtmCashStatus()
	{
		return (List<AtmCashStatus>) atmCashStatusRepo.listAllSorted();
	}
	
	@RequestMapping(value="/getAllAtmCashStatus/{dateVal}",method=RequestMethod.GET)
	public List<AtmCashStatus> getAllAtmCashStatus1(@PathVariable String dateVal)
	{
		String newVal=dateVal.substring(3,5)+"/"+dateVal.substring(0,2)+"/"+dateVal.substring(8,10);
		return (List<AtmCashStatus>) atmCashStatusRepo.listAllSortedUsingDate(newVal);
	}
	
	@RequestMapping(value="/getAllAtmNotesCount",method=RequestMethod.GET)
	public List<AtmNotesCount> getAllAtmNotesCount()
	{
		return (List<AtmNotesCount>) atmNotesCountRepo.listAllSorted();
	}
	
	@RequestMapping(value="/getAllSwitchCashStatus",method=RequestMethod.GET)
	public List<SwitchCashStatus> getAllSwitchCashStatus()
	{
		return (List<SwitchCashStatus>) switchCashStatusRepo.findAll();
	}
	
	@RequestMapping(value="/getAllCashClearedCount",method=RequestMethod.GET)
	public List<CashClearedCount> getAllCashClearedCount()
	{
		return (List<CashClearedCount>) cashClearedCountRepo.findAll();
	}
	
	@RequestMapping(value="/getAllSwitchMidPointAdj",method=RequestMethod.GET)
	public List<SwitchMidPointAdj> getAllSwitchMidPointAdj()
	{
		return (List<SwitchMidPointAdj>) switchMidPointAdjRepo.findAll();
	}

	@RequestMapping(value="/getOneCashClearedCount/{atmid}",method=RequestMethod.GET)
	public CashClearedCount getOneCashClearedCount(@PathVariable String atmid)
	{
		return cashClearedCountRepo.findOneWithAtmid(atmid);
	}
	
	@RequestMapping(value="/getAllAtmCasIncr",method=RequestMethod.GET)
	public List<AtmCasIncr> getAllAtmCasIncr()
	{
		return (List<AtmCasIncr>) atmCasIncrRepo.findAll();
	}
	
	@RequestMapping(value="/saveAllAtmNotesCount",method=RequestMethod.POST)
	public void saveAllAtmNotesCount(@RequestBody List<AtmNotesCount> list)
	{
		atmNotesCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllAtmCashStatus",method=RequestMethod.POST)
	public void saveAllAtmCashStatus(@RequestBody List<AtmCashStatus> list)
	{
		atmCashStatusRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllSwitchCashStatus",method=RequestMethod.POST)
	public void saveAllSwitchCashStatus(@RequestBody List<SwitchCashStatus> list)
	{
		switchCashStatusRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllCashClearedCount",method=RequestMethod.POST)
	public void saveAllCashClearedCount(@RequestBody List<CashClearedCount> list)
	{
		cashClearedCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllSwitchMidPointAdj",method=RequestMethod.POST)
	public void saveAllSwitchMidPointAdj(@RequestBody List<SwitchMidPointAdj> list)
	{
		switchMidPointAdjRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllBNADenominationCount",method=RequestMethod.POST)
	public void saveAllBNADenominationCount(@RequestBody List<BNADenominationCount> list)
	{
		bnaDenoCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllBNACashCount",method=RequestMethod.POST)
	public void saveAllBNACashCount(@RequestBody List<BNACashCount> list)
	{
		bnaCashCountRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllBNACashStat",method=RequestMethod.POST)
	public void saveAllBNACashStat(@RequestBody List<BNACashStat> list)
	{
		bnaCashStatRepo.save(list);
	}
}