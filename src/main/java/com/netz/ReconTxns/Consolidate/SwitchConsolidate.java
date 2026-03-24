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

public class SwitchConsolidate 
{
	public void convert(String name,String inst,SwitchTestRepository swiTestRepo,SWITCHITRepository switRepo) throws Exception
	{
		try
		{
			DayOfYear doy=new DayOfYear();
	        Map<Integer,Boolean> map=new HashMap<Integer,Boolean>();
	        map.put(548089, true);
			map.put(567151, true);
			map.put(567260, true);
			map.put(577184, true);
			map.put(586822, true);
			map.put(495261, true);
			map.put(431697, true);
			map.put(436131, true);
			map.put(453308, true);
			map.put(492669, true);
			map.put(606065, true);
			map.put(600439, true);
			map.put(613316, true);
			map.put(628787, true);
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
				if(visaIssFile.getFileName().contains("SWITCHAQ"))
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
					viit.setEntityId(visaIssFile.getDe41());
					
					int temp=Integer.parseInt(visaIssFile.getDe2().substring(0,6));
	            	Boolean b = false;
	            	b=map.get(temp);
	            
	            	if(b==null)
	            	{
	            		b=false;
	            	}
	            	            	
	            	if(b)
	            	{
	        			viit.setDesticid("H01");
	    	            viit.setForwardTo("H01");
	            	}
	        		else
	        		{
	        			if(visaIssFile.getDe41().contains("P1AD"))
	        			{
	        				if(viit.getCardNum().startsWith("4"))
	            			{
	            				viit.setDesticid("V01");
		    	            	viit.setForwardTo("V01");
	            			}
	            			else
	            			{
	            				viit.setDesticid("MC1");
		    	            	viit.setForwardTo("MC1");
	            			}
	        			}else if(visaIssFile.getDe41().contains("S1AD"))
	        			{
	        				viit.setDesticid("NF1");
	    	            	viit.setForwardTo("NF1");
	    	            	viit.setTxntype("W");
	        			}
	        		}
	            	       
	            	viit.setI_a("A");
	            	viit.setInstid(inst);
	            	
	            	if(visaIssFile.getDe41().contains("P1AD"))
	            	{
	            		viit.setOriginicid("P01");
	            		viit.setReceivedFrm("P01");
	            	}else
        			{
	            		viit.setOriginicid("A01");
	            		viit.setReceivedFrm("A01");
	            		viit.setTxntype("W");
        			}

					viit.setInstid(inst);
					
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
	
			switRepo.saveMC();
			switRepo.saveVISA();
		    System.out.println("CONSOLIDATED");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
}
