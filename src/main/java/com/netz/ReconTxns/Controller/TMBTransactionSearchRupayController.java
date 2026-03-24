package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.RUPAYIT;
import com.netz.ReconTxns.Model.RupayPresentmentTable;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Repository.TMBTransactionSearchRupayRepository;
import com.netz.ReconTxns.Repository.TMBTxnSearchHostITRepository;
import com.netz.ReconTxns.Repository.TMBTxnSearchRupayPresentmentRepository;
import com.netz.ReconTxns.Repository.TMBTxnSearchSwitchITRepository;

@RestController
@RequestMapping("/RupayTxnsSearch")
public class TMBTransactionSearchRupayController 
{
	@Autowired
	private TMBTransactionSearchRupayRepository txnSearchRupayRepo;
	
	@Autowired
	private TMBTxnSearchHostITRepository  TxnsSearchHostRepo;
	
	@Autowired
	private TMBTxnSearchSwitchITRepository  TxnsSearchSwitchRepo;
	
	@Autowired
	private TMBTxnSearchRupayPresentmentRepository  TxnsSearchRupayPresentmentRepo;
	
	@GetMapping("/rupayit/{txndate}/{type}/{keyval}")
	public List<RUPAYIT> txnSearchrpy(@PathVariable("txndate") String txndate,@PathVariable("type") String type,@PathVariable("keyval") String keyval)
	{		
		if(type.equals("rrn"))
		{
			return txnSearchRupayRepo.getTxnSearchRupayIt(txndate,keyval);	
		}
		else if(type.equals("stan"))
		{
			return txnSearchRupayRepo.getTxnSearchRupayIt1(txndate,keyval);	
		}
		return null;	
		
	}	
	
	@GetMapping("/hostit/{keyval}")
	public List<Object[]> txnSearchrpy1(@PathVariable("keyval") String keyval) {
		
			return txnSearchRupayRepo.getTxnSearchhostIt(keyval);		
	}
	
	@GetMapping("/switchit/{keyval}")
	public List<Object[]> txnSearchrpy2(@PathVariable("keyval") String keyval) {
		
			return txnSearchRupayRepo.getTxnSearchswitchIt(keyval);			
	}	

	@GetMapping("/rupaypresentment/{type}/{keyval}")
	public List<Object[]> txnSearchrpy5(@PathVariable("type") String type,@PathVariable("keyval") String keyval)
	{		
		if(type.equals("rrn"))
		{
			return txnSearchRupayRepo.getTxnSearchRprstIt(keyval);	
		}
		else if(type.equals("stan"))
		{
			return txnSearchRupayRepo.getTxnSearchRprstIt1(keyval);	
		}
		return null;	
		
	}
	@GetMapping("/rupayalldisputes/{type}/{keyval}")
	public List<Object[]> txnSearchrpy6(@PathVariable("type") String type,@PathVariable("keyval") String keyval)
	{		
		if(type.equals("rrn"))
		{
			return txnSearchRupayRepo.getTxnSearchRalldispIt(keyval);	
		}
		else if(type.equals("stan"))
		{
			return txnSearchRupayRepo.getTxnSearchRalldispIt1(keyval);	
		}
		return null;	
		
	}	

	// *************** New One *********************
	
	// Presentment
	@RequestMapping(value={"/getTxnsRPARN/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getTxnsRPARN(@PathVariable String txndate,@PathVariable String keyval)
    {
        return txnSearchRupayRepo.getTxnsRPARN(txndate,keyval);
    }
    
    @RequestMapping(value={"/getRupayTxns/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<RUPAYIT> getRupayTxns(@PathVariable String txndate,@PathVariable String keyval)
    {
        return txnSearchRupayRepo.getRupayTxns(txndate,keyval);
    }
    
    
	@RequestMapping(value={"/getTxnsRPDisp/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getTxnsRPDisp(@PathVariable String txndate,@PathVariable String keyval)
    {
        return txnSearchRupayRepo.getTxnsRPDisp(txndate,keyval);
    }
    
    @RequestMapping(value={"/getTxnsGLObj/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getTxnsGLObj(@PathVariable String txndate,@PathVariable String keyval)
    {
        return txnSearchRupayRepo.getTxnsGLObj(txndate,keyval);
    }
	
    @RequestMapping(value={"/getTxnsSwitchObj/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getTxnsSwitchObj(@PathVariable String txndate,@PathVariable String keyval)
    {
        return txnSearchRupayRepo.getTxnsSwitchObj(txndate,keyval);
    }
    
    @RequestMapping(value={"/getTxnsSwitchObjSTAN/{txndate}/{keyval}/{EntityId}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getTxnsSwitchObjSTAN(@PathVariable String txndate,@PathVariable String keyval,@PathVariable String EntityId)
    {
        return txnSearchRupayRepo.getTxnsSwitchObjSTAN(txndate,keyval,EntityId);
    }
    
	
    @RequestMapping(value={"/getTxnsRPObj/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getTxnsRPObj(@PathVariable String txndate,@PathVariable String keyval)
    {
        return txnSearchRupayRepo.getTxnsRPObj(txndate,keyval);
    }
    
    @RequestMapping(value={"/getTxnsGLObjNK/{txndate}/{keyval}/{EntityId}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]>  getTxnsGLObjNK(@PathVariable String txndate,@PathVariable String keyval,@PathVariable String EntityId)
    {
        return txnSearchRupayRepo.getTxnsGLObjNK(txndate,keyval,EntityId);
    }
    
    
 
    // GL
    @RequestMapping(value={"/getRupaySWTxns/{txndate}/{keyval}/{EntityId}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<SwitchIT> getRupaySWTxns(@PathVariable String txndate,@PathVariable String keyval,@PathVariable String EntityId)
    {
        return TxnsSearchSwitchRepo.getRupaySWTxns(txndate,keyval,EntityId);
    }
    
    @RequestMapping(value={"/getRupaySWTxnsRRN/{txndate}/{keyval}/{EntityId}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<SwitchIT> getRupaySWTxnsRRN(@PathVariable String txndate,@PathVariable String keyval,@PathVariable String EntityId)
    {
        return TxnsSearchSwitchRepo.getRupaySWTxnsRRN(txndate,keyval);
    }
    
    @RequestMapping(value={"/getRupayGlTxns/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<HostIT> getRupayGlTxns(@PathVariable String txndate,@PathVariable String keyval)
    {
        return TxnsSearchHostRepo.getRupayGlTxns(txndate,keyval);
    }
    
    @RequestMapping(value={"/getRupayGlTxnsNK/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<HostIT> getRupayGlTxnsNK(@PathVariable String txndate,@PathVariable String keyval)
    {
        return TxnsSearchHostRepo.getRupayGlTxnsNK(txndate,keyval);
    }
    
    @RequestMapping(value={"/getRupayRPTxns/{txndate}/{keyval}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<RupayPresentmentTable> getRupayRPTxns(@PathVariable String txndate,@PathVariable String keyval)
    {
        return TxnsSearchRupayPresentmentRepo.getRupayRPTxns(txndate,keyval);
    }
    
    
    
}
