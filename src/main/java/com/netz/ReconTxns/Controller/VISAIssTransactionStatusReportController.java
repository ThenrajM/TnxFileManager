package com.netz.ReconTxns.Controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Model.VISAISSGLTransactionStatusReport;
import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Model.VisaAllDisputes;
import com.netz.ReconTxns.Repository.VISAISSGLTransactionStatusReportRepository;
import com.netz.ReconTxns.Repository.VISAITRepository;
import com.netz.ReconTxns.Repository.VisaAllDisputesRepository;

@RestController
public class VISAIssTransactionStatusReportController 
{	
	@Autowired
	private VISAISSGLTransactionStatusReportRepository txnStatRepo;
	
	@Autowired
	private VISAITRepository visaitRepo;
	
	@Autowired
	private VisaAllDisputesRepository visaDispRepo;
	
	@RequestMapping(value = "/getVISAREVERSALS/{revtype}/{domint}/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAIT> getVISAREVERSALS(@PathVariable String revtype,@PathVariable String domint,
			@PathVariable String curRecDate)
	{
		return visaitRepo.getVISAREVERSALS(revtype,domint,curRecDate);	
	}
	
	@RequestMapping(value = "/getVISAMerchantCredits/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAIT> getVISAMerchantCredits(@PathVariable String curRecDate)
	{
		return visaitRepo.getMerchantCredits(curRecDate);	
	}
	
	@RequestMapping(value = "/getVISAMerchantCreditsReversals/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAIT> getVISAMerchantCreditsReversals(@PathVariable String curRecDate)
	{
		return visaitRepo.getMerchantCreditsReversals(curRecDate);	
	}
	
	@RequestMapping(value = "/getVISASaleDraftReversals/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAIT> getVISASaleDraftReversals(@PathVariable String curRecDate)
	{
		return visaitRepo.getSaleDraftReversals(curRecDate);	
	}
	
	@RequestMapping(value = "/DeleteVisaIssTransactionReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void DeleteVisaTransactionReport(@PathVariable String currRecDateNC)
	{
		txnStatRepo.DeleteVisaTransactionReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/InsertVisaIssTransactionReport/{currRecDateNC}/{currRecDateCon}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void InsertVisaTransactionReport(@PathVariable String currRecDateNC,@PathVariable String currRecDateCon)
	{
		txnStatRepo.InsertVisaTransactionReport(currRecDateNC,currRecDateCon);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport1/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport1(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport1(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport2/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport2(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport2(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport3/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport3(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport3(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport4/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport4(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport4(currRecDateNC);	
	}
	
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport10/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport10(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport10(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport11/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport11(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport11(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport12/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport12(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport12(currRecDateNC);	
	}

	@RequestMapping(value = "/UpdateVisaIssTransactionReport13/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport13(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport13(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport14/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport14(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport14(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport15/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport15(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport15(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport16/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport16(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport16();	
	}
	
	@RequestMapping(value = "/UpdateVisaIssTransactionReport17",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport17()
	{
		txnStatRepo.UpdateVisaTransactionReport17();	
	}
	
	
	
	
	//////////////////TO POPULATE IN OUTPUT REPORTS
	
	
	
	
	
	
	
	@RequestMapping(value = "/visaIssIntSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssIntRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssDomSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssDomRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssIntSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntSuccKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssIntRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntRevKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssDomSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomSuccKBLAmount(currRecDateNC);	
	}

	@RequestMapping(value = "/visaIssDomRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomRevKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntSuccKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntRevKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomSuccKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomRevKBLAmount(currRecDateNC);	
	}
	
	
	////KBNA STARTS	
	@RequestMapping(value = "/visaIssIntSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssIntRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssDomSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssDomRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssIntSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntSuccKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssIntRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssIntRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssIntRevKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIssDomSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomSuccKBNAmount(currRecDateNC);	
	}

	@RequestMapping(value = "/visaIssDomRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIssDomRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIssDomRevKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntSuccKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssIntRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssIntRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssIntRevKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomSuccKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIssDomRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIssDomRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIssDomRevKBNAmount(currRecDateNC);	
	}
	
	
	@RequestMapping(value = "/getPendingUnclaimedVISAISS/{frmdate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getPendingUnclaimedVISAISSfrm(@PathVariable String frmdate)
	{
		return txnStatRepo.getPendingUnclaimedVISAISS(frmdate);	
	}
	
	@RequestMapping(value = "/getPendingUnclaimedVISAISS/{frmdate}/{todate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getPendingUnclaimedVISAISS(@PathVariable String frmdate,@PathVariable String todate)
	{
		return txnStatRepo.getPendingUnclaimedVISAISS(frmdate,todate);	
	}
	
	
	@RequestMapping(value = "/markVisaIssUnclaimedTxns",method = RequestMethod.POST,headers = "Accept=application/json")
	public String getPendingUnclaimedVISAISS(@RequestBody List<Integer> snolist) throws JsonParseException, JsonMappingException, IOException
	{

		List<VISAISSGLTransactionStatusReport> finallist=new ArrayList<VISAISSGLTransactionStatusReport>();
		for(int i=0;i<snolist.size();i++)
		{
			
			VISAISSGLTransactionStatusReport visgl=txnStatRepo.findOne(snolist.get(i));
			//visgl.setActionTaken("UNCLAIMEDSETTLED");
			visgl.setActionTaken("UCSET");
			visgl.setActionDate(LocalDateTime.now().toString());
			visgl.setTxnStatus(visgl.getTxnStatus());
			finallist.add(visgl);
		}
		
		txnStatRepo.save(finallist);
		
		return "MARKED FOR CB";	
	}
	
	@RequestMapping(value = "/getSingleRecordDetailVisaIss",method = RequestMethod.POST,headers = "Accept=application/json")
	public VISAISSGLTransactionStatusReport getSingleRecordDetailVisaIss(@RequestBody String sno) throws JsonParseException, JsonMappingException, IOException
	{
		return txnStatRepo.findOne(Integer.parseInt(sno));
	}
	
	
	
	
	@RequestMapping(value = "/getVISAISSFILTERED/{bool}/{frmdate}/{todate}/{cardnum}/{frmamt}/{toamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getVISAISSFILTERED(@PathVariable String bool,
			@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum,
			@PathVariable String frmamt,@PathVariable String toamt)
	{		
		System.out.println(frmdate+">"+todate+">"+frmamt+">"+toamt+">"+cardnum+">"+bool);
		if(bool.equals("000"))
		{
			return txnStatRepo.getVISAISS000(frmdate, todate);
		}
		else if(bool.equals("010"))
		{
			return txnStatRepo.getVISAISS010(frmdate, todate, frmamt);
		}
		else if(bool.equals("001"))
		{
			return txnStatRepo.getVISAISS001(frmdate, todate, toamt);
		}
		else if(bool.equals("011"))
		{
			return txnStatRepo.getVISAISS011(frmdate, todate, frmamt, toamt);
		}
		else if(bool.equals("100"))
		{
			return txnStatRepo.getVISAISS100(frmdate, todate, cardnum);
		}
		else if(bool.equals("110"))
		{
			return txnStatRepo.getVISAISS110(frmdate, todate, cardnum, frmamt);
		}
		else if(bool.equals("101"))
		{
			return txnStatRepo.getVISAISS101(frmdate, todate, cardnum, toamt);
		}
		else if(bool.equals("111"))
		{
			return txnStatRepo.getVISAISS111(frmdate, todate, cardnum, frmamt, toamt);
		}
		else
		{
			return null;
		}
		
	}
	
	@RequestMapping(value = "/getVISAISSFILTEREDCLAIMED/{bool}/{frmdate}/{todate}/{cardnum}/{frmamt}/{toamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getVISAISSFILTEREDCLAIMED(@PathVariable String bool,
			@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum,
			@PathVariable String frmamt,@PathVariable String toamt)
	{		
		System.out.println(frmdate+">"+todate+">"+frmamt+">"+toamt+">"+cardnum+">"+bool);
		if(bool.equals("000"))
		{
			return txnStatRepo.getVISAISSCLAIMED000(frmdate, todate);
		}
		else if(bool.equals("010"))
		{
			return txnStatRepo.getVISAISSCLAIMED010(frmdate, todate, frmamt);
		}
		else if(bool.equals("001"))
		{
			return txnStatRepo.getVISAISSCLAIMED001(frmdate, todate, toamt);
		}
		else if(bool.equals("011"))
		{
			return txnStatRepo.getVISAISSCLAIMED011(frmdate, todate, frmamt, toamt);
		}
		else if(bool.equals("100"))
		{
			return txnStatRepo.getVISAISSCLAIMED100(frmdate, todate, cardnum);
		}
		else if(bool.equals("110"))
		{
			return txnStatRepo.getVISAISSCLAIMED110(frmdate, todate, cardnum, frmamt);
		}
		else if(bool.equals("101"))
		{
			return txnStatRepo.getVISAISSCLAIMED101(frmdate, todate, cardnum, toamt);
		}
		else if(bool.equals("111"))
		{
			return txnStatRepo.getVISAISSCLAIMED111(frmdate, todate, cardnum, frmamt, toamt);
		}
		else
		{
			return null;
		}
		
	}
	
	
	@RequestMapping(value = "/getVISAISSFILTEREDCB/{bool}/{frmdate}/{todate}/{cardnum}/{frmamt}/{toamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VisaAllDisputes> getVISAISSFILTEREDCB(@PathVariable String bool,
			@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum,
			@PathVariable String frmamt,@PathVariable String toamt)
	{		
		System.out.println(frmdate+">"+todate+">"+frmamt+">"+toamt+">"+cardnum+">"+bool);
		if(bool.equals("000"))
		{
			return visaDispRepo.getVISAISSCB000(frmdate, todate);
		}
		else if(bool.equals("010"))
		{
			return visaDispRepo.getVISAISSCB010(frmdate, todate, frmamt);
		}
		else if(bool.equals("001"))
		{
			return visaDispRepo.getVISAISSCB001(frmdate, todate, toamt);
		}
		else if(bool.equals("011"))
		{
			return visaDispRepo.getVISAISSCB011(frmdate, todate, frmamt, toamt);
		}
		else if(bool.equals("100"))
		{
			return visaDispRepo.getVISAISSCB100(frmdate, todate, cardnum);
		}
		else if(bool.equals("110"))
		{
			return visaDispRepo.getVISAISSCB110(frmdate, todate, cardnum, frmamt);
		}
		else if(bool.equals("101"))
		{
			return visaDispRepo.getVISAISSCB101(frmdate, todate, cardnum, toamt);
		}
		else if(bool.equals("111"))
		{
			return visaDispRepo.getVISAISSCB111(frmdate, todate, cardnum, frmamt, toamt);
		}
		else
		{
			return null;
		}
		
	}
	
	@RequestMapping(value = "/getVISAISSFILTEREDDUPCLAIM/{bool}/{frmdate}/{todate}/{cardnum}/{frmamt}/{toamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getVISAISSFILTEREDDUPCLAIM(@PathVariable String bool,
			@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum,
			@PathVariable String frmamt,@PathVariable String toamt)
	{		
		System.out.println(frmdate+">"+todate+">"+frmamt+">"+toamt+">"+cardnum+">"+bool);
		if(bool.equals("000"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED000(frmdate, todate);
		}
		else if(bool.equals("010"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED010(frmdate, todate, frmamt);
		}
		else if(bool.equals("001"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED001(frmdate, todate, toamt);
		}
		else if(bool.equals("011"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED011(frmdate, todate, frmamt, toamt);
		}
		else if(bool.equals("100"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED100(frmdate, todate, cardnum);
		}
		else if(bool.equals("110"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED110(frmdate, todate, cardnum, frmamt);
		}
		else if(bool.equals("101"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED101(frmdate, todate, cardnum, toamt);
		}
		else if(bool.equals("111"))
		{
			return txnStatRepo.getVISAISSDUPCLAIMED111(frmdate, todate, cardnum, frmamt, toamt);
		}
		else
		{
			return null;
		}
		
	}
	
	
	@RequestMapping(value = "/getVISATXNQRY/{bool}/{frmdate}/{todate}/{cardnum}/{frmamt}/{toamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getVISATXNQRY(@PathVariable String bool,
			@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum,
			@PathVariable String frmamt,@PathVariable String toamt)
	{		
		System.out.println(frmdate+">"+todate+">"+frmamt+">"+toamt+">"+cardnum+">"+bool);
		
		if(bool.equals("0000"))
		{
			return txnStatRepo.getVISATXNQRY0000(cardnum);
		}
		else if(bool.equals("0001"))
		{
			return txnStatRepo.getVISATXNQRY0001(cardnum,toamt);
		}
		else if(bool.equals("0010"))
		{
			return txnStatRepo.getVISATXNQRY0010(cardnum,frmamt);
		}
		else if(bool.equals("0011"))
		{
			return txnStatRepo.getVISATXNQRY0011(cardnum,frmamt,toamt);
		}
		else if(bool.equals("0100"))
		{
			return txnStatRepo.getVISATXNQRY0100(cardnum,todate);
		}
		else if(bool.equals("0101"))
		{
			return txnStatRepo.getVISATXNQRY0101(cardnum,todate,toamt);
		}
		else if(bool.equals("0110"))
		{
			return txnStatRepo.getVISATXNQRY0110(cardnum,todate,frmamt);
		}
		else if(bool.equals("0111"))
		{
			return txnStatRepo.getVISATXNQRY0111(cardnum,todate,frmamt,toamt);
		}
		else if(bool.equals("1000"))
		{
			return txnStatRepo.getVISATXNQRY1000(cardnum,frmdate);
		}
		else if(bool.equals("1001"))
		{
			return txnStatRepo.getVISATXNQRY1001(cardnum,frmdate,toamt);
		}
		else if(bool.equals("1010"))
		{
			return txnStatRepo.getVISATXNQRY1010(cardnum,frmdate,frmamt);
		}
		else if(bool.equals("1011"))
		{
			return txnStatRepo.getVISATXNQRY1011(cardnum,frmdate,frmamt,toamt);
		}
		else if(bool.equals("1100"))
		{
			return txnStatRepo.getVISATXNQRY1100(cardnum,frmdate,todate);
		}
		else if(bool.equals("1101"))
		{
			return txnStatRepo.getVISATXNQRY1101(cardnum,frmdate,todate,toamt);
		}
		else if(bool.equals("1110"))
		{
			return txnStatRepo.getVISATXNQRY1110(cardnum,frmdate,todate,frmamt);
		}
		else if(bool.equals("1111"))
		{
			return txnStatRepo.getVISATXNQRY1111(cardnum,frmdate,todate,frmamt,toamt);
		}
		else
		{
			return null;
		}	
	}
	
	@RequestMapping(value = "/getVisaHotelTipsTxns/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAISSGLTransactionStatusReport> getVisaHotelTipsTxns(@PathVariable String curRecDate)
	{
		DayOfYear doy=new DayOfYear();
		String txndate=doy.dateFirstWS(curRecDate);
		return txnStatRepo.getHotelTipsTxns(txndate);
	}
	
	@RequestMapping(value = "/getVISACBForTTUM/{curRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VisaAllDisputes> getVISACBForTTUM(@PathVariable String curRecDate)
	{
		DayOfYear doy=new DayOfYear();
		Integer txndate=(Integer.parseInt(doy.dateFirstWS(curRecDate))-31);
		return visaDispRepo.getVISACBForTTUM(String.valueOf(txndate));
	}
}
