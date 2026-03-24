package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.RupayConsolidationAcqINT;
import com.netz.ReconTxns.Consolidate.RupayConsolidationIssINT;
import com.netz.ReconTxns.Model.RupayAllDisputesINT;
import com.netz.ReconTxns.Model.RupayCycleSettlementINT;
import com.netz.ReconTxns.Model.RupayFT01INT;
import com.netz.ReconTxns.Model.RupayFT02INT;
import com.netz.ReconTxns.Model.RupayFT03INT;
import com.netz.ReconTxns.Model.RupayFT83INT;
import com.netz.ReconTxns.Model.RupayFT84INT;
import com.netz.ReconTxns.Model.RupayFT85INT;
import com.netz.ReconTxns.Model.RupayFT86INT;
import com.netz.ReconTxns.Model.RupayFT87INT;
import com.netz.ReconTxns.Model.RupayFT88INT;
import com.netz.ReconTxns.Model.RupayFTFeeINT;
import com.netz.ReconTxns.Model.RupayFTHeaderINT;
import com.netz.ReconTxns.Model.RupayFTRawHeaderINT;
import com.netz.ReconTxns.Model.RupayFTRawTrailerINT;
import com.netz.ReconTxns.Model.RupayFTTrailerINT;
import com.netz.ReconTxns.Model.RupayPresentmentTableCCINT;
import com.netz.ReconTxns.Model.RupayPresentmentTableINT;
import com.netz.ReconTxns.Repository.DSRControlRepositoryINT;
import com.netz.ReconTxns.Repository.RUPAYITRepositoryINT;
import com.netz.ReconTxns.Repository.RupayAllDisputesRepositoryINT;
import com.netz.ReconTxns.Repository.RupayCycleSettlementRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT01RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT02RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT03RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT83RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT84RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT85RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT86RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT87RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT88RepositoryINT;
import com.netz.ReconTxns.Repository.RupayFTFeeRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFTHeaderRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFTRawHeaderRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFTRawTrailerRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFTTrailerRepositoryINT;
import com.netz.ReconTxns.Repository.RupayIssOvgShgRepository;
import com.netz.ReconTxns.Repository.RupayMRLRepository;
import com.netz.ReconTxns.Repository.RupayPresentmentTableRepositoryCCINT;
import com.netz.ReconTxns.Repository.RupayPresentmentTableRepositoryINT;
import com.netz.ReconTxns.Repository.RupayValidationReportRepositoryINT;
import com.netz.ReconTxns.Repository.SnoTableRepository;
import com.netz.ReconTxns.Repository.TipsSurchargeStatusReportRepository;



@RestController
@RequestMapping("/RupayINT")
public class RupayControllerINT 
{	
	@Autowired
	private RupayFT01RepositoryINT rp01Repo;
	
	@Autowired
	private RupayFT02RepositoryINT rp02Repo;
	
	@Autowired
	private RupayFT03RepositoryINT rp03Repo;
	
	@Autowired
	private RupayFT83RepositoryINT rp83Repo;
	
	@Autowired
	private RupayFT84RepositoryINT rp84Repo;
	
	@Autowired
	private RupayFT85RepositoryINT rp85Repo;
	
	@Autowired
	private RupayFT86RepositoryINT rp86Repo;
	
	@Autowired
	private RupayFT87RepositoryINT rp87Repo;
	
	@Autowired
	private RupayFT88RepositoryINT rp88Repo;
	
	@Autowired
	private RupayFTFeeRepositoryINT rpFeeRepo;
	
	
	@Autowired
	private RupayFTTrailerRepositoryINT rpTrailerRepo;
	
	@Autowired
	private RupayFTHeaderRepositoryINT rpHeaderRepo;
	
	@Autowired
	private RupayFTRawHeaderRepositoryINT rpRawHeaderRepo;
	
	@Autowired
	private RupayFTRawTrailerRepositoryINT rpRawTrailerRepo;
	
	
	@Autowired
	private RupayAllDisputesRepositoryINT rpAllDispRepo;
	
	@Autowired
	private RUPAYITRepositoryINT rupayitRepo;
	
	@Autowired
	private SnoTableRepository snoRepo;
	
	
	@Autowired
	private RupayValidationReportRepositoryINT rupayValidationRepo;
	
	@Autowired
	private RupayPresentmentTableRepositoryINT rupayPresentmentRepo;
	
	@Autowired
	private RupayMRLRepository rupayMrlRepo;
	
	@Autowired
	private RupayAllDisputesRepositoryINT rupayAlldispRepo;
	
	@Autowired
	private RupayCycleSettlementRepositoryINT rupayCycleRepo;
	
	@Autowired
	private TipsSurchargeStatusReportRepository tipsRepo;
	
	@Autowired
	private DSRControlRepositoryINT dsrRepo;
	
