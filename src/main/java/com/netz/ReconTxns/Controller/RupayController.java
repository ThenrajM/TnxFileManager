package com.netz.ReconTxns.Controller;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Consolidate.RupayConsolidationAcq;
import com.netz.ReconTxns.Consolidate.RupayConsolidationIss;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.RupayAllDisputes;
import com.netz.ReconTxns.Model.RupayBQRTallySheet;
import com.netz.ReconTxns.Model.RupayCycleSettlement;
import com.netz.ReconTxns.Model.RupayDMSTallySheet;
import com.netz.ReconTxns.Model.RupayFT01;
import com.netz.ReconTxns.Model.RupayFT02;
import com.netz.ReconTxns.Model.RupayFT03;
import com.netz.ReconTxns.Model.RupayFT04;
import com.netz.ReconTxns.Model.RupayFT81;
import com.netz.ReconTxns.Model.RupayFT82;
import com.netz.ReconTxns.Model.RupayFT83;
import com.netz.ReconTxns.Model.RupayFT84;
import com.netz.ReconTxns.Model.RupayFT85;
import com.netz.ReconTxns.Model.RupayFT86;
import com.netz.ReconTxns.Model.RupayFT87;
import com.netz.ReconTxns.Model.RupayFT88;
import com.netz.ReconTxns.Model.RupayFTAcqIDHeader;
import com.netz.ReconTxns.Model.RupayFTAcqIDTrailer;
import com.netz.ReconTxns.Model.RupayFTBINHeader;
import com.netz.ReconTxns.Model.RupayFTBINTrailer;
import com.netz.ReconTxns.Model.RupayFTEmv;
import com.netz.ReconTxns.Model.RupayFTFee;
import com.netz.ReconTxns.Model.RupayFTHeader;
import com.netz.ReconTxns.Model.RupayFTRawHeader;
import com.netz.ReconTxns.Model.RupayFTRawTrailer;
import com.netz.ReconTxns.Model.RupayFTTrailer;
import com.netz.ReconTxns.Model.RupayIssOvgShg;
import com.netz.ReconTxns.Model.RupayMRL;
import com.netz.ReconTxns.Model.RupayNCMC;
import com.netz.ReconTxns.Model.RupayPresentmentTable;
import com.netz.ReconTxns.Model.TSStatusReport;
import com.netz.ReconTxns.Model.rupayovgstg;
import com.netz.ReconTxns.Repository.DSRControlRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.RUPAYITRepository;
import com.netz.ReconTxns.Repository.RUPAYNCMCRepository;
import com.netz.ReconTxns.Repository.RupayAllDisputesRepository;
import com.netz.ReconTxns.Repository.RupayBQRTallySheetRepository;
import com.netz.ReconTxns.Repository.RupayCycleSettlementRepository;
import com.netz.ReconTxns.Repository.RupayDMSTallySheetRepository;
import com.netz.ReconTxns.Repository.RupayFT01Repository;
import com.netz.ReconTxns.Repository.RupayFT02Repository;
import com.netz.ReconTxns.Repository.RupayFT03Repository;
import com.netz.ReconTxns.Repository.RupayFT04Repository;
import com.netz.ReconTxns.Repository.RupayFT81Repository;
import com.netz.ReconTxns.Repository.RupayFT82Repository;
import com.netz.ReconTxns.Repository.RupayFT83Repository;
import com.netz.ReconTxns.Repository.RupayFT84Repository;
import com.netz.ReconTxns.Repository.RupayFT85Repository;
import com.netz.ReconTxns.Repository.RupayFT86Repository;
import com.netz.ReconTxns.Repository.RupayFT87Repository;
import com.netz.ReconTxns.Repository.RupayFT88Repository;
import com.netz.ReconTxns.Repository.RupayFTAcqIDHeaderRepository;
import com.netz.ReconTxns.Repository.RupayFTAcqIDTrailerRepository;
import com.netz.ReconTxns.Repository.RupayFTBINHeaderRepository;
import com.netz.ReconTxns.Repository.RupayFTBINTrailerRepository;
import com.netz.ReconTxns.Repository.RupayFTEmvRepository;
import com.netz.ReconTxns.Repository.RupayFTFeeRepository;
import com.netz.ReconTxns.Repository.RupayFTHeaderRepository;
import com.netz.ReconTxns.Repository.RupayFTRawHeaderRepository;
import com.netz.ReconTxns.Repository.RupayFTRawTrailerRepository;
import com.netz.ReconTxns.Repository.RupayFTTrailerRepository;
import com.netz.ReconTxns.Repository.RupayIssOvgShgRepository;
import com.netz.ReconTxns.Repository.RupayMRLRepository;
import com.netz.ReconTxns.Repository.RupayPresentmentTableRepository;
import com.netz.ReconTxns.Repository.RupayTallySheetReportRepository;
import com.netz.ReconTxns.Repository.RupayValidationReportRepository;
import com.netz.ReconTxns.Repository.SnoTableRepository;
import com.netz.ReconTxns.Repository.TipsSurchargeStatusReportRepository;

@RestController
@RequestMapping("/recon")
public class RupayController 
{	
	@Autowired
	private RupayFT01Repository rp01Repo;
	
	@Autowired
	private RupayFT02Repository rp02Repo;
	
	@Autowired
	private RupayFT03Repository rp03Repo;
	
	@Autowired
	private RupayFT04Repository rp04Repo;
	
	@Autowired
	private RupayFT81Repository rp81Repo;
	
