package com.netz.ReconTxns.Controller;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.Pojo.JulianToCalendarDate;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.RupayIssOvgShg;
import com.netz.ReconTxns.Model.RupayIssPassSlip;
import com.netz.ReconTxns.Model.RupayTransactionStatusReport;
import com.netz.ReconTxns.Repository.DSRControlRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.RupayIssOvgShgRepository;
import com.netz.ReconTxns.Repository.RupayIssPassSlipRepository;
import com.netz.ReconTxns.Repository.RupayTransactionStatusReportRepository;

@RestController
public class RupayTransactionStatusReportController 
{
	@Autowired
	private RupayTransactionStatusReportRepository txnStatRepo;
	
	@Autowired
	private RupayIssOvgShgRepository rupaydmsovgrepo;
	
	@Autowired
	private RupayIssPassSlipRepository rupaypasssliprepo;
	
	@Autowired
	private HOSTITRepository hostitRepo;
	
	@Autowired
	private DSRControlRepository dsrRepo;
	
	@RequestMapping(value = "/getRupayDMSOVERAGELIST/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getOverageListDMS(@PathVariable String recondate)
	{
		String newdate=recondate.replaceAll("\\-","\\/");
		return rupaydmsovgrepo.getOvgListDMS(newdate);	
	}
	
	@RequestMapping(value = "/getRupayDMSSHORTAGELIST/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getShortageListDMS(@PathVariable String recondate)
	{
		String newdate=recondate.replaceAll("\\-","\\/");
		return rupaydmsovgrepo.getShgListDMS(newdate);	
	}
	
	@RequestMapping(value = "/getRupaySMSOVERAGELIST/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getOverageListSMS(@PathVariable String recondate)
	{
		String newdate=recondate.replaceAll("\\-","\\/");
		return rupaydmsovgrepo.getOvgListSMS(newdate);	
	}
	
	@RequestMapping(value = "/getRupaySMSSHORTAGELIST/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getShortageListSMS(@PathVariable String recondate)
	{
		String newdate=recondate.replaceAll("\\-","\\/");
		return rupaydmsovgrepo.getShgListSMS(newdate);	
	}
	
	@RequestMapping(value = "/getRupaySMSOVERAGELISTFULL",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getRupaySMSOVERAGELISTFULL()
	{
		return rupaydmsovgrepo.getOvgListSMSFULL();	
	}
	
	@RequestMapping(value = "/getRupaySMSSHORTAGELISTFULL",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getRupaySMSSHORTAGELISTFULL()
	{
		return rupaydmsovgrepo.getShgListSMSFULL();	
	}
	
	@RequestMapping(value = "/getRupaySMSOVERAGELISTFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRupaySMSOVERAGELISTFULLAMT()
	{
		return rupaydmsovgrepo.getOvgListSMSFULLAMT();	
	}
	
	@RequestMapping(value = "/getRupaySMSSHORTAGELISTFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRupaySMSSHORTAGELISTFULLAMT()
	{
		if(rupaydmsovgrepo.getShgListSMSFULLAMT()==null)
		{
			return "0.00";	
		}
		else
		{
			return rupaydmsovgrepo.getShgListSMSFULLAMT();	
		}
	}
	
	@RequestMapping(value = "/getRupayDMSOVERAGELISTFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRupayDMSOVERAGELISTFULLAMT()
	{
		return rupaydmsovgrepo.getOvgListDMSFULLAMT();	
	}
	
	@RequestMapping(value = "/getRupayDMSSHORTAGELISTFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRupayDMSSHORTAGELISTFULLAMT()
	{
		if(rupaydmsovgrepo.getShgListDMSFULLAMT()==null)
		{
			return "0.00";	
		}
		else
		{
			return rupaydmsovgrepo.getShgListDMSFULLAMT();	
		}
	}
	
	@RequestMapping(value = "/getRupayDMSSIDLISTFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getSIDListDMSFULLAMT()
	{
		if(rupaydmsovgrepo.getSIDListDMSFULLAMT()==null)
		{
			return "0.00";	
		}
		else
		{
			return rupaydmsovgrepo.getSIDListDMSFULLAMT();	
		}
	}
	
	@RequestMapping(value = "/deleteRupaySMSOVGSHG/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void deleteRupaySMSOVGSHG(@PathVariable String recondate)
	{
		String newdate=recondate.replaceAll("\\-","\\/");
		rupaydmsovgrepo.deleteList(newdate);	
	}
	
	@RequestMapping(value = "/deleteRupaySMSPASSSLIP/{recondate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void deleteRupaySMSPASSSLIP(@PathVariable String recondate)
	{
		rupaypasssliprepo.deletecurr(recondate);
	}
	
	@RequestMapping(value = "/getRupaySMSPASSSLIPS",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssPassSlip> getRupaySMSPASSSLIPS()
	{
		return rupaypasssliprepo.getpassslippending();	
	}
	
	@RequestMapping(value = "/getRupayDMSPASSSLIPS",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssPassSlip> getRupayDMSPASSSLIPS()
	{
		return rupaypasssliprepo.getpassslippendingdms();	
	}
	
	@RequestMapping(value = "/updateDMSPASSSLIPS/{curRecDate1}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void updateDMSPASSSLIPS(@PathVariable("curRecDate1") String curRecDate1) throws ParseException
	{
		DecimalFormat formatter=new DecimalFormat("0.00");
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		String curRecDate=jtcd.getDate(curRecDate1);
		
		HashMap<String,String> passedentry=new HashMap<String,String>();
		List<HostIT> hostlist=hostitRepo.getManualEntryForTips(curRecDate1);
		for(int i=0;i<hostlist.size();i++)
		{
			HostIT host=hostlist.get(i);
			if(host.getSettlementRunningBal().toUpperCase().contains("DMS"))
			{
				String cycledate=host.getSettlementRunningBal().substring(0,5);
				String cycleval=host.getSettlementRunningBal().substring(host.getSettlementRunningBal().length()-1,
						host.getSettlementRunningBal().length());
				passedentry.put(cycledate,"C"+cycleval);
			}
		}
		
		List<RupayIssPassSlip> rupayPass=rupaypasssliprepo.getpassslippendingdms();	
		List<RupayIssPassSlip> finalout=new ArrayList<RupayIssPassSlip>();
		for(int j=0;j<rupayPass.size();j++)
		{
			RupayIssPassSlip rupayslip=rupayPass.get(j);
			String slipdate=rupayslip.getRecondate().replaceAll("\\-","/").substring(0,5);
			String slipcycle=rupayslip.getCyclenumber();
			
			if(passedentry.containsKey(slipdate))
			{
				if(passedentry.get(slipdate).equals(slipcycle))
				{
					rupayslip.setActiontaken("SETTLED");
					rupayslip.setActiondate(curRecDate);
					finalout.add(rupayslip);
				}
			}
		}
		
		RupayIssPassSlip rupaynewpass=new RupayIssPassSlip();
		rupaynewpass.setRecondate(curRecDate);
		rupaynewpass.setCyclenumber("C2");
		rupaynewpass.setCycleamount(formatter.format(Double.parseDouble(dsrRepo.getPRESENTAMT(curRecDate,"C2","ISS"))));
		rupaynewpass.setTxntype("DMS");
		rupaynewpass.setRemarks(LocalDateTime.now().toString());
		rupaynewpass.setBywhom("root");
		rupaynewpass.setActiondate("NA");
		rupaynewpass.setActiontaken("PENDING");
		rupaynewpass.setRecondate2(curRecDate.substring(6,10)+curRecDate.substring(3,5)+curRecDate.substring(0,2));
		rupaynewpass.setCurRecDate(curRecDate);
		finalout.add(rupaynewpass);
		
		String secondate=jtcd.getDate(String.valueOf(Integer.parseInt(curRecDate1)+1));
		RupayIssPassSlip rupaynewpass1=new RupayIssPassSlip();
		rupaynewpass1.setRecondate(secondate);
		rupaynewpass1.setCyclenumber("C1");
		rupaynewpass1.setCycleamount(formatter.format(Double.parseDouble(dsrRepo.getPRESENTAMT(secondate,"C1","ISS"))));
		rupaynewpass1.setTxntype("DMS");
		rupaynewpass1.setRemarks(LocalDateTime.now().toString());
		rupaynewpass1.setBywhom("root");
		rupaynewpass1.setActiondate("NA");
		rupaynewpass1.setActiontaken("PENDING");
		rupaynewpass1.setRecondate2(secondate.substring(6,10)+secondate.substring(3,5)+secondate.substring(0,2));
		rupaynewpass1.setCurRecDate(curRecDate);
		finalout.add(rupaynewpass1);
		
		
		rupaypasssliprepo.save(finalout);
		
	}
	
	@RequestMapping(value = "/getRupaySMSPASSSLIPSDATES",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String> getRupaySMSPASSSLIPSDATES()
	{
		return rupaypasssliprepo.getPassSlipDates();	
	}
	
	@RequestMapping(value = "/getRupaySMSINDMSPENDING",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssPassSlip> getRupaySMSINDMSPENDING()
	{
		return rupaypasssliprepo.getsmsindmspending();	
	}
	
	@RequestMapping(value = "/getRupaySMSINDMSPENDINGAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getRupaySMSINDMSPENDINGAMT()
	{
		return rupaypasssliprepo.getsmsindmspendingamount();	
	}
	
	@RequestMapping(value = "/saveRupaySMSPASSSLIPS",method = RequestMethod.POST,headers = "Accept=application/json")
	public void saveRupaySMSPASSSLIPS(@RequestBody List<RupayIssPassSlip> rips)
	{
		rupaypasssliprepo.save(rips);
	}
	
	
	
	
	
	
	
	
	
	
	
	@RequestMapping(value = "/getRupayDMSOVERAGELISTRANGED/{recondate}/{recondate2}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getOverageListDMSRANGED(@PathVariable String recondate,@PathVariable String recondate2)
	{
		return rupaydmsovgrepo.getOvgListDMSRANGED(recondate,recondate2);	
	}
	
	@RequestMapping(value = "/getRupayDMSSHORTAGELISTRANGED/{recondate}/{recondate2}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getShortageListDMSRANGED(@PathVariable String recondate,@PathVariable String recondate2)
	{
		return rupaydmsovgrepo.getShgListDMSRANGED(recondate,recondate2);	
	}
	
	@RequestMapping(value = "/getRupaySMSOVERAGELISTRANGED/{recondate}/{recondate2}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getOverageListSMSRANGED(@PathVariable String recondate,@PathVariable String recondate2)
	{
		return rupaydmsovgrepo.getOvgListSMSRANGED(recondate,recondate2);	
	}
	
	@RequestMapping(value = "/getRupaySMSSHORTAGELISTRANGED/{recondate}/{recondate2}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getShortageListSMSRANGED(@PathVariable String recondate,@PathVariable String recondate2)
	{
		return rupaydmsovgrepo.getShgListSMSRANGED(recondate,recondate2);	
	}
	
	@RequestMapping(value = "/getRupayBQROVERAGELISTRANGED/{recondate}/{recondate2}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getOverageListBQRRANGED(@PathVariable String recondate,@PathVariable String recondate2)
	{
		return rupaydmsovgrepo.getOvgListBQRRANGED(recondate,recondate2);	
	}
	
	@RequestMapping(value = "/getRupayBQRSHORTAGELISTRANGED/{recondate}/{recondate2}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayIssOvgShg> getShortageListBQRRANGED(@PathVariable String recondate,@PathVariable String recondate2)
	{
		return rupaydmsovgrepo.getShgListBQRRANGED(recondate,recondate2);	
	}
	
	@RequestMapping(value = "/getRupayTransactionStatusReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayTransactionStatusReport> getTransactionStatusReport(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getTransactionStatusReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayAllShg/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayTransactionStatusReport> getRupayAllShg(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getShgReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayShgCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayShgCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayShgCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayShgAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayShgAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayShgAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayAllOvg/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<RupayTransactionStatusReport> getRupayAllOvg(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getOvgReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayOvgCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayOvgCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayOvgCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getRupayOvgAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer getRupayOvgAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getRupayOvgAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/DeleteRupayTransactionReport/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void DeleteRupayTransactionReport(@PathVariable String curRecDate)
	{
		txnStatRepo.DeleteRupayTransactionReport(curRecDate);	
	}
	
	@RequestMapping(value = "/InsertRupayTransactionReport/{curRecDate}/{receiveddate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void InsertRupayTransactionReport(@PathVariable String curRecDate,@PathVariable String receiveddate)
	{
		txnStatRepo.InsertRupayTransactionReport(curRecDate,receiveddate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport1/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport1(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport1(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport2/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport2(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport2(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport3/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport3(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport3(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport4/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport4(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport4(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport5/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport5(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport5(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport6/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport6(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport6(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport6a/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport6a(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport6a(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport7/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport7(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport7(curRecDate);	
	}

	@RequestMapping(value = "/UpdateRupayTransactionReport8/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport8(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport8(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport9/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport9(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport9(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport10/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport10(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport10(curRecDate);	
	}
	
	@RequestMapping(value = "/UpdateRupayTransactionReport11/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateRupayTransactionReport11(@PathVariable String curRecDate)
	{
		txnStatRepo.UpdateRupayTransactionReport11(curRecDate);	
	}
	
	@RequestMapping(value="/SAVEALLRUPAYSMSOVGSHG",method=RequestMethod.POST)
	public void SAVEALLRUPAYSMSOVGSHG(@RequestBody List<RupayIssOvgShg> list)
	{
		rupaydmsovgrepo.save(list);
	}
}
