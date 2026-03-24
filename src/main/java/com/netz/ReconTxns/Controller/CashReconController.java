package com.netz.ReconTxns.Controller;

import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.ATMCLStatus;
import com.netz.ReconTxns.Model.BNABranchDeposit;
import com.netz.ReconTxns.Model.BNACRACLStatus;
import com.netz.ReconTxns.Model.CBCLAStat;
import com.netz.ReconTxns.Model.CRACLStatus;
import com.netz.ReconTxns.Model.DashBoard1Columns;
import com.netz.ReconTxns.Model.GLCash;
import com.netz.ReconTxns.Model.SwitchCLStatus;
import com.netz.ReconTxns.Model.loadOnlyATM;
import com.netz.ReconTxns.Model.loadOnlyCRA;
import com.netz.ReconTxns.Model.loadOnlyOther2;
import com.netz.ReconTxns.Repository.BNABranchDepositRepository;
import com.netz.ReconTxns.Repository.BNACRACLStatusRepository;
import com.netz.ReconTxns.Repository.CLALoadStatRepo;
import com.netz.ReconTxns.Repository.LoadOnlyCRADBRepository;
import com.netz.ReconTxns.Service.ATMLoadService;
import com.netz.ReconTxns.Service.ATMLoadStatService;
import com.netz.ReconTxns.Service.CBCLAStatService;
import com.netz.ReconTxns.Service.CLALoadService;
import com.netz.ReconTxns.Service.CLALoadStatService;
import com.netz.ReconTxns.Service.GLCashLoadService;
import com.netz.ReconTxns.Service.SwitchLoadService;
import com.netz.ReconTxns.Service.SwitchLoadStatService;

@RestController
@RequestMapping("/ACR")
public class CashReconController 
{
	private Logger log=Logger.getLogger(CashReconController.class);
	
	@Autowired
	private CLALoadService claLoadServ;
	
	@Autowired
	private CLALoadStatService claLoadStatServ;
	
	@Autowired
	private CLALoadStatRepo claLoadStatRepo;
	
	@Autowired
	private GLCashLoadService cashIndentServ;
	
	@Autowired
	private SwitchLoadService switchLoadServ;
	
	@Autowired
	private SwitchLoadStatService switchLoadStatServ;
	
	@Autowired
	private CBCLAStatService cbCLAStatService;
	
	@Autowired
	private ATMLoadService atmLoadServ;
	
	@Autowired
	private ATMLoadStatService atmLoadStatServ;
	
	@Autowired
	private LoadOnlyCRADBRepository cradbRepo;
	
	@Autowired
	private BNACRACLStatusRepository bnacbrRepo;
	
	@Autowired
	private BNABranchDepositRepository bnaDepoRepo;
	
	@RequestMapping(value="/getCLALoadService",method=RequestMethod.POST,headers="Accept=application/json")
	public void CLALoadServiceSave(@RequestBody loadOnlyCRA loo)
	{
		log.info("claLoadServ Saved");
		claLoadServ.save(loo);
	}
	
	@RequestMapping(value="/getCLALoadStatService",method=RequestMethod.POST,headers="Accept=application/json")
	public void CLALoadStatServiceSave(@RequestBody CRACLStatus ccs)
	{
		log.info("claLoadStatServ Saved");
		claLoadStatServ.save(ccs);
	}
	
	@RequestMapping(value="/saveAllCraClStatus",method=RequestMethod.POST,headers="Accept=application/json")
	public void CLALoadStatServiceSave(@RequestBody List<CRACLStatus> ccs)
	{
		claLoadStatRepo.save(ccs);
	}
	
