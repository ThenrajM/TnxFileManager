package com.netz.ReconTxns.Service.Impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.ATMIT;
import com.netz.ReconTxns.Repository.ATMITRepository;
import com.netz.ReconTxns.Service.ATMITService;

@Service
public class ATMITServiceImpl implements ATMITService 
{
	@Autowired
	private ATMITRepository ATMITRepo;
	
	/*public void save(ATMIT atit) 
	{
		ATMITRepo.save(atit);
	}*/
	
	public void save(List<ATMIT> atit) 
	{
		System.out.println("saved");
		ATMITRepo.save(atit);
	}	
	
	public long getCount()
	{
		return ATMITRepo.count();
	}
	
	public List<ATMIT> getTxn(String date,int timeFrm,int timeTo) 
	{
		List<ATMIT> list=null;
		Iterator<ATMIT> itr=ATMITRepo.findAll().iterator();
		ATMIT atit=new ATMIT();
		list=new ArrayList<ATMIT>();
		while(itr.hasNext())
		{
			atit=(ATMIT) itr.next();
			if((atit.getTxndate().equals(date)) && (Integer.parseInt(atit.getTxntime())>timeFrm && Integer.parseInt(atit.getTxntime())<timeTo))
			{
				list.add(atit);
			}
		}
		return list;
	}

	public ATMIT getOne(int id) 
	{
		return ATMITRepo.findOne(id);
	}

	@Override
	public List<ATMIT> getAtitTxn(String origin, String dest, String curRecDate, String oOrD) 
	{
		List<ATMIT> list=null;
		Iterator<ATMIT> itr=ATMITRepo.findAll().iterator();
		ATMIT atit=new ATMIT();
		list=new ArrayList<ATMIT>();
		while(itr.hasNext())
		{
			atit=(ATMIT) itr.next();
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
