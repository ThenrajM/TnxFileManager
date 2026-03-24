package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.ATMArrival;
import com.netz.ReconTxns.Model.CashClearedCount;
import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Repository.CashClearedCountRepository;
import com.netz.ReconTxns.Repository.CounterFeitRepository;
import com.netz.ReconTxns.Repository.EJITRepository;
import com.netz.ReconTxns.Repository.TMBATMArrivalRepository;
import com.netz.ReconTxns.Repository.TMBATMRepository;

@RestController
@RequestMapping(value={"/TMBATM"})
public class TMBAtmArrivalReportController 
{
    @Autowired
    private TMBATMRepository AtmRepo;
    @Autowired
    private TMBATMArrivalRepository AtmArrRepo;

    @Autowired
 	private CashClearedCountRepository cashclearedcountRepo;

    @Autowired
 	private CounterFeitRepository counterfeitRepo;
    

    @Autowired
    private EJITRepository ejRepo;
    
    @RequestMapping(value={"/getLastBalances/{prevDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<EJIT> getLastBalances(@PathVariable String prevDate) 
    {
        return ejRepo.getLastBalances(prevDate);
    }
    
    @RequestMapping(value={"/getAtmArrivalList/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getAtmArrivalList(@PathVariable String curRecDate) 
    {
        return AtmRepo.getAtmArrivalList(curRecDate);
    }

    @RequestMapping(value={"/getBnaArrivalList/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getBnaArrivalList(@PathVariable String curRecDate) 
    {
        return AtmRepo.getBnaArrivalList(curRecDate);
    }
    
    @RequestMapping(value={"/getAtmArrivalListfull/{curRecDate}/{TerminalType}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<ATMArrival> getAtmArrivalListfull(@PathVariable String curRecDate,@PathVariable String  TerminalType) 
    {
        return AtmArrRepo.getAtmArrivalListFull(curRecDate,TerminalType);
    }

    @RequestMapping(value={"/getCashClearedCountList/{ccdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
 	public List<CashClearedCount> getCashClearedCountList(@PathVariable("ccdate") String ccdate) 
 	{
 		return cashclearedcountRepo.getCashClearedCountList(ccdate);
 	}
    
    @RequestMapping(value={"/getCounterFietList/{receiveddate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
 	public List<Object[]> getCounterFietList(@PathVariable("receiveddate") String receiveddate) 
 	{
 		return counterfeitRepo.getCounterFietList(receiveddate);
 	}
}
