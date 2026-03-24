package com.netz.ReconTxns.Service.Impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Repository.EJITRepository;
import com.netz.ReconTxns.Service.EJITService;

@Service
public class EJITServiceImpl implements EJITService 
{
	@Autowired
	private EJITRepository EJITRepo;
	
	/*public void save(EJIT atit) 
	{
		EJITRepo.save(atit);
	}*/
	
	public void save(List<EJIT> atit) 
	{
		System.out.println("saved");
		EJITRepo.save(atit);
	}	
	
	public long getCount()
	{
		return EJITRepo.count();
	}
	
	public List<EJIT> getTxn(String date,int timeFrm,int timeTo) 
	{
		List<EJIT> list=null;
		Iterator<EJIT> itr=EJITRepo.findAll().iterator();
		EJIT atit=new EJIT();
		list=new ArrayList<EJIT>();
		while(itr.hasNext())
		{
			atit=(EJIT) itr.next();
			if((atit.getTxndate().equals(date)) && (Integer.parseInt(atit.getTxntime())>timeFrm && Integer.parseInt(atit.getTxntime())<timeTo))
			{
				list.add(atit);
			}
		}
		return list;
	}

	public EJIT getOne(int id) 
	{
		return EJITRepo.findOne(id);
	}

	@Override
	public List<EJIT> getAtitTxn(String origin, String dest, String curRecDate, String oOrD) 
	{
		List<EJIT> list=null;
		Iterator<EJIT> itr=EJITRepo.findAll().iterator();
		EJIT atit=new EJIT();
		list=new ArrayList<EJIT>();
		while(itr.hasNext())
		{
			atit=(EJIT) itr.next();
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
