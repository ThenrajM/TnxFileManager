package com.netz.ReconTxns.Controller;

import java.text.DecimalFormat;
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
import com.netz.ReconTxns.Model.BQRHOSTIT;
import com.netz.ReconTxns.Model.BQRMPLUSIT;
import com.netz.ReconTxns.Model.BQROCTIT;
import com.netz.ReconTxns.Model.BQRSWITCHIT;
import com.netz.ReconTxns.Model.RupayBQRTallySheet;
import com.netz.ReconTxns.Model.RupayIssOvgShg;
import com.netz.ReconTxns.Model.RupayIssPassSlip;
import com.netz.ReconTxns.Repository.BQRHOSTITRepository;
import com.netz.ReconTxns.Repository.BQRMPLUSITRepository;
import com.netz.ReconTxns.Repository.BQROCTITRepository;
import com.netz.ReconTxns.Repository.BQRSWITCHITRepository;
import com.netz.ReconTxns.Repository.RupayBQRTallySheetRepository;
import com.netz.ReconTxns.Repository.RupayIssOvgShgRepository;
import com.netz.ReconTxns.Repository.RupayIssPassSlipRepository;

@RestController
@RequestMapping("/bqr")
public class BQRController 
{	
	@Autowired
	private BQRHOSTITRepository bqrhostRepo;
	
	@Autowired
	private BQROCTITRepository bqroctRepo;
	
	@Autowired
	private BQRMPLUSITRepository bqrmplusRepo;
	
	@Autowired
	private BQRSWITCHITRepository bqrswitchRepo;
	
	@Autowired
	private RupayBQRTallySheetRepository bqrTallyRepo;
	
	@Autowired
	private RupayIssOvgShgRepository ovgshgRepo;
	
	@Autowired
	private RupayIssPassSlipRepository passSlipRepo;
	
	@RequestMapping(value="/saveBQRHOSTIT",method=RequestMethod.POST)
	public void saveBQRHOSTIT(@RequestBody List<BQRHOSTIT> list)
	{
		bqrhostRepo.save(list);
	}
	
	@RequestMapping(value="/saveBQRMPLUSIT",method=RequestMethod.POST)
	public void saveBQRMPLUSIT(@RequestBody List<BQRMPLUSIT> list)
	{
		bqrmplusRepo.save(list);
	}
	
	@RequestMapping(value="/saveBQROCTIT",method=RequestMethod.POST)
	public void saveBQROCTIT(@RequestBody List<BQROCTIT> list)
	{
		bqroctRepo.save(list);
	}
	
	@RequestMapping(value="/saveBQRSWITCHIT",method=RequestMethod.POST)
	public void saveBQRSWITCHIT(@RequestBody List<BQRSWITCHIT> list)
	{
		bqrswitchRepo.save(list);
	}

