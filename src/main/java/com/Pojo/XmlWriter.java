package com.Pojo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.netz.ReconTxns.Model.JournalEntries;

public class XmlWriter 
{
	public List<VOUCHER> getVoucher(List<JournalEntries> jList) throws Exception
	{				
		int count=0;
		int i=0;
		List<VOUCHER> voucherList=new ArrayList<VOUCHER>();
		try
		{	
			Iterator<JournalEntries> itr = jList.iterator();
			JournalEntries je=null;
			List<ALLLEDGERENTRIES> ledgerEntries=new ArrayList<ALLLEDGERENTRIES>();
			
			while(itr.hasNext())
			{
				je=(JournalEntries) itr.next();
				ALLLEDGERENTRIES entry=new ALLLEDGERENTRIES();
				if(Integer.parseInt(je.getAmount())>0)
				{
					count=count+1;
					if(je.getcOrD().contains("Cr"))
					{
						String ledgerName="";
						if(!je.getMajorHead().equals("S01") & je.getSubHead().trim().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("0"))
						{
							ledgerName=je.getMajorHead();
						}
						else if(!je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("3"))
						{
							ledgerName=je.getMajorHead()+"-"+je.getChannel()+"-3";
						}
						else if(je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("0"))
						{
							ledgerName=je.getMajorHead()+"-"+je.getChannel()+"-0";
						}
						else if(je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("3"))
						{
							ledgerName=je.getMajorHead()+"-"+je.getChannel()+"-3";
						}
						
						if(ledgerName.equals("NF1"))
						{
							ledgerName="NFS";
						}
						else if(ledgerName.equals("A01"))
						{
							ledgerName=je.getEntityId();
						}
						else if(ledgerName.equals("H01"))
						{
							ledgerName="Host";
						}
						entry.setLEDGERNAME(ledgerName);
						entry.setISDEEMEDPOSITIVE("Yes");
						entry.setAMOUNT(je.getAmount());
					}
					else if(je.getcOrD().contains("Dr"))
					{
						String ledgerName="";
						if(!je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("0"))
						{
							ledgerName=je.getMajorHead();
						}
						else if(!je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("3"))
						{
							ledgerName=je.getMajorHead()+"-"+je.getChannel()+"-3";
						}
						else if(je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("0"))
						{
							ledgerName=je.getMajorHead()+"-"+je.getChannel()+"-0";
						}
						else if(je.getMajorHead().equals("S01") & je.getSubHead().substring(je.getSubHead().length()-1,je.getSubHead().length()).contains("3"))
						{
							ledgerName=je.getMajorHead()+"-"+je.getChannel()+"-3";
						}
						
						if(ledgerName.equals("NF1"))
						{
							ledgerName="NFS";
						}
						else if(ledgerName.equals("A01"))
						{
							ledgerName=je.getEntityId();
						}
						else if(ledgerName.equals("H01"))
						{
							ledgerName="Host";
						}
						
						entry.setLEDGERNAME(ledgerName);
						entry.setISDEEMEDPOSITIVE("No");
						entry.setAMOUNT("-"+je.getAmount());
					}
					ledgerEntries.add(entry);
					if(count==2)
					{
						VOUCHER voucher0=new VOUCHER();
				        voucher0.setDATE("20140401");
				        voucher0.setNARRATION("Voucher Testing");
				        voucher0.setVOUCHERTYPENAME("Payment");
				        voucher0.setALLLEDGERENTRIES(ledgerEntries);
				        voucherList.add(voucher0);
				        
						count=0;
						ledgerEntries=new ArrayList<ALLLEDGERENTRIES>();
					}
					System.out.println("RECORD "+ (i++) +"is DONE");
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}return voucherList;
	}
}
