package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.NFSTransactionStatusReport;
import com.netz.ReconTxns.Model.TransactionStatusReport;
import com.netz.ReconTxns.Repository.NFSTransactionStatusReportRepository;
import com.netz.ReconTxns.Repository.TransactionStatusReportRepository;

@RestController
public class NFSTransactionStatusReportController 
{
	@Autowired
	private NFSTransactionStatusReportRepository txnStatRepo;
	
	@Autowired
	private TransactionStatusReportRepository AtmTxnStatRepo;
	
	
	@RequestMapping(value = "/getNFSTransactionStatusReportACQ/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<TransactionStatusReport> getTransactionStatusReportNFSACQ(@PathVariable String currRecDateNC)
	{
		return AtmTxnStatRepo.getTransactionStatusReportNFSACQ(currRecDateNC);	
	}

	
	@RequestMapping(value = "/getNFSTransactionStatusReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getTransactionStatusReport(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getTransactionStatusReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSTransactionStatusReport/{currRecDateNC}/{aori}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getTransactionStatusReport(@PathVariable String currRecDateNC,@PathVariable String aori)
	{
		return txnStatRepo.getTransactionStatusReportUsingAori(currRecDateNC,aori);	
	}
	
	@RequestMapping(value = "/getNFSAcqOverage/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getNFSAcqOverage(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqOverage(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqShortage/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getNFSAcqShortage(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqShortage(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqLORO/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getNFSAcqLORO(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqLORO(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqLORORANGED/{fromdate}/{todate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getNFSAcqLORORANGED(@PathVariable String fromdate,@PathVariable String todate)
	{
		return txnStatRepo.getNFSAcqLORORANGED(fromdate,todate);	
	}
	
	@RequestMapping(value = "/getNFSAcqOverageAmountKBNA/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getNFSAcqOverageAmountKBNA(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqOverageAmountKBNA(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqShortageAmountKBNA/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getNFSAcqShortageAmountKBNA(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqShortageAmountKBNA(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqLOROAmountKBNA/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getNFSAcqLOROAmountKBNA(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqLOROAmountKBNA(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqOverageAmountKBL/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getNFSAcqOverageAmountKBL(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqOverageAmountKBL(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqShortageAmountKBL/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getNFSAcqShortageAmountKBL(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqShortageAmountKBL(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSAcqLOROAmountKBL/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Double getNFSAcqLOROAmountKBL(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSAcqLOROAmountKBL(currRecDateNC);	
	}
	
	
	@RequestMapping(value = "/getNFSIssOverage/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getNFSIssOverage(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSIssOverage(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getNFSIssShortage/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<NFSTransactionStatusReport> getNFSIssShortage(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getNFSIssShortage(currRecDateNC);	
	}
	
	@RequestMapping(value="/deleteNFSTxnStatReport/{currRecDateNC}",method=RequestMethod.GET)
	public void deleteTxnStat(@PathVariable String currRecDateNC)
	{
		txnStatRepo.deleteTxnStat(currRecDateNC);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport1/{currRecDate}/{curRecDateConv}",method=RequestMethod.GET)
	public void insertNFSTxnStat1(@PathVariable String currRecDate,@PathVariable String curRecDateConv)
	{
		txnStatRepo.insertTxnStat1(currRecDate,curRecDateConv);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport2/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat2(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat2(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport3/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat3(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat3(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport4/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat4(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat4(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport5/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat5(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat5(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport6/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat6(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat6(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport7/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat7(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat7(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport8/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat8(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat8(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport9/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat9(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat9(currRecDate);
	}
	
	@RequestMapping(value="/insertNFSTxnStatReport10/{currRecDate}",method=RequestMethod.GET)
	public void insertNFSTxnStat10(@PathVariable String currRecDate)
	{
		txnStatRepo.insertTxnStat10(currRecDate);
	}
	
	@RequestMapping(value="/getNFSLRCountCrdAdj/{curRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getNFSLRCountCrdAdj(@PathVariable String curRecDateNC)
	{
		return txnStatRepo.getNFSLRCountCrdAdj(curRecDateNC);
	}
	
	@RequestMapping(value="/getNFSLRCount/{curRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getNFSLRCount(@PathVariable String curRecDateNC)
	{
		return txnStatRepo.getNFSLRCount(curRecDateNC);
	}
	
	@RequestMapping(value="/getNFSIssOverageAmount/{curRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getNFSIssOverageAmount(@PathVariable String curRecDateNC)
	{
		return txnStatRepo.getNFSIssOverageAmount(curRecDateNC);
	}
}