
package com.netz.ReconTxns.Controller;

import java.text.ParseException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.Pojo.JulianToCalendarDate;
import com.netz.ReconTxns.Consolidate.JulianDateConverter;
import com.netz.ReconTxns.Repository.TMBRUPAYISSRepository;
import com.netz.ReconTxns.Repository.TMBRUPAYISSTTUMJournalRepository;

@RestController
@RequestMapping(value={"/TMBRUPAY"})
public class TMBRupayIssReportController 
{
    @Autowired
    private TMBRUPAYISSRepository RupayRepo;
    
    @Autowired
    private TMBRUPAYISSTTUMJournalRepository RupayTTUMRepo;


    @RequestMapping(value={"/RupayIssSummaryReportRP01/{Todate}/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport01(@PathVariable String Todate,@PathVariable String curRecDate,@PathVariable String Tdate) 
    {
        return RupayRepo.getRupayIssSummaryReportRP01(Todate,curRecDate,Tdate);
    }
    
    @RequestMapping(value={"/RupayIssSummaryReportRP02/{Todate}/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport02(@PathVariable String Todate,@PathVariable String curRecDate,@PathVariable String Tdate)
    {
        return RupayRepo.getRupayIssSummaryReportRP02(Todate,curRecDate,Tdate);
    }

    
    @RequestMapping(value={"/RupayIssSummaryReportRP03/{Todate}/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport03(@PathVariable String Todate,@PathVariable String curRecDate, @PathVariable String Tdate) 
    {
        
        List<Object[]> PendinCoreList   =  RupayRepo.getRupayIssSummaryReportRP03(Todate,curRecDate, Tdate);
        List<Object[]> NotInMis         = RupayRepo.getRupayIssSummaryReportNotInMIS(Todate,curRecDate,Tdate);
        PendinCoreList.addAll(NotInMis);
        
        return PendinCoreList;
    }


    @RequestMapping(value={"/RupayIssSummaryReportRP04/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport04(@PathVariable String curRecDate, @PathVariable String Tdate) 
    {
    	List<Object[]> PrePaidList   = null;
    	if(Integer.parseInt(curRecDate)<25010)
    	{
    		PrePaidList   = RupayRepo.getRupayIssSummaryReportRP04(curRecDate);
    	}
    	else
    	{
    		PrePaidList   = RupayRepo.getRupayIssSummaryReportRP04V01(curRecDate);
    	}
    	 //List<Object[]> PrePaidList   = RupayRepo.getRupayIssSummaryReportRP04(curRecDate);
         List<Object[]> CashatposList = RupayRepo.getRupayIssSummaryReportRP14(curRecDate,Tdate);
         PrePaidList.addAll(CashatposList);
        return PrePaidList;
    }


    @RequestMapping(value={"/RupayIssSummaryReportRP05/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport05(@PathVariable String curRecDate) 
    {
        return RupayRepo.getRupayIssSummaryReportRP05(curRecDate);
    }

    @RequestMapping(value={"/RupayIssSummaryReportRP15/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport15(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
    	
    	List<Object[]> NotInSwitch       = RupayRepo.getRupayIssSummaryReportRP15(curRecDate);
        List<Object[]> DeclineDebit      = RupayRepo.getRupayIssSummaryReportRP17(Todate,curRecDate);
        List<Object[]> FinalList         = new ArrayList<Object[]>();
        
        HashMap<String,Object[]> HM = new HashMap<String,Object[]>();
        
        for(int i=0;i<DeclineDebit.size();i++)
        {
        	Object[] obj= DeclineDebit.get(i);
        	String key=obj[6].toString()+obj[13].toString();
        	HM.put(key, obj);        	
        }
        
        for(int i=0;i<NotInSwitch.size();i++)
        {
        	Object[] obj= NotInSwitch.get(i);
        	String key =obj[5].toString()+obj[7].toString();
        	
        	if(!HM.containsKey(key))
        	{
        		FinalList.add(obj);
        	}
        }
        
        return FinalList;
    }
    @RequestMapping(value={"/RupayIssSummaryReportRP06/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport06(@PathVariable String Todate,@PathVariable String curRecDate)
    {
        List<Object[]> Decline       = RupayRepo.getRupayIssSummaryReportRP06(curRecDate);
        List<Object[]> DeclineDebit  = RupayRepo.getRupayIssSummaryReportRP07(curRecDate);
        List<Object[]> DeclineDebit1 = RupayRepo.getRupayIssSummaryReportRP17(Todate,curRecDate);
        
        
        HashMap<String,Object[]> HM = new HashMap<String,Object[]>();
        
        for(int i=0;i<DeclineDebit.size();i++)
        {
        	Object[] obj= DeclineDebit.get(i);
        	
        	HM.put(obj[6].toString(), obj);        	
        }
        
        for(int i=0;i<DeclineDebit1.size();i++)
        {
        	Object[] obj= DeclineDebit1.get(i);
        	
        	if(!HM.containsKey(obj[6].toString()))
        	{
        		DeclineDebit.add(obj);
        	}
        }
        
        
        Decline.addAll(DeclineDebit);
        return Decline;
    }

    @RequestMapping(value={"/RupayIssSummaryReportRP07/{Todate}/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport07(@PathVariable String Todate,@PathVariable String curRecDate) 
    {
    	
    	List<Object[]> DeclineDebit  = RupayRepo.getRupayIssSummaryReportRP07(curRecDate);
        List<Object[]> DeclineDebit1 = RupayRepo.getRupayIssSummaryReportRP17(Todate,curRecDate);
        
        	HashMap<String,Object[]> HM = new HashMap<String,Object[]>();
	        
	        for(int i=0;i<DeclineDebit.size();i++)
	        {
	        	Object[] obj= DeclineDebit.get(i);
	        	
	        	HM.put(obj[6].toString(), obj);        	
	        }
	        
	        for(int i=0;i<DeclineDebit1.size();i++)
	        {
	        	Object[] obj= DeclineDebit1.get(i);
	        	
	        	if(!HM.containsKey(obj[6]))
	        	{
	        		DeclineDebit.add(obj);
	        	}
	        }
	        
	     return DeclineDebit;
    }

    @RequestMapping(value={"/RupayIssSummaryReportRP08/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport08(@PathVariable String curRecDate,@PathVariable String Tdate)
    {
    	List<Object[]> RefundList = RupayRepo.getRupayIssSummaryReportRP08(Tdate);
    	List<Object[]> CountList  = RupayRepo.getRupayIssRefundCount(curRecDate);
    	System.out.println(CountList.size()+" :>>>>>>");
    	
    	Map<Object, Object> HmCountList=  CountList.stream()
    			.map(o->new AbstractMap.SimpleEntry<>(String.valueOf(o[1]),String.valueOf(o[0])))
    			.collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
    	
    	//HmCountList.forEach((k,v) -> System.out.println("KEY IS: "+k+":::VALUE IS: "+v));
     	
     	RefundList=RefundList.stream().map(u->
     	{
     		if(HmCountList.containsKey(u[15]))
    		{
    			u[14]=HmCountList.get(String.valueOf(u[15]).trim());
    		}
    		return u;
     	}).collect(Collectors.toList());
    	
        return RefundList;
    }

    @RequestMapping(value={"/RupayIssSummaryReportRP09/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport09(@PathVariable String curRecDate, @PathVariable String Tdate) 
    {
        return RupayRepo.getRupayIssSummaryReportRP09(curRecDate, Tdate);
    }

    @RequestMapping(value={"/RupayIssSummaryReportRP10/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport10(@PathVariable String curRecDate, @PathVariable String Tdate) 
    {
        return RupayRepo.getRupayIssSummaryReportRP10(curRecDate, Tdate);
    }

    @RequestMapping(value={"/RupayIssSummaryReportRP11/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssSummaryReport11(@PathVariable String curRecDate) 
    {
        return RupayRepo.getRupayIssSummaryReportRP11(curRecDate);
    }
    
    @RequestMapping(value={"/RupayIssRefundCount/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssRefundCount(@PathVariable String curRecDate) 
    {
        return RupayRepo.getRupayIssRefundCount(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssNPCIPendingTxns/{curRecDate}/{Jdate}/{Todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssNPCIPendingTxns(@PathVariable String curRecDate,@PathVariable String Jdate,@PathVariable String Todate) 
    {
    	List<Object[]> NpciPenidingList = RupayRepo.getRupayIssNPCIPendingTxns(curRecDate,Jdate);
    	NpciPenidingList.addAll(RupayRepo.getRupayIssNPCIPendingTxns1(curRecDate));
    	NpciPenidingList.addAll(RupayRepo.getRupayIssNPCIPendingTxns2(curRecDate));
    	NpciPenidingList.addAll(RupayRepo.getRupayIssNPCIPendingTxns3(curRecDate,Jdate));
        return NpciPenidingList;
    }

    @RequestMapping(value={"/getRupayIssNPCIPendingTallyTxns/{PvrDate}/{frmdate}/{Jdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssNPCIPendingTallyTxns(@PathVariable String PvrDate,@PathVariable String frmdate,@PathVariable String Jdate) 
    {
        return RupayRepo.getRupayIssNPCIPendingTallyTxns(PvrDate,frmdate,Jdate);
    }

    @RequestMapping(value={"/getRupayIssPresentmentTxns/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssPresentmentTxns(@PathVariable String frmdate) 
    {
    	List<Object[]> ReconcileList = RupayRepo.getRupayIssPresentmentTallyTxns(frmdate);
    	List<Object[]> PendingList  = RupayRepo.getRupayIssPresentmentPendingTxns(frmdate);
    	
    	ReconcileList.addAll(PendingList);
        return ReconcileList;
    }
    
    @RequestMapping(value={"/getRupayIssRefundDupClaims/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssRefundDupClaims(@PathVariable String frmdate) 
    {
        return RupayRepo.getRupayIssRefundDupClaims(frmdate);
    }
    
    
    // ************** RUPAY TTUM GOURNAL CONTROLLER **************
    
    @RequestMapping(value={"/getRupayIssJournalDOMCycle34/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssJournalDOMCycle34(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalDOMCycle34(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalDOMCycle12/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssJournalDOMCycle12(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalDOMCycle12(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalINTCycle34/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssJournalINTCycle34(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalINTCycle34(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalINTCycle12/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssJournalINTCycle12(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalINTCycle12(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalSetlReport/{curRecDate}/{Jfrmdate}/{Todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssJournalSetlReport(@PathVariable String curRecDate,@PathVariable String Jfrmdate,@PathVariable String Todate) 
    {
    	List<Object[]> RupaySetlRepoList= RupayTTUMRepo.getRupayIssJournalSetlReport(curRecDate,Jfrmdate);
    	
    	RupaySetlRepoList.addAll(RupayTTUMRepo.getRupayIssJournalSetlReportMisMacthStan(curRecDate,Jfrmdate));
        return RupaySetlRepoList;
    }
    
    @RequestMapping(value={"/getRupayIssJournalSurChargeCount/{curRecDate}/{Jfrmdate}/{Todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalSurChargeCount(@PathVariable String curRecDate,@PathVariable String Jfrmdate,@PathVariable String Todate) 
    {
        return RupayTTUMRepo.getRupayIssJournalSurChargeCount(curRecDate,Jfrmdate,Todate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalSurChargeTxns/{curRecDate}/{Jfrmdate}/{Todate}/{Prvdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssJournalSurChargeTxns(@PathVariable String curRecDate,@PathVariable String Jfrmdate,@PathVariable String Todate,@PathVariable String Prvdate) 
    {
    	List<Object[]> SurchageTxnList      =RupayTTUMRepo.getRupayIssJournalSurChargeTxns(curRecDate,Jfrmdate,Todate);
    	List<Object[]> SurchageDebitTxnList =RupayTTUMRepo.getRupayIssJournalSurChargeDebitTxns(curRecDate);
    	List<Object[]> SurchageCreditTxnList =RupayTTUMRepo.getRupayIssJournalSurChargeCreditTxns(Prvdate,Jfrmdate,Todate);
    	
    	SurchageTxnList.addAll(SurchageDebitTxnList);
    	SurchageTxnList.addAll(SurchageCreditTxnList);
        return SurchageTxnList;
    }
    
    @RequestMapping(value={"/getRupayIssCashatposCount/{curRecDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssCashatposCount(@PathVariable String curRecDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssCashatposCount(curRecDate,Jfrmdate);
    }

    @RequestMapping(value={"/getRupayIssPrePaidList/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssPrePaidList(@PathVariable String Jfrmdate) throws Exception 
    {
    	JulianToCalendarDate jtcd = new JulianToCalendarDate();
    	String frmdate =jtcd.getDate(Jfrmdate);
    	if(Integer.parseInt(Jfrmdate)<25010)
    	{
    		 return RupayTTUMRepo.getRupayIssPrePaidList(Jfrmdate);
    	}else
    	{
    		 return RupayTTUMRepo.getRupayIssPrePaidList01(Jfrmdate,frmdate);
    	}
    }
    
    @RequestMapping(value={"/getRupayIssJournalSurChargeDebitCount/{curRecDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalSurChargeDebitCount(@PathVariable String curRecDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssJournalSurChargeDebitCount(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalNPCIPendingCount/{curRecDate}/{Todate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalNPCIPendingCount(@PathVariable String curRecDate,@PathVariable String Todate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssJournalNPCIPendingCount(curRecDate,Jfrmdate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalNPCIPendingCRCount/{curRecDate}/{Todate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalNPCIPendingCRCount(@PathVariable String curRecDate,@PathVariable String Todate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssJournalNPCIPendingCRCount(curRecDate,Jfrmdate);
    }
    
    
    @RequestMapping(value={"/getRupayIssJournalNPCITalliedCount/{curRecDate}/{PrvReconDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalNPCITalliedCount(@PathVariable String curRecDate,@PathVariable String PrvReconDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssJournalNPCITalliedCount(curRecDate,PrvReconDate,Jfrmdate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalRePresentment/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalRePresentment(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalRePresentment(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssJournalChargeBack/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalChargeBack(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalChargeBack(curRecDate);
    }
  
    @RequestMapping(value={"/getRupayIssJournalAccTally/{curRecDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<String[]> getRupayIssJournalAccTally(@PathVariable String curRecDate,@PathVariable String Tdate) 
    {
    	List<String[]> AccTallyList= new ArrayList<String[]>();
    	AccTallyList.add(RupayTTUMRepo.getRupayIssJournalCoreTotal(curRecDate));
    	AccTallyList.add(RupayTTUMRepo.getRupayIssJournalSetlReport1(curRecDate,Tdate));
    	AccTallyList.add(RupayTTUMRepo.getRupayIssJournalNotInSwitch(curRecDate));
    	AccTallyList.add(RupayTTUMRepo.getRupayIssSummaryReportRP10(curRecDate));
    	
        return AccTallyList;
        		
    }
    
    @RequestMapping(value={"/getRupayIssJournalRefundDupClaims/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssJournalRefundDupClaims(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssJournalRefundDupClaims(curRecDate);
    }
    
    
    
    // ReconProcess
    
    @RequestMapping(value={"/RUPAYUpdateRecontxns/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public void RUPAYUpdateRecontxns(@PathVariable String curRecDate) 
    {
    	RupayRepo.HostSwitchUpdate(curRecDate);
    	RupayRepo.HostSwitchUpdate1(curRecDate);
    }
    
    // Cash At Pos & PrePaid Card TTUM

    @RequestMapping(value={"/getRupayIssCashatposttum/{curRecDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssCashatposttum(@PathVariable String curRecDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssCashatposttum(curRecDate,Jfrmdate);
    }

    @RequestMapping(value={"/getRupayIssPrePaidttum/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssPrePaidttum(@PathVariable String Jfrmdate) throws Exception 
    {
    	JulianToCalendarDate jtcd = new JulianToCalendarDate();
    	String frmdate =jtcd.getDate(Jfrmdate);
    	if(Integer.parseInt(Jfrmdate)<25010)
    	{
    		 return RupayTTUMRepo.getRupayIssPrePaidttum(Jfrmdate);
    	}else
    	{
    		 return RupayTTUMRepo.getRupayIssPrePaidttum01(Jfrmdate,frmdate);
    	}
    	
    }
    
    @RequestMapping(value={"/getRupayIssPrePaidSurchrgsttum/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssPrePaidSurchrgsttum(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssPrePaidSurchrgsttum(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssCashatposchrgsttum/{curRecDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssCashatposchrgsttum(@PathVariable String curRecDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssCashatposchrgsttum(curRecDate,Jfrmdate);
    }
    
    
 // ************** RUPAY INTERNATIONAL TTUM JOURNAL CONTROLLER **************
    
    @RequestMapping(value={"/getRupayIssIntlJournalDOMCycle34/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlJournalDOMCycle34(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalDOMCycle34(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalDOMCycle12/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlJournalDOMCycle12(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalDOMCycle12(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalINTCycle34/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlJournalINTCycle34(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalINTCycle34(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalINTCycle12/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlJournalINTCycle12(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalINTCycle12(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalSetlReport/{curRecDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlJournalSetlReport(@PathVariable String curRecDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalSetlReport(curRecDate,Jfrmdate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalSurChargeCount/{curRecDate}/{Jfrmdate}/{Todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssIntlJournalSurChargeCount(@PathVariable String curRecDate,@PathVariable String Jfrmdate,@PathVariable String Todate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalSurChargeCount(curRecDate,Jfrmdate,Todate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalSurChargeTxns/{curRecDate}/{Jfrmdate}/{Todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlJournalSurChargeTxns(@PathVariable String curRecDate,@PathVariable String Jfrmdate,@PathVariable String Todate) 
    {
    	
    	List<Object[]> SurchageTxnList      =RupayTTUMRepo.getRupayIssIntlJournalSurChargeTxns(curRecDate,Jfrmdate,Todate);
    	List<Object[]> SurchageDebitTxnList =RupayTTUMRepo.getRupayIssIntlJournalSurChargeDebitTxns(curRecDate,Jfrmdate,Todate);
    	
    	SurchageTxnList.addAll(SurchageDebitTxnList);
        return SurchageTxnList;
    }
    
    @RequestMapping(value={"/getRupayIssIntlCashatposCount/{curRecDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlCashatposCount(@PathVariable String curRecDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssIntlCashatposCount(curRecDate,Jfrmdate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlPrePaidList/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayIssIntlPrePaidList(@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssIntlPrePaidList(Jfrmdate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalSurChargeDebitCount/{curRecDate}/{Jfrmdate}/{Todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssIntlJournalSurChargeDebitCount(@PathVariable String curRecDate,@PathVariable String Jfrmdate,@PathVariable String Todate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalSurChargeDebitCount(curRecDate,Jfrmdate,Todate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalNPCIPendingCount/{curRecDate}/{Todate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssIntlJournalNPCIPendingCount(@PathVariable String curRecDate,@PathVariable String Todate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalNPCIPendingCount(curRecDate,Todate,Jfrmdate);
    }
    
    
    @RequestMapping(value={"/getRupayIssIntlJournalNPCITalliedCount/{curRecDate}/{PrvReconDate}/{Jfrmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssIntlJournalNPCITalliedCount(@PathVariable String curRecDate,@PathVariable String PrvReconDate,@PathVariable String Jfrmdate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalNPCITalliedCount(curRecDate,PrvReconDate,Jfrmdate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalRePresentment/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssIntlJournalRePresentment(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalRePresentment(curRecDate);
    }
    
    @RequestMapping(value={"/getRupayIssIntlJournalChargeBack/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public String[] getRupayIssIntlJournalChargeBack(@PathVariable String curRecDate) 
    {
        return RupayTTUMRepo.getRupayIssIntlJournalChargeBack(curRecDate);
    }
    
    //NCMC Rupay
    
    @RequestMapping(value={"/getRupayNCMCTxnsDetails/{curRecDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getRupayNCMCTxnsDetails(@PathVariable String curRecDate) 
    {
        
    	// List<Object[]> rupayncmclist   =  RupayRepo.getRupayNCMCTxnsDetailsRupayIT(curRecDate);
         
        List<Object[]> rupayncmclist   =  RupayRepo.getRupayNCMCTxnsDetails(curRecDate);
//        rupayncmclist.addAll(RupayRepo.getRupayNCMCTxnsDetailsHost(curRecDate));
//        rupayncmclist.addAll(RupayRepo.getRupayNCMCTxnsDetailsSwitch(curRecDate));
        
        return rupayncmclist;
    }
    
    
}