	@Autowired
	private RupayFT82Repository rp82Repo;
	
	@Autowired
	private RupayFT83Repository rp83Repo;
	
	@Autowired
	private RupayFT84Repository rp84Repo;
	
	@Autowired
	private RupayFT85Repository rp85Repo;
	
	@Autowired
	private RupayFT86Repository rp86Repo;
	
	@Autowired
	private RupayFT87Repository rp87Repo;
	
	@Autowired
	private RupayFT88Repository rp88Repo;
	
	@Autowired
	private RupayFTFeeRepository rpFeeRepo;
	
	@Autowired
	private RupayFTEmvRepository rpEmvRepo;
	
	@Autowired
	private RupayFTTrailerRepository rpTrailerRepo;
	
	@Autowired
	private RupayFTHeaderRepository rpHeaderRepo;
	
	@Autowired
	private RupayFTRawHeaderRepository rpRawHeaderRepo;
	
	@Autowired
	private RupayFTRawTrailerRepository rpRawTrailerRepo;
	
	@Autowired
	private RupayFTBINHeaderRepository rpBINHeaderRepo;
	
	@Autowired
	private RupayFTBINTrailerRepository rpBINTrailerRepo;
	
	@Autowired
	private RupayFTAcqIDHeaderRepository rpAcqIDHeaderRepo;
	
	@Autowired
	private RupayFTAcqIDTrailerRepository rpAcqIDTrailerRepo;
	
	@Autowired
	private RupayAllDisputesRepository rpAllDispRepo;
	
	@Autowired
	private RUPAYITRepository rupayitRepo;
	
	@Autowired
	private HOSTITRepository hostitRepo;
	
	@Autowired
	private SnoTableRepository snoRepo;
	
	@Autowired
	private RupayTallySheetReportRepository rupayTallyRepo;
	
	@Autowired
	private RupayBQRTallySheetRepository rupayBQRTallyRepo;
	
	@Autowired
	private RupayDMSTallySheetRepository rupayDMSTallyRepo;
	
	@Autowired
	private RupayValidationReportRepository rupayValidationRepo;
	
	@Autowired
	private RupayPresentmentTableRepository rupayPresentmentRepo;
	
	@Autowired
	private RupayMRLRepository rupayMrlRepo;
	
	@Autowired
	private RupayAllDisputesRepository rupayAlldispRepo;
	
	@Autowired
	private RupayCycleSettlementRepository rupayCycleRepo;
	
	@Autowired
	private TipsSurchargeStatusReportRepository tipsRepo;
	
	@Autowired
	private DSRControlRepository dsrRepo;
	
	@Autowired
	private RupayIssOvgShgRepository rupaydmsovgrepo;
	