	@Autowired
	private RupayIssOvgShgRepository rupaydmsovgrepo;
	
	@Autowired
	private RupayPresentmentTableRepositoryCCINT rupayPresentmentccintRepo;
	
	
	@RequestMapping(value="/saveIssRupayPresentment",method=RequestMethod.POST)
	public void saveIssRupayPresentment(@RequestBody List<RupayPresentmentTableINT> list)
	{
		rupayPresentmentRepo.save(list);
	}
	

	@RequestMapping(value="/saveAllRp01",method=RequestMethod.POST)
	public void saveAllRp01(@RequestBody List<RupayFT01INT> list)
	{
		rp01Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp02",method=RequestMethod.POST)
	public void saveAllRp02(@RequestBody List<RupayFT02INT> list)
	{
		rp02Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp03",method=RequestMethod.POST)
	public void saveAllRp03(@RequestBody List<RupayFT03INT> list)
	{
		rp03Repo.save(list);
	}
	
	
	
	@RequestMapping(value="/saveAllRp83",method=RequestMethod.POST)
	public void saveAllRp83(@RequestBody List<RupayFT83INT> list)
	{
		rp83Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp84",method=RequestMethod.POST)
	public void saveAllRp84(@RequestBody List<RupayFT84INT> list)
	{
		rp84Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp85",method=RequestMethod.POST)
	public void saveAllRp85(@RequestBody List<RupayFT85INT> list)
	{
		rp85Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp86",method=RequestMethod.POST)
	public void saveAllRp86(@RequestBody List<RupayFT86INT> list)
	{
		rp86Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp87",method=RequestMethod.POST)
	public void saveAllRp87(@RequestBody List<RupayFT87INT> list)
	{
		rp87Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp88",method=RequestMethod.POST)
	public void saveAllRp88(@RequestBody List<RupayFT88INT> list)
	{
		rp88Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpFee",method=RequestMethod.POST)
	public void saveAllRpFee(@RequestBody List<RupayFTFeeINT> list)
	{
		rpFeeRepo.save(list);
	}
	
	
	@RequestMapping(value="/saveAllRpHeader",method=RequestMethod.POST)
	public void saveAllRpHeader(@RequestBody List<RupayFTHeaderINT> list)
	{
		rpHeaderRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpTrailer",method=RequestMethod.POST)
	public void saveAllRpTrailer(@RequestBody List<RupayFTTrailerINT> list)
	{
		rpTrailerRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpRawHeader",method=RequestMethod.POST)
	public void saveAllRpRawHeader(@RequestBody List<RupayFTRawHeaderINT> list)
	{
		rpRawHeaderRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpRawTrailer",method=RequestMethod.POST)
	public void saveAllRpRawTrailer(@RequestBody List<RupayFTRawTrailerINT> list)
	{
		rpRawTrailerRepo.save(list);
	}
	
	
		@RequestMapping(value="/saveAllRupayAllDisputes",method=RequestMethod.POST)
	public void saveAllRupayAllDisputes(@RequestBody List<RupayAllDisputesINT> list)
	{
		rpAllDispRepo.save(list);
	}

	@RequestMapping(value="/rupayAcqConsolidation/{curRecDate}/{fileDate}/{name}",method=RequestMethod.GET)
	public void rupayAcqConsolidation(@PathVariable String curRecDate,@PathVariable String fileDate,@PathVariable String name) throws Exception
	{
		RupayConsolidationAcqINT rca=new RupayConsolidationAcqINT();
		rca.convert(name,rp85Repo,curRecDate,fileDate,rupayitRepo);
		System.out.println("RUPAY ACQ CONSOLIDATED");
	}
	
	@RequestMapping(value="/rupayIssConsolidation/{curRecDate}/{fileDate}/{name}",method=RequestMethod.GET)
	public void rupayIssConsolidation(@PathVariable String curRecDate,@PathVariable String fileDate,@PathVariable String name) throws Exception
	{
		RupayConsolidationIssINT rca=new RupayConsolidationIssINT();
		rca.convert(name,rp86Repo,curRecDate,fileDate,rupayitRepo,snoRepo);
		System.out.println("RUPAY ISS CONSOLIDATED");
	}

	
	@RequestMapping(value="/saveRupayCycleSettlement",method=RequestMethod.POST)
	public void saveRupayCycleSettlement(@RequestBody RupayCycleSettlementINT list)
	{
		rupayCycleRepo.save(list);
	}
	// CC Rupay 
	
	@RequestMapping(value="/saveIssRupayPresentmentCCINT",method=RequestMethod.POST)
	public void saveIssRupayPresentmentCCint(@RequestBody List<RupayPresentmentTableCCINT> list)
	{
		rupayPresentmentccintRepo.save(list);
	}
	

	
	
}