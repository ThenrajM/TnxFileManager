
package com.netz.ReconTxns.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBMasterReconRepository;
import com.netz.ReconTxns.Repository.TMBVisaReconRepository;

@RestController
@RequestMapping(value={"/TMBRecon"})
public class TMBISSReconController 
{
    @Autowired
    private TMBMasterReconRepository MasterRecon;
    
    @Autowired
    private TMBVisaReconRepository VisaRecon;

 
    @RequestMapping(value={"/VisaReconIss1/{ReconDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void VisaReconIss1(@PathVariable String ReconDate) 
    {
    	VisaRecon.VisaReconIss1(ReconDate);
    }
    
    @RequestMapping(value={"/VisaReconIss2/{ReconDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void VisaReconIss2(@PathVariable String ReconDate) 
    {
    	VisaRecon.VisaReconIss2(ReconDate);
    }
    
    @RequestMapping(value={"/MasterReconIss1/{ReconDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void MasterReconIss1(@PathVariable String ReconDate) 
    {
    	MasterRecon.MasterReconIss1(ReconDate);
    }
    
    @RequestMapping(value={"/MasterReconIss2/{ReconDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void MasterReconIss2(@PathVariable String ReconDate) 
    {
    	MasterRecon.MasterReconIss2(ReconDate);
    }
    
}

