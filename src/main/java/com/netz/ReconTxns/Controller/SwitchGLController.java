package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.ATMHostIT;
import com.netz.ReconTxns.Model.ATMSwitchIT;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.SwitchCashBalance;
import com.netz.ReconTxns.Model.SwitchGLReport;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Repository.ATMHOSTITRepository;
import com.netz.ReconTxns.Repository.ATMSWITCHITRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.SwitchCashBalanceRepository;
import com.netz.ReconTxns.Repository.SwitchGLReportRepository;

@RestController
public class SwitchGLController 
{
	@Autowired
	private SwitchGLReportRepository switchGLRepo;
	
	@Autowired
	private HOSTITRepository HostITRepo;
	
	@Autowired
	private SWITCHITRepository SwitchITRepo;
	
	@Autowired
	private ATMHOSTITRepository ATMHostITRepo;
	
	@Autowired
	private ATMSWITCHITRepository ATMSwitchITRepo;

	@Autowired
	private SwitchCashBalanceRepository switchCashBalRepo;
	
	@RequestMapping(value = "/swcbListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void swcbListSave(@RequestBody List<SwitchCashBalance> atit) 
	{
		switchCashBalRepo.save(atit);
	}
	
	@RequestMapping(value = "/SwitchListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void SwitchListSave(@RequestBody List<SwitchIT> SwitchList) 
	{
		SwitchITRepo.save(SwitchList);
	}
	
	@RequestMapping(value = "/HostListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void HostListSave(@RequestBody List<HostIT> HostList) 
	{
		HostITRepo.save(HostList);
	}
	
	@RequestMapping(value = "/ATMSwitchListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void ATMSwitchListSave(@RequestBody List<ATMSwitchIT> SwitchList) 
	{
		ATMSwitchITRepo.save(SwitchList);
	}
	
	@RequestMapping(value = "/ATMHostListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void ATMHostListSave(@RequestBody List<ATMHostIT> HostList) 
	{
		ATMHostITRepo.save(HostList);
	}
	

	@RequestMapping(value = "/switchglDelete/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchglDelete(@PathVariable String txdate) 
	{
		switchGLRepo.switchglDelete(txdate);
	}
	
	@RequestMapping(value = "/switchglInsert/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchInsertion(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchInsertion(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate1/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate1(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate1(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate2/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate2(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate2(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate3/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate3(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate3(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate4/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate4(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate4(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate5/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate5(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate5(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate6/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate6(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate6(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate7/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate7(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate7(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate8/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate8(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate8(txdate);
	}
	
	@RequestMapping(value = "/switchglUpdate9/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void switchGLSwitchUpdate9(@PathVariable String txdate) 
	{
		switchGLRepo.switchGLSwitchUpdate9(txdate);
	}
	
	@RequestMapping(value = "/getSwitchGLReport",method = RequestMethod.GET, headers = "Accept=application/json" )
	public List<SwitchGLReport> getSwitchGLReport()
	{
		 return switchGLRepo.getSwitchGLR();
	}
	
	@RequestMapping(value = "/getSwitchGLTotal/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public Object[] getSwitchGLTotal(@PathVariable String txdate) 
	{
		return switchGLRepo.getSwitchGLTotal(txdate);
	}
}