	@Autowired
	private RUPAYNCMCRepository rupayNCMCRepo;
	
	
	@RequestMapping(value = "/getOverageFullTable",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getOverageFullTable()
	{
		return (List<RupayIssOvgShg>) rupaydmsovgrepo.findAll();
	}
	
	@RequestMapping(value="/saveIssRupayPresentment",method=RequestMethod.POST)
	public void saveIssRupayPresentment(@RequestBody List<RupayPresentmentTable> list)
	{
		rupayPresentmentRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRupayMRL",method=RequestMethod.POST)
	public void saveAllRupayMRL(@RequestBody List<RupayMRL> list)
	{
		rupayMrlRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp01",method=RequestMethod.POST)
	public void saveAllRp01(@RequestBody List<RupayFT01> list)
	{
		rp01Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp02",method=RequestMethod.POST)
	public void saveAllRp02(@RequestBody List<RupayFT02> list)
	{
		rp02Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp03",method=RequestMethod.POST)
	public void saveAllRp03(@RequestBody List<RupayFT03> list)
	{
		rp03Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp04",method=RequestMethod.POST)
	public void saveAllRp04(@RequestBody List<RupayFT04> list)
	{
		rp04Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp81",method=RequestMethod.POST)
	public void saveAllRp81(@RequestBody List<RupayFT81> list)
	{
		rp81Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp82",method=RequestMethod.POST)
	public void saveAllRp82(@RequestBody List<RupayFT82> list)
	{
		rp82Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp83",method=RequestMethod.POST)
	public void saveAllRp83(@RequestBody List<RupayFT83> list)
	{
		rp83Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp84",method=RequestMethod.POST)
	public void saveAllRp84(@RequestBody List<RupayFT84> list)
	{
		rp84Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp85",method=RequestMethod.POST)
	public void saveAllRp85(@RequestBody List<RupayFT85> list)
	{
		rp85Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp86",method=RequestMethod.POST)
	public void saveAllRp86(@RequestBody List<RupayFT86> list)
	{
		rp86Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp87",method=RequestMethod.POST)
	public void saveAllRp87(@RequestBody List<RupayFT87> list)
	{
		rp87Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRp88",method=RequestMethod.POST)
	public void saveAllRp88(@RequestBody List<RupayFT88> list)
	{
		rp88Repo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpFee",method=RequestMethod.POST)
	public void saveAllRpFee(@RequestBody List<RupayFTFee> list)
	{
		rpFeeRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpEmv",method=RequestMethod.POST)
	public void saveAllRpEmv(@RequestBody List<RupayFTEmv> list)
	{
		rpEmvRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpHeader",method=RequestMethod.POST)
	public void saveAllRpHeader(@RequestBody List<RupayFTHeader> list)
	{
		rpHeaderRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpTrailer",method=RequestMethod.POST)
	public void saveAllRpTrailer(@RequestBody List<RupayFTTrailer> list)
	{
		rpTrailerRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpRawHeader",method=RequestMethod.POST)
	public void saveAllRpRawHeader(@RequestBody List<RupayFTRawHeader> list)
	{
		rpRawHeaderRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpRawTrailer",method=RequestMethod.POST)
	public void saveAllRpRawTrailer(@RequestBody List<RupayFTRawTrailer> list)
	{
		rpRawTrailerRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpBINHeader",method=RequestMethod.POST)
	public void saveAllRpBINHeader(@RequestBody List<RupayFTBINHeader> list)
	{
		rpBINHeaderRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpBINTrailer",method=RequestMethod.POST)
	public void saveAllRpBINTrailer(@RequestBody List<RupayFTBINTrailer> list)
	{
		rpBINTrailerRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpAcqIDHeader",method=RequestMethod.POST)
	public void saveAllRpAcqIDHeader(@RequestBody List<RupayFTAcqIDHeader> list)
	{
		rpAcqIDHeaderRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRpAcqIDTrailer",method=RequestMethod.POST)
	public void saveAllRpAcqIDTrailer(@RequestBody List<RupayFTAcqIDTrailer> list)
	{
		rpAcqIDTrailerRepo.save(list);
	}
	
	@RequestMapping(value="/saveAllRupayAllDisputes",method=RequestMethod.POST)
	public void saveAllRupayAllDisputes(@RequestBody List<RupayAllDisputes> list)
	{
		rpAllDispRepo.save(list);
	}
	
	@RequestMapping(value = "/rupayNCMCdatasave",method = RequestMethod.POST,headers = "Accept=application/json")
	public void rupayNCMCdatasave(@RequestBody List<RupayNCMC> ncmclist) throws Exception
	{
		rupayNCMCRepo.save(ncmclist);
	}
	
	@RequestMapping(value="/rupayAcqConsolidation/{curRecDate}/{fileDate}/{name}",method=RequestMethod.GET)
	public void rupayAcqConsolidation(@PathVariable String curRecDate,@PathVariable String fileDate,@PathVariable String name) throws Exception
	{
		RupayConsolidationAcq rca=new RupayConsolidationAcq();
		rca.convert(name,rp85Repo,curRecDate,fileDate,rupayitRepo);
		System.out.println("RUPAY ACQ CONSOLIDATED");
	}
	
	@RequestMapping(value="/rupayIssConsolidation/{curRecDate}/{fileDate}/{name}",method=RequestMethod.GET)
	public void rupayIssConsolidation(@PathVariable String curRecDate,@PathVariable String fileDate,@PathVariable String name) throws Exception
	{
		RupayConsolidationIss rca=new RupayConsolidationIss();
		rca.convert(name,rp86Repo,curRecDate,fileDate,rupayitRepo,snoRepo);
		System.out.println("RUPAY ISS CONSOLIDATED");
	}
	
	@RequestMapping(value = "/getRupayBinWiseSummary/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRupayBinWiseSummary(@PathVariable String fileDate)
	{
		return rupayValidationRepo.getRupayBinWiseSummary(fileDate);	
	}
	
	@RequestMapping(value = "/getRupayTxnStageWiseSummary/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRupayTxnStageWiseSummary(@PathVariable String fileDate)
	{
		return rupayValidationRepo.getTransactionStageWise(fileDate);	
	}
	
	@RequestMapping(value = "/getRupayTxnChannelWiseSummary/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRupayTxnChannelWiseSummary(@PathVariable String fileDate)
	{
		return rupayValidationRepo.getTransactionChannelWise(fileDate);	
	}
	
	
	@RequestMapping(value = "/getRupayBinWiseSummaryACQ/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRupayBinWiseSummaryACQ(@PathVariable String fileDate)
	{
		return rupayValidationRepo.getRupayBinWiseSummaryACQ(fileDate);	
	}
	
	@RequestMapping(value = "/getRupayTxnStageWiseSummaryACQ/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRupayTxnStageWiseSummaryACQ(@PathVariable String fileDate)
	{
		return rupayValidationRepo.getTransactionStageWiseACQ(fileDate);	
	}
	
	@RequestMapping(value = "/getRupayTxnChannelWiseSummaryACQ/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRupayTxnChannelWiseSummaryACQ(@PathVariable String fileDate)
	{
		return rupayValidationRepo.getTransactionChannelWiseACQ(fileDate);	
	}
	
	@RequestMapping(value = "/getRupayTallySheetReport/{fileDate}/{toDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<rupayovgstg> getRupayTallySheetReport(@PathVariable String fileDate,@PathVariable String toDate)
	{
		return rupayTallyRepo.getTallySheetReport(fileDate,toDate);	
	}
	
	@RequestMapping(value = "/getRupaySMSTallySheetReport/{fileDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public rupayovgstg getRupaySMSTallySheetReport(@PathVariable String fileDate)
	{
		if(rupayTallyRepo.getSMSTallySheetReport(fileDate)==null)
		{
			rupayovgstg ros=new rupayovgstg();
			ros.setReportdate("EMPTY");
			return ros;
		}
		else
		{
			return rupayTallyRepo.getSMSTallySheetReport(fileDate);
		}
			
	}
	
	@RequestMapping(value = "/saveRupaySMSTallyUpdate",method = RequestMethod.POST,headers = "Accept=application/json")
	public rupayovgstg saveRupaySMSTallyUpdate(@RequestBody rupayovgstg curros)
	{
		return rupayTallyRepo.save(curros);
	}
	
	@RequestMapping(value = "/saveRupayDMSTallyUpdate",method = RequestMethod.POST,headers = "Accept=application/json")
	public void saveRupayDMSTallyUpdate(@RequestBody RupayDMSTallySheet curros)
	{
		rupayDMSTallyRepo.save(curros);
	}
	
	@RequestMapping(value = "/getRupayDMSTallySheetReport/{fileDate}/{nextdate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayDMSTallySheet> getRupayDMSTallySheetReport(@PathVariable String fileDate,@PathVariable String nextdate)
	{
		return rupayDMSTallyRepo.getTallySheetReport(fileDate,nextdate);	
	}
	
	@RequestMapping(value = "/getRupayBQRTallySheetReport/{fileDate}/{nextdate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayBQRTallySheet> getRupayBQRTallySheetReport(@PathVariable String fileDate,@PathVariable String nextdate)
	{
		return rupayBQRTallyRepo.getTallySheetReport(fileDate,nextdate);	
	}
	
	@RequestMapping(value = "/updateRupayDMS1/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRupayDMS1(@PathVariable String curRecDate)
	{
		rupayitRepo.updateRupayDMS1(curRecDate);	
	}
	
	@RequestMapping(value = "/updateRupayDMS2/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRupayDMS2(@PathVariable String curRecDateNC)
	{
		rupayPresentmentRepo.updateRupayDMS2(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateRupayDMS3/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRupayDMS3(@PathVariable String curRecDateNC)
	{
		rupayPresentmentRepo.updateRupayDMS3(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateRupayDMS4/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRupayDMS4(@PathVariable String curRecDate)
	{
		hostitRepo.updateRupayDMS4(curRecDate);	
	}
	
	@RequestMapping(value = "/updateRupayDMS5/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRupayDMS5(@PathVariable String curRecDateNC)
	{
		rupayPresentmentRepo.updateRupayDMS5(curRecDateNC);	
	}
	
	
	@RequestMapping(value = "/getPresentmentCount/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getPresentmentCount(@PathVariable String curRecDateNC)
	{
		return rupayPresentmentRepo.getPresentmentCount(curRecDateNC);	
	}
	@RequestMapping(value = "/getPresentmentAmount/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getPresentmentAmount(@PathVariable String curRecDateNC)
	{
		return rupayPresentmentRepo.getPresentmentAmount(curRecDateNC);	
	}
	
	
	@RequestMapping(value = "/dmsTxnGreaterThanPrsAmt/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void getPrsTxnAmtVal(@PathVariable String curRecDateNC)
	{
		DecimalFormat formatter=new DecimalFormat("0.00");
		Double setAmt=0.0;
		Double txnAmt=0.0;
		
		if(rupayPresentmentRepo.getTxnGSetAmtVal1(curRecDateNC)==null)
		{
			txnAmt=0.0;
		}
		else
		{
			txnAmt=rupayPresentmentRepo.getTxnGSetAmtVal1(curRecDateNC);
		}
		
		if(rupayPresentmentRepo.getTxnGSetAmtVal2(curRecDateNC)==null)
		{
			setAmt=0.0;
		}
		else
		{
			setAmt=rupayPresentmentRepo.getTxnGSetAmtVal2(curRecDateNC);
		}
		
		if(txnAmt>setAmt)
		{
			RupayDMSTallySheet dms=rupayDMSTallyRepo.getRUPAYDMSTALLYREPORT(curRecDateNC);
			dms.setTxngreaterthanpresentcount("1");
			dms.setTxngreaterthanpresentamount(formatter.format(txnAmt-setAmt));
			rupayDMSTallyRepo.save(dms);
		}
		else
		{
			System.out.println("0");
		}
	}
	
	@RequestMapping(value = "/dmsPrsGreaterThanTxnAmt/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void dmsPrsGreaterThanTxnAmt(@PathVariable String curRecDateNC)
	{
		DecimalFormat formatter=new DecimalFormat("0.00");
		Double setAmt=0.0;
		Double txnAmt=0.0;
		
		if(rupayPresentmentRepo.getSetGTxnAmtVal1(curRecDateNC)==null)
		{
			txnAmt=0.0;
		}
		else
		{
			txnAmt=rupayPresentmentRepo.getSetGTxnAmtVal1(curRecDateNC);
		}
		
		if(rupayPresentmentRepo.getSetGTxnAmtVal2(curRecDateNC)==null)
		{
			setAmt=0.0;
		}
		else
		{
			setAmt=rupayPresentmentRepo.getSetGTxnAmtVal2(curRecDateNC);
		}
		
		if(setAmt>txnAmt)
		{
			RupayDMSTallySheet dms=rupayDMSTallyRepo.getRUPAYDMSTALLYREPORT(curRecDateNC);
			dms.setPresentgreaterthantxncount("1");
			dms.setPresentgreaterthantxnamount(formatter.format(setAmt-txnAmt));
			rupayDMSTallyRepo.save(dms);
		}
		else
		{
			System.out.println("0");
		}
	}
	
	@RequestMapping(value = "/getDMSClosingBalance/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public HostIT getDMSClosingBalance(@PathVariable("curRecDate") String curRecDate)
	{
		return hostitRepo.getDMSClosingBalance(curRecDate);
	}
	
	@RequestMapping(value = "/generateDMSOverageShortage",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateDMSOverageShortage()
	{
		DayOfYear doy=new DayOfYear();
		DecimalFormat formatter=new DecimalFormat("0.00");
		
		//rupayDMSTallyRepo.HOSTTOHOSTupdateDMS();
		System.out.println("DMS HOST TO HOST DONE");
		List<RupayDMSTallySheet> dmsTally=rupayDMSTallyRepo.getDMSUNRECONDATES();
		List<RupayIssOvgShg> ovgshglist=new ArrayList<RupayIssOvgShg>();
		
		for(int i=0;i<dmsTally.size();i++)
		{
			RupayDMSTallySheet dms=dmsTally.get(i);
			String curRecDateNC=dms.getReportdate();
			
			//rupayDMSTallyRepo.SETOFDMSQ1(dms.getReportdate());
			//rupayDMSTallyRepo.SETOFDMSQ2(dms.getReportdate());
			System.out.println("SET QUERIES DONE"+dms.getReportdate());
			List<HostIT> hostlist=hostitRepo.GETOVERAGEQUERY(doy.dateFirstWS(dms.getReportdate()));
			for(int j=0;j<hostlist.size();j++)
			{
				HostIT host=hostlist.get(j);
				
				RupayIssOvgShg rupayovgshg=new RupayIssOvgShg();
				rupayovgshg.setRecondate(curRecDateNC.replaceAll("\\-","\\/"));
				rupayovgshg.setTranid(host.getCbsTranId());
				
				rupayovgshg.setTxndate(host.getTxndate());
				rupayovgshg.setTxntime(host.getTxntime());
				rupayovgshg.setTxnamt(formatter.format(Integer.parseInt(host.getAmount())*0.01));
				rupayovgshg.setSetamt(formatter.format(Integer.parseInt(host.getAmount())*0.01));
				rupayovgshg.setCardnum(host.getCardNum().trim());
				rupayovgshg.setDebitacc(host.getCreditAcc());
				rupayovgshg.setCreditacc(host.getDebitAcc());
		
				rupayovgshg.setRrn(host.getRrn().substring(1,host.getRrn().length()));
				rupayovgshg.setStan(host.getRrn().substring(7,12));
				
				rupayovgshg.setResponsecode("00");
				
				if(rupayovgshg.getResponsecode().trim().equals("00"))
				{
					rupayovgshg.setActioncode("A");
				}
				else
				{
					rupayovgshg.setActioncode("D");
				}
				
				rupayovgshg.setOvgshgamt(formatter.format(Integer.parseInt(host.getAmount())*0.01));
				rupayovgshg.setOvgshg("OVERAGE");
				rupayovgshg.setActiontaken("PENDING");
				rupayovgshg.setActiondate("NA");
				rupayovgshg.setRemarks(LocalDateTime.now().toString());
				rupayovgshg.setBywhom("root");
				rupayovgshg.setTxntype("DMS");

				String recondate2=curRecDateNC.substring(6,10)+curRecDateNC.substring(3,5)+curRecDateNC.substring(0,2);
				rupayovgshg.setRecondate2(recondate2);
				ovgshglist.add(rupayovgshg);
			}
			
			if(Double.parseDouble(dms.getSmsindmsamount())>0 
					& 
			   Double.parseDouble(dms.getSmsindmsamount())>Double.parseDouble(dms.getCustrecovery()))
			{
				System.out.println("SHORTAGE DATE"+dms.getReportdate());
				List<HostIT> hostlist1=hostitRepo.GETSHORTAGEQUERY(doy.dateFirstWS(dms.getReportdate()));
				for(int j=0;j<hostlist1.size();j++)
				{
					HostIT host=hostlist1.get(j);
					
					RupayIssOvgShg rupayovgshg=new RupayIssOvgShg();
					rupayovgshg.setRecondate(curRecDateNC.replaceAll("\\-","\\/"));
					rupayovgshg.setTranid(host.getCbsTranId());
					
					rupayovgshg.setTxndate(host.getTxndate());
					rupayovgshg.setTxntime(host.getTxntime());
					rupayovgshg.setTxnamt(formatter.format(Integer.parseInt(host.getAmount())*0.01));
					rupayovgshg.setSetamt(formatter.format(Integer.parseInt(host.getAmount())*0.01));
					rupayovgshg.setCardnum(host.getCardNum().trim());
					rupayovgshg.setDebitacc(host.getCreditAcc());
					rupayovgshg.setCreditacc(host.getDebitAcc());
			
					rupayovgshg.setRrn(host.getRrn().substring(1,host.getRrn().length()));
					rupayovgshg.setStan(host.getRrn().substring(7,12));
					
					rupayovgshg.setResponsecode("00");
					
					if(rupayovgshg.getResponsecode().trim().equals("00"))
					{
						rupayovgshg.setActioncode("A");
					}
					else
					{
						rupayovgshg.setActioncode("D");
					}
					
					rupayovgshg.setOvgshgamt(formatter.format(Integer.parseInt(host.getAmount())*0.01));
					rupayovgshg.setOvgshg("SHORTAGE");
					rupayovgshg.setActiontaken("PENDING");
					rupayovgshg.setActiondate("NA");
					rupayovgshg.setRemarks("SMSINDMS");
					rupayovgshg.setBywhom("root");
					rupayovgshg.setTxntype("DMS");

					String recondate2=curRecDateNC.substring(6,10)+curRecDateNC.substring(3,5)+curRecDateNC.substring(0,2);
					rupayovgshg.setRecondate2(recondate2);
					ovgshglist.add(rupayovgshg);
				}
			}
			
			
		}
		System.out.println("DONE");
		rupaydmsovgrepo.save(ovgshglist);
	}
	
	
	@RequestMapping(value = "/getRPHOSTCountDR/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRPHOSTCountDR(@PathVariable String curRecDateNC)
	{
		return hostitRepo.getRPHOSTCountDR(curRecDateNC);	
	}
	@RequestMapping(value = "/getRPHOSTAmountDR/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getRPHOSTAmountDR(@PathVariable String curRecDateNC)
	{
		return hostitRepo.getRPHOSTAmountDR(curRecDateNC);	
	}
	@RequestMapping(value = "/getRPHOSTCountRR/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRPHOSTCountRR(@PathVariable String curRecDateNC)
	{
		return hostitRepo.getRPHOSTCountRR(curRecDateNC);	
	}
	@RequestMapping(value = "/getRPHOSTAmountRR/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getRPHOSTAmountRR(@PathVariable String curRecDateNC)
	{
		return hostitRepo.getRPHOSTAmountRR(curRecDateNC);	
	}
	
	@RequestMapping(value = "/smsindmscount/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer smsindmscount(@PathVariable String curRecDateNC)
	{
		return rupayitRepo.smsindmscount(curRecDateNC);	
	}
	
	@RequestMapping(value = "/smsindmsamount/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String smsindmsamount(@PathVariable String curRecDateNC)
	{
		if(rupayitRepo.smsindmsamount(curRecDateNC)==null)
		{
			return "0";
		}
		else
		{
			return rupayitRepo.smsindmsamount(curRecDateNC);
		}	
	}
	
	
	@RequestMapping(value = "/smsindmscountDMSTALLY/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer smsindmscountDMSTALLY(@PathVariable String curRecDateNC)
	{
		if(rupayitRepo.smsindmscount(curRecDateNC)==null)
		{
			return 0;
		}
		else
		{
			return rupayitRepo.smsindmscountDMSTALLY(curRecDateNC);
		}
	}
	
	@RequestMapping(value = "/smsindmsamountDMSTALLY/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String smsindmsamountDMSTALLY(@PathVariable String curRecDateNC)
	{
		System.out.println(rupayitRepo.smsindmsamountDMSTALLY(curRecDateNC));
		if(rupayitRepo.smsindmsamount(curRecDateNC)==null 
				|| rupayitRepo.smsindmsamount(curRecDateNC).equals("")
					|| rupayitRepo.smsindmsamount(curRecDateNC).equals("null"))
		{
			return "0";
		}
		else
		{
			return rupayitRepo.smsindmsamountDMSTALLY(curRecDateNC);
		}	
	}
	
	@RequestMapping(value = "/dmsinsmscount/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer dmsinsmscount(@PathVariable String curRecDateNC)
	{
		return rupayitRepo.dmsinsmscount(curRecDateNC);	
	}
	
	@RequestMapping(value = "/dmsinsmsamount/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer dmsinsmsamount(@PathVariable String curRecDateNC)
	{
		return rupayitRepo.dmsinsmsamount(curRecDateNC);	
	}
	
	
	@RequestMapping(value = "/getRUPAYDMSTALLYREPORT/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public RupayDMSTallySheet getRUPAYDMSTALLYREPORT(@PathVariable String curRecDateNC)
	{
		return rupayDMSTallyRepo.getRUPAYDMSTALLYREPORT(curRecDateNC);	
	}
	
	@RequestMapping(value = "/deleteDMSTally0/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void deleteDMSTally0(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.deleteDMSTally0(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally1/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally1(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally1(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally2/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally2(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally2(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally3/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally3(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally3(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally4/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally4(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally4(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally5/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally5(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally5(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally6/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally6(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally6(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally7/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally7(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally7(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally8/{curRecDateNC}/{txndate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally8(@PathVariable String curRecDateNC,@PathVariable String txndate)
	{
		rupayDMSTallyRepo.updateDMSTally8(curRecDateNC,txndate);	
	}
	
	@RequestMapping(value = "/updateDMSTally9/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally9(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally9(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally10/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally10(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally10(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally11/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally11(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally11(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally12/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally12(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally12(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally13/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally13(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally13(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally14/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally14(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally14(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally15/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally15(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally15(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally16/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally16(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally16(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally17/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally17(@PathVariable String curRecDateNC)
	{
		rupayDMSTallyRepo.updateDMSTally17(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateDMSTally18/{curRecDateNC}/{smscount}/{smsamount}/END",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSTally18(@PathVariable String curRecDateNC,@PathVariable String smscount,@PathVariable String smsamount)
	{
		rupayDMSTallyRepo.updateDMSTally18(curRecDateNC,smscount,smsamount);	
	}
	
	@RequestMapping(value = "/getRupayAllDisputes/{curRecDate}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayAllDisputes> getRupayAllDisputes(@PathVariable String curRecDate,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getRupayAllDisputes(curRecDate,iOrA);	
	}
	
	@RequestMapping(value = "/getRupayFTI011Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT01> getRupayFTI011Data(@PathVariable String curRecDate)
	{
		return rp01Repo.getRupayFTI011Data(curRecDate);	
	}
	@RequestMapping(value = "/getRupayFTI012Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT01> getRupayFTI012Data(@PathVariable String curRecDate)
	{
		return rp01Repo.getRupayFTI012Data(curRecDate);	
	}
	@RequestMapping(value = "/getRupayFTA011Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT01> getRupayFTA011Data(@PathVariable String curRecDate)
	{
		return rp01Repo.getRupayFTA011Data(curRecDate);	
	}
	@RequestMapping(value = "/getRupayFTA012Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT01> getRupayFTA012Data(@PathVariable String curRecDate)
	{
		return rp01Repo.getRupayFTA012Data(curRecDate);	
	}
	
	
	@RequestMapping(value = "/getRupayFTI021Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT02> getRupayFTI021Data(@PathVariable String curRecDate)
	{
		return rp02Repo.getRupayFTI021Data(curRecDate);	
	}
	@RequestMapping(value = "/getRupayFTI022Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT02> getRupayFTI022Data(@PathVariable String curRecDate)
	{
		return rp02Repo.getRupayFTI022Data(curRecDate);	
	}
	@RequestMapping(value = "/getRupayFTA021Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT02> getRupayFTA021Data(@PathVariable String curRecDate)
	{
		return rp02Repo.getRupayFTA021Data(curRecDate);	
	}
	@RequestMapping(value = "/getRupayFTA022Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT02> getRupayFTA022Data(@PathVariable String curRecDate)
	{
		return rp02Repo.getRupayFTA022Data(curRecDate);	
	}
	
	
	@RequestMapping(value = "/getRupayFT831Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT83> getRupayFT831Data(@PathVariable String curRecDate)
	{
		return rp83Repo.getRupayFT831Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT832Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT83> getRupayFT832Data(@PathVariable String curRecDate)
	{
		return rp83Repo.getRupayFT832Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT841Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT84> getRupayFT841Data(@PathVariable String curRecDate)
	{
		return rp84Repo.getRupayFT841Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT842Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT84> getRupayFT842Data(@PathVariable String curRecDate)
	{
		return rp84Repo.getRupayFT842Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT871Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT87> getRupayFT871Data(@PathVariable String curRecDate)
	{
		return rp87Repo.getRupayFT871Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT872Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT87> getRupayFT872Data(@PathVariable String curRecDate)
	{
		return rp87Repo.getRupayFT872Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT881Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT88> getRupayFT881Data(@PathVariable String curRecDate)
	{
		return rp88Repo.getRupayFT881Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT882Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT88> getRupayFT882Data(@PathVariable String curRecDate)
	{
		return rp88Repo.getRupayFT882Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT851Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT85> getRupayFT851Data(@PathVariable String curRecDate)
	{
		return rp85Repo.getRupayFT851Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT852Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT85> getRupayFT852Data(@PathVariable String curRecDate)
	{
		return rp85Repo.getRupayFT852Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT861Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT86> getRupayFT861Data(@PathVariable String curRecDate)
	{
		return rp86Repo.getRupayFT861Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT862Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT86> getRupayFT862Data(@PathVariable String curRecDate)
	{
		return rp86Repo.getRupayFT862Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT863Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT86> getRupayFT863Data(@PathVariable String curRecDate)
	{
		return rp86Repo.getRupayFT863Data(curRecDate);	
	}
	
	@RequestMapping(value = "/getRupayFT864Data/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayFT86> getRupayFT864Data(@PathVariable String curRecDate)
	{
		return rp86Repo.getRupayFT864Data(curRecDate);	
	}
	
	@RequestMapping(value = "/updateRPAccNumAllDisp1/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRPAccNumAllDisp1(@PathVariable String curRecDateNC)
	{
		rupayAlldispRepo.updateRPAccNumAllDisp1(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateRPAccNumAllDisp2/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRPAccNumAllDisp2(@PathVariable String curRecDateNC)
	{
		rupayAlldispRepo.updateRPAccNumAllDisp2(curRecDateNC);	
	}
	
	@RequestMapping(value = "/updateRPAccNumAllDisp3/{curRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateRPAccNumAllDisp3(@PathVariable String curRecDateNC)
	{
		rupayAlldispRepo.updateRPAccNumAllDisp3(curRecDateNC);
		rupayAlldispRepo.updateRPAccNumAllDisp3a(curRecDateNC);
		rupayAlldispRepo.updateRPAccNumAllDisp4(curRecDateNC);
		rupayAlldispRepo.updateRPAccNumAllDisp5(curRecDateNC);
		rupayAlldispRepo.updateRPAccNumAllDisp6(curRecDateNC);
	}
	
	@RequestMapping(value = "/getRupayRefundReport/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayAllDisputes> updateRPAccNumAllDisp2(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getRefundValues(filedate,cycle,iOrA);	
	}
	
	@RequestMapping(value = "/getRUPAYISSTIPSPENDING",method = RequestMethod.GET,
													  headers = "Accept=application/json")
	public List<RupayAllDisputes> getRUPAYISSTIPSPENDING()
	{
		return rupayAlldispRepo.getRUPAYISSTIPSPENDING();	
	}
	
	@RequestMapping(value = "/getDSRTIPSAMT/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getDSRTIPSAMT(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return dsrRepo.getDSRTIPSAMT(filedate,cycle,iOrA);	
	}
	
	@RequestMapping(value = "/getRUPAYISSTIPSPENDINGAMT/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRUPAYISSTIPSPENDINGAMT(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getRUPAYISSTIPSPENDINGAMT(filedate,cycle,iOrA);	
	}
	
	@RequestMapping(value = "/getRUPAYISSTIPSCREDITEDAMT/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRUPAYISSTIPSCREDITEDAMT(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getRUPAYISSTIPSCREDITEDAMT(filedate,cycle,iOrA);	
	}
	
	@RequestMapping(value = "/getRupayTSSLIPSReport/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayAllDisputes> getRupayTSSLIPSReport(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getTSPENDING(filedate,cycle,iOrA);	
	}
	
	@RequestMapping(value = "/getRupayTSSLIPSReportRANGED/{frmrange}/{torange}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayAllDisputes> getRupayTSSLIPSReportRANGED(@PathVariable String frmrange,@PathVariable String torange,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getTSPENDINGRANGED(frmrange,torange,iOrA);	
	}
	
	@RequestMapping(value = "/getRupayTSCREDITEDREPORT/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayAllDisputes> getRupayTSCREDITEDREPORT(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getTSCREDITED(filedate,cycle,iOrA);	
	}
	
	@RequestMapping(value = "/getRupayTSCREDITEDREPORTRANGED/{frmrange}/{torange}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayAllDisputes> getRupayTSCREDITEDREPORTRANGED(@PathVariable String frmrange,@PathVariable String torange,@PathVariable String iOrA)
	{
		return rupayAlldispRepo.getTSCREDITEDRANGED(frmrange,torange,iOrA);	
	}
	
	@RequestMapping(value = "/getRupayTSStatusReport/{filedate}/{cycle}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<TSStatusReport> getRupayTSStatusReport(@PathVariable String filedate,@PathVariable String cycle,@PathVariable String iOrA)
	{
		return tipsRepo.getTSSLIPSValues(filedate,cycle);	
	}
	
	@RequestMapping(value = "/getRupayTSStatusReportRANGED/{frmrange}/{torange}/{iOrA}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<TSStatusReport> getRupayTSStatusReportRANGED(@PathVariable String frmrange,@PathVariable String torange,@PathVariable String iOrA)
	{
		return tipsRepo.getRupayTSStatusReportRANGED(frmrange,torange);	
	}
	
	@RequestMapping(value = "/getAllPendingTipsRupay",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<TSStatusReport> getAllPendingTipsRupay()
	{
		return tipsRepo.getAllPendingTipsRupay();	
	}
	
	@RequestMapping(value = "/saveRupayIssTips",method = RequestMethod.POST)
	public void saveRupayIssTips(@RequestBody List<TSStatusReport> list)
	{
		tipsRepo.save(list);	
	}
	
	@RequestMapping(value = "/updateSMSbfwd/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateSMSbfwd(@PathVariable String curRecDate)
	{
		rupayTallyRepo.updateBfwd(curRecDate);	
	}
	
	
	@RequestMapping(value = "/getrpcycle1count/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getrpcycle1count(@PathVariable String recondate)
	{
		System.out.println(rupayitRepo.getrpcycle1count(recondate));
		return rupayitRepo.getrpcycle1count(recondate);	
	}
	
	@RequestMapping(value = "/getrpcycle1amount/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getrpcycle1amount(@PathVariable String recondate)
	{
		System.out.println(rupayitRepo.getrpcycle1amount(recondate));
		return rupayitRepo.getrpcycle1amount(recondate);	
	}
	
	@RequestMapping(value = "/getrpcycle2count/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getrpcycle2count(@PathVariable String recondate)
	{
		return rupayitRepo.getrpcycle2count(recondate);	
	}
	
	@RequestMapping(value = "/getrpcycle2amount/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getrpcycle2amount(@PathVariable String recondate)
	{
		return rupayitRepo.getrpcycle2amount(recondate);	
	}
	
	
	@RequestMapping(value = "/savecycle1value/{countval}/{amountval}/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void savecycle1value(@PathVariable String countval,@PathVariable String amountval,@PathVariable String recondate)
	{
		System.out.println(countval+","+amountval);
		rupayTallyRepo.savecycle1value(countval,amountval,recondate);	
	}
	
	@RequestMapping(value = "/savecycle2value/{countval}/{amountval}/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void savecycle2value(@PathVariable String countval,@PathVariable String amountval,@PathVariable String recondate)
	{
		System.out.println(countval+","+amountval);
		rupayTallyRepo.savecycle2value(countval,amountval,recondate);	
	}
	
	@RequestMapping(value = "/updaterupaysmsfinal1/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updaterupaysmsfinal1(@PathVariable String recondate)
	{
		rupayTallyRepo.updaterupaysmsfinal1(recondate);	
	}
	
	@RequestMapping(value = "/updaterupaysmsfinal2/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updaterupaysmsfinal2(@PathVariable String recondate)
	{
		rupayTallyRepo.updaterupaysmsfinal2(recondate);	
	}
	
	@RequestMapping(value = "/getRupayManualEntries/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<HostIT> getRupayManualEntries(@PathVariable String recondate)
	{
		return hostitRepo.getManualEntriesRUPAY(recondate);	
	}
	
	@RequestMapping(value = "/updateSMSClosingBal/{closeBal}/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateSMSClosingBal(@PathVariable String closeBal,@PathVariable String recondate)
	{
		rupayTallyRepo.updateSMSClosingBal(closeBal,recondate);	
	}
	
	@RequestMapping(value="/saveRupayCycleSettlement",method=RequestMethod.POST)
	public void saveRupayCycleSettlement(@RequestBody RupayCycleSettlement list)
	{
		rupayCycleRepo.save(list);
	}
	
	@RequestMapping(value = "/getManualEntryForTips/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<HostIT> getManualEntryForTips(@PathVariable String recondate)
	{
		return hostitRepo.getManualEntryForTips(recondate);	
	}
}