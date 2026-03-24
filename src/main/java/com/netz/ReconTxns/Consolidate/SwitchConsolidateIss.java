package com.netz.ReconTxns.Consolidate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.netz.ReconTxns.Model.SwiTestTable;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.SwitchTestRepository;

public class SwitchConsolidateIss 
{
	public void convert(String name,String inst,SwitchTestRepository swiTestRepo,SWITCHITRepository switRepo) throws Exception
	{
		try
		{
			DayOfYear doy=new DayOfYear();
	        Map<Integer,Boolean> map=new HashMap<Integer,Boolean>();
			List<SwiTestTable> list = (List<SwiTestTable>) swiTestRepo.findAll();
			//List<SwiTestTable> newlist= list.stream().filter(u -> u.getFileName().contains(date)).collect(Collectors.toList());
			Iterator<SwiTestTable> itr = list.iterator();
			SwiTestTable visaIssFile=null;
		    SwitchIT viit=null;
		    int sno=0;
		    List<SwitchIT> visaList=new ArrayList<SwitchIT>();
			while(itr.hasNext())
			{
				visaIssFile=(SwiTestTable) itr.next();
				if(visaIssFile.getFileName().contains("SWITCHIS"))
				{
					sno=sno+1;
					viit=new SwitchIT();
					viit.setAmount(visaIssFile.getDe4());
					viit.setCardNum(visaIssFile.getDe2());
					viit.setTxndate(doy.yearFirst("20"+visaIssFile.getDe12().substring(0,6)));
					viit.setTxntime(visaIssFile.getDe12().substring(6,12));
					viit.setByWhom(name);
					viit.setDefaultcurr(visaIssFile.getDe49());
					
					viit.setStan(visaIssFile.getStan());
					if(visaIssFile.getDe3().substring(0,2).equals("00"))
					{
						viit.setTxntype("P");
					}
					else
					{
						viit.setTxntype(visaIssFile.getDe3().substring(0,2));
					}
					
					viit.setExtractedFrom(visaIssFile.getFileName());
					viit.setReceiveddate(doy.dateFirst(visaIssFile.getFileName().substring(8,16)));
					viit.setRecondate(viit.getReceiveddate());
					
					int temp=Integer.parseInt(visaIssFile.getDe2().substring(0,6));
	            	Boolean b = false;
	            	b=map.get(temp);
	            	System.out.println(b);
	            	
	            	if(visaIssFile.getDe41().contains("MSC"))
	            	{
	            		viit.setOriginicid("MC1");
	            		viit.setReceivedFrm("MC1");
	            		viit.setDesticid("H01");
	    	            viit.setForwardTo("H01");
	    	            viit.setI_a("I");
	            	}
	            	else if(visaIssFile.getDe41().contains("VSA"))
	            	{
	            		viit.setOriginicid("V01");
	            		viit.setReceivedFrm("V01");
	            		viit.setDesticid("H01");
	    	            viit.setForwardTo("H01");
	    	            viit.setI_a("I");
	            	}
	            	else if(visaIssFile.getDe41().contains("NFS"))
	            	{
	            		viit.setOriginicid("NF1");
	            		viit.setReceivedFrm("NF1");
	            		viit.setDesticid("H01");
	    	            viit.setForwardTo("H01");
	    	            viit.setTxntype("W");
	    	            viit.setI_a("I");
	            	}

					viit.setInstid(inst);
					viit.setEntityId(visaIssFile.getDe41());
					
					viit.setRemarks(LocalDateTime.now().toString());
					
					viit.setRrn(visaIssFile.getDe31());
					viit.setTxnid(viit.getEntityId()+viit.getTxndate()+viit.getStan()
						+viit.getOriginicid()+viit.getDesticid());
					
					String num="0000000";
					String strSno=Integer.toString(sno);
					viit.setKeyId(viit.getTxndate()+"01"+num.substring(0,8-strSno.trim().length())+strSno+viit.getI_a());
					visaList.add(viit);
				}
				
			}
			switRepo.save(visaList);
		    System.out.println("CONSOLIDATED");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
}
