package com.netz.ReconTxns.Controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.NFSTransactionStatusReport;
import com.netz.ReconTxns.Model.TransactionStatusReport;
import com.netz.ReconTxns.Repository.AuditTableRepository;
import com.netz.ReconTxns.Repository.NFSTransactionStatusReportRepository;
import com.netz.ReconTxns.Repository.TMBATMRepository;
import com.netz.ReconTxns.Repository.TransactionStatusReportRepository;

@RestController
@RequestMapping(value={"/TMBATM"})
public class TMBAtmEJITReportController 
{
    @Autowired
    private TMBATMRepository AtmRepo;
    
    @Autowired
    TransactionStatusReportRepository ATMAllstatusRepo;
    
    @Autowired
    AuditTableRepository AuditRepo;


    @Autowired
    NFSTransactionStatusReportRepository NFSAllstatusRepo;
    
    @RequestMapping(value={"/GetEJITFindTxnList/{EntityId}/{TxnType}/{curRecDate}/{RepType}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> GetEJITFindTxnList(@PathVariable String EntityId,@PathVariable String TxnType,
    		@PathVariable String curRecDate,@PathVariable String RepType) 
    {
    	if(RepType.equals("S") && !TxnType.equals("ALL"))
    	{
           return AtmRepo.GetEJITSuccessList(EntityId,TxnType,curRecDate);
    	}
    	else if(RepType.equals("F") && !TxnType.equals("ALL"))
    	{
           return AtmRepo.GetEJITFailureList(EntityId,TxnType,curRecDate);
    	}
    	else if(RepType.equals("S") && TxnType.equals("ALL"))
    	{
            return AtmRepo.GetEJITAllTypeSuccessList(EntityId,curRecDate);
     	}
    	else if(RepType.equals("NA"))
    	{
    		if(EntityId.contains("BNA"))
    		{
        		return AtmRepo.GetEJITSuspectBNAList(EntityId,curRecDate);
    		}else
    		{
        		return AtmRepo.GetEJITSuspectATMList(EntityId,curRecDate);
    		}
    	}
    	else
     	{
            return AtmRepo.GetEJITAllTypeFailureList(EntityId,curRecDate);
     	}
    }
    
    
	    // ******************** Overage And Shortage Reports Controller For NFS *****************************
	    
	    // ----------------- NFS ACQ ------------
	    
	    // HostIT & Switch
	    @RequestMapping(value={"/NFSAcqHostNotInSwitch/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	    public List<Object[]> NFSAcqHostNotInSwitch(@PathVariable("recvDate") String recvDate,@PathVariable("txntype") String txntype)
	    {
	    	if(txntype.equals("ALL"))
			  {
		        return AtmRepo.getNFSAcqHostNotInSwitch(recvDate);
			  }else
			  {
			        return AtmRepo.getNFSAcqHostNotInSwitch(recvDate,txntype);
			  }
	    }
	
	    @RequestMapping(value={"/NFSAcqSwitchNotInHost/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	    public List<Object[]> NFSAcqSwitchNotInHost(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	    {
	    	if(txntype.equals("ALL"))
			  {
		        return AtmRepo.getNFSAcqSwitchNotInHost(recvDate);
			  }else
			  {
			        return AtmRepo.getNFSAcqSwitchNotInHost(recvDate,txntype);
			  }
	    }
	    
	    // SwitchIT & EJ
	    @RequestMapping(value={"/NFSAcqSwitchNotInEJ/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	    public List<Object[]> NFSAcqSwitchNotInEJ(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	    {
	    	if(txntype.equals("ALL"))
			  {
		        return AtmRepo.getNFSAcqSwitchNotInEJ(recvDate);
			  }else
			  {
			        return AtmRepo.getNFSAcqSwitchNotInEJ(recvDate,txntype);
			  }
	    }
	
	    @RequestMapping(value={"/NFSAcqEjNotInSwitch/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSAcqEjNotInSwitch(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	   {
		   if(txntype.equals("ALL"))
			  {
		       return AtmRepo.getNFSAcqEJNotInSwitch(recvDate);
			  }else
			  {
			       return AtmRepo.getNFSAcqEJNotInSwitch(recvDate,txntype);
			  }
	   }
	  
	   /// NFS & Switch
	    @RequestMapping(value={"/NFSAcqSwitchNotInNFS/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	    public List<Object[]> NFSAcqSwitchNotInNFS(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype)
	    {
	    	if(txntype.equals("ALL"))
			  {
		        return AtmRepo.getNFSAcqSwitchNotInNfs(recvDate);
			  }else
			  {
			        return AtmRepo.getNFSAcqSwitchNotInNfs(recvDate,txntype);
			  }
	    }
	
	  
	   @RequestMapping(value={"/NFSAcqNfsNotInSwitch/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSAcqNfsNotInSwitch(@PathVariable String recvDate,@PathVariable("txntype") String txntype) 
	   {
		   if(txntype.equals("ALL"))
			  {
		       return AtmRepo.getNFSAcqNfsNotInSwitch(recvDate);
			  }else
			  {
			       return AtmRepo.getNFSAcqNfsNotInSwitch(recvDate,txntype);
			  }
	   }
	
	   //Marked Txns
	   @RequestMapping(value={"/NFSAcqMarkedTxns/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSAcqMarkedTxns(@PathVariable String recvDate,@PathVariable("txntype") String txntype) 
	   {
		   if(txntype.equals("ALL"))
			  {
		       return AtmRepo.getNFSAcqMarkedTxns(recvDate);
			  }else
			  {
			       return AtmRepo.getNFSAcqMarkedTxns(recvDate,txntype);
			  }
	   }
	    
	
	   	// ******************** ISSUER NFS OVG & SHG Report
	
	   // HostIT & Switch
	   @RequestMapping(value={"/NFSIssHostNotInSwitch/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSIssHostNotInSwitch(@PathVariable("recvDate") String recvDate)
	   {
	       return AtmRepo.getNFSIssHostNotInSwitch(recvDate);
	   }
	
	   @RequestMapping(value={"/NFSIssSwitchNotInHost/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSIssSwitchNotInHost(@PathVariable ("recvDate") String recvDate) 
	   {
	       return AtmRepo.getNFSIssSwitchNotInHost(recvDate);
	   }
	   
	   // SwitchIT & EJ
	   @RequestMapping(value={"/NFSIssSwitchNotInEJ/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSIssSwitchNotInEJ( @PathVariable ("recvDate") String recvDate) 
	   {
	       return AtmRepo.getNFSIssSwitchNotInEJ(recvDate);
	   }
	
	   @RequestMapping(value={"/NFSIssEjNotInSwitch/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> NFSIssEjNotInSwitch(@PathVariable ("recvDate") String recvDate) 
	  {
	      return AtmRepo.getNFSIssEJNotInSwitch(recvDate);
	  }
	 
	  /// NFS & Switch
	   @RequestMapping(value={"/NFSIssSwitchNotInNFS/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	   public List<Object[]> NFSIssSwitchNotInNFS(@PathVariable ("recvDate") String recvDate)
	   {
	       return AtmRepo.getNFSIssSwitchNotInNfs(recvDate);
	   }
	
	 
	  @RequestMapping(value={"/NFSIssNfsNotInSwitch/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> NFSIssNfsNotInSwitch(@PathVariable String recvDate) 
	  {
	      return AtmRepo.getNFSIssNfsNotInSwitch(recvDate);
	  }
	  
	  // Marked Txns
	  
	  @RequestMapping(value={"/NFSIssMarkedTxns/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> NFSIssMarkedTxns(@PathVariable String recvDate) 
	  {
	      return AtmRepo.getNFSIssMarkedTxns(recvDate);
	  }
	    
	  @RequestMapping(value={"/getNFSIssPartialTxns/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> getNFSIssPartialTxns(@PathVariable String recvDate) 
	  {
	      return AtmRepo.getNFSIssPartialTxns(recvDate);
	  }
	  
	  
	  
	  ////*********************************** ATM *********************************
	  // ******************** Overage And Shortage Reports Controller For ATM *****************************
	  
	  // HostIT & Switch
	  @RequestMapping(value={"/ATMAcqHostNotInSwitch/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> ATMAcqHostNotInSwitch(@PathVariable("recvDate") String recvDate,@PathVariable("txntype") String txntype)
	  {
		  if(txntype.equals("ALL"))
		  {
		      return AtmRepo.getATMAcqHostNotInSwitch(recvDate);

		  }else
		  {
		      return AtmRepo.getATMAcqHostNotInSwitch(recvDate,txntype);
		  }
	  }
	
	  @RequestMapping(value={"/ATMAcqSwitchNotInHost/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> ATMAcqSwitchNotInHost(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	  {
		  if(txntype.equals("ALL"))
		  {
		      return AtmRepo.getATMAcqSwitchNotInHost(recvDate);
		  }else
		  {
		      return AtmRepo.getATMAcqSwitchNotInHost(recvDate,txntype);
		  }
	  }
	  
	  // SwitchIT & EJ
	  @RequestMapping(value={"/ATMAcqSwitchNotInEJ/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> ATMAcqSwitchNotInEJ( @PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	  {
		  List<Object[]> FinalList = new ArrayList<Object[]>();
		  if(txntype.equals("ALL"))
		  {
			  FinalList.addAll(AtmRepo.getATMAcqSwitchNotInEJ(recvDate));
			  FinalList.addAll(AtmRepo.getATMAcqSwitchNotInEJ01(recvDate));
		  }else
		  {
			  FinalList.addAll(AtmRepo.getATMAcqSwitchNotInEJ(recvDate,txntype));
			  FinalList.addAll(AtmRepo.getATMAcqSwitchNotInEJ01(recvDate,txntype));
		  }
		  
		  return FinalList;
	  }
	
	  @RequestMapping(value={"/ATMAcqEjNotInSwitch/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	 public List<Object[]> ATMAcqEjNotInSwitch(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	 {
		 if(txntype.equals("ALL"))
		  {
		     return AtmRepo.getATMAcqEJNotInSwitch(recvDate);
		  }else
		  {
			 return AtmRepo.getATMAcqEJNotInSwitch(recvDate,txntype);
		  }
	 }
	
	 /// NFS & Switch
	  @RequestMapping(value={"/ATMAcqSwitchNotInNFS/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> ATMAcqSwitchNotInNFS(@PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype)
	  {
		  if(txntype.equals("ALL"))
		  {
		      return AtmRepo.getATMAcqSwitchNotInNfs(recvDate);
		  }else
		  {
		      return AtmRepo.getATMAcqSwitchNotInNfs(recvDate,txntype);
		  }
	  }
	
	
	 @RequestMapping(value={"/ATMAcqNfsNotInSwitch/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	 public List<Object[]> ATMAcqNfsNotInSwitch(@PathVariable String recvDate,@PathVariable("txntype") String txntype) 
	 {
		 if(txntype.equals("ALL"))
		  {
		     return AtmRepo.getATMAcqNfsNotInSwitch(recvDate);
		  }else
		  {
			  return AtmRepo.getATMAcqNfsNotInSwitch(recvDate,txntype);
		  }
	 }
	 
	 // SwitchIT & EJ (SUSPECT)
	  @RequestMapping(value={"/ATMAcqSwitchSuspect/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	  public List<Object[]> getATMAcqSwitchSuspect( @PathVariable ("recvDate") String recvDate,@PathVariable("txntype") String txntype) 
	  {
		  if(txntype.equals("ALL"))
		  {
		     return AtmRepo.getATMAcqSwitchSuspect(recvDate);
		  }else
		  {
			  return AtmRepo.getATMAcqSwitchSuspect(recvDate,txntype);
		  }
	  }
	
	 //Marked Txns
	 @RequestMapping(value={"/ATMAcqMarkedTxns/{recvDate}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	 public List<Object[]> ATMAcqMarkedTxns(@PathVariable String recvDate,@PathVariable("txntype") String txntype) 
	 {
		 if(txntype.equals("ALL"))
		  {
		     return AtmRepo.getATMAcqMarkedTxns(recvDate);
		  }else
		  {
			     return AtmRepo.getATMAcqMarkedTxns(recvDate,txntype);
		  }
	 }
	  
	 
    // *************************  UPDATE and Save Value to table ****************************
    
	@GetMapping("/saveAcqAdjustmentEntries/{destsno}/{username}/{setdate}/{markbutton}/{description}/{ErrorDesc}/{BinList}/{Updatestatus}")
	public void saveAcqAdjustmentEntries(@PathVariable("destsno") String destsno,@PathVariable("username") String username,
										 @PathVariable("setdate") String setdate,@PathVariable("markbutton") String markbutton
										 ,@PathVariable("description") String description ,@PathVariable("ErrorDesc") String ErrorDesc
										 ,@PathVariable("BinList") String BinList,@PathVariable("Updatestatus") String Updatestatus) 
	{
		
		System.out.println("BinList Size:"+BinList);
		HashMap<String,String> binhm =new HashMap<String,String>();
		String TmbBin[]=BinList.split("\\|");
		
		for(int i=0;i<TmbBin.length;i++)
		{
			binhm.put(TmbBin[i], TmbBin[i]);
		}
		
		if(markbutton.equals("UNMARK"))
		{
			TransactionStatusReport Acqsts=ATMAllstatusRepo.findOne(Integer.parseInt(destsno));
			Acqsts.setDispstatus("PENDING");
			Acqsts.setDispdate("NA");
			Acqsts.setDesc1("NA");
			Acqsts.setErrdesc1("NA");
			Acqsts.setByWhom(username);
			Acqsts.setRemarks(LocalDateTime.now().toString());
			
			String txnupdcount=Acqsts.getdReconStatus().trim();
			txnupdcount=Integer.toString(Integer.parseInt(txnupdcount)+1);
			Acqsts.setdReconStatus(txnupdcount);
			//MARK.setMarktime(LocalDateTime.now().toString());
			ATMAllstatusRepo.save(Acqsts);
			
		}else if(markbutton.equals("REJECT"))
		{
			System.out.println(description+">>>>");
			TransactionStatusReport Acqsts=ATMAllstatusRepo.findOne(Integer.parseInt(destsno));

			Acqsts.setDispdate(setdate);
			Acqsts.setByWhom(username);
			Acqsts.setDispstatus(markbutton);
			if(!ErrorDesc.trim().equals("NA"))
			{
				Acqsts.setErrdesc1(ErrorDesc);
			}
			Acqsts.setDesc1(description);
			Acqsts.setRemarks(LocalDateTime.now().toString());
			
			String txnupdcount=Acqsts.getdReconStatus().trim();
			txnupdcount=Integer.toString(Integer.parseInt(txnupdcount)+1);
			Acqsts.setdReconStatus(txnupdcount);
			//MARK.setMarktime(LocalDateTime.now().toString());
			ATMAllstatusRepo.save(Acqsts);
		}
		else
		{
			System.out.println(description+">>>>");
			TransactionStatusReport Acqsts=ATMAllstatusRepo.findOne(Integer.parseInt(destsno));
			String CardNum=Acqsts.getPan();
			if(CardNum.trim().length()>6)
			{
				CardNum=CardNum.trim().substring(0, 6);
			}
			else 
			{
				CardNum="000000";
			}
			
			if(binhm.containsKey(CardNum))
			{
				Acqsts.setDispstatus("TTUM");
			}else
			{
				Acqsts.setDispstatus("CREDIT");
			}
			
			Acqsts.setDispdate(setdate);
			Acqsts.setByWhom(username);
			if(!ErrorDesc.trim().equals("NA"))
			{
				Acqsts.setErrdesc1(ErrorDesc);
			}
			Acqsts.setDesc1(description);
			Acqsts.setRemarks(LocalDateTime.now().toString());
			
			String txnupdcount=Acqsts.getdReconStatus().trim();
			txnupdcount=Integer.toString(Integer.parseInt(txnupdcount)+1);
			Acqsts.setdReconStatus(txnupdcount);
			//MARK.setMarktime(LocalDateTime.now().toString());
			ATMAllstatusRepo.save(Acqsts);
		}
			
		
	}
	
	@GetMapping("/saveIssAdjustmentEntries/{destsno}/{username}/{setdate}/{markbutton}/{description}/{Updatestatus}")
	public void saveIssAdjustmentEntries(@PathVariable("destsno") String destsno,@PathVariable("username") String username,
										 @PathVariable("setdate") String setdate,@PathVariable("markbutton") String markbutton
										 ,@PathVariable("description") String description,@PathVariable("Updatestatus") String Updatestatus) 
	{
		if(markbutton.equals("UNMARK"))
		{
			NFSTransactionStatusReport Isssts=NFSAllstatusRepo.findOne(Integer.parseInt(destsno));
			Isssts.setDispstatus("PEDNIG");
			Isssts.setDispdate("NA");
			Isssts.setDesc1("NA");
			Isssts.setBywhom(username+"_"+LocalDateTime.now().toString());
			
			String txnupdcount=Isssts.getdReconStatus().trim();
			txnupdcount=Integer.toString(Integer.parseInt(txnupdcount)+1);
			Isssts.setdReconStatus(txnupdcount);
			NFSAllstatusRepo.save(Isssts);
		}else
		{

			NFSTransactionStatusReport Isssts=NFSAllstatusRepo.findOne(Integer.parseInt(destsno));
			Isssts.setDispstatus(markbutton);
			Isssts.setDispdate(setdate);
			Isssts.setDesc1(description);
			Isssts.setBywhom(username+"_"+LocalDateTime.now().toString());
			
			String txnupdcount=Isssts.getdReconStatus().trim();
			txnupdcount=Integer.toString(Integer.parseInt(txnupdcount)+1);
			Isssts.setdReconStatus(txnupdcount);
			NFSAllstatusRepo.save(Isssts);
		}
		
	}
	
	// ********************  ATM TTUM SWITCH NOT IN GL ********************
	
	@RequestMapping(value={"/GetTTUMSwitchNotInGL/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	 public List<Object[]> GetTTUMSwitchNotInGL(@PathVariable String frmdate) 
	 {
		 List<Object[]> FullTTUMList = new ArrayList<Object[]>();
		 FullTTUMList.add(AtmRepo.getATMList(frmdate));
		 FullTTUMList.add(AtmRepo.getBNAList(frmdate));
		 FullTTUMList.add(AtmRepo.getCCList(frmdate));
		 FullTTUMList.add(AtmRepo.getPPList(frmdate));
		 return FullTTUMList;
	 }
	 
	// ********************  ATM TTUM SWITCH NOT IN GL UsOnUs********************
		
		@RequestMapping(value={"/GetTTUMSwitchNotInGLUsOnUs/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
		 public List<Object[]> GetTTUMSwitchNotInGLUsOnUs(@PathVariable String frmdate) 
		 {
			 List<Object[]> FullTTUMList = new ArrayList<Object[]>();
			 FullTTUMList.add(AtmRepo.getATMList(frmdate));
			 FullTTUMList.add(AtmRepo.getBNAList(frmdate));
			 FullTTUMList.add(AtmRepo.getCCList(frmdate));
			 FullTTUMList.add(AtmRepo.getPPList(frmdate));
			 return FullTTUMList;
		 }
		
	 // ********************  ATM TTUM SWITCH NOT IN GL UsOnUs********************
		
		@RequestMapping(value={"/GetTTUMUsOnUsList/{frmdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
		 public List<Object[]> GetTTUMUsOnUsList(@PathVariable String frmdate) 
		 {
			 List<Object[]> FullTTUMList = new ArrayList<Object[]>();
			 FullTTUMList.add(AtmRepo.getATMListUsOnUs(frmdate));
			 FullTTUMList.add(AtmRepo.getBNAListUsOnUs(frmdate));
			 FullTTUMList.add(AtmRepo.getCCListUsOnUs(frmdate));
			 FullTTUMList.add(AtmRepo.getPPListUsOnUs(frmdate));
			 FullTTUMList.add(AtmRepo.getATMListGLUsOnUs(frmdate));
			 FullTTUMList.add(AtmRepo.getBNAListGLUsOnUs(frmdate));
			 return FullTTUMList;
		 }

	 
	// ********************  ATM Credit Adjustment BulkUpload ********************
		
	 @RequestMapping(value={"/GetTTUMAtmCreditCard/{RepType}/{frmdate}/{dispType}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
	 public List<Object[]> GetTTUMAtmCreditCard(@PathVariable String RepType,@PathVariable String frmdate,@PathVariable String dispType) 
	 {
		 if(RepType.equals("Report"))
		 {
			 return AtmRepo.getCreditAdjustmentsReport(frmdate,dispType);
		 }else
		 {
			 return AtmRepo.getCreditAdjustmentsListBulkUpload(frmdate);
		 }
		 
	 }
	 
	 
	// ********************  NFS TTUM Transaction Details ********************
		
		 @RequestMapping(value={"/GetNfsTTUMDetailsReport/{RepType}/{frmdate}/{prvdate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
		 public List<Object[]> GetNfsTTUMDetailsReport(@PathVariable String RepType,@PathVariable String frmdate,@PathVariable String prvdate) 
		 {
			 List<Object[]> TTUMDetailList = new ArrayList<Object[]>();
			 
			 if(RepType.equals("ONUSLATEREV"))
			 {
				 TTUMDetailList= AtmRepo.getOnusLateReversal(frmdate);
				 
			 }else if(RepType.equals("OFFUSLATEREV"))
			 {
				 TTUMDetailList= AtmRepo.getOffusLateReversal(frmdate);
				 
			 }else if(RepType.equals("PREPAID"))
			 {
				 TTUMDetailList= AtmRepo.getPrepaidCardTxn(frmdate);
				 
			 }else if(RepType.equals("OMMITTED"))
			 {
				 TTUMDetailList= AtmRepo.getOmmittedInMis(frmdate);
				 
			 }else if(RepType.equals("JCB"))
			 {
				 TTUMDetailList= AtmRepo.getJcbTxns(frmdate);
				 
			 }else if(RepType.equals("ISSFAILUER"))
			 {
				 TTUMDetailList= AtmRepo.getIssFailureTxns(frmdate);
				 TTUMDetailList.addAll(AtmRepo.getIssFailureTxns01(frmdate,prvdate));
			 }
			return TTUMDetailList;
		 }
		 
		 
		 @RequestMapping(value = "/getNFSReconTxnsDetailList/{frmdate}/{reptype}/{txntype}", method = RequestMethod.GET)
		    public List<Object[]> getOFFpredaytxns(@PathVariable String frmdate,@PathVariable String reptype,@PathVariable String txntype) 
			{
		    	if(reptype.equals("OFFUS"))
		    	{
		    		if(txntype.equals("RECONDAY"))
		    		{
		    			return ATMAllstatusRepo.getOFFreconclietxns(frmdate);
		    		}
		    		else
		    		{
		    			return ATMAllstatusRepo.getOFFpreornextdaytxns(frmdate);
		    		}
		    	}
		    	else
		    	{
		    		if(txntype.equals("RECONDAY"))
		    		{
		    			return ATMAllstatusRepo.getONreconclietxns(frmdate);
		    		}
		    		else
		    		{
		    			return ATMAllstatusRepo.getONpreornextdaytxns(frmdate);
		    		}
		    	}
			}
		    
		    
			// *************** UsOnUs Ovg&Shg Report ************
		    
		    // ATM Wdl & BNA Wdl & BNA Deposit- in Switch not in Core
		    @RequestMapping(value={"/getAtmUsOnUsSwitchNotInHost/{recvDate}/{originicid}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
		    public List<Object[]> getAtmUsOnUsSwitchNotInHost(@PathVariable String recvDate,@PathVariable String originicid,@PathVariable String txntype) 
		    {
		        return AtmRepo.getAtmUsOnUsSwitchNotInHost(recvDate, originicid, txntype);
		    }    
		    
		    //ATM Wdl & BNA Wdl & BNA Deposit - in Core not in Switch
		    @RequestMapping(value={"/getAtmUsOnUsHostNotInSwitch/{recvDate}/{originicid}/{txntype}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
		    public List<Object[]> getAtmUsOnUsHostNotInSwitch(@PathVariable String recvDate,@PathVariable String originicid,@PathVariable String txntype) 
		    {
		        return AtmRepo.getAtmUsOnUsHostNotInSwitch(recvDate, originicid, txntype);
		    }
		    
		    // Prepaid Card Us-on-Us - in Switch not in Core
		    @RequestMapping(value = "/getAtmUsOnUsPPSwitchNotInHost/{recvDate}", method = RequestMethod.GET, headers = "Accept=application/json")
		    public List<Object[]> getAtmUsOnUsPPSwitchNotInHost(@PathVariable String recvDate) 
		    {
		        return AtmRepo.getAtmUsOnUsPPSwitchNotInHost(recvDate);
		    }

		    // Rupay Credit Card Us-on-Us - in Switch not in Core
		    @RequestMapping(value = "/getAtmUsOnUsRPCCSwitchNotInHost/{recvDate}", method = RequestMethod.GET, headers = "Accept=application/json")
		    public List<Object[]> getAtmUsOnUsRPCCSwitchNotInHost(@PathVariable String recvDate) 
		    {
		        return AtmRepo.getAtmUsOnUsRPCCSwitchNotInHost(recvDate);
		    }

		    // Credit Card Us-on-Us - in Switch not in Core
		    @RequestMapping(value = "/getAtmUsOnUsCCSwitchNotInHost/{recvDate}", method = RequestMethod.GET, headers = "Accept=application/json")
		    public List<Object[]> getAtmUsOnUsCCSwitchNotInHost(@PathVariable String recvDate) 
		    {
		        return AtmRepo.getAtmUsOnUsCCSwitchNotInHost(recvDate);
		    }
		    
	 
}
