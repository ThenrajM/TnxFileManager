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
import com.netz.ReconTxns.Model.ATMChargebacks;
import com.netz.ReconTxns.Model.AtmAccTally;
import com.netz.ReconTxns.Model.TransactionStatusReport;
import com.netz.ReconTxns.Repository.ATMAccTallyRepository;
import com.netz.ReconTxns.Repository.ATMChargebacksRepository;
import com.netz.ReconTxns.Repository.LastStanReportRepository;
import com.netz.ReconTxns.Repository.TransactionStatusReportRepository;

@RestController
public class TransactionStatusReportController 
{
	@Autowired
	private TransactionStatusReportRepository txnStatRepo;
	
	@Autowired
	private LastStanReportRepository lastStanRepo;
	
	@Autowired
	private ATMChargebacksRepository atmCbRepo;
	
	@Autowired
	private ATMAccTallyRepository atmAccRepo;
	
	@RequestMapping(value="/getATMAccountTallyReport/{currRecDateNC}",method=RequestMethod.GET)
	public List<AtmAccTally> getAtmAccTally(@PathVariable String currRecDateNC)
	{
		return atmAccRepo.getAtmAccTally(currRecDateNC);
	}
	
	@RequestMapping(value="/saveAllATMChargebacks",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllATMChargebacks(@RequestBody List<ATMChargebacks> list)
	{
		atmCbRepo.save(list);
	}
	
	@RequestMapping(value = "/insertTxnStat/{currDate}/{currRecDateNC}/{user}", method = RequestMethod.GET)
    public void insertTxnStat(@PathVariable String currDate, @PathVariable String currRecDateNC, @PathVariable String user) 
	{
		System.out.println("inside");
		DayOfYear doy=new DayOfYear();
        List<Object> stanList = lastStanRepo.getFromStanToStanUDPATE(currDate);
        Object[] ete = null;
        for (int i = 0; i < stanList.size(); ++i) 
        {
            ete = (Object[]) stanList.get(i);
            String entityId = String.valueOf(ete[0]);
            String frmdate  = doy.yearFirst(String.valueOf(ete[1]).split("\\|")[0]);
            String frmStan  = String.valueOf(ete[1]).split("\\|")[1];
            String toStan   = String.valueOf(ete[2]);
            String todate   = doy.yearFirst(currDate);
            if (!frmStan.equals("0") & !toStan.equals("0")) 
            {
                String zeros = "000000";
                if (frmStan.length() <= 6) 
                {
                    frmStan = zeros.substring(0, zeros.length() - frmStan.length()) + (Integer.parseInt(frmStan) + 1);
                }
                if (toStan.length() <= 6) 
                {
                    toStan = zeros.substring(0, zeros.length() - toStan.length()) + toStan;
                }
                System.out.println(entityId + "," + frmStan + "," + toStan);
                txnStatRepo.insertTxnStat1(entityId, frmStan, toStan, currRecDateNC, user, LocalDateTime.now().toString(),frmdate,todate);
            }
        }
        System.out.println("DONE");
    }

	@RequestMapping(value="/insertTxnStatiss/{currDate}/{currRecDateNC}/{user}",method=RequestMethod.GET)
	public void insertTxnStatiss(@PathVariable String currDate,@PathVariable String currRecDateNC,@PathVariable String user)
	{
		DayOfYear doy=new DayOfYear();
		String txndate=doy.dateFirstWS(currRecDateNC);
		txnStatRepo.insertTxnStat1iss(currRecDateNC, txndate, user, LocalDateTime.now().toString());
		
	}
	
	@RequestMapping(value="/deleteTxnStat/{currRecDateNC}",method=RequestMethod.GET)
	public void deleteTxnStat(@PathVariable String currRecDateNC)
	{
		txnStatRepo.deleteTxnStat(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat1iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat1iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat1iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat2iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat2iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat2iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat3iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat3iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat3iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat4iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat4iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat4iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat5iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat5iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat5iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat6iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat6iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat6iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat7iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat7iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat7iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat8iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat8iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat8iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat9iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat9iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat9iss(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat11iss/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat11iss(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat11iss(currRecDateNC);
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
	
	@RequestMapping(value="/updateTxnStat11/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat11(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat11(currRecDateNC);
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
	
	@RequestMapping(value="/updateTxnStat14/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat14(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat14(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat15/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat15(@PathVariable String currRecDateNC)
	{
		txnStatRepo.updateTxnStat15(currRecDateNC);
	}
	
	@RequestMapping(value = "/getTransactionStatusReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<TransactionStatusReport> getTransactionStatusReport(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.getTransactionStatusReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/getTransactionStatusReport/{currRecDateNC}/{terminalId}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<TransactionStatusReport> getTransactionStatusReport(@PathVariable String currRecDateNC,@PathVariable String terminalId)
	{
		return txnStatRepo.getTransactionStatusReportUsingTerminalId(currRecDateNC,terminalId);	
	}


	@RequestMapping(value = "/updateReversalEntries/{currDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public String updateReversal(@PathVariable String currDate)
	{
		List<String> list=txnStatRepo.getReversal(currDate);
		System.out.println("LIST SIZE: " +list.size());	
		List<TransactionStatusReport> orgList=txnStatRepo.getOriginal(currDate);
		
		List<TransactionStatusReport> newList=orgList.stream().map(u-> 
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
	
	@RequestMapping(value = "/getATMClaimReport/{bool}/{frmdate}/{todate}/{bnaid}/{txnChannel}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<ATMChargebacks> getATMClaimReport(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaid,@PathVariable String txnChannel)
	{
		if(bool.equals("001"))
		{
			return atmCbRepo.getATMClaimReport001(bnaid,txnChannel);	
		}
		else if(bool.equals("010"))
		{
			return atmCbRepo.getATMClaimReport010(todate,txnChannel);
		}
		else if(bool.equals("011"))
		{
			return atmCbRepo.getATMClaimReport011(todate,bnaid,txnChannel);
		}
		else if(bool.equals("100"))
		{
			return atmCbRepo.getATMClaimReport100(frmdate,txnChannel);
		}
		else if(bool.equals("101"))
		{
			return atmCbRepo.getATMClaimReport101(frmdate,bnaid,txnChannel);
		}
		else if(bool.equals("110"))
		{
			return atmCbRepo.getATMClaimReport110(frmdate,todate,txnChannel);
		}
		else if(bool.equals("111"))
		{
			return atmCbRepo.getATMClaimReport111(frmdate,todate,bnaid,txnChannel);
		}
		else
		{
			return null;
		}	
	}
	
	@RequestMapping(value = "/getATMALLClaimReport/{bool}/{frmdate}/{todate}/{bnaid}/{txnChannel}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<ATMChargebacks> getATMALLClaimReport(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaid,@PathVariable String txnChannel)
	{
		if(bool.equals("001"))
		{
			return atmCbRepo.getATMALLClaimReport001(bnaid);	
		}
		else if(bool.equals("010"))
		{
			return atmCbRepo.getATMALLClaimReport010(todate);
		}
		else if(bool.equals("011"))
		{
			return atmCbRepo.getATMALLClaimReport011(todate,bnaid);
		}
		else if(bool.equals("100"))
		{
			return atmCbRepo.getATMALLClaimReport100(frmdate);
		}
		else if(bool.equals("101"))
		{
			return atmCbRepo.getATMALLClaimReport101(frmdate,bnaid);
		}
		else if(bool.equals("110"))
		{
			return atmCbRepo.getATMALLClaimReport110(frmdate,todate);
		}
		else if(bool.equals("111"))
		{
			return atmCbRepo.getATMALLClaimReport111(frmdate,todate,bnaid);
		}
		else
		{
			return null;
		}	
	}
	
	@RequestMapping(value = "/markATMUnclaimedTxns",method = RequestMethod.POST,headers = "Accept=application/json")
	public String markATMUnclaimedTxns(@RequestBody List<Integer> snolist) throws JsonParseException, JsonMappingException, IOException
	{

		List<ATMChargebacks> finallist=new ArrayList<ATMChargebacks>();
		for(int i=0;i<snolist.size();i++)
		{
			
			ATMChargebacks visgl=atmCbRepo.findOne(snolist.get(i));
			visgl.setSettleStatus("SETTLED");
			visgl.setSettledOn(LocalDateTime.now().toString());
			finallist.add(visgl);
		}
		
		atmCbRepo.save(finallist);
		
		return "MARKED AS SETTLED ATM";	
	}
	
	@RequestMapping(value = "/markATMDeletedTxns",method = RequestMethod.POST,headers = "Accept=application/json")
	public String markATMDeletedTxns(@RequestBody List<Integer> snolist) throws JsonParseException, JsonMappingException, IOException
	{

		List<ATMChargebacks> finallist=new ArrayList<ATMChargebacks>();
		for(int i=0;i<snolist.size();i++)
		{
			
			ATMChargebacks visgl=atmCbRepo.findOne(snolist.get(i));
			visgl.setSettleStatus("DELETED");
			visgl.setSettledOn(LocalDateTime.now().toString());
			finallist.add(visgl);
		}
		
		atmCbRepo.save(finallist);
		
		return "MARKED AS DELETED ATM";	
	}
}
