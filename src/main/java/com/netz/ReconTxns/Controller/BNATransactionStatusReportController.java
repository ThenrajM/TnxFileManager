package com.netz.ReconTxns.Controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Model.BNAChargebacks;
import com.netz.ReconTxns.Model.BNADepositOverage;
import com.netz.ReconTxns.Model.BNATransactionStatusReport;
import com.netz.ReconTxns.Repository.BNAChargebacksRepository;
import com.netz.ReconTxns.Repository.BNADepositOverageRepository;
import com.netz.ReconTxns.Repository.BNALastStanReportRepository;
import com.netz.ReconTxns.Repository.BNATransactionStatusReportRepository;

@RestController
@RequestMapping("/BNATxnStat")
public class BNATransactionStatusReportController 
{
	@Autowired
	private BNATransactionStatusReportRepository txnStatRepo;
	
	@Autowired
	private BNALastStanReportRepository lastStanRepo;
	
	@Autowired
	private BNADepositOverageRepository bnaDepoOvgRepo;
	
	@Autowired
	private BNAChargebacksRepository bnaChargebacksRepo;
	
	@RequestMapping(value = "/insertTxnStat/{currDate}/{currRecDateNC}/{user}", method = RequestMethod.GET)
    public void insertTxnStat(@PathVariable String currDate, @PathVariable String currRecDateNC, @PathVariable String user) 
	{
		//List<BNALastStanReport> stanList=(List<BNALastStanReport>) lastStanRepo.getAllvalues(currDate);
		List<Object> stanList = (List<Object>) lastStanRepo.getFromStanToStanBNANEW(currDate);
		Object[] blsr         = null;
		DayOfYear doy         = new DayOfYear();
		//BNALastStanReport blsr=null;	
		
		for(int i=0;i<stanList.size();i++)
		{			
			blsr=(Object[]) stanList.get(i);
			
			String entityId=String.valueOf(blsr[0]);
			String frmdate=doy.yearFirst(String.valueOf(blsr[1]).split("\\|")[0]);
			String frmStan=String.valueOf(blsr[1]).split("\\|")[1];
			String toStan=String.valueOf(blsr[2]);
			String todate=doy.yearFirst(currDate);
			
			
			if(!frmStan.equals("000000") & !toStan.equals("000000"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+(Integer.parseInt(toStan)+1);
				}

				txnStatRepo.insertTxnStat1(entityId, frmStan, toStan, currRecDateNC, user, frmdate,todate);
			}
			
		}
        System.out.println("DONE");
    }
	
	@RequestMapping(value = "/insertDepoTxn/{currDate}/{currRecDateNC}/{user}", method = RequestMethod.GET)
    public void insertDeposTxns(@PathVariable String currDate, @PathVariable String currRecDateNC, @PathVariable String user) 
	{
		bnaDepoOvgRepo.bnadepoovg1(currRecDateNC);
		//List<BNALastStanReport> stanList=(List<BNALastStanReport>) lastStanRepo.getAllvalues(currDate);
		List<Object> stanList=(List<Object>) lastStanRepo.getFromStanToStanBNANEW(currDate);
		Object[] blsr=null;
		DayOfYear doy=new DayOfYear();
		//BNALastStanReport blsr=null;	
		
		for(int i=0;i<stanList.size();i++)
		{			
			blsr=(Object[]) stanList.get(i);
			
			String entityId=String.valueOf(blsr[0]);
			String frmdate=doy.yearFirst(String.valueOf(blsr[1]).split("\\|")[0]);
			String frmStan=String.valueOf(blsr[1]).split("\\|")[1];
			String toStan=String.valueOf(blsr[2]);
			String todate=doy.yearFirst(currDate);
			System.out.println(frmStan+">>"+toStan);
			
			if(!frmStan.equals("000000") & !toStan.equals("000000"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+(Integer.parseInt(toStan)+1);
				}

				bnaDepoOvgRepo.bnadepoovg2(entityId, frmStan, toStan, currRecDateNC, frmdate, todate);
			}
			
		}
		//bnaDepoOvgRepo.bnadepoovg3(currRecDateNC);
		//bnaDepoOvgRepo.bnadepoovg4(currRecDateNC);
        System.out.println("DONE");
    }
	
