package com.netz.ReconTxns.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Model.TransactionStatusReport;
import com.netz.ReconTxns.Repository.EJITRepository;
import com.netz.ReconTxns.Repository.TransactionStatusReportRepository;

@RestController
@RequestMapping(value={"/TMBATMForceMatch"})
public class TMBAtmForceMatchController 
{
    @Autowired
    TransactionStatusReportRepository ATMAllstatusRepo;

    @Autowired
	public EJITRepository AtmEJRepo;
	
	@RequestMapping(value = "/Allstatustransacdata/{date}/{bankid}/{matchstatus}", method = RequestMethod.GET)
	public List<TransactionStatusReport> gettransacdata(@PathVariable ("date") String date,@PathVariable ("bankid") String bankid,
			@PathVariable ("matchstatus") String matchstatus)
	{
		if(matchstatus.equals("UNMATCH"))
		{
			if(bankid.toUpperCase().equals("ALL"))
			{
				return ATMAllstatusRepo.getAllStatusTransactionDataWithoutBankidUN(date);
			}
			else
			{
				return ATMAllstatusRepo.getAllStatusTransactionDataUN(date,bankid);
			}
		}
		else
		{
			if(bankid.toUpperCase().equals("ALL"))
			{
				return ATMAllstatusRepo.getAllStatusTransactionDataWithoutBankidFM(date);
			}
			else
			{
				return ATMAllstatusRepo.getAllStatusTransactionDataFM(date,bankid);
			}
		}
		
	}
	
	@RequestMapping(value = "/EJtransacdata/{frmtime}/{totime}/{amount}/{atmid}/{matchstatus}/{Ejdate}/{AmtType}", method = RequestMethod.GET)
	public List<EJIT> getejtransacdata(@PathVariable ("frmtime") String frmtime,@PathVariable ("totime") String totime,@PathVariable ("amount") String amount
			,@PathVariable ("atmid") String atmid,@PathVariable ("matchstatus") String matchstatus,@PathVariable ("Ejdate") String Ejdate
			,@PathVariable ("AmtType") String AmtType)
	{
		
		int fromsno = AtmEJRepo.getFromsno(frmtime, atmid,Ejdate).getSno();
		int tosno   = AtmEJRepo.getTosno(totime, atmid,Ejdate).getSno();
		
		if(matchstatus.equals("UNMATCH"))
		{
			System.out.println(frmtime+"|"+totime+"|"+amount+"|"+atmid+"|"+fromsno+"|"+tosno);
			if(AmtType.equals("YES"))
			{
				return AtmEJRepo.getEJTransactionDataUNSno(String.valueOf(fromsno),String.valueOf(tosno),amount,atmid,Ejdate);
			}else
			{
				return AtmEJRepo.getEJTransactionDataUNSno(String.valueOf(fromsno),String.valueOf(tosno),atmid,Ejdate);
			}
		}
		else
		{
			return AtmEJRepo.getEJTransactionDataFMSno(String.valueOf(fromsno),String.valueOf(tosno),amount,atmid,Ejdate);
		}
		
	}
	
	///////////////////////SAVE FORCEMATCH ENTRIES
		
	@GetMapping("/saveForcematchEntriesSer/{orgsno}/{destsno}/{username}/{matchstatus}/{narration}/{entityId}/{correction}/{refno}")
	public void saveNostroForcematchEntriesnew(@PathVariable("orgsno") String orgsno,@PathVariable("destsno") String destsno,
	@PathVariable("username") String username,@PathVariable("matchstatus") String matchstatus,
	@PathVariable("narration") String narration,@PathVariable("entityId") String entityId,
	@PathVariable("correction") String correction,@PathVariable("refno") String refno) 
	{
		System.out.println(orgsno+"|"+destsno+"|"+matchstatus+"|"+narration+"|"+entityId+"|"+correction+"|"+refno);
	
		switch(matchstatus)
		{
			case "FORCEMATCH":
				
					TransactionStatusReport AllStatusFM = ATMAllstatusRepo.findOne(Integer.parseInt(orgsno));
					AllStatusFM.setDesc2("FORCEMATCH");
					AllStatusFM.setEjStatus("888");
					AllStatusFM.setErrdesc1(correction);
					AllStatusFM.setNarration1(narration);
					AllStatusFM.setDum1(username+"_"+LocalDateTime.now().toString());
					ATMAllstatusRepo.save(AllStatusFM);
				
					EJIT EJItFM = AtmEJRepo.findOne(Integer.parseInt(destsno));
					EJItFM.setoParamMatch("2"+refno);
					EJItFM.setoReconStatus("9");
					EJItFM.setRespCode("888");
					EJItFM.setMaker(username);
					EJItFM.setMDecDate(LocalDateTime.now().toString());
					AtmEJRepo.save(EJItFM);
				
				break;
				
			case "UNMATCH":
				
					TransactionStatusReport AllStatusUN = ATMAllstatusRepo.findOne(Integer.parseInt(orgsno));
					AllStatusUN.setDesc2("NA");
					AllStatusUN.setEjStatus("NA");
					AllStatusUN.setErrdesc1("NA");
					AllStatusUN.setNarration1("NA");
					AllStatusUN.setDum1("NA");
					ATMAllstatusRepo.save(AllStatusUN);
				
					EJIT EJItUN = AtmEJRepo.findOne(Integer.parseInt(destsno));
					EJItUN.setoParamMatch("NA");
					EJItUN.setoReconStatus("NA");
					EJItUN.setRespCode("00");
					EJItUN.setMaker("NA");
					EJItUN.setMDecDate("NA");
					AtmEJRepo.save(EJItUN);
				
				break;
		
			default:
				break;
		}
	}
	
}
