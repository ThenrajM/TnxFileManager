
package com.netz.ReconTxns.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBRUPAYISSRepository;

@RestController
@RequestMapping(value={"/TMBRUPAY"})
public class TMBRupayIssReportController01 
{
    @Autowired
    private TMBRUPAYISSRepository RupayRepo;
 

    // Rupay Issuer GL Tally Reports 
    
    @RequestMapping(value={"/RupayGlTallyReportSummary/{curRecDate}/{PrvDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> RupayGlTallyReportSummary(@PathVariable String curRecDate, @PathVariable String PrvDate, @PathVariable String Tdate) 
    {
    	List<Object[]> GlTallyCountList = new ArrayList<Object[]>();
    	GlTallyCountList.add(RupayRepo.RupayGlTallyReportcount00(curRecDate));
    	GlTallyCountList.add(RupayRepo.RupayGlTallyReportcount01(curRecDate));
    	GlTallyCountList.add(RupayRepo.RupayGlTallyReportcount02(curRecDate,PrvDate));
    	GlTallyCountList.add(RupayRepo.RupayGlTallyReportcount03(curRecDate));
    	GlTallyCountList.add(RupayRepo.RupayGlTallyReportcount04(curRecDate));
    	
        return GlTallyCountList;
    }

    @RequestMapping(value={"/RupayGlTallyReportDetails/{curRecDate}/{PrvDate}/{Tdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> RupayGlTallyReportDetails(@PathVariable String curRecDate, @PathVariable String PrvDate, @PathVariable String Tdate) 
    {
    	List<Object[]> GlTallyList = new ArrayList<Object[]>();
    	
    	GlTallyList.addAll(RupayRepo.RupayGlTallyReportDetails01(curRecDate));
    	GlTallyList.addAll(RupayRepo.RupayGlTallyReportDetails02(curRecDate));
    	GlTallyList.addAll(RupayRepo.RupayGlTallyReportDetails03(curRecDate,PrvDate));
    	GlTallyList.addAll(RupayRepo.RupayGlTallyReportDetails04(curRecDate));
    	GlTallyList.addAll(RupayRepo.RupayGlTallyReportDetails05(curRecDate));
    	
    	System.out.println("RupayGlTallyList Size:"+ GlTallyList.size());
    	
        return GlTallyList;
    }
    
    @RequestMapping(value={"/getRupayNPCITallyRepoList/{frmdate}/{todate}/{reptype}/{fldate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
 	public List<Object[]> getRupayNPCITallyRepoList(@PathVariable("frmdate") String frmdate,@PathVariable("todate") String todate,
 			@PathVariable ("reptype") String reptype,@PathVariable("fldate") String fldate) 
 	{
 		
 		if(reptype.equals("APPROVAL"))
 		{
 			return RupayRepo.getRupayNPCITallyAprovalList(frmdate, todate);
 		}
 		else
 		{
 			System.out.println(frmdate+ "   " + todate+"   "+ reptype+"  "+fldate);

 			List<Object[]> GlTallyList = new ArrayList<Object[]>();
 			GlTallyList.addAll(RupayRepo.getRupayNPCITallyPresentmentList(fldate));
 			GlTallyList.addAll(RupayRepo.getRupayNPCITallyPresentmentListSW(fldate));
 			GlTallyList.addAll(RupayRepo.getRupayNPCIPendingPresentmentList(fldate));
 			GlTallyList.addAll(RupayRepo.getRupayNPCIDupClaimPresentmentList(fldate));
 			
 			return GlTallyList;
 		}
 		
 	}

 	//DailyRefund Report
	
    @RequestMapping(value={"/getRupayDailyRefundRepoList/{frmdate}/{todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	public List<Object[]> getRupayDailyRefundRepoList(@PathVariable("frmdate") String frmdate,@PathVariable("todate") String todate) 
	
	{
		return RupayRepo.RupayDailyRefundRepoList(frmdate, todate);
	}
	
	@RequestMapping(value={"/getRupayDailyRefundCount/{frmdate}/{todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	public Object[] getRupayDailyRefundCount(@PathVariable("frmdate") String frmdate,@PathVariable("todate") String todate) 
	
	{
		return RupayRepo.getRupayDailyRefundCount(frmdate, todate);
	}

	
	@RequestMapping(value={"/getRupayFeeCollectionList/{frmdate}/{todate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	public List<Object[]> getRupayFeeCollectionList(@PathVariable("frmdate") String frmdate,@PathVariable("todate") String todate) 
	
	{
		return RupayRepo.getRupayFeeCltnList02(frmdate, todate);
	}
	
	// DoubtFullTxn Report
	
	@RequestMapping(value={"/getDoubtFullTxnList/{frmdate}/{Todate}/{Tdate}/{RepType}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	public List<Object[]> getDuplicateTxn(@PathVariable("frmdate") String frmdate,@PathVariable("Todate") String Todate
			,@PathVariable ("Tdate") String Tdate,@PathVariable ("RepType") String RepType) 
	{
		if(RepType.equals("DUPLICATE"))
		{
			return RupayRepo.getDuplicateslist(frmdate);
		}
		else if(RepType.equals("DECLINED"))
		{
			return RupayRepo.getDeclineandDebit(Todate,frmdate,Tdate);
		}
		else
		{
			return RupayRepo.getPresentmentReversal(Tdate);
		}
	}
		
		

		// ------------------------------- TMB RUPAY OVER ALL List ------------------------------
			@RequestMapping(value = "/getTMBRupayOverAllList/{frmdate}/{todate}/{txntype}/{PrvDate}", method = RequestMethod.GET)
			public List<Object[]> getTMBRupayOverAllList(@PathVariable("frmdate") String frmdate,@PathVariable("todate") String todate,
					@PathVariable("txntype") String txntype,@PathVariable("PrvDate") String PrvDate)
			{
				if(txntype.equals("pregift"))
				{
					return RupayRepo.getPrepaidandGiftList(frmdate, todate);
				}
				else if(txntype.equals("mancredit"))
				{
					return RupayRepo.getManualCreditList(frmdate, todate);
				}
				else if(txntype.equals("reconnclaim"))
				{
					return RupayRepo.getReconandNotClaimList(frmdate, todate);
				}
				else if(txntype.equals("pencore"))
				{
					return RupayRepo.getPendCoreList(frmdate, todate);
				}
				else if(txntype.equals("peninnetnotincore"))
				{
					return RupayRepo.getPendInNetNinCoreList(frmdate, todate);
				}
				else if(txntype.equals("hostpend"))
				{
					return RupayRepo.getHostPendingList(frmdate, todate);
				}
				else if(txntype.equals("switchpend"))
				{
					return RupayRepo.getSwitchPendingList(frmdate, todate);
				}
				else if(txntype.equals("declindebit"))
				{
					//String Tdate= todate.substring(1,5);
					
					return RupayRepo.getDeclinedDebitList(frmdate, todate,PrvDate);
				}
				else if(txntype.equals("refuntxn"))
				{
					return RupayRepo.getRefundTxnsList(frmdate, todate);
				}
				else
				{
					return RupayRepo.getPrepaidandGiftList(frmdate, todate);
				}
				
			}
	
}

