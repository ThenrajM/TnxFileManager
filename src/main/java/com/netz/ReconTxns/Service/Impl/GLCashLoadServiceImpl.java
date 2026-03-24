package com.netz.ReconTxns.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.GLCash;
import com.netz.ReconTxns.Repository.GLCashRepository;
import com.netz.ReconTxns.Service.GLCashLoadService;

@Service
public class GLCashLoadServiceImpl implements GLCashLoadService 
{
	@Autowired
	private GLCashRepository cashIndentRepo;
	
	public void save(GLCash ci) 
	{
		cashIndentRepo.save(ci);
	}
}
