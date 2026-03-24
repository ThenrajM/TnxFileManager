package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Pojo.JaxbMain;
import com.netz.ReconTxns.Model.JournalEntries;
import com.netz.ReconTxns.Repository.JournalRepository;

@RestController
public class InfoController 
{
	@Autowired
	private JournalRepository jr;
	
	@RequestMapping("/info")
	public String infoMsg()
	{
		return "Welcome to SmartRECON";
	}
	
	@RequestMapping("/xmlConvert")
	public String xmlConvert() throws Exception
	{
		JaxbMain jm=new JaxbMain();
		List<JournalEntries> jList=(List<JournalEntries>) jr.findAll();
		return jm.xmlConvert(jList);
	}
	
	@RequestMapping("/getJournal")
	public List<JournalEntries> xmlConver1() throws Exception
	{
		return (List<JournalEntries>) jr.findAll();
	}
}
