package com.netz.ReconTxns.Controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.SnoTable;
import com.netz.ReconTxns.Repository.SnoTableRepository;

@RestController
@RequestMapping("/recon")
public class SnoTableController 
{	
	@Autowired
	private SnoTableRepository snoTabRepo;
	
	@RequestMapping(value="/saveSnoValue",method=RequestMethod.POST)
	public void saveSnoValues(@RequestBody SnoTable sno)
	{
		snoTabRepo.save(sno);
	}
	

	@RequestMapping(value="/getSnoValue/{curRecDate}/{tableName}",method=RequestMethod.GET)
	public int getSnoValue(@PathVariable String curRecDate,@PathVariable String tableName) throws Exception
	{
		//return Integer.parseInt(snoTabRepo.getSno(curRecDate, tableName))+1;
		int serialNum=0;
		List<SnoTable> list=(List<SnoTable>) snoTabRepo.findAll();
		List<SnoTable> newList=list.stream()
				.filter(u->u.getTableName().equals(tableName) & u.getCurRecDate().equals(curRecDate))
				.collect(Collectors.toList());
		
		if(newList.size()<=0)
		{
			serialNum=0;
		}
		else
		{
			SnoTable sno=null;
			
			for(int i=0;i<newList.size();i++)
			{
				sno=(SnoTable) newList.get(i);
				serialNum=Integer.parseInt(sno.getSerialNum());
			}
		}
		return serialNum;
	}
	
	@RequestMapping(value="/updateSnoTable/{tableName}/{curRecDate}/{serialNum}/{user}",method=RequestMethod.GET)
	public void updateSnoTable(@PathVariable String tableName,
			 @PathVariable String curRecDate,
			 @PathVariable String serialNum,
			 @PathVariable String user) throws Exception
	{
		List<SnoTable> list=(List<SnoTable>) snoTabRepo.findAll();
		List<SnoTable> newList=list.stream()
				.filter(u->u.getTableName().equals(tableName) & u.getCurRecDate().equals(curRecDate))
				.collect(Collectors.toList());
		
		if(newList.size()<=0)
		{
			SnoTable sno=new SnoTable();
			sno.setCurRecDate(curRecDate);
			sno.setSerialNum(serialNum);
			sno.setTableName(tableName);
			sno.setByWhom(user);
			sno.setRemarks(LocalDateTime.now().toString());
			
			snoTabRepo.save(sno);
		}
		else
		{
			SnoTable sno=null;
			for(int i=0;i<newList.size();i++)
			{
				sno=(SnoTable) newList.get(i);
				sno.setSerialNum(serialNum);
				sno.setByWhom(user);
				sno.setRemarks(LocalDateTime.now().toString());
				snoTabRepo.save(sno);
			}
		}
		
	}

}