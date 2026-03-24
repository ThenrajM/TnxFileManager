package com.netz.ReconTxns.Controller;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.CSVUtils;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Model.TransactionStatusReport;
import com.netz.ReconTxns.Repository.LastStanReportRepository;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.TransactionStatusReportRepository;

@RestController
public class GLOvgShgReport 
{
	@Autowired
	private SWITCHITRepository swRepo;
		
	@Autowired
	private LastStanReportRepository lastStanRepo;
	
	@Autowired
	private TransactionStatusReportRepository txnStatusReportRepo;
	
	@RequestMapping(value="/genOvgShgRep/{currDate}/{currDateInJulian}",method=RequestMethod.GET)
	public String frmStanToStan(@PathVariable String currDate,@PathVariable String currDateInJulian) throws IOException
	{
		List<Object> stanList=(List<Object>) lastStanRepo.getFromStanToStanUDPATE(currDate);
		Object[] ete=null;
		List<SwitchIT> finalList=new ArrayList<SwitchIT>();
		for(int i=0;i<stanList.size();i++)
		{
			ete=(Object[]) stanList.get(i);
			String entityId=String.valueOf(ete[0]);
			String frmStan=String.valueOf(ete[1]);
			String toStan=String.valueOf(ete[2]);

			if(!frmStan.equals("0") & !toStan.equals("0"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+toStan;
				}
				
				System.out.println(entityId+","+frmStan+","+toStan);
				
				
				List<SwitchIT> swList=swRepo.getOvgReport(entityId, frmStan, toStan, currDateInJulian);
				finalList.addAll(swList);
				
			}
		}
		
		String csvFile = "/home/kumar/Desktop/OvgShgTxnList.csv";
        FileWriter writer = new FileWriter(csvFile);
        
        
        CSVUtils.writeLine(writer, Arrays.asList("entityId","amount","cardNum","stan",
        		"txndate","txntime","originicid","desticid",
        		"originalRespCode","originalRevCode","ejStatus"));
        
        for (SwitchIT d : finalList) 
        {
            List<String> list = new ArrayList<>();
            list.add(d.getEntityId());
            list.add(d.getAmount());
            list.add(d.getCardNum());
            list.add(d.getStan());
            list.add(d.getTxndate());
            list.add(d.getTxntime());
            list.add(d.getOriginicid());
            list.add(d.getDesticid());
            list.add(d.getOriginalRespCode());
            list.add(d.getOriginalRevCode());
            list.add(d.getFee());

            CSVUtils.writeLine(writer, list);
        }

        writer.flush();
        writer.close();
        
		System.out.println("DONE");
		return "DONE";
	}
	
	@RequestMapping(value="/genOvgShgRep/{atmid}/{currDate}/{currDateInJulian}/overage",method=RequestMethod.GET)
	public List<TransactionStatusReport> frmStanToStan1(@PathVariable String atmid,@PathVariable String currDate,@PathVariable String currDateInJulian) throws IOException
	{
		String curDateSeperated               = currDate.substring(6,8)+"-"+currDate.substring(4,6)+"-"+currDate.substring(0,4);
		List<TransactionStatusReport> txnList = txnStatusReportRepo.getOvgReport(curDateSeperated);
		return txnList;		
	}
	
	@RequestMapping(value="/genOvgShgRep/{atmid}/{currDate}/{currDateInJulian}/shortage",method=RequestMethod.GET)
	public List<SwitchIT> frmStanToStan1111(@PathVariable String atmid,@PathVariable String currDate,@PathVariable String currDateInJulian) throws IOException
	{
		List<Object> stanList=(List<Object>) lastStanRepo.getFromStanToStan1(atmid,currDate);
		
		Object[] ete=null;
		List<SwitchIT> finalList=new ArrayList<SwitchIT>();
		for(int i=0;i<stanList.size();i++)
		{
			ete=(Object[]) stanList.get(i);
			String frmStan=String.valueOf(ete[0]);
			String toStan=String.valueOf(ete[1]);

			if(!frmStan.equals("0") & !toStan.equals("0"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+toStan;
				}
				
				System.out.println(atmid+","+frmStan+","+toStan);
				//String curDateSeperated=currDate.substring(6,8)+"-"+currDate.substring(4,6)+"-"+currDate.substring(0,4);
				
				List<SwitchIT> txnList=swRepo.getShgReport(atmid, frmStan, toStan);
				//List<SwitchIT> txnList=swRepo.getOvgReport(atmid, frmStan, toStan, currDateInJulian);
				finalList.addAll(txnList);
			}
		}
		System.out.println("DONE");
		return finalList;
	}
}
