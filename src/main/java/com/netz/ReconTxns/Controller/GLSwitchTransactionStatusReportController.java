package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.GLSwitchTransactionStatusReport;
import com.netz.ReconTxns.Repository.GLSwitchTransactionStatusReportRepository;

@RestController
@RequestMapping("/atmrecon")
public class GLSwitchTransactionStatusReportController 
{
	@Autowired
	private GLSwitchTransactionStatusReportRepository txnStatRepo;
	
	@RequestMapping(value = "/genGLSwitchTxnStatReport/{curRecDate}/{curRecDateConv}", method = RequestMethod.GET)
    public void insertTxnStat(@PathVariable String curRecDate, @PathVariable String curRecDateConv) 
	{
		txnStatRepo.deleteTxnStat(curRecDate);
		txnStatRepo.insertTxnStat1(curRecDate, curRecDateConv);
		txnStatRepo.updateTxnStat1(curRecDate);
		txnStatRepo.updateTxnStat2(curRecDate);
		txnStatRepo.updateTxnStat3(curRecDate);
		txnStatRepo.updateTxnStat4(curRecDate);
		txnStatRepo.updateTxnStat5(curRecDate);
		txnStatRepo.updateTxnStat6(curRecDate);
		txnStatRepo.updateTxnStat7(curRecDate);
		txnStatRepo.updateTxnStat8(curRecDate);	
		txnStatRepo.updateTxnStat9(curRecDate);	
		txnStatRepo.updateTxnStat10(curRecDate);	
		txnStatRepo.updateTxnStat11(curRecDate);	
		txnStatRepo.updateTxnStat12(curRecDate);	
	}
	

	@RequestMapping(value = "/getGLSWITCHDETAILS/{curRecDateConv}", method = RequestMethod.GET)
    public List<GLSwitchTransactionStatusReport> getSWITCHGLDETAILS(@PathVariable String curRecDateConv) 
	{
		return txnStatRepo.getTotalSwitchWithGL(curRecDateConv);	
	}
	
	@RequestMapping(value = "/getGLSWITCHDETAILSTXNDATE/{curRecDateConv}", method = RequestMethod.GET)
    public List<GLSwitchTransactionStatusReport> getGLSWITCHDETAILSTXNDATE(@PathVariable String curRecDateConv) 
	{
		return txnStatRepo.getTotalSwitchWithGLTxndate(curRecDateConv);	
	}
}
