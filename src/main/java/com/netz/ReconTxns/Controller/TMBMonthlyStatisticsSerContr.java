package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBMonthlyStatisticsRepo;

@RestController
@RequestMapping(value={"/TMBMonth_Stats"})
public class TMBMonthlyStatisticsSerContr 
{
    @Autowired
    private TMBMonthlyStatisticsRepo MonthlyStat;
    
    @RequestMapping(value="/get/{frmDate}/{txnchannel}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getmonthstatsfrm(@PathVariable ("frmDate") String frmDate,@PathVariable ("txnchannel") String txnchannel)
    {
        return MonthlyStat.getmonthstatsfrm(frmDate,txnchannel);
    }
    
    @RequestMapping(value="/get1/{frmDate}/{toDate}/{txnchannel}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getmonthstatsfrmTo(@PathVariable ("frmDate") String frmDate,@PathVariable ("toDate") String toDate,@PathVariable ("txnchannel") String txnchannel)
    {
        return MonthlyStat.getmonthstatsfrmTo(frmDate,toDate,txnchannel);
    }
    
}