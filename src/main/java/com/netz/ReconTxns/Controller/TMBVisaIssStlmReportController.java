
package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBVISAITIssStlmRepository;

@RestController
@RequestMapping(value={"/TMBVISA"})
public class TMBVisaIssStlmReportController 
{
    @Autowired
    private TMBVISAITIssStlmRepository VisaIssRepo;

    @RequestMapping(value={"/getVHMatchList/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMatchList(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.getVHMatchList(curRecDate);
    }

    @RequestMapping(value={"/getVHUnmatchList/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHUnmatchList(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.getVHUnmatchList(curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports01/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList01(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReports01(curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports02/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList02(@PathVariable String Todate,@PathVariable String curRecDate)
    {
        return VisaIssRepo.VisaMisMatchReports02(curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports03/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList03(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReports03(curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports04/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList04(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReports04(curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports05/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList05(@PathVariable String curRecDate)
    {
        return VisaIssRepo.VisaMisMatchReports05(curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports06/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList06(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReports06(Todate,curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports07/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList07(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReports07(Todate,curRecDate);
    }

    @RequestMapping(value={"/VisaMisMatchReports08/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVHMisMatchList08(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReports08(curRecDate);
    }
    
    @RequestMapping(value={"/VisaMisMatchReports09/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> VisaMisMatchReportsNotinMIS(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReportsNotinMIS(Todate,curRecDate);
    }

    
    @RequestMapping(value={"/VisaMisMatchReports11/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> VisaMisMatchReportsNotInCoreAndSwitch(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReportsNotInCoreAndSwitch(curRecDate);
    }
    
    @RequestMapping(value={"/VisaMisMatchReports12/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> VisaMisMatchReportsDupSale(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReportsDupSale(curRecDate);
    }
    
    // Purchase Reversal
    @RequestMapping(value={"/VisaMisMatchReportsPurRev/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> VisaMisMatchReportsPurRev(@PathVariable String curRecDate) 
    {
        return VisaIssRepo.VisaMisMatchReportsPurRev(curRecDate);
    }

    
    
   // *****************RFUND TRANSACTION UPDATE ******************
    
    @RequestMapping(value={"/VisaUpdateRefundtxns"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void VisaUpdateRefundtxns() 
    {
        VisaIssRepo.VisaRefundPendingTxns();
    }
    
    @RequestMapping(value={"/VisaUpdateRecontxns/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void VisaUpdateRecontxns(@PathVariable String curRecDate) 
    {
    	VisaIssRepo.HostSwitchUpdate(curRecDate);
    	VisaIssRepo.HostSwitchUpdate1(curRecDate);
    }
    
    // IC_Fee Report
    @RequestMapping(value={"/getVisaIcFeeReportDC/{frmdate}/{todate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getVisaIcFeeReportDC(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String txntype) 
    {
    	if(txntype.equals("DC"))
    	{
    		return VisaIssRepo.getVisaIcFeeReportDC(frmdate,todate);
    	}else
    	{
    		return VisaIssRepo.getVisaIcFeeReportCC(frmdate,todate);
    	}
        
    }
    
    
    
    // *********** OVER ALL REPORTS *************
    
    // IN CORE NOT IN MIS
    
    @RequestMapping(value={"/VisaInCoreNotInMISMonthlyReport/{frmdate}/{todate}/{PrvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> VisaInCoreNotInMISMonthlyReport(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String PrvDate) 
    {
        return VisaIssRepo.VisaInCoreNotInMISMonthlyReport(frmdate,todate,PrvDate);
    }
}
