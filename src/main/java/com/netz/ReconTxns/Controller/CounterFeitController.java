package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Repository.CounterFeitRepository;

@RestController
@RequestMapping(value = {"/hello"})
public class CounterFeitController 
{
	
    @Autowired
 	private CounterFeitRepository counterfeitRepo;
	
    
//    @GetMapping(value={"/getCounterFietList/{in}"})
    @RequestMapping(value={"/getList"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	public String getTableData()
	{
		return "Hello Gokul";
		
	}

}