	@RequestMapping(value = "/generateBQRReconciliation",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateBQRReconciliation()
	{
		bqrTallyRepo.BQRRecon1();
		bqrTallyRepo.BQRRecon2();
		bqrTallyRepo.BQRRecon3();
		bqrTallyRepo.BQRRecon4();
		bqrTallyRepo.BQRRecon5();
		bqrTallyRepo.BQRRecon6();
		bqrTallyRepo.BQRRecon7();
		bqrTallyRepo.BQRRecon8();
		bqrTallyRepo.BQRRecon9();
		bqrTallyRepo.BQRRecon10();
		bqrTallyRepo.BQRRecon11();
		bqrTallyRepo.BQRRecon12();
		bqrTallyRepo.BQRRecon13();
	}
	
	@RequestMapping(value = "/generateBQRTALLYREPORT/{curRecDate}/{curRecDateNC}/{prvRecDateNC}/{username}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateBQRTALLYREPORT(@PathVariable String curRecDate,@PathVariable String curRecDateNC
									  ,@PathVariable String prvRecDateNC,@PathVariable String username)
	{
		bqrTallyRepo.deleteBQRTally(curRecDateNC.replaceAll("\\-","\\/"));
		
		DecimalFormat formatter=new DecimalFormat("0.00");
		
		RupayBQRTallySheet bts=new RupayBQRTallySheet();
		bts.setReportdate(curRecDateNC.replaceAll("\\-","\\/"));
		bts.setTxntype("BQR");
		bts.setTxndate2(curRecDateNC.substring(6,10)+curRecDateNC.substring(3,5)+curRecDateNC.substring(0,2));
		bts.setBywhom(username);
		bts.setRemarks(LocalDateTime.now().toString());
		
		String[] glcrvalues0=bqrTallyRepo.getHOSTCRTOTAL(curRecDate);
		String[] glcrvalues=glcrvalues0[0].split("\\,");
		
		String[] glrrvalues0=bqrTallyRepo.getHOSTRRTOTAL(curRecDate);
		String[] glrrvalues=glrrvalues0[0].split("\\,");
		
		String[] mplussucc0=bqrTallyRepo.getMPLUSSUCCESS(curRecDate);
		String[] mplussucc=mplussucc0[0].split("\\,");
		
		String[] mplusfail0=bqrTallyRepo.getMPLUSFAILED(curRecDate);
		String[] mplusfail=mplusfail0[0].split("\\,");
		
		String[] switstats0=bqrTallyRepo.getSWITCHSUCESS(curRecDate);
		String[] switstats=switstats0[0].split("\\,");
		
		String[] oct1value0=bqrTallyRepo.getOCTCYCLE1(curRecDate);
		String[] oct1value=oct1value0[0].split("\\,");
		
		String[] oct2value0=bqrTallyRepo.getOCTCYCLE2(curRecDate);
		String[] oct2value=oct2value0[0].split("\\,");
		
		String[] bfwdvalue0=bqrTallyRepo.getBFWDVALUES(prvRecDateNC.replaceAll("\\-","\\/"));
		String[] bfwdvalue=bfwdvalue0[0].split("\\,");
		
		String[] custpaid0=bqrTallyRepo.getCUSTPAID(curRecDate);
		String[] custpaid =custpaid0[0].split("\\,");
		
		String[] custrecv0=bqrTallyRepo.getCUSTRECV(curRecDate);
		String[] custrecv =custrecv0[0].split("\\,");
		
		String[] notinnpci0=bqrTallyRepo.getNOTINNPCI(curRecDate);
		String[] notinnpci =notinnpci0[0].split("\\,");
		
		System.out.println(oct1value[0]);
		bts.setNpcic1count(formatter.format(Double.parseDouble(oct1value[0])).replaceAll(".00",""));
		bts.setNpcic2count(formatter.format(Double.parseDouble(oct2value[0])).replaceAll(".00",""));
		
		bts.setNpcic1amount(formatter.format(Double.parseDouble(oct1value[1])));
		bts.setNpcic2amount(formatter.format(Double.parseDouble(oct2value[1])));
		
		bts.setNpcioctc1count(formatter.format(Double.parseDouble(oct1value[0])).replaceAll(".00",""));
		bts.setNpcioctc2count(formatter.format(Double.parseDouble(oct2value[0])).replaceAll(".00",""));
		
		bts.setNpcioctc1amount(formatter.format(Double.parseDouble(oct1value[1])));
		bts.setNpcioctc2amount(formatter.format(Double.parseDouble(oct2value[1])));
		
		bts.setNpcibqrcount(formatter.format(Double.parseDouble(bts.getNpcic1count())+ Double.parseDouble(bts.getNpcic2count())).replaceAll(".00",""));
		bts.setNpcibqramount(formatter.format(Double.parseDouble(bts.getNpcic1amount()) + Double.parseDouble(bts.getNpcic2amount())));
		
		bts.setGlcrcount(formatter.format(Double.parseDouble(glcrvalues[0])).replaceAll(".00",""));
		bts.setGlcramount(formatter.format(Double.parseDouble(glcrvalues[1])));
		
		bts.setGlrrcount(formatter.format(Double.parseDouble(glrrvalues[0])).replaceAll(".00",""));
		bts.setGlrramount(formatter.format(Double.parseDouble(glrrvalues[1])));
		
		bts.setGlnetcount(formatter.format(Double.parseDouble(bts.getGlcrcount())-Double.parseDouble(bts.getGlrrcount())).replaceAll(".00",""));
		bts.setGlnetamount(formatter.format(Double.parseDouble(bts.getGlcramount())-Double.parseDouble(bts.getGlrramount())));
		
		bts.setM2pswitchcount(formatter.format(Double.parseDouble(switstats[0])).replaceAll(".00",""));
		bts.setM2pswitchamount(formatter.format(Double.parseDouble(switstats[1])));
		
		bts.setMplussucccount(formatter.format(Double.parseDouble(mplussucc[0])).replaceAll(".00",""));
		bts.setMplussuccamount(formatter.format(Double.parseDouble(mplussucc[1])));
		
		bts.setMplusfailedcount(formatter.format(Double.parseDouble(mplusfail[0])).replaceAll(".00",""));
		bts.setMplusfailedamount(formatter.format(Double.parseDouble(mplusfail[1])));
		
		bts.setBfwdcount(formatter.format(Double.parseDouble(bfwdvalue[0])).replaceAll(".00",""));
		bts.setBfwdamount(formatter.format(Double.parseDouble(bfwdvalue[1])));
		
		bts.setCarrovercount(formatter.format(Double.parseDouble(bts.getM2pswitchcount())-Double.parseDouble(bts.getGlnetcount())).replaceAll(".00",""));
		bts.setCarroveramount(formatter.format(Double.parseDouble(bts.getM2pswitchamount())-Double.parseDouble(bts.getGlnetamount())));
		
		bts.setBqrindmscount("0");
		bts.setBqrindmsamount("0.00");
		bts.setDmsinbqrcount("0");
		bts.setDmsinbqramount("0.00");
		
		
		bts.setSucctxninm2pmplusglnotinnpcicount(formatter.format(Double.parseDouble(notinnpci[0])).replaceAll(".00",""));
		bts.setSucctxninm2pmplusglnotinnpciamount(formatter.format(Double.parseDouble(notinnpci[1])));
		
		
		bts.setSucctxninm2pmplusnotinglamount("0.00");
		bts.setSucctxninm2pmplusnotinglcount("0");
		bts.setApprtxnrevamount("0.00");
		bts.setApprtxnrevcount("0");
		bts.setUcsetlrevamount("0.00");
		bts.setUcsetlrevcount("0");

		bts.setOvgtxnscount(formatter.format(Double.parseDouble(bts.getBfwdcount())
				-Double.parseDouble(bts.getCarrovercount())+Double.parseDouble(bts.getBqrindmscount())).replaceAll(".00",""));
		bts.setOvgtxnsamount(formatter.format(Double.parseDouble(bts.getBfwdamount())
				-Double.parseDouble(bts.getCarroveramount())+Double.parseDouble(bts.getBqrindmsamount())));
		
		bts.setShtgtxnscount(formatter.format(Double.parseDouble(bts.getDmsinbqrcount())
				-Double.parseDouble(bts.getSucctxninm2pmplusnotinglcount())+Double.parseDouble(bts.getUcsetlrevcount())).replaceAll(".00",""));
		bts.setShtgtxnsamount(formatter.format(Double.parseDouble(bts.getDmsinbqramount())
				-Double.parseDouble(bts.getSucctxninm2pmplusnotinglamount())+Double.parseDouble(bts.getUcsetlrevamount())));
		
		bts.setCustpaidcount(formatter.format(Double.parseDouble(custpaid[0])).replaceAll(".00",""));
		bts.setCustpaidamount(formatter.format(Double.parseDouble(custpaid[1])));
		
		bts.setCustrecoverycount(formatter.format(Double.parseDouble(custrecv[0])).replaceAll(".00",""));
		bts.setCustrecoveryamount(formatter.format(Double.parseDouble(custrecv[1])));
		
		bts.setNetdiffcount(formatter.format(
				 Double.parseDouble(bts.getOvgtxnscount())
				-Double.parseDouble(bts.getShtgtxnscount())
				-Double.parseDouble(bts.getCustpaidcount())
				+Double.parseDouble(bts.getCustrecoverycount())
				+Double.parseDouble(bts.getSucctxninm2pmplusglnotinnpcicount())
				).replaceAll(".00",""));
		
		
		bts.setNetdiffamount(formatter.format(
				 Double.parseDouble(bts.getOvgtxnsamount())
				-Double.parseDouble(bts.getShtgtxnsamount())
				-Double.parseDouble(bts.getCustpaidamount())
				+Double.parseDouble(bts.getCustrecoveryamount())
				+Double.parseDouble(bts.getSucctxninm2pmplusglnotinnpciamount())
				));
		
		String closingBal=formatter.format(Double.parseDouble(bqrhostRepo.getGLCLOSINGBAL(curRecDate)));
		
		bts.setGlClosingBalance(closingBal);
		
		bqrTallyRepo.save(bts);
	}

	@RequestMapping(value = "/generateBQROVERAGE/{curRecDate}/{curRecDateNC}/{username}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void markMANUALSSETTLEDANDCURRENTPENDING(@PathVariable String curRecDate,@PathVariable String curRecDateNC,
									                @PathVariable String username)
	{
		List<RupayIssOvgShg> rpypendingovg=ovgshgRepo.getOvgListBQRPENDING();
		List<BQRHOSTIT> bqrtdyovgman=bqrhostRepo.getHOSTOVGMAN(curRecDate);
		
		HashMap<String,String> ovgmap=new HashMap<String,String>();
		
		for(int i=0;i<bqrtdyovgman.size();i++)
		{
			BQRHOSTIT bqrhost=bqrtdyovgman.get(i);
			String amt=bqrhost.getAmount();
			String rrn=bqrhost.getNarration().substring(7,19);
			ovgmap.put(rrn,amt);
		}
		
		List<RupayIssOvgShg> updatedlist=new ArrayList<RupayIssOvgShg>();
		for(int i=0;i<rpypendingovg.size();i++)
		{
			RupayIssOvgShg ovgshg=rpypendingovg.get(i);
			String amount=ovgshg.getTxnamt();
			String rrn=ovgshg.getRrn();
			if(amount.contains("."))
			{	
				String amt=amount;
				int amtInd=amt.indexOf(".");
				String amt1=amt.substring(0,amtInd);
				String amt2=amt.substring(amtInd+1,amt.length());
				
				String zeros="00";
				
				String newAmt=amt2+zeros.substring(0,zeros.length()-amt2.length());
				
				String finalAmt=amt1+newAmt;
				String zeroos="000000000000000";
				amount=zeroos.substring(0,zeroos.length()-finalAmt.length())+finalAmt;
			}
			else
			{
				String val=amount+"00";
				String zeroos="000000000000000";
				amount=zeroos.substring(0,zeroos.length()-val.length())+val;
			}

			if(ovgmap.containsKey(rrn))
			{
				if(ovgmap.get(rrn).equals(amount))
				{
					ovgshg.setActiontaken("SETTLED");
					ovgshg.setActiondate(curRecDateNC);
					updatedlist.add(ovgshg);
				}
			}
		}
		ovgshgRepo.save(updatedlist);
	}
	
	@RequestMapping(value = "/generateBQRNOTINNPCI/{curRecDate}/{curRecDateNC}/{username}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateBQRNOTINNPCI(@PathVariable String curRecDate,@PathVariable String curRecDateNC,
									                @PathVariable String username)
	{
		List<RupayIssOvgShg> rpypendingovg=ovgshgRepo.getOvgListBQRPENDING();
		
		List<RupayIssOvgShg> updatedlist=new ArrayList<RupayIssOvgShg>();
		for(int i=0;i<rpypendingovg.size();i++)
		{
			RupayIssOvgShg ovgshg=rpypendingovg.get(i);
			
			if(ovgshg.getRemarks().trim().equals("NOTINNPCI"))
			{
				String cbstranid=ovgshg.getTranid().trim();
				BQRHOSTIT hostit=bqrhostRepo.checkNIN(cbstranid);
				
				if(hostit!=null)
				{
					if(!hostit.getOctstatus().equals("NA"))
					{
						ovgshg.setActiontaken("RECONCILED");
						ovgshg.setActiondate(curRecDateNC);
						updatedlist.add(ovgshg);
					}		
				}
			}
			
		}
		ovgshgRepo.save(updatedlist);
	}
	
	@RequestMapping(value = "/generateBQRSHORTAGE/{curRecDate}/{curRecDateNC}/{username}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateBQRSHORTAGE(@PathVariable String curRecDate,@PathVariable String curRecDateNC,
									                @PathVariable String username)
	{
		List<RupayIssOvgShg> rpypendingovg=ovgshgRepo.getShgListBQRPENDING();
		List<BQRHOSTIT> bqrtdyovgman=bqrhostRepo.getHOSTSHGMAN(curRecDate);
		
		HashMap<String,String> ovgmap=new HashMap<String,String>();
		
		for(int i=0;i<bqrtdyovgman.size();i++)
		{
			BQRHOSTIT bqrhost=bqrtdyovgman.get(i);
			String amt=bqrhost.getAmount();
			String rrn=bqrhost.getNarration().substring(7,19);
			ovgmap.put(rrn,amt);
		}
		
		List<RupayIssOvgShg> updatedlist=new ArrayList<RupayIssOvgShg>();
		for(int i=0;i<rpypendingovg.size();i++)
		{
			RupayIssOvgShg ovgshg=rpypendingovg.get(i);
			String amount=ovgshg.getTxnamt();
			String rrn=ovgshg.getRrn();
			if(amount.contains("."))
			{	
				String amt=amount;
				int amtInd=amt.indexOf(".");
				String amt1=amt.substring(0,amtInd);
				String amt2=amt.substring(amtInd+1,amt.length());
				
				String zeros="00";
				
				String newAmt=amt2+zeros.substring(0,zeros.length()-amt2.length());
				
				String finalAmt=amt1+newAmt;
				String zeroos="000000000000000";
				amount=zeroos.substring(0,zeroos.length()-finalAmt.length())+finalAmt;
			}
			else
			{
				String val=amount+"00";
				String zeroos="000000000000000";
				amount=zeroos.substring(0,zeroos.length()-val.length())+val;
			}

			if(ovgmap.containsKey(rrn))
			{
				if(ovgmap.get(rrn).equals(amount))
				{
					ovgshg.setActiontaken("RECOVERED");
					ovgshg.setActiondate(curRecDateNC);
					updatedlist.add(ovgshg);
				}
			}
		}
		ovgshgRepo.save(updatedlist);
	}
	
	@RequestMapping(value = "/generateTODAYBQROVGSHG/{curRecDate}/{curRecDateNC}/{username}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateTODAYBQROVGSHG(@PathVariable String curRecDate,@PathVariable String curRecDateNC,
									                @PathVariable String username) throws Exception
	{
		DecimalFormat formatter=new DecimalFormat("0.00");
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		List<BQRHOSTIT> tdyovg=bqrhostRepo.getBQROVERAGETDY(curRecDate);
		List<RupayIssOvgShg> ovglist=new ArrayList<RupayIssOvgShg>();
		for(int i=0;i<tdyovg.size();i++)
		{
			BQRHOSTIT hostval=tdyovg.get(i);
			
			RupayIssOvgShg ovgshg=new RupayIssOvgShg();
			
			String recondate=jtcd.getDate(hostval.getOriginalTxnDate()).replaceAll("\\-","\\/");
			
			ovgshg.setRecondate(recondate);
			ovgshg.setTranid(hostval.getCbsTranId());
			ovgshg.setStan(hostval.getCbsRefNo().substring(6,hostval.getCbsRefNo().length()));
			ovgshg.setTxndate(hostval.getOriginalTxnDate());
			ovgshg.setTxntime(hostval.getTxntime());
			ovgshg.setTxnamt(formatter.format(Double.parseDouble(hostval.getAmount())*0.01));
			ovgshg.setSetamt(formatter.format(Double.parseDouble(hostval.getAmount())*0.01));
			ovgshg.setCardnum(hostval.getCardNum());
			ovgshg.setCreditacc(hostval.getCreditAcc());
			ovgshg.setDebitacc(hostval.getDebitAcc());
			ovgshg.setRrn(hostval.getCbsRefNo());
			ovgshg.setActioncode("NA");
			ovgshg.setResponsecode("NA");
			ovgshg.setOvgshgamt(formatter.format(Double.parseDouble(hostval.getAmount())*0.01));
			ovgshg.setOvgshg("OVERAGE");
			ovgshg.setActiontaken("PENDING");
			ovgshg.setActiondate("NA");
			ovgshg.setRemarks(LocalDateTime.now().toString());
			
			if(hostval.getOctstatus().trim().equals("NA") & !hostval.getSwitchstatus().trim().equals("NA")
					& !hostval.getMplusstatus().trim().equals("NA"))
			{
				ovgshg.setRemarks("NOTINNPCI");
			}
			
			ovgshg.setBywhom(username);
			ovgshg.setTxntype("BQR");
			ovgshg.setRecondate2(recondate.substring(6,10)+recondate.substring(3,5)+recondate.substring(0,2));
			
			ovglist.add(ovgshg);
		}
		ovgshgRepo.save(ovglist);
	}
	
	@RequestMapping(value = "/generateBQRPASSSLIPSENTRIES/{curRecDate}/{curRecDateNC}/{username}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void generateBQRPASSSLIPSENTRIES(@PathVariable String curRecDate,@PathVariable String curRecDateNC,
									                @PathVariable String username)
	{
		DecimalFormat formatter=new DecimalFormat("0.00");
		List<RupayIssPassSlip> rupaypending=passSlipRepo.getBQRPASSSLIPPENDING();
		List<BQRHOSTIT> bqrtdysetl=bqrhostRepo.getBQRSTLMNTTDY(curRecDate);
		
		HashMap<String,String> passmap=new HashMap<String,String>();
		for(int i=0;i<bqrtdysetl.size();i++)
		{
			BQRHOSTIT bqrhost=bqrtdysetl.get(i);
			String amt=formatter.format(Double.parseDouble(bqrhost.getAmount())*0.01);
			String cycle="C"+bqrhost.getNarration().substring(bqrhost.getNarration().length()-1,bqrhost.getNarration().length()).trim();
			String recondate=curRecDateNC.substring(6,10)+bqrhost.getNarration().substring(3,5)+bqrhost.getNarration().substring(0,2);
			passmap.put(recondate+cycle,amt);
		}
		
		
		List<RupayIssPassSlip> finallist=new ArrayList<RupayIssPassSlip>();
		for(int i=0;i<rupaypending.size();i++)
		{
			RupayIssPassSlip rupay=rupaypending.get(i);
			String key=rupay.getRecondate2().trim()+rupay.getCyclenumber().trim();
			String amt=formatter.format(Double.parseDouble(rupay.getCycleamount()));
			
			if(passmap.containsKey(key))
			{
				if(passmap.get(key).equals(amt))
				{
					rupay.setActiondate(curRecDateNC);
					rupay.setActiontaken("SETTLED");
					finallist.add(rupay);
				}
			}
		}
		
		passSlipRepo.save(finallist);
		
		List<Object[]> tdylist=bqrTallyRepo.getCYCLETOTALS(curRecDate);
		
		List<RupayIssPassSlip> newlist=new ArrayList<RupayIssPassSlip>();
		
		for(int i=0;i<tdylist.size();i++)
		{
			Object[] arr=tdylist.get(i);
			
			RupayIssPassSlip passslip=new RupayIssPassSlip();
			passslip.setRecondate(String.valueOf(arr[1]));
			passslip.setCyclenumber(String.valueOf(arr[0]));
			passslip.setCycleamount(formatter.format(Double.parseDouble(String.valueOf(arr[2]))));
			passslip.setTxntype("BQR");
			passslip.setRemarks(LocalDateTime.now().toString());
			passslip.setBywhom(username);
			passslip.setActiondate("NA");
			passslip.setActiontaken("PENDING");
			passslip.setRecondate2(String.valueOf(arr[1]).substring(6,10)+String.valueOf(arr[1]).substring(3,5)+String.valueOf(arr[1]).substring(0,2));
			passslip.setCurRecDate(curRecDateNC);
			newlist.add(passslip);
		}
		
		passSlipRepo.save(newlist);	
	}	
		
	@RequestMapping(value = "/getBQRTALLYSHEETREPORT/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public RupayBQRTallySheet getBQRTALLYSHEETREPORT(@PathVariable String curRecDate)
	{
		return bqrTallyRepo.getBQRTALLYREPORT(curRecDate.replaceAll("\\-","\\/"));
	}
	
	
	@RequestMapping(value = "/getOvgListBQRFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getOvgListBQRFULLAMT()
	{
		return ovgshgRepo.getOvgListBQRFULLAMT();
	}
	
	
	@RequestMapping(value = "/getShgListBQRFULLAMT",method = RequestMethod.GET,headers = "Accept=application/json")
	public String getShgListBQRFULLAMT()
	{
		return ovgshgRepo.getShgListBQRFULLAMT();
	}
	
	@RequestMapping(value = "/getRUPAYISSPASSSLIPACCTALLYBQR",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<Object[]> getRUPAYISSPASSSLIPACCTALLYBQR()
	{
		return passSlipRepo.getBQRPASSSLIPPENDINGACTALLY();
	}
	
}