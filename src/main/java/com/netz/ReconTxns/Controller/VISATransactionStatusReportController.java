package com.netz.ReconTxns.Controller;

import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.Pojo.JulianToCalendarDate;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.netz.ReconTxns.Model.VISAGLTransactionStatusReport;
import com.netz.ReconTxns.Repository.VISAGLTransactionStatusReportRepository;
import com.netz.ReconTxns.Repository.VISAITRepository;

@RestController
public class VISATransactionStatusReportController 
{
	//@Autowired
	//private VISATransactionStatusReportRepository txnStatRepo1;
	
	@Autowired
	private VISAGLTransactionStatusReportRepository txnStatRepo;
	
	@Autowired
	private VISAITRepository visaitRepo;
	
	
	@RequestMapping(value = "/DeleteVisaTransactionReport/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void DeleteVisaTransactionReport(@PathVariable String currRecDateNC)
	{
		txnStatRepo.DeleteVisaTransactionReport(currRecDateNC);	
	}
	
	@RequestMapping(value = "/InsertVisaTransactionReport/{currRecDateNC}/{currRecDateCon}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void InsertVisaTransactionReport(@PathVariable String currRecDateNC,@PathVariable String currRecDateCon)
	{
		txnStatRepo.InsertVisaTransactionReport(currRecDateNC,currRecDateCon);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport1/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport1(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport1(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport2/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport2(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport2(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport3/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport3(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport3(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport4/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport4(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport4(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport5/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport5(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport5(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport6/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport6(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport6(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport7/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport7(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport7(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport8/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport8(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport8(currRecDateNC);	
	}
	
	/*@RequestMapping(value = "/UpdateVisaTransactionReport9/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport9(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport9(currRecDateNC);	
	}*/
	
	@RequestMapping(value = "/UpdateVisaTransactionReport10/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport10(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport10(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport11/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport11(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport11(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport12/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport12(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport12(currRecDateNC);	
	}

	@RequestMapping(value = "/UpdateVisaTransactionReport13/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport13(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport13(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport14/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport14(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport14(currRecDateNC);	
	}
	
	@RequestMapping(value = "/UpdateVisaTransactionReport15/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public void UpdateVisaTransactionReport15(@PathVariable String currRecDateNC)
	{
		txnStatRepo.UpdateVisaTransactionReport15(currRecDateNC);	
	}
	
	
	
	
	//////////////////TO POPULATE IN OUTPUT REPORTS
	
	
	
	
	
	
	
	@RequestMapping(value = "/visaIntSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIntRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaDomSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaDomRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIntSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntSuccKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIntRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntRevKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaDomSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomSuccKBLAmount(currRecDateNC);	
	}

	@RequestMapping(value = "/visaDomRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomRevKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomSuccKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomSuccKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomSuccKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomRevKBLCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomRevKBLCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomRevKBLCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntSuccKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntRevKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomSuccKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomSuccKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomSuccKBLAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomRevKBLAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomRevKBLAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomRevKBLAmount(currRecDateNC);	
	}
	
	
	////KBNA STARTS	
	@RequestMapping(value = "/visaIntSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIntRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaDomSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaDomRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIntSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntSuccKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaIntRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaIntRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaIntRevKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/visaDomSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomSuccKBNAmount(currRecDateNC);	
	}

	@RequestMapping(value = "/visaDomRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer visaDomRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.visaDomRevKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomSuccKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomSuccKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomSuccKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomRevKBNCount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomRevKBNCount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomRevKBNCount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntSuccKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLIntRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLIntRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLIntRevKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomSuccKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomSuccKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomSuccKBNAmount(currRecDateNC);	
	}
	
	@RequestMapping(value = "/GLDomRevKBNAmount/{currRecDateNC}",method = RequestMethod.GET,headers = "Accept=application/json")
	public Integer GLDomRevKBNAmount(@PathVariable String currRecDateNC)
	{
		return txnStatRepo.GLDomRevKBNAmount(currRecDateNC);	
	}

	
	/////////////////////////////VISA RECON REPORT:::::
	
	
	@RequestMapping(value = "/visaRRDOMSUCCKBL/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRDOMSUCCKBL(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRDOMSUCCKBL(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	@RequestMapping(value = "/visaRRDOMREVKBL/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRDOMREVKBL(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRDOMREVKBL(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	@RequestMapping(value = "/visaRRINTSUCCKBL/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRINTSUCCKBL(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRINTSUCCKBL(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	@RequestMapping(value = "/visaRRINTREVKBL/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRINTREVKBL(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRINTREVKBL(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}

///////////////////////////////////////	
	@RequestMapping(value = "/visaRRDOMSUCCKBN/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRDOMSUCCKBN(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRDOMSUCCKBN(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	@RequestMapping(value = "/visaRRDOMREVKBN/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRDOMREVKBN(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRDOMREVKBN(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	@RequestMapping(value = "/visaRRINTSUCCKBN/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRINTSUCCKBN(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRINTSUCCKBN(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	@RequestMapping(value = "/visaRRINTREVKBN/{currRecDate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<String[]> visaRRINTREVKBN(@PathVariable String currRecDate) throws ParseException
	{
		List<Object[]> list= visaitRepo.visaRRINTREVKBN(currRecDate);	
		List<String[]> newList=new ArrayList<String[]>();
		JulianToCalendarDate jtcd=new JulianToCalendarDate();
		
		for(int i=0;i<list.size();i++)
		{
			Object[] obj=list.get(i);
			String[] str=new String[3];
			
			str[0]=jtcd.getDate(String.valueOf(obj[0]));
			str[1]=String.valueOf(obj[1]);
			str[2]=String.valueOf(obj[2]);
			
			newList.add(str);	
		}
		return newList;
	}
	
	//////////////////VISA SEARCH BOOLEAN
	
	
	@RequestMapping(value = "/getVISAACQ000/{frmdate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ000(@PathVariable String frmdate)
	{
		return txnStatRepo.getVISAACQ000(frmdate);	
	}
	
	@RequestMapping(value = "/getVISAACQ010/{frmdate}/{txnamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ010(@PathVariable String frmdate,
			@PathVariable String txnamt)
	{
		return txnStatRepo.getVISAACQ010(frmdate, txnamt);	
	}
	
	@RequestMapping(value = "/getVISAACQ001/{frmdate}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ001(@PathVariable String frmdate,@PathVariable String cardnum)
	{
		return txnStatRepo.getVISAACQ001(frmdate, cardnum);	
	}
	
	@RequestMapping(value = "/getVISAACQ011/{frmdate}/{txnamt}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ011(@PathVariable String frmdate,
			@PathVariable String txnamt,@PathVariable String cardnum)
	{
		return txnStatRepo.getVISAACQ011(frmdate, txnamt, cardnum);	
	}
	
	@RequestMapping(value = "/getVISAACQ100/{frmdate}/{todate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ100(@PathVariable String frmdate,@PathVariable String todate)
	{
		return txnStatRepo.getVISAACQ100(frmdate, todate);	
	}
	
	@RequestMapping(value = "/getVISAACQ110/{frmdate}/{todate}/{txnamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ110(@PathVariable String frmdate,@PathVariable String todate,
			@PathVariable String txnamt)
	{
		return txnStatRepo.getVISAACQ110(frmdate, todate, txnamt);	
	}
	
	@RequestMapping(value = "/getVISAACQ101/{frmdate}/{todate}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ101(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum)
	{
		return txnStatRepo.getVISAACQ101(frmdate, todate, cardnum);	
	}
	
	@RequestMapping(value = "/getVISAACQ111/{frmdate}/{todate}/{txnamt}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQ111(@PathVariable String frmdate,@PathVariable String todate,
			@PathVariable String txnamt,@PathVariable String cardnum)
	{
		return txnStatRepo.getVISAACQ111(frmdate, todate, txnamt, cardnum);	
	}
	
	//////////////////VISA SEARCH BOOLEAN WITHOUT FROM DATE
		
		
	@RequestMapping(value = "/getVISAACQW000/{frmdate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW000(@PathVariable String frmdate)
	{
	return txnStatRepo.getVISAACQW000();	
	}
	
	@RequestMapping(value = "/getVISAACQW010/{frmdate}/{txnamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW010(@PathVariable String frmdate,
	@PathVariable String txnamt)
	{
	return txnStatRepo.getVISAACQW010( txnamt);	
	}
	
	@RequestMapping(value = "/getVISAACQW001/{frmdate}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW001(@PathVariable String frmdate,@PathVariable String cardnum)
	{
	return txnStatRepo.getVISAACQW001( cardnum);	
	}
	
	@RequestMapping(value = "/getVISAACQW011/{frmdate}/{txnamt}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW011(@PathVariable String frmdate,
	@PathVariable String txnamt,@PathVariable String cardnum)
	{
	return txnStatRepo.getVISAACQW011( txnamt, cardnum);	
	}
	
	@RequestMapping(value = "/getVISAACQW100/{frmdate}/{todate}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW100(@PathVariable String frmdate,@PathVariable String todate)
	{
	return txnStatRepo.getVISAACQW100( todate);	
	}
	
	@RequestMapping(value = "/getVISAACQW110/{frmdate}/{todate}/{txnamt}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW110(@PathVariable String frmdate,@PathVariable String todate,
	@PathVariable String txnamt)
	{
	return txnStatRepo.getVISAACQW110( todate, txnamt);	
	}
	
	@RequestMapping(value = "/getVISAACQW101/{frmdate}/{todate}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW101(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String cardnum)
	{
	return txnStatRepo.getVISAACQW101( todate, cardnum);	
	}
	
	@RequestMapping(value = "/getVISAACQW111/{frmdate}/{todate}/{txnamt}/{cardnum}",method = RequestMethod.GET,headers = "Accept=application/json")
	public List<VISAGLTransactionStatusReport> getVISAACQW111(@PathVariable String frmdate,@PathVariable String todate,
	@PathVariable String txnamt,@PathVariable String cardnum)
	{
	return txnStatRepo.getVISAACQW111( todate, txnamt, cardnum);	
	}
	@RequestMapping(value = "/MARKVISAACQCHARGEBACKS",method = RequestMethod.POST,headers = "Accept=application/json")
	public String MARKVISAACQCHARGEBACKS(@RequestBody List<Integer> snolist) throws JsonParseException, JsonMappingException, IOException
	{
		LocalDate curDate = LocalDate.now();
		LocalDate cbcDate = curDate.plusDays(30);
		
	    DateTimeFormatter formatters = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	    
	    String curDateVal = curDate.format(formatters);
	    String cbcDateVal = cbcDate.format(formatters);
	    
		List<VISAGLTransactionStatusReport> finallist=new ArrayList<VISAGLTransactionStatusReport>();
		for(int i=0;i<snolist.size();i++)
		{		
			VISAGLTransactionStatusReport visgl=txnStatRepo.findOne(snolist.get(i));
			visgl.setSettleStatus("CHARGEGBACK");
			visgl.setActionDate(curDateVal);
			visgl.setChargebackCheckDate(cbcDateVal);
			finallist.add(visgl);
		}
		
		txnStatRepo.save(finallist);
		
		return "MARKED AS VISA CB";	
	}
}
