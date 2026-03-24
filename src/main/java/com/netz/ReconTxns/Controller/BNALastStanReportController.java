package com.netz.ReconTxns.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Model.BNACRACLStatus;
import com.netz.ReconTxns.Model.BNALastStanReport;
import com.netz.ReconTxns.Model.BNARecyclerReconReport;
import com.netz.ReconTxns.Repository.BNACRACLStatusRepository;
import com.netz.ReconTxns.Repository.BNALastStanReportRepository;
import com.netz.ReconTxns.Repository.BNARecyclerReconReportRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.SwitchTransactionStatusReportRepository;

@RestController
public class BNALastStanReportController 
{
	@Autowired
	private BNALastStanReportRepository lastStanRepo;
	
	@Autowired
	private HOSTITRepository hostRepo;
	
	@Autowired
	private BNARecyclerReconReportRepository bnaRecycleRepo;
	
	@Autowired
	private SwitchTransactionStatusReportRepository swTxnRepo;
	
	@Autowired
	private BNACRACLStatusRepository bnacbrRepo;

	@RequestMapping(value="/genBNARECON/{currDate}/{currRecDateNC}",method=RequestMethod.GET)
	public String frmStanToStan(@PathVariable String currDate,@PathVariable String currRecDateNC)
	{
		bnaRecycleRepo.deleteBNARR1 (currRecDateNC);
		bnaRecycleRepo.InsertBNARR1 (currRecDateNC);
		bnaRecycleRepo.UpdateBNARR1 (currRecDateNC);
		bnaRecycleRepo.UpdateBNARR2 (currRecDateNC);
		bnaRecycleRepo.UpdateBNARR2a(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR3 (currRecDateNC);
		bnaRecycleRepo.initialLoro(currRecDateNC);

		List<Object> stanList=(List<Object>) lastStanRepo.getFromStanToStanBNANEW(currDate);
		Object[] blsr=null;
		DayOfYear doy=new DayOfYear();
		
		for(int i=0;i<stanList.size();i++)
		{
			blsr=(Object[]) stanList.get(i);
			
			
			String entityId=String.valueOf(blsr[0]);
			String frmdate=doy.yearFirst(String.valueOf(blsr[1]).split("\\|")[0]);
			String frmStan=String.valueOf(blsr[1]).split("\\|")[1];
			String toStan=String.valueOf(blsr[2]);
			String todate=doy.yearFirst(currDate);
			
			System.out.println("KBNA EOD VALUES ATMID: "+entityId+",FROMSTAN: "+frmStan+",TOSTAN: "+toStan);
			//String lastDate=String.valueOf(blsr[3]);
			String lastDate=String.valueOf(blsr[1]).split("\\|")[0];
			
			lastDate=lastDate.substring(6,8)+"-"+lastDate.substring(4,6)+"-"+lastDate.substring(0,4);
						
			Double fromstanval=Double.parseDouble(String.valueOf(blsr[1]).split("\\|")[1]);
			Double tostanval=Double.parseDouble(String.valueOf(blsr[2]));
			Double cashbefrval=Double.parseDouble(String.valueOf(blsr[3]));
			
			if(fromstanval>0.0 & tostanval>0.0)
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+(Integer.parseInt(toStan));
				}
				
				String nfsloro=swTxnRepo.getLoroDetailsForBNANFS(entityId,frmStan,toStan);
				System.out.println(nfsloro);
				
				if(nfsloro!=null)
				{
					bnaRecycleRepo.saveNFSLORO(entityId,nfsloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveNFSLORO(entityId,"0",currRecDateNC);
				}
				
				String atmloro=swTxnRepo.getLoroDetailsForBNAOWN(entityId,frmStan,toStan);
				System.out.println(atmloro);
				
				if(atmloro!=null)
				{
					bnaRecycleRepo.saveATMLORO(entityId,atmloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveATMLORO(entityId,"0",currRecDateNC);
				}
				
				String visaloro=swTxnRepo.getLoroDetailsForBNAVISA(entityId,frmStan,toStan);
				System.out.println(visaloro);
				
				if(visaloro!=null)
				{
					bnaRecycleRepo.saveVISALORO(entityId,visaloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveVISALORO(entityId,"0",currRecDateNC);
				}
				
				
				//DecimalFormat deci=new DecimalFormat("0.00");
				String depoAmt=hostRepo.getBNAGLDEPOAmt1(entityId,frmStan,toStan,frmdate,todate);
			    //System.out.println(deci.format(Double.parseDouble(depoAmt)));
				if(depoAmt!=null)
				{
					bnaRecycleRepo.saveDeposits(entityId,String.valueOf(depoAmt.substring(0,depoAmt.length()-2)),currRecDateNC,"EOD");
				}
				else
				{
					bnaRecycleRepo.saveDeposits(entityId,"0",currRecDateNC,"EOD");
				}
				
				
				
				String amount1=hostRepo.getBNAGLCWDRAmt1(entityId,frmStan,toStan,frmdate,todate);
				String amount2=hostRepo.getBNAGLCWRRAmt1(entityId,frmStan,toStan,frmdate,todate);
				System.out.println(entityId+","+frmStan+","+toStan+","+amount1);
				
				if(amount1!=null & amount2!=null)
				{
					amount1=amount1.substring(0,amount1.length()-2);
					amount2=amount2.substring(0,amount2.length()-2);
					System.out.println(amount1+"::"+amount2);
					int amt=Integer.parseInt(amount1)-Integer.parseInt(amount2);
					String amount=String.valueOf(amt);
					
					System.out.println(entityId+","+amount);
					
					if(amt>0)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
					
				}
				else if(amount1!=null & amount2==null)
				{
					String amount=String.valueOf(amount1.substring(0,amount1.length()-2));
					int amt=Integer.parseInt(amount);
							
					if(amt>0)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
				}
				//System.out.println(entityId+","+lastDate+","+toStan+","+deci.format(Double.parseDouble(depoAmt)));
			}
			else if(fromstanval==0.0 & tostanval>0.0)
			{
				String zeros="000000";
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+(Integer.parseInt(toStan));
				}
				
				String depoAmt=hostRepo.getBNAGLDEPOAmt2(entityId,doy.dateFirstWS(lastDate),toStan);
				if(depoAmt!=null)
				{
					bnaRecycleRepo.saveDeposits(entityId,String.valueOf(depoAmt.substring(0,depoAmt.length()-2)),currRecDateNC,"EOD");
				}
				else
				{
					bnaRecycleRepo.saveDeposits(entityId,"0",currRecDateNC,"EOD");
				}
				
				String amount1=hostRepo.getBNAGLCWDRAmt2(entityId,doy.dateFirstWS(lastDate),toStan);
				String amount2=hostRepo.getBNAGLCWRRAmt2(entityId,doy.dateFirstWS(lastDate),toStan);
				System.out.println(entityId+","+frmStan+","+toStan+","+amount1+","+lastDate);
				if(amount1!=null & amount2!=null)
				{
					amount1=amount1.substring(0,amount1.length()-2);
					amount2=amount2.substring(0,amount2.length()-2);
					System.out.println(amount1+"::"+amount2);
					int amt=Integer.parseInt(amount1)-Integer.parseInt(amount2);
					String amount=String.valueOf(amt);
					
					System.out.println(entityId+","+amount);
					
					if(amount.length()>3)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
					
				}
				else if(amount1!=null & amount2==null)
				{
					String amount=String.valueOf(amount1.substring(0,amount1.length()-2));
										
					if(amount.length()>3)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
				}

				System.out.println(entityId+","+lastDate+","+toStan+","+depoAmt);
			}
			
			if(tostanval==0.0 & cashbefrval==0.0)
			{
				System.out.println(entityId+","+lastDate+","+toStan+",NO EOD");
				bnaRecycleRepo.saveDeposits(entityId,"0",currRecDateNC,"NO EOD");
				bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"NO EOD");
			}
		}
		
		bnaRecycleRepo.UpdateBNARR4(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR5(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR6(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR7(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR8(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR9(currRecDateNC);
		bnaRecycleRepo.updateFinalGLWDL(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR10(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR11(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR11a(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR11b(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR11c(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR12(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR13(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR14(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR15(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR16(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR17(currRecDateNC);
		bnaRecycleRepo.UpdateBNARR18(currRecDateNC);
		

		List<Object> stanList1=(List<Object>) lastStanRepo.getFromStanToStanBNANEW(currDate);
		Object[] blsr1=null;
		
		for(int i=0;i<stanList1.size();i++)
		{
			blsr1=(Object[]) stanList1.get(i);
			
			String entityId=String.valueOf(blsr1[0]);
			String frmDate=String.valueOf(blsr1[1]).split("\\|")[0];
			String frmStan=String.valueOf(blsr1[1]).split("\\|")[1];
			
			bnaRecycleRepo.UpdateBNARR19(currRecDateNC,entityId,frmStan,frmDate);
		}
		System.out.println("DONE");
		return "DONE";
	}
	
	
	@RequestMapping(value="/genBNARECONAFTERSTANUPDATE/{tDate}/{entityId}/{currStan}",method=RequestMethod.GET)
	public void updateReconValues(@PathVariable String tDate,@PathVariable String entityId,@PathVariable String currStan)
	{
		String loopValue="OLD";
		
		if(loopValue.equals("OLD"))
		{
			BNALastStanReport oldStan=lastStanRepo.getLastStanValue(tDate, entityId);
			
			String currRecDateNC=tDate.substring(6,8)+"-"+tDate.substring(4,6)+"-"+tDate.substring(0,4);
					
			DayOfYear doy=new DayOfYear();
			
			String frmStan=oldStan.getCurrStan();
			String toStan=currStan;
			String frmdate=doy.yearFirst(oldStan.gettDate());
			String todate=doy.yearFirst(tDate);
			
			if(!frmStan.equals("000000") & !toStan.equals("000000"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+(Integer.parseInt(toStan));
				}
				
				String nfsloro=swTxnRepo.getLoroDetailsForBNANFS(entityId,frmStan,toStan);
				
				System.out.println(nfsloro);
				
				if(nfsloro!=null)
				{
					bnaRecycleRepo.saveNFSLORO(entityId,nfsloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveNFSLORO(entityId,"0",currRecDateNC);
				}
				
				String atmloro=swTxnRepo.getLoroDetailsForBNAOWN(entityId,frmStan,toStan);
				System.out.println(atmloro);
				
				if(atmloro!=null)
				{
					bnaRecycleRepo.saveATMLORO(entityId,atmloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveATMLORO(entityId,"0",currRecDateNC);
				}
				
				String visaloro=swTxnRepo.getLoroDetailsForBNAVISA(entityId,frmStan,toStan);
				System.out.println(visaloro);
				
				if(visaloro!=null)
				{
					bnaRecycleRepo.saveVISALORO(entityId,visaloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveVISALORO(entityId,"0",currRecDateNC);
				}
				
				
				//DecimalFormat deci=new DecimalFormat("0.00");
				String depoAmt=hostRepo.getBNAGLDEPOAmt1(entityId,frmStan,toStan,frmdate,todate);
			    //System.out.println(deci.format(Double.parseDouble(depoAmt)));
				if(depoAmt!=null)
				{
					bnaRecycleRepo.saveDeposits(entityId,String.valueOf(depoAmt.substring(0,depoAmt.length()-2)),currRecDateNC,"EOD");
				}
				else
				{
					bnaRecycleRepo.saveDeposits(entityId,"0",currRecDateNC,"EOD");
				}
				
				
				
				String amount1=hostRepo.getBNAGLCWDRAmt1(entityId,frmStan,toStan,frmdate,todate);
				String amount2=hostRepo.getBNAGLCWRRAmt1(entityId,frmStan,toStan,frmdate,todate);
				System.out.println(entityId+","+frmStan+","+toStan+","+amount1);
				
				if(amount1!=null & amount2!=null)
				{
					amount1=amount1.substring(0,amount1.length()-2);
					amount2=amount2.substring(0,amount2.length()-2);
					System.out.println(amount1+"::"+amount2);
					int amt=Integer.parseInt(amount1)-Integer.parseInt(amount2);
					String amount=String.valueOf(amt);
					
					System.out.println(entityId+","+amount);
					
					if(amt>0)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
					
				}
				else if(amount1!=null & amount2==null)
				{
					String amount=String.valueOf(amount1.substring(0,amount1.length()-2));
					int amt=Integer.parseInt(amount);
							
					if(amt>0)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
				}
				else if(amount1==null & amount2==null)
				{
					bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
				}
			}
			
			bnaRecycleRepo.UpdateBNARR4ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR5ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR6ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR7ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR8ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR9ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.updateFinalGLWDLATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR10ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11aATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11bATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11cATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR12ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR13ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR14ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR15ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR16ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR17ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR18ATMID(currRecDateNC,entityId);
			
			bnaRecycleRepo.UpdateBNARR19(currRecDateNC,entityId,frmStan,oldStan.gettDate());
			
			System.out.println("OLD VALUE IS DONE");
			
			loopValue="NEW";
			///////////////////////////////////////////////////////////////////
		}

		
		if(loopValue.equals("NEW"))
		{
			BNALastStanReport newStan=lastStanRepo.getNextStanValue(tDate, entityId);
			
			String currRecDateNC=newStan.gettDate().substring(6,8)+"-"+newStan.gettDate().substring(4,6)+"-"+newStan.gettDate().substring(0,4);
					
			DayOfYear doy=new DayOfYear();
			
			String toStan=newStan.getCurrStan();
			String frmStan=currStan;
			String todate=doy.yearFirst(newStan.gettDate());
			String frmdate=doy.yearFirst(tDate);
			
			if(!frmStan.equals("000000") & !toStan.equals("000000"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+(Integer.parseInt(toStan));
				}
				
				String nfsloro=swTxnRepo.getLoroDetailsForBNANFS(entityId,frmStan,toStan);
				
				System.out.println(nfsloro);
				
				if(nfsloro!=null)
				{
					bnaRecycleRepo.saveNFSLORO(entityId,nfsloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveNFSLORO(entityId,"0",currRecDateNC);
				}
				
				String atmloro=swTxnRepo.getLoroDetailsForBNAOWN(entityId,frmStan,toStan);
				System.out.println(atmloro);
				
				if(atmloro!=null)
				{
					bnaRecycleRepo.saveATMLORO(entityId,atmloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveATMLORO(entityId,"0",currRecDateNC);
				}
				
				String visaloro=swTxnRepo.getLoroDetailsForBNAVISA(entityId,frmStan,toStan);
				System.out.println(visaloro);
				
				if(visaloro!=null)
				{
					bnaRecycleRepo.saveVISALORO(entityId,visaloro,currRecDateNC);
				}
				else
				{
					bnaRecycleRepo.saveVISALORO(entityId,"0",currRecDateNC);
				}
				
				
				//DecimalFormat deci=new DecimalFormat("0.00");
				String depoAmt=hostRepo.getBNAGLDEPOAmt1(entityId,frmStan,toStan,frmdate,todate);
			    //System.out.println(deci.format(Double.parseDouble(depoAmt)));
				if(depoAmt!=null)
				{
					bnaRecycleRepo.saveDeposits(entityId,String.valueOf(depoAmt.substring(0,depoAmt.length()-2)),currRecDateNC,"EOD");
				}
				else
				{
					bnaRecycleRepo.saveDeposits(entityId,"0",currRecDateNC,"EOD");
				}
				
				
				
				String amount1=hostRepo.getBNAGLCWDRAmt1(entityId,frmStan,toStan,frmdate,todate);
				String amount2=hostRepo.getBNAGLCWRRAmt1(entityId,frmStan,toStan,frmdate,todate);
				System.out.println(entityId+","+frmStan+","+toStan+","+amount1);
				
				if(amount1!=null & amount2!=null)
				{
					amount1=amount1.substring(0,amount1.length()-2);
					amount2=amount2.substring(0,amount2.length()-2);
					System.out.println(amount1+"::"+amount2);
					int amt=Integer.parseInt(amount1)-Integer.parseInt(amount2);
					String amount=String.valueOf(amt);
					
					System.out.println(entityId+","+amount);
					
					if(amt>0)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
					
				}
				else if(amount1!=null & amount2==null)
				{
					String amount=String.valueOf(amount1.substring(0,amount1.length()-2));
					int amt=Integer.parseInt(amount);
							
					if(amt>0)
					{
						bnaRecycleRepo.saveWDLS(entityId, String.valueOf(amount.substring(0,amount.length())),currRecDateNC,"EOD");
					}
					else
					{
						bnaRecycleRepo.saveWDLS(entityId,"0",currRecDateNC,"EOD");
					}
				}
			}
			
			bnaRecycleRepo.UpdateBNARR4ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR5ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR6ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR7ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR8ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR9ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.updateFinalGLWDLATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR10ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11aATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11bATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR11cATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR12ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR13ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR14ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR15ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR16ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR17ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR18ATMID(currRecDateNC,entityId);
			bnaRecycleRepo.UpdateBNARR19(currRecDateNC,entityId,frmStan,tDate);
			
			System.out.println("NEW VALUE IS DONE");
		
			///////////////////////////////////////////////////////////////////
		}
		
		
	}
	
	
	@RequestMapping(value = "/recon/OldImgBna/{sno}",method = RequestMethod.GET,headers = "Accept=application/json")
	public BNARecyclerReconReport getOldImgBNA(@PathVariable int sno)
	{
		return bnaRecycleRepo.findOne(sno);	
	}
	
	@RequestMapping(value = "/recon/BnaNewImg", method = RequestMethod.POST, headers = "Accept=application/json")
	public void bnaUpdate(@RequestBody BNARecyclerReconReport bna) 
	{
		bnaRecycleRepo.save(bna);
	}
	
	@RequestMapping(value = "/recon/getBNARecyclerReconReport/{txndate}/{activityType}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<BNARecyclerReconReport> getBNARecyclerReconReport(@PathVariable String txndate,@PathVariable String activityType)
	{
		 return bnaRecycleRepo.getBnaList(txndate,activityType);
	}
	
	@RequestMapping(value = "/recon/getBNARecyclerReconReportNV/{txndate}/{activityType}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<BNARecyclerReconReport> getBNARecyclerReconReportNV(@PathVariable String txndate,@PathVariable String activityType)
	{
		 activityType="Non - Vaulting";
		 return bnaRecycleRepo.getBnaList(txndate,activityType);
	}
	
	@RequestMapping(value = "/recon/getVaulWiseTotal/{frmdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<Object[]> getVaulWiseTotal(@PathVariable String frmdate)
	{
		 return bnaRecycleRepo.getVaulWiseTotal(frmdate);
	}
	
	@RequestMapping(value = "/recon/getVaulWiseTotal/{frmdate}/{todate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<Object[]> getVaulWiseTotal(@PathVariable String frmdate,@PathVariable String todate)
	{
		 return bnaRecycleRepo.getVaulWiseTotal(frmdate,todate);
	}
	
	@RequestMapping(value = "/recon/getBNARecyclerReconReportWithBNAID/{txndate}/{activityType}/{bnaId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<BNARecyclerReconReport> getBNARecyclerReconReportWithBNAID(@PathVariable String txndate,
			@PathVariable String activityType,@PathVariable String bnaId)
	{
		 return bnaRecycleRepo.getBnaList2(txndate,activityType,bnaId);
	}
	
	@RequestMapping(value = "/deleteBNALastStan/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void deleteBNALastStan(@PathVariable String dateYFNS) 
	{
		String txndateval=dateYFNS.substring(6,8)+"/"+dateYFNS.substring(4,6)+"/"+dateYFNS.substring(0,4);
		lastStanRepo.initialStanUpd(txndateval);
		lastStanRepo.deleteBNALastStan(dateYFNS);
	}
	
	@RequestMapping(value = "/insertBNALastStan/{dateDFWS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void insertBNALastStan(@PathVariable String dateDFWS) 
	{
		lastStanRepo.insertBNALastStan(dateDFWS);
	}
	
	@RequestMapping(value = "/updateBNALastStan1/{dateYFNS}/{dateDFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan1(@PathVariable String dateYFNS,@PathVariable String dateDFNS) 
	{
		lastStanRepo.updateBNALastStan1(dateYFNS,dateDFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan2/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan2(@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan2(dateYFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan3/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan3(@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan3(dateYFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan4/{julianDate}/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan4(@PathVariable String julianDate,@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan4(julianDate,dateYFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan5/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan5(@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan5(dateYFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan6/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan6(@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan6(dateYFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan7/{dateYFNS}/{dateDFWS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan7(@PathVariable String dateYFNS,@PathVariable String dateDFWS) 
	{
		lastStanRepo.updateBNALastStan7(dateYFNS,dateDFWS);
	}
	
	@RequestMapping(value = "/updateBNALastStan8/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan8(@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan8(dateYFNS);
	}
	
	@RequestMapping(value = "/updateBNALastStan9/{dateYFNS}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateBNALastStan9(@PathVariable String dateYFNS) 
	{
		lastStanRepo.updateBNALastStan9(dateYFNS);
	}	
	
	@RequestMapping(value = "/getBNALastStanValueUsingATM/{txndate}/{atmid}")
	public List<BNALastStanReport> getBNALastStanValueUsingATM(@PathVariable String txndate,@PathVariable String atmid)
	{
		return lastStanRepo.getBNALastStanValueUsingATM(txndate,atmid);
	}
	
	@RequestMapping(value = "/getBNALastStanValue/{txndate}")
	public List<BNALastStanReport> getBNALastStanValue(@PathVariable String txndate)
	{
		return lastStanRepo.getBNALastStanValue(txndate);
	}
	
	@RequestMapping(value = "/getLastStanValueFORBNAUPDATE/{tDate}/{atmid}")
	public BNALastStanReport getLastStanValueFORBNAUPDATE(@PathVariable String tDate,@PathVariable String atmid)
	{
		return lastStanRepo.getLastStanValue(tDate, atmid);
	}
	
	@RequestMapping(value = "/getNextStanValueFORBNAUPDATE/{tDate}/{atmid}")
	public BNALastStanReport getNextStanValueFORBNAUPDATE(@PathVariable String tDate,@PathVariable String atmid)
	{
		return lastStanRepo.getNextStanValue(tDate, atmid);
	}
	
	@RequestMapping(value = "/getBNAOldImg/{sno}")
	public BNALastStanReport getOldStan(@PathVariable Integer sno) 
	{
		return lastStanRepo.findOne(sno);
	}
	
	@RequestMapping(value = "/BNAlaststanNewImg", method = RequestMethod.POST, headers = "Accept=application/json")
	public void lastStanUpdate1(@RequestBody BNALastStanReport lsr) 
	{
		lastStanRepo.save(lsr);
	}
	
	
	@RequestMapping(value = "/recon/getDetBNARecyclerReconReport/{bool}/{frmdate}/{todate}/{bnaId}/{vornv}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<BNARecyclerReconReport> getBNARecyclerReconReport(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaId,@PathVariable String vornv)
	{
		if(bool.equals("00"))
		{
			return bnaRecycleRepo.getBNARecyclerReconReport00(frmdate,vornv);
		}
		else if(bool.equals("01"))
		{
			return bnaRecycleRepo.getBNARecyclerReconReport01(frmdate, vornv, bnaId);
		}
		else if(bool.equals("10"))
		{
			return bnaRecycleRepo.getBNARecyclerReconReport10(frmdate, todate, vornv);
		}
		else
		{
			return bnaRecycleRepo.getBNARecyclerReconReport11(frmdate, todate, vornv, bnaId);
		}
		 
	}
	
	
	@RequestMapping(value = "/getBNALastStanVal/{bool}/{frmdate}/{todate}/{bnaId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<BNALastStanReport> getBNALastStanVal(@PathVariable String bool,@PathVariable String frmdate
			,@PathVariable String todate,@PathVariable String bnaId)
	{
		if(bool.equals("00"))
		{
			return lastStanRepo.getBNALastStanVal00(frmdate);
		}
		else if(bool.equals("01"))
		{
			return lastStanRepo.getBNALastStanVal01(frmdate, bnaId);
		}
		else if(bool.equals("10"))
		{
			return lastStanRepo.getBNALastStanVal10(frmdate, todate);
		}
		else
		{
			return lastStanRepo.getBNALastStanVal11(frmdate, todate, bnaId);
		}
		 
	}
	
	
	
	@RequestMapping(value = "/getBNACBRList/{curRecDate}")
	public List<BNACRACLStatus> getBNACBRList(@PathVariable String curRecDate)
	{
		return bnacbrRepo.getBNACBRList(curRecDate);
	}
	
	@RequestMapping(value = "/markBNAInSummaryReport",method = RequestMethod.POST,headers = "Accept=application/json")
	public String markBNAInSummaryReport(@RequestBody String[] vals) throws JsonParseException, JsonMappingException, IOException
	{

		for (int i = 0; i < vals.length; i++) 
		{
			System.out.println(vals[i]);
			String[] lsr = vals[i].split("\\|");
			
			String recondate  = lsr[1].substring(6,8)+"-"+lsr[1].substring(4,6)+"-"+lsr[1].trim().substring(0,4);
			String bnaId      = lsr[4].trim();
			String fullAmount = lsr[5].trim();
			
			bnaRecycleRepo.markucInSummary(fullAmount, recondate, bnaId);
		}

		return "CHANGED IN SUMMARY REPORT";	
	}
	
	@RequestMapping(value = "/recon/getBNATOTALEXCESS/{activityType}/{recondate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public String getBNATOTALEXCESS(@PathVariable String activityType,@PathVariable String recondate)
	{
		 return bnaRecycleRepo.getBNATOTALEXCESS(recondate, activityType);
	}
}