	@RequestMapping(value="/deleteTxnStat/{currRecDateNC}",method=RequestMethod.GET)
	public void deleteTxnStat(@PathVariable String currRecDateNC)
	{
		txnStatRepo.deleteTxnStat(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat1/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat1(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat1(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat2/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat2(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat2(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat3/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat3(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat3(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat4/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat4(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat4(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat5/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat5(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat5(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat6/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat6(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat6(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat7/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat7(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat7(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat8/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat8(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat8(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat9/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat9(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat9(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat10/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat10(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat10(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat12/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat12(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat12(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat13/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat13(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat13(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat14{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat14(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat14(currRecDateNC);
	}
	
	@RequestMapping(value = "/getBNATransactionStatusReport/{frmdate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNATransactionStatusReport> getBNATransactionStatusReport(@PathVariable String frmdate)
	{
		return txnStatRepo.getBNATransactionStatusReport(frmdate);	
	}
	
	@RequestMapping(value = "/getBNATransactionStatusReport/{frmdate}/{todate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNATransactionStatusReport> getBNATransactionStatusReport(@PathVariable String frmdate,@PathVariable String todate)
	{
		return txnStatRepo.getBNATransactionStatusReport(frmdate,todate);	
	}
	
	@RequestMapping(value = "/getBNATransactionStatusReportwithBNAID/{frmdate}/{bnaid}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNATransactionStatusReport> getBNATransactionStatusReportwithBNAID(@PathVariable String frmdate,@PathVariable String bnaid)
	{
		return txnStatRepo.getBNATransactionStatusReportwithBNAID(frmdate,bnaid);	
	}
	
	@RequestMapping(value = "/getBNATransactionStatusReportwithBNAID/{frmdate}/{todate}/{bnaid}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNATransactionStatusReport> getBNATransactionStatusReportwithBNAID(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String bnaid)
	{
		return txnStatRepo.getBNATransactionStatusReportwithBNAID(frmdate,todate,bnaid);	
	}
	
	/*
	 * @RequestMapping(value =
	 * "/getBNATransactionStatusReport1/{currRecDateNC}/{terminalId}",method =
	 * RequestMethod.GET,headers = "Accept=application/json") public
	 * List<BNATransactionStatusReport> getBNATransactionStatusReport1(@PathVariable
	 * String currRecDateNC,@PathVariable String terminalId) { return
	 * txnStatRepo.getBNATransactionStatusReportUsingTerminalId(currRecDateNC,
	 * terminalId); }
	 */


	@RequestMapping(value = "/updateReversalEntries/{currDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String updateReversal(@PathVariable String currDate)
	{
		List<String> list=txnStatRepo.getReversal(currDate);
		System.out.println("LIST SIZE: " +list.size());	
		List<BNATransactionStatusReport> orgList=txnStatRepo.getOriginal(currDate);
		
		List<BNATransactionStatusReport> newList=orgList.stream().map(u-> 
		{
			if(list.contains(u.getUid()))
			{
				u.setRevEntries("R");
			}
			else
			{
				u.setRevEntries("");
			}
			return u;
		}).collect(Collectors.toList());
		
		txnStatRepo.save(newList);
		return "REVERSAL MAPPED SUCCESSFULLY";
	}
	
	@RequestMapping(value = "/getBNAOVERAGELISTWDL/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNATransactionStatusReport> getBNAOVERAGELISTWDL(
			@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getOvgReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getBNADepoOvgList/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNADepositOverage> BNADepositOverage(
			@PathVariable String currRecDateNC)
	{
		List<BNADepositOverage> finalList=new ArrayList<BNADepositOverage>();
		
		List<BNADepositOverage> list1=bnaDepoOvgRepo.getDepoOverageList1(currRecDateNC);
		List<BNADepositOverage> list1new = list1.stream().map(u -> 
		{	 
			 if(u.getErrorcodes().equals(""))
			 {
				 u.setErrorcodes("ISSUER TIMEOUT");
			 }
			 return u;
		} 
		).collect(Collectors.toList());
		
		List<BNADepositOverage> list2=bnaDepoOvgRepo.getDepoOverageList2(currRecDateNC);
		
		finalList.addAll(list1new);
		finalList.addAll(list2);
		
		return finalList;
	}
	
	
	@RequestMapping(value = "/getDetBNADepositOverage/{bool}/{frmdate}/{todate}/{bnaId}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNADepositOverage> getDetBNADepositOverage(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaId)
	{
		List<BNADepositOverage> finalList=new ArrayList<BNADepositOverage>();
		
		if(bool.equals("00"))
		{
			List<BNADepositOverage> list1=bnaDepoOvgRepo.getDetBNADepositOverageA00(frmdate);
			List<BNADepositOverage> list1new = list1.stream().map(u -> 
			{	 
				 if(u.getErrorcodes().equals(""))
				 {
					 u.setErrorcodes("ISSUER TIMEOUT");
				 }
				 return u;
			} 
			).collect(Collectors.toList());
			
			List<BNADepositOverage> list2=bnaDepoOvgRepo.getDetBNADepositOverageB00(frmdate);
			List<BNADepositOverage> list3=bnaDepoOvgRepo.getDetBNADepositOverageC00(frmdate);
			
			finalList.addAll(list1new);
			finalList.addAll(list2);
			finalList.addAll(list3);
			return finalList;
		}
		else if(bool.equals("01"))
		{
			List<BNADepositOverage> list1=bnaDepoOvgRepo.getDetBNADepositOverageA01(frmdate,bnaId);
			List<BNADepositOverage> list1new = list1.stream().map(u -> 
			{	 
				 if(u.getErrorcodes().equals(""))
				 {
					 u.setErrorcodes("ISSUER TIMEOUT");
				 }
				 return u;
			} 
			).collect(Collectors.toList());
			
			List<BNADepositOverage> list2=bnaDepoOvgRepo.getDetBNADepositOverageB01(frmdate,bnaId);
            List<BNADepositOverage> list3=bnaDepoOvgRepo.getDetBNADepositOverageC01(frmdate,bnaId);
			
			finalList.addAll(list1new);
			finalList.addAll(list2);
			finalList.addAll(list3);
			return finalList;
		}
		else if(bool.equals("10"))
		{
			List<BNADepositOverage> list1=bnaDepoOvgRepo.getDetBNADepositOverageA10(frmdate,todate);
			List<BNADepositOverage> list1new = list1.stream().map(u -> 
			{	 
				 if(u.getErrorcodes().equals(""))
				 {
					 u.setErrorcodes("ISSUER TIMEOUT");
				 }
				 return u;
			} 
			).collect(Collectors.toList());
			
			List<BNADepositOverage> list2=bnaDepoOvgRepo.getDetBNADepositOverageB10(frmdate,todate);
			List<BNADepositOverage> list3=bnaDepoOvgRepo.getDetBNADepositOverageC10(frmdate,todate);
			
			finalList.addAll(list1new);
			finalList.addAll(list2);
			finalList.addAll(list3);
			return finalList;
		}
		else
		{
			List<BNADepositOverage> list1=bnaDepoOvgRepo.getDetBNADepositOverageA11(frmdate,todate,bnaId);
			List<BNADepositOverage> list1new = list1.stream().map(u -> 
			{	 
				 if(u.getErrorcodes().equals(""))
				 {
					 u.setErrorcodes("ISSUER TIMEOUT");
				 }
				 return u;
			} 
			).collect(Collectors.toList());
			
			List<BNADepositOverage> list2=bnaDepoOvgRepo.getDetBNADepositOverageB11(frmdate,todate,bnaId);
			List<BNADepositOverage> list3=bnaDepoOvgRepo.getDetBNADepositOverageC11(frmdate,todate,bnaId);
			
			finalList.addAll(list1new);
			finalList.addAll(list2);
			finalList.addAll(list3);
			return finalList;
		}
	}
	
	
	@RequestMapping(value = "/getDetBNAWithdrawalOverage/{bool}/{frmdate}/{todate}/{bnaId}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNATransactionStatusReport> getDetBNAWithdrawalOverage(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaId)
	{
		if(bool.equals("00"))
		{
			return txnStatRepo.getDetBNAWithdrawalOverage00(frmdate);	
		}
		else if(bool.equals("00"))
		{
			return txnStatRepo.getDetBNAWithdrawalOverage01(frmdate,bnaId);	
		}
		else if(bool.equals("00"))
		{
			return txnStatRepo.getDetBNAWithdrawalOverage10(frmdate,todate);	
		}
		else
		{
			return txnStatRepo.getDetBNAWithdrawalOverage11(frmdate,todate,bnaId);	
		}
		
	}
	
	@RequestMapping(value = "/getBNAClaimReport/{bool}/{frmdate}/{todate}/{bnaid}/{txnType}/{txnStatus}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<BNAChargebacks> getBNAClaimReport(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaid,@PathVariable String txnType,@PathVariable String txnStatus)
	{
		if(bool.equals("001"))
		{
			return bnaChargebacksRepo.getBNAClaimReport001(bnaid,txnType,txnStatus);	
		}
		else if(bool.equals("010"))
		{
			return bnaChargebacksRepo.getBNAClaimReport010(todate,txnType,txnStatus);
		}
		else if(bool.equals("011"))
		{
			return bnaChargebacksRepo.getBNAClaimReport011(todate,bnaid,txnType,txnStatus);
		}
		else if(bool.equals("100"))
		{
			return bnaChargebacksRepo.getBNAClaimReport100(frmdate,txnType,txnStatus);
		}
		else if(bool.equals("101"))
		{
			return bnaChargebacksRepo.getBNAClaimReport101(frmdate,bnaid,txnType,txnStatus);
		}
		else if(bool.equals("110"))
		{
			return bnaChargebacksRepo.getBNAClaimReport110(frmdate,todate,txnType,txnStatus);
		}
		else if(bool.equals("111"))
		{
			return bnaChargebacksRepo.getBNAClaimReport111(frmdate,todate,bnaid,txnType,txnStatus);
		}
		else
		{
			return null;
		}	
	}
	
	@RequestMapping(value="/saveAllBNAChargebacks",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllBNAChargebacks(@RequestBody List<BNAChargebacks> list)
	{
		bnaChargebacksRepo.save(list);
	}
	
	@RequestMapping(value = "/markBNAUnclaimedTxns",method = RequestMethod.POST,headers = "Accept=application/json")
	public String getPendingUnclaimedVISAISS(@RequestBody List<Integer> snolist) throws JsonParseException, JsonMappingException, IOException
	{

		List<BNAChargebacks> finallist=new ArrayList<BNAChargebacks>();
		for(int i=0;i<snolist.size();i++)
		{
			
			BNAChargebacks visgl=bnaChargebacksRepo.findOne(snolist.get(i));
			visgl.setSettleStatus("SETTLED");
			visgl.setSettledOn(LocalDateTime.now().toString());
			finallist.add(visgl);
		}
		
		bnaChargebacksRepo.save(finallist);
		
		return "MARKED AS SETTLED BNA";	
	}
}
