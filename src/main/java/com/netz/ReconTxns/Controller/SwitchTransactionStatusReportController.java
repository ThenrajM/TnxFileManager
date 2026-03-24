package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.SwitchTransactionStatusReport;
import com.netz.ReconTxns.Repository.SwitchTransactionStatusReportRepository;

@RestController
@RequestMapping("/SwitchTxnStat")
public class SwitchTransactionStatusReportController 
{
	@Autowired
	private SwitchTransactionStatusReportRepository txnStatRepo;
	
	@RequestMapping(value = "/genTxnStatReport/{curRecDate}/{curRecDateConv}", method = RequestMethod.GET)
    public void insertTxnStat(@PathVariable String curRecDate, @PathVariable String curRecDateConv) 
	{
		txnStatRepo.deleteTxnStat(curRecDate);
		txnStatRepo.insertTxnStat1(curRecDate, curRecDateConv);
		txnStatRepo.insertTxnStat2(curRecDate);
		txnStatRepo.insertTxnStat3(curRecDate);
		txnStatRepo.insertTxnStat3a(curRecDate);
		txnStatRepo.insertTxnStat4(curRecDate);
		txnStatRepo.insertTxnStat5(curRecDate);
		txnStatRepo.insertTxnStat6(curRecDate);
		txnStatRepo.insertTxnStat7(curRecDate);
		txnStatRepo.insertTxnStat8(curRecDate);	
	}
	
	@RequestMapping(value = "/getATMLoro/{curRecDateConv}", method = RequestMethod.GET)
    public List<SwitchTransactionStatusReport> getATMLoro(@PathVariable String curRecDateConv) 
	{
		return txnStatRepo.getLoroDetailsForATM(curRecDateConv);	
	}
	
	@RequestMapping(value = "/getATMLORODAYWISE/{curRecDateConv}", method = RequestMethod.GET)
    public List<SwitchTransactionStatusReport> getLoroDetailsDayWise(@PathVariable String curRecDateConv) 
	{
		return txnStatRepo.getLoroDetailsDayWise(curRecDateConv);	
	}
	
	@RequestMapping(value = "/getATMLORODAYWISERANGED/{curRecDateConv}/{todate}", method = RequestMethod.GET)
    public List<SwitchTransactionStatusReport> getLoroDetailsDayWise(@PathVariable String curRecDateConv,
    		@PathVariable String todate) 
	{
		return txnStatRepo.getLoroDetailsDayWiseRANGED(curRecDateConv,todate);	
	}
	
	@RequestMapping(value = "/getSWITCHGLDETAILS/{curRecDateConv}", method = RequestMethod.GET)
    public List<SwitchTransactionStatusReport> getSWITCHGLDETAILS(@PathVariable String curRecDateConv) 
	{
		return txnStatRepo.getTotalSwitchWithGL(curRecDateConv);	
	}
	
	@RequestMapping(value = "/getBNALoro/{curRecDateConv}", method = RequestMethod.GET)
    public List<SwitchTransactionStatusReport> getBNALoro(@PathVariable String curRecDateConv) 
	{
		return txnStatRepo.getLoroDetailsForATM(curRecDateConv);	
	}
}
