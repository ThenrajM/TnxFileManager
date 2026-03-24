package com.netz.ReconTxns.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.MasterConsolidateIss;
import com.netz.ReconTxns.Model.MASTERIT;
import com.netz.ReconTxns.Repository.TMBMASTERCARDISSRepository;

@RestController
@RequestMapping(value="/TMBMASTER")
public class TMBMasterIssReportController 
{
    @Autowired
    private TMBMASTERCARDISSRepository MasterCardRepo;

    // CC Report
    @RequestMapping(value="/getAllMasterISS/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<MASTERIT> getAllMasterISS(@PathVariable String curRecDate)
    {
        return MasterCardRepo.getAllMasterISS(curRecDate);
    }
    
    
    @RequestMapping(value="/masterIssConsolidate/{name}/{curRecDate}/{con}",method=RequestMethod.GET, headers="Accept=application/json")
    public void MasterCardSaveList(@PathVariable String name, @PathVariable String curRecDate, @PathVariable String con) throws Exception
    {
        con = con.replaceAll("\\|", "\\/");
        MasterConsolidateIss MCconsolidate = new MasterConsolidateIss();
        MCconsolidate.convert(name, MasterCardRepo, curRecDate, con);
    }

    @RequestMapping(value="/MASTERMisMatchReports01/{Todate}/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList01(@PathVariable String Todate,@PathVariable String curRecDate)
    {
        return MasterCardRepo.MASTERMisMatchReports01(curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports02/{Todate}/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList02(@PathVariable String Todate,@PathVariable String curRecDate)
    {
        return MasterCardRepo.MASTERMisMatchReports02(curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports03/{Todate}/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList03(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return MasterCardRepo.MASTERMisMatchReports03(curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports04/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList04(@PathVariable String curRecDate)
    {
        return MasterCardRepo.MASTERMisMatchReports04(curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports05/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList05(@PathVariable String curRecDate) 
    {
        return MasterCardRepo.MASTERMisMatchReports05(curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports06/{Todate}/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList06(@PathVariable String Todate,@PathVariable String curRecDate)
    {
        return this.MasterCardRepo.MASTERMisMatchReports06(Todate,curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports07/{Todate}/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList07(@PathVariable String Todate,@PathVariable String curRecDate)
    {
        return MasterCardRepo.MASTERMisMatchReports07(Todate,curRecDate);
    }

    @RequestMapping(value="/MASTERMisMatchReports08/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMCMisMatchList08(@PathVariable String curRecDate) 
    {
        List<Object[]> SwitchList = MasterCardRepo.MASTERMisMatchReports08(curRecDate);
        List <Object[]> MasterList = MasterCardRepo.MASTERMisMatchReports09(curRecDate);
        SwitchList.addAll(MasterList);
        return SwitchList;
    }
    
    
    @RequestMapping(value={"/MASTERMisMatchReports10/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getMisMacthNotinMIS(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
        return MasterCardRepo.MasterMisMatchReportsNotinMIS(Todate,curRecDate);
    }
    
    @RequestMapping(value={"/MASTERMisMatchReports11/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> MASTERMisMatchReportsNotInCoreAndSwitch(@PathVariable String curRecDate) 
    {
        return MasterCardRepo.MASTERMisMatchReportsNotInCoreAndSwitch(curRecDate);
    }
    
    @RequestMapping(value={"/MASTERMisMatchReports12/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> MASTERMisMatchReportsDupSale(@PathVariable String curRecDate) 
    {
        return MasterCardRepo.MASTERMisMatchReportsDupSale(curRecDate);
    }
    
    
   // *****************RFUND TRANSACTION UPDATE ******************
    
    @RequestMapping(value={"/MasterUpdateRefundtxns"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void MasterUpdateRefundtxns() 
    {
    	MasterCardRepo.MasterUpdateRefundtxns();
    }
    
    @RequestMapping(value={"/MasterUpdateRecontxns/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void MasterUpdateRecontxns(@PathVariable String curRecDate) 
    {
    	MasterCardRepo.HostSwitchUpdate(curRecDate);
    	MasterCardRepo.HostSwitchUpdate1(curRecDate);
    }
    
    // ********************* MASTER T112 REPORT  ***********************
    
    @RequestMapping(value="/MASTERT112Report/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<MASTERIT> MASTERT112Report(@PathVariable String curRecDate)
    {
        return MasterCardRepo.getAllMasterISS(curRecDate);
    }
    
    @RequestMapping(value="/MASTERT112IntlDCReport/{frmdate}/{todate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<MASTERIT> MASTERT112IntlDCReport(@PathVariable String frmdate,@PathVariable String todate)
    {
        return MasterCardRepo.MASTERT112IntlDCReport(frmdate,todate);
    }
    
    @RequestMapping(value="/MASTERT112DomDCReport/{frmdate}/{todate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<MASTERIT> MASTERT112DomDCReport(@PathVariable String frmdate,@PathVariable String todate)
    {
        return MasterCardRepo.MASTERT112DomDCReport(frmdate,todate);
    }
    
    
    // *********** OVER ALL REPORTS *************
    
    // IN CORE NOT IN MIS
    
    @RequestMapping(value={"/MasterInCoreNotInMISMonthlyReport/{frmdate}/{todate}/{PrvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> MasterInCoreNotInMISMonthlyReport(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String PrvDate) 
    {
        return MasterCardRepo.MasterInCoreNotInMISMonthlyReport(frmdate,todate,PrvDate);
    }
    
    
    
    // ********** INTL MASTER JOURNAL WITH  CONVERTION RATE
    
    @RequestMapping(value="/getMasterIntlConvRatelist/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMasterIntlConvRatelist(@PathVariable String curRecDate)
    {
    	
    	List<Object[]> FinalSaleList = new ArrayList<Object[]>();
    	FinalSaleList=MasterCardRepo.getMasterIntlConvRatelist(curRecDate);
    	FinalSaleList.addAll(MasterCardRepo.getMasterIntlConvRatelist01(curRecDate));
    	
        return FinalSaleList;
    }
    
    @RequestMapping(value="/getMasterIntlConvRateRefundList/{curRecDate}", method=RequestMethod.GET, headers="Accept=application/json")
    public List<Object[]> getMasterIntlConvRateRefundList(@PathVariable String curRecDate)
    {
    	List<Object[]> FinalRefunList = new ArrayList<Object[]>();
    	FinalRefunList = MasterCardRepo.getMasterIntlConvRateRefundList(curRecDate);
    	FinalRefunList.addAll(MasterCardRepo.getMasterIntlConvRateRefundList01(curRecDate));
    	
        return FinalRefunList;
    }
}