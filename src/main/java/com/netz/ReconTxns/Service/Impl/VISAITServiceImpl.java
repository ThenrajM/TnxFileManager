package com.netz.ReconTxns.Service.Impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Repository.VISAITRepository;
import com.netz.ReconTxns.Service.VISAITService;

@Service
public class VISAITServiceImpl implements VISAITService 
{
	@Autowired
	private VISAITRepository VISAITRepo;
	
	/*public void save(VISAIT atit) 
	{
		VISAITRepo.save(atit);
	}*/
	
	public void save(List<VISAIT> atit) 
	{
		System.out.println("saved");
		VISAITRepo.save(atit);
	}	
	
	public long getCount()
	{
		return VISAITRepo.count();
	}
	
	public List<VISAIT> getTxn(String date,int timeFrm,int timeTo) 
	{
		List<VISAIT> list=null;
		Iterator<VISAIT> itr=VISAITRepo.findAll().iterator();
		VISAIT atit=new VISAIT();
		list=new ArrayList<VISAIT>();
		while(itr.hasNext())
		{
			atit=(VISAIT) itr.next();
			if((atit.getTxndate().equals(date)) && (Integer.parseInt(atit.getTxntime())>timeFrm && Integer.parseInt(atit.getTxntime())<timeTo))
			{
				list.add(atit);
			}
		}
		return list;
	}

	public VISAIT getOne(int id) 
	{
		return VISAITRepo.findOne(id);
	}

	@Override
	public List<VISAIT> getAtitTxn(String origin, String dest, String curRecDate, String oOrD) 
	{
		List<VISAIT> list=null;
		Iterator<VISAIT> itr=VISAITRepo.findAll().iterator();
		VISAIT atit=new VISAIT();
		list=new ArrayList<VISAIT>();
		while(itr.hasNext())
		{
			atit=(VISAIT) itr.next();
			if(oOrD.equals("O"))
			{
				if((atit.getOriginicid().equals(origin)) && (atit.getDesticid().equals(dest)) && (atit.getRecondate().equals(curRecDate) || atit.getoReconday().equals("0000")))
				{
					list.add(atit);
				}
			}
		}
		return list;
	}
}
