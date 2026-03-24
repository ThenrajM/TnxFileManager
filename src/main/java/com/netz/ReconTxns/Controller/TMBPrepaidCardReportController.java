package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBPrepaidCardRepository;

@RestController
@RequestMapping(value={"/TMBPP"})
public class TMBPrepaidCardReportController 
{

	@Autowired
    TMBPrepaidCardRepository PrepaidRepo;
	
	  @RequestMapping(value={"/GetRupayPrepaidTxns/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> GetRupayPrepaidTxns(@PathVariable ("frmdate") String frmdate) 
	  {
	      return PrepaidRepo.GetRupayPrepaidTxns(frmdate);
	  }
	  

	  @RequestMapping(value={"/GetNfsPrepaidTxns/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> GetNfsPrepaidTxns(@PathVariable ("frmdate") String frmdate) 
	  {
	      return PrepaidRepo.GetNfsPrepaidTxns(frmdate);
	  }
	 

	 
}