	@RequestMapping(value="/saveAllBNACraClStatus",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllBNACraClStatus(@RequestBody List<BNACRACLStatus> ccs)
	{
		bnacbrRepo.save(ccs);
	}
	
	@RequestMapping(value="/saveAllBNABranchDeposit",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllBNABranchDeposit(@RequestBody List<BNABranchDeposit> ccs)
	{
		bnaDepoRepo.save(ccs);
	}
	
	@RequestMapping(value="/getAllCraClStatus/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<CRACLStatus> getAllCraClStatus(@PathVariable String curRecDate)
	{
		return claLoadStatRepo.getCRACLStat(curRecDate);
	}
	
	@RequestMapping(value="/getSwitchLoadService",method=RequestMethod.POST,headers="Accept=application/json")
	public void SwitchLoadServiceSave(@RequestBody loadOnlyOther2 loo2)
	{
		log.info("switchLoadServ Saved");
		switchLoadServ.save(loo2);
	}
	
	@RequestMapping(value="/getIndentLoadService",method=RequestMethod.POST,headers="Accept=application/json")
	public void getIndentLoadService(@RequestBody GLCash ci)
	{
		log.info("GLLoadServ Saved");
		cashIndentServ.save(ci);
	}
	
	@RequestMapping(value="/getSwitchLoadStatService",method=RequestMethod.POST,headers="Accept=application/json")
	public void SwitchLoadStatServiceSave(@RequestBody SwitchCLStatus scs)
	{
		log.info("switchLoadStatServ Saved");
		switchLoadStatServ.save(scs);
	}
	
	@RequestMapping(value="/getCBCLAStatService",method=RequestMethod.POST,headers="Accept=application/json")
	public void CBCLAStatServiceSave(@RequestBody CBCLAStat cbcs)
	{
		log.info("cbCLAStatService Saved");
		cbCLAStatService.save(cbcs);
	}
	
	@RequestMapping(value="/getatmLoadServ",method=RequestMethod.POST,headers="Accept=application/json")
	public void atmLoadServSave(@RequestBody loadOnlyATM loo3)
	{
		log.info("atmLoadServ Saved");
		atmLoadServ.save(loo3);
	}
	
	@RequestMapping(value="/getatmLoadStatServ",method=RequestMethod.POST,headers="Accept=application/json")
	public void atmLoadStatServSave(@RequestBody ATMCLStatus acs)
	{
		log.info("atmLoadStatServ Saved");
		atmLoadStatServ.save(acs);
	}
	
	@RequestMapping(value="/getDB1data",method=RequestMethod.GET,headers="Accept=application/json")
	public List<DashBoard1Columns> getDB1data()
	{
		return cradbRepo.getDB1();
	}
	
	@RequestMapping(value="/getDB2data",method=RequestMethod.GET,headers="Accept=application/json")
	public List<Object[]> getDB2data()
	{
		return cradbRepo.getDB2();
	}
	
	@RequestMapping(value="/getDB3data",method=RequestMethod.GET,headers="Accept=application/json")
	public List<Object[]> getDB3data()
	{
		return cradbRepo.getDB3();
	}
	
	@RequestMapping(value="/getDB4data",method=RequestMethod.GET,headers="Accept=application/json")
	public List<Object[]> getDB4data()
	{
		return cradbRepo.getDB4();
	}
	
	@RequestMapping(value="/getCRALoadAmt/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<CRACLStatus> getCRALoadAmt(@PathVariable String curRecDate)
	{
		return claLoadStatRepo.getTotalRep(curRecDate);
	}
	
	@RequestMapping(value="/getCRAVaultAmt/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<Object[]> getCRAValutAmt(@PathVariable String curRecDate)
	{
		return claLoadStatRepo.getTotalVault(curRecDate);
	}
	
	@RequestMapping(value="/getCRANonVaultAmt/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getCRANonVaultAmt(@PathVariable String curRecDate)
	{
		return claLoadStatRepo.getTotalNonVault(curRecDate);
	}
	
	@RequestMapping(value="/getOldImgCBRTable/{sno}",method=RequestMethod.GET,headers="Accept=application/json")
	public CRACLStatus getAllCraClStatus(@PathVariable int sno)
	{
		return claLoadStatRepo.findOne(sno);
	}
	
	@RequestMapping(value="/saveCRACLStatusOne",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveCRACLStatusOne(@RequestBody CRACLStatus craclstat)
	{
		claLoadStatRepo.save(craclstat);
	}	
}
