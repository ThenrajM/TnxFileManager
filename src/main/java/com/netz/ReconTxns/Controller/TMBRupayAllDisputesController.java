package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.RupayAllDisputes;
import com.netz.ReconTxns.Repository.TMBHOSTITRepository;
import com.netz.ReconTxns.Repository.TMBRupayAllDisputesRepository;

@RestController
@RequestMapping("/ALLDISP")
public class TMBRupayAllDisputesController 
{
	
	@Autowired
	public TMBRupayAllDisputesRepository RupayAllrepo;
	
	@Autowired
	public TMBHOSTITRepository hostrepo;
	
	
	@RequestMapping(value = "/getAllDisputes/{frmdate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getAllDisputes(@PathVariable String frmdate)
	{
		return RupayAllrepo.getAllList1(frmdate);
	}

	@RequestMapping(value = "/getAllDisputesNot450/{frmdate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getAllDisputesNot450(@PathVariable String frmdate)
	{
		return RupayAllrepo.getAllList2(frmdate);
	}	
	
	@RequestMapping(value = "/getRupayDisputesList/{frmdate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getRupayDisputesList(@PathVariable String frmdate)
	{
		return RupayAllrepo.getRupayDisputesList(frmdate);
	}
	
	// Rupay Disputes Mark ChargeBack Status
	@RequestMapping(value = "/getDisputeFullList/{frmdate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getDisputeFullList(@PathVariable String frmdate)
	{
		return RupayAllrepo.getDisputeFullList(frmdate);
	}
	
	@RequestMapping(value = "/getDisputeDayList/{frmdate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getDisputeDayList(@PathVariable String frmdate)
	{
		return RupayAllrepo.getDisputeDayList(frmdate);
	}
		
		
	@RequestMapping(value = "/saveUpdateRupayAllDispute" , method = RequestMethod.POST)
	public void setlist (@RequestBody List<RupayAllDisputes> UpdatedAllDisputelist)
	{
		RupayAllrepo.save(UpdatedAllDisputelist);
	}
	
	
	// Host Dispute List Controller
	@RequestMapping(value = "/getHostDisputesList/{frmdate}", method = RequestMethod.GET)
	public List<HostIT> getHostDisputesList(@PathVariable String frmdate)
	{
		return (List<HostIT>) hostrepo.getHostDisputesList(frmdate);
	}	
	
	@RequestMapping(value = "/saveUpdateHostIT" , method = RequestMethod.POST)
	public void RupayDisputeList (@RequestBody List<HostIT> UpdatedHostITlist)
	{
		hostrepo.save(UpdatedHostITlist);
	}
	
	// DisputeReports
	@RequestMapping(value = "/getChargeBack_Report/{frmdate}/{todate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getListCH(@PathVariable String frmdate,@PathVariable String todate)
	{
		return RupayAllrepo.getChargeBack_Report(frmdate,todate);
	}
	
	@RequestMapping(value = "/getGood_Faith_Report/{frmdate}/{todate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getListGF(@PathVariable String frmdate,@PathVariable String todate)
	{
		return RupayAllrepo.getGood_Faith(frmdate,todate);
	}
	
	@RequestMapping(value = "/getPre_Arbitration_Report/{frmdate}/{todate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getListPA(@PathVariable String frmdate,@PathVariable String todate)
	{
		return RupayAllrepo.getPre_Arbitration(frmdate,todate);
	}
	
	@RequestMapping(value = "/getADJ_Others_Report/{frmdate}/{todate}", method = RequestMethod.GET)
	public List<RupayAllDisputes> getListAO(@PathVariable String frmdate,@PathVariable String todate)
	{
		return RupayAllrepo.getADJ_Others(frmdate,todate);
	}
	
	
	// DisputeReports With RRN
		@RequestMapping(value = "/getChargeBack_ReportWithRRN/{frmdate}/{todate}/{RRN}", method = RequestMethod.GET)
		public List<RupayAllDisputes> getListCHwithRRN(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String RRN)
		{
			return RupayAllrepo.getChargeBack_ReportWithRRN(frmdate,todate,RRN);
		}
		
		@RequestMapping(value = "/getGood_Faith_ReportWithRRN/{frmdate}/{todate}/{RRN}", method = RequestMethod.GET)
		public List<RupayAllDisputes> getListGFwithRRN(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String RRN)
		{
			return RupayAllrepo.getGood_FaithWithRRN(frmdate,todate,RRN);
		}
		
		@RequestMapping(value = "/getPre_Arbitration_ReportWithRRN/{frmdate}/{todate}/{RRN}", method = RequestMethod.GET)
		public List<RupayAllDisputes> getListPAwithRRN(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String RRN)
		{
			return RupayAllrepo.getPre_ArbitrationWithRRN(frmdate,todate,RRN);
		}
		
		@RequestMapping(value = "/getADJ_Others_ReportWithRRN/{frmdate}/{todate}/{RRN}", method = RequestMethod.GET)
		public List<RupayAllDisputes> getListAOwithRRN(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String RRN)
		{
			return RupayAllrepo.getADJ_OthersWithRRN(frmdate,todate,RRN);
		}

}
