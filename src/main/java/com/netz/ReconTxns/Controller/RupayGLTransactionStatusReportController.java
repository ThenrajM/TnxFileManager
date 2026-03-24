package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.RupayGLTransactionStatusReport;
import com.netz.ReconTxns.Repository.RupayGLTransactionStatusReportRepository;

@RestController
public class RupayGLTransactionStatusReportController 
{
	@Autowired
	private RupayGLTransactionStatusReportRepository txnStatRepo;
	
	
	@RequestMapping(value = "/getRPGLShgReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayGLTransactionStatusReport> getRPGLShgReport(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRPGLShgReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayGLShgCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayGLShgCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayGLShgCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayGLShgAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayGLShgAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayGLShgAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRPGLOvgReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayGLTransactionStatusReport> getRPGLOvgReport(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRPGLOvgReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayGLOvgCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayGLOvgCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayGLOvgCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayGLOvgAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayGLOvgAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayGLOvgAmount(currRecDateNC);	
	}
	
	
	
	@RequestMapping(value = "/DeleteRupayGLTransactionReport/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void DeleteRupayGLTransactionReport(@PathVariable String curRecDate)
	{
		txnStatRepo.DeleteRupayGLTransactionReport(curRecDate);	
	}
	
	@RequestMapping(value = "/InsertRupayGLTransactionReport/{curRecDate}/{receiveddate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void InsertRupayGLTransactionReport(@PathVariable String curRecDate,@PathVariable String receiveddate)
	{
		txnStatRepo.InsertRupayGLTransactionReport(curRecDate,receiveddate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport1/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport1(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport1(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport2/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport2(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport2(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport3/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport3(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport3(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport4/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport4(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport4(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport5/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport5(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport5(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport5a/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport5a(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport5a(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport5b/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport5b(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport5b(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport5c/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport5c(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayGLTransactionReport5c(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport6/{curRecDate}/{curRecDateCON}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport6(@PathVariable String curRecDate,@PathVariable String curRecDateCON)
	{
		txnStatRepo.UpdateRupayGLTransactionReport6(curRecDate,curRecDateCON);	
	}
	
	@RequestMapping(value = "/UpdateRupayGLTransactionReport7/{curRecDate}/{curRecDateCON}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayGLTransactionReport7(@PathVariable String curRecDate,@PathVariable String curRecDateCON)
	{
		txnStatRepo.UpdateRupayGLTransactionReport7(curRecDate,curRecDateCON);	
	}
	
	@RequestMapping(value = "/getCarrFrwdRemCount/{curRecDate}/{nextDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getCarrFrwdRemCount(@PathVariable String curRecDate,@PathVariable String nextDate)
	{
		return txnStatRepo.getCarrFrwdRemCount(curRecDate,nextDate);
	}
	
	@RequestMapping(value = "/getCarrFrwdRemAmount/{curRecDate}/{nextDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getCarrFrwdRemAmount(@PathVariable String curRecDate,@PathVariable String nextDate)
	{
		return txnStatRepo.getCarrFrwdRemAmount(curRecDate,nextDate);
	}
}
