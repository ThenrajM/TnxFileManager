package com.netz.ReconTxns.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Model.GLAtmReport;
import com.netz.ReconTxns.Repository.GLAtmRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.LastStanReportRepository;
import com.netz.ReconTxns.Repository.SwitchTransactionStatusReportRepository;
import com.netz.ReconTxns.Repository.TempStanGLRepository;

@RestController
public class GLAtmController 
{
	@Autowired
	private TempStanGLRepository tempStanRepo;
	
	@Autowired
	private HOSTITRepository hostRepo;
	
	@Autowired
	private GLAtmRepository glAtmRepo;
	
	@Autowired
	private LastStanReportRepository lastStanRepo;
	
	@Autowired
	private SwitchTransactionStatusReportRepository swTxnRepo;
	
	@RequestMapping(value="/getLastStanUsingATM/{currDate}",method=RequestMethod.GET)
	public List<Object> getLastStanUsingATM(@PathVariable String currDate)
	{
		return lastStanRepo.getFromStanToStan(currDate);
	}
	
	@RequestMapping(value="/genGLATMNEW/{prvDate}/{currDate}",method=RequestMethod.GET)
	public String genGLATMNEW(@PathVariable String prvDate,@PathVariable String currDate)
	{
		DayOfYear doy                      = new DayOfYear();
		String recondate                   = currDate.substring(6,8)+"-"+currDate.substring(4,6)+"-"+currDate.substring(0,4);
		List<GLAtmReport> glatmlist        = glAtmRepo.getGLAtmReport(recondate);
		HashMap<String,GLAtmReport> glhash = new HashMap<String,GLAtmReport>();
		List<GLAtmReport> glatmfinal       = new ArrayList<GLAtmReport>();
		
		for(int j=0;j<glatmlist.size();j++)
		{
			GLAtmReport glatm=glatmlist.get(j);
			glhash.put(glatm.getAtmId().trim(),glatm);
		}
		
		List<Object> stanList=(List<Object>) lastStanRepo.getFromStanToStanUDPATE(currDate);
		
		Object[] ete=null;
		for(int i=0;i<stanList.size();i++)
		{
			ete=(Object[]) stanList.get(i);
			String entityId=String.valueOf(ete[0]);
			
			String frmdate=doy.yearFirst(String.valueOf(ete[1]).split("\\|")[0]);			
			String frmStan=String.valueOf(ete[1]).split("\\|")[1];
			String toStan=String.valueOf(ete[2]);
			
			String todate=doy.yearFirst(currDate);
			String curRecDateNC=currDate.substring(6,8)+"-"+currDate.substring(4,6)+"-"+currDate.substring(0,4);

			if(!frmStan.equals("0") & !toStan.equals("0"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+toStan;
				}
				
				System.out.println(entityId+","+frmStan+","+toStan);

				String amount1  = hostRepo.getSumAmountFrStan1(entityId,"2"+frmStan,"2"+toStan,frmdate,todate);
				String amount2  = hostRepo.getSumAmountFrStan2(entityId,"4"+frmStan,"4"+toStan,frmdate,todate);			
				String loroAmt1 = swTxnRepo.getLoroDetailsForATM1(entityId,frmStan,toStan);
				
				System.out.println(loroAmt1);
				
				if(loroAmt1!=null)
				{
					if(glhash.containsKey(entityId))
					{
						GLAtmReport glatm=glhash.get(entityId);
						glatm.setGlLoro(loroAmt1);
						glhash.replace(entityId,glhash.get(entityId),glatm);
					}
					//glAtmRepo.saveGLATMLoro(entityId,loroAmt1,curRecDateNC);
				}
				else
				{
					if(glhash.containsKey(entityId))
					{
						GLAtmReport glatm=glhash.get(entityId);
						glatm.setGlLoro("0");
						glhash.replace(entityId,glhash.get(entityId),glatm);
					}
					//glAtmRepo.saveGLATMLoro(entityId,"0",curRecDateNC);
				}
				
				if(amount1!=null & amount2!=null)
				{
					amount1       = amount1.substring(0,amount1.length()-2);
					amount2       = amount2.substring(0,amount2.length()-2);
					int amt       = Integer.parseInt(amount1)-Integer.parseInt(amount2);
					String amount = String.valueOf(amt);
					
					System.out.println(entityId+","+amount);					
					
					if(amount.length()>3)
					{
						if(glhash.containsKey(entityId))
						{
							GLAtmReport glatm=glhash.get(entityId);
							glatm.setGlDisp(String.valueOf(amount));
							glhash.replace(entityId,glhash.get(entityId),glatm);
						}
						//glAtmRepo.saveGLATM(entityId, String.valueOf(amount),curRecDateNC);
					}
					else
					{
						if(glhash.containsKey(entityId))
						{
							GLAtmReport glatm=glhash.get(entityId);
							glatm.setGlDisp("0");
							glhash.replace(entityId,glhash.get(entityId),glatm);
						}
						//glAtmRepo.saveGLATM(entityId,"0",curRecDateNC);
					}					
				}
				else if(amount1!=null & amount2==null)
				{
					String amount=String.valueOf(amount1);
					
					System.out.println(entityId+","+amount);
					
					if(amount.length()>3)
					{
						if(glhash.containsKey(entityId))
						{
							GLAtmReport glatm=glhash.get(entityId);
							glatm.setGlDisp(String.valueOf(amount.substring(0,amount.length()-2)));
							glhash.replace(entityId,glhash.get(entityId),glatm);
						}
						//glAtmRepo.saveGLATM(entityId, String.valueOf(amount.substring(0,amount.length()-2)),curRecDateNC);
					}
					else
					{
						if(glhash.containsKey(entityId))
						{
							GLAtmReport glatm=glhash.get(entityId);
							glatm.setGlDisp("0");
							glhash.replace(entityId,glhash.get(entityId),glatm);
						}
						//glAtmRepo.saveGLATM(entityId,"0",curRecDateNC);
					}
				}
				
			}
		}
		
		glhash.forEach((key, value) -> {glatmfinal.add(value);});
		
		glAtmRepo.save(glatmfinal);
		
		System.out.println("DONE");
		return "DONE";
	}
	
	@RequestMapping(value="/genGLATM/{prvDate}/{currDate}",method=RequestMethod.GET)
	public String frmStanToStan(@PathVariable String prvDate,@PathVariable String currDate)
	{
		glAtmRepo.glatmInsert(currDate);
		
		DayOfYear doy=new DayOfYear();
		
		List<Object> stanList=(List<Object>) lastStanRepo.getFromStanToStanUDPATE(currDate);
		Object[] ete=null;
		for(int i=0;i<stanList.size();i++)
		{
			ete=(Object[]) stanList.get(i);
			String entityId=String.valueOf(ete[0]);
			
			String frmdate=doy.yearFirst(String.valueOf(ete[1]).split("\\|")[0]);			
			String frmStan=String.valueOf(ete[1]).split("\\|")[1];
			String toStan=String.valueOf(ete[2]);
			
			String todate=doy.yearFirst(currDate);
			String curRecDateNC=currDate.substring(6,8)+"-"+currDate.substring(4,6)+"-"+currDate.substring(0,4);

			if(!frmStan.equals("0") & !toStan.equals("0"))
			{
				String zeros="000000";
				
				if(frmStan.length()<=6)
				{
					frmStan=zeros.substring(0,zeros.length()-frmStan.length())+(Integer.parseInt(frmStan)+1);
				}
				
				if(toStan.length()<=6)
				{
					toStan=zeros.substring(0,zeros.length()-toStan.length())+toStan;
				}
				
				System.out.println(entityId+","+frmStan+","+toStan);

				String amount1  = hostRepo.getSumAmountFrStan1(entityId,"2"+frmStan,"2"+toStan,frmdate,todate);
				String amount2  = hostRepo.getSumAmountFrStan2(entityId,"4"+frmStan,"4"+toStan,frmdate,todate);			
				String loroAmt1 = swTxnRepo.getLoroDetailsForATM1(entityId,frmStan,toStan);
				
				System.out.println(loroAmt1);
				
				if(loroAmt1!=null)
				{
					glAtmRepo.saveGLATMLoro(entityId,loroAmt1,curRecDateNC);
				}
				else
				{
					glAtmRepo.saveGLATMLoro(entityId,"0",curRecDateNC);
				}
				
				if(amount1!=null & amount2!=null)
				{
					amount1       = amount1.substring(0,amount1.length()-2);
					amount2       = amount2.substring(0,amount2.length()-2);
					int amt       = Integer.parseInt(amount1)-Integer.parseInt(amount2);
					String amount = String.valueOf(amt);
					
					System.out.println(entityId+","+amount);					
					
					if(amount.length()>3)
					{
						glAtmRepo.saveGLATM(entityId, String.valueOf(amount),curRecDateNC);
					}
					else
					{
						glAtmRepo.saveGLATM(entityId,"0",curRecDateNC);
					}					
				}
				else if(amount1!=null & amount2==null)
				{
					String amount=String.valueOf(amount1);
					
					System.out.println(entityId+","+amount);
					
					if(amount.length()>3)
					{
						glAtmRepo.saveGLATM(entityId, String.valueOf(amount.substring(0,amount.length()-2)),curRecDateNC);
					}
					else
					{
						glAtmRepo.saveGLATM(entityId,"0",curRecDateNC);
					}
				}
				
			}
		}
		System.out.println("DONE");
		return "DONE";
	}
	/*
	 * @RequestMapping(value="/genGLATM/date13",method=RequestMethod.GET) public
	 * String convert() { List<TempStanGL> stanList=(List<TempStanGL>)
	 * tempStanRepo.findAll(); TempStanGL tsg=null; for(int
	 * i=0;i<stanList.size();i++) { tsg=(TempStanGL) stanList.get(i); String
	 * entityId=tsg.getAtmid(); String frmStan=tsg.getDate12(); String
	 * toStan=tsg.getDate13();
	 * 
	 * if(!frmStan.equals("0") & !toStan.equals("0")) { if(frmStan.length()<=6) {
	 * frmStan="000000"+frmStan; }
	 * 
	 * if(toStan.length()<=6) { toStan="000000"+toStan; }
	 * 
	 * String amount=atmRepo.getSumAmountFrStan(entityId,frmStan ,toStan);
	 * 
	 * System.out.println(entityId+","+amount);
	 * 
	 * if(amount!=null) { glAtmRepo.saveGLATM(entityId,
	 * String.valueOf(amount.substring(0,amount.length()-2))); }
	 * 
	 * } } System.out.println("DONE"); return "DONE"; }
	 * 
	 * @RequestMapping(value="/genGLATM/date14",method=RequestMethod.GET) public
	 * String date14() { List<TempStanGL> stanList=(List<TempStanGL>)
	 * tempStanRepo.findAll();
	 * 
	 * TempStanGL tsg=null; for(int i=0;i<stanList.size();i++) { tsg=(TempStanGL)
	 * stanList.get(i); String entityId=tsg.getAtmid(); String
	 * frmStan=tsg.getDate13(); String toStan=tsg.getDate14();
	 * 
	 * if(!frmStan.equals("0") & !toStan.equals("0")) { if(frmStan.length()<=6) {
	 * frmStan="000000"+frmStan; }
	 * 
	 * if(toStan.length()<=6) { toStan="000000"+toStan; }
	 * 
	 * String amount=atmRepo.getSumAmountFrStan(entityId,frmStan ,toStan);
	 * 
	 * System.out.println(entityId+","+amount);
	 * 
	 * if(amount!=null) { glAtmRepo.saveGLATM(entityId,
	 * String.valueOf(amount.substring(0,amount.length()-2))); } } }
	 * System.out.println("DONE"); return "DONE"; }
	 * 
	 * @RequestMapping(value="/genGLATM/date15",method=RequestMethod.GET) public
	 * String date15() { List<TempStanGL> stanList=(List<TempStanGL>)
	 * tempStanRepo.findAll();
	 * 
	 * TempStanGL tsg=null; for(int i=0;i<stanList.size();i++) { tsg=(TempStanGL)
	 * stanList.get(i); String entityId=tsg.getAtmid(); String
	 * frmStan=tsg.getDate14(); String toStan=tsg.getDate15();
	 * 
	 * if(!frmStan.equals("0") & !toStan.equals("0")) { if(frmStan.length()<=6) {
	 * frmStan="000000"+frmStan; }
	 * 
	 * if(toStan.length()<=6) { toStan="000000"+toStan; }
	 * 
	 * String amount=atmRepo.getSumAmountFrStan(entityId,frmStan ,toStan);
	 * 
	 * System.out.println(entityId+","+amount);
	 * 
	 * if(amount!=null) { glAtmRepo.saveGLATM(entityId,
	 * String.valueOf(amount.substring(0,amount.length()-2))); } } }
	 * System.out.println("DONE"); return "DONE"; }
	 * 
	 * @RequestMapping(value="/genGLATM/date16",method=RequestMethod.GET) public
	 * String date16() { List<TempStanGL> stanList=(List<TempStanGL>)
	 * tempStanRepo.findAll();
	 * 
	 * TempStanGL tsg=null; for(int i=0;i<stanList.size();i++) { tsg=(TempStanGL)
	 * stanList.get(i); String entityId=tsg.getAtmid(); String
	 * frmStan=tsg.getDate15(); String toStan=tsg.getDate16();
	 * 
	 * if(!frmStan.equals("0") & !toStan.equals("0")) { if(frmStan.length()<=6) {
	 * frmStan="000000"+frmStan; }
	 * 
	 * if(toStan.length()<=6) { toStan="000000"+toStan; }
	 * 
	 * String amount=atmRepo.getSumAmountFrStan(entityId,frmStan ,toStan);
	 * 
	 * System.out.println(entityId+","+amount);
	 * 
	 * if(amount!=null) { glAtmRepo.saveGLATM(entityId,
	 * String.valueOf(amount.substring(0,amount.length()-2))); } } }
	 * System.out.println("DONE"); return "DONE"; }
	 * 
	 * @RequestMapping(value="/genGLATM/date17",method=RequestMethod.GET) public
	 * String date17() { List<TempStanGL> stanList=(List<TempStanGL>)
	 * tempStanRepo.findAll();
	 * 
	 * TempStanGL tsg=null; for(int i=0;i<stanList.size();i++) { tsg=(TempStanGL)
	 * stanList.get(i); String entityId=tsg.getAtmid(); String
	 * frmStan=tsg.getDate16(); String toStan=tsg.getDate17();
	 * 
	 * if(!frmStan.equals("0") & !toStan.equals("0")) { if(frmStan.length()<=6) {
	 * frmStan="000000"+frmStan; }
	 * 
	 * if(toStan.length()<=6) { toStan="000000"+toStan; }
	 * 
	 * String amount=atmRepo.getSumAmountFrStan(entityId,frmStan ,toStan);
	 * 
	 * System.out.println(entityId+","+amount);
	 * 
	 * if(amount!=null) { glAtmRepo.saveGLATM(entityId,
	 * String.valueOf(amount.substring(0,amount.length()-2))); } } }
	 * System.out.println("DONE"); return "DONE"; }
	 */
	
	
	@RequestMapping(value = "/glatmInsert/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmInsert(@PathVariable String txdate) 
	{
		glAtmRepo.glatmInsert(txdate);
	}
	
	@RequestMapping(value = "/glatmInsert2/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmInsert2(@PathVariable String txdate) 
	{
		glAtmRepo.glatmInsert2(txdate);
	}
	
	@RequestMapping(value = "/glatmDelete/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmDelete(@PathVariable String txdate) 
	{
		glAtmRepo.glatmDelete(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate1/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate1(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate1(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate1Short/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate1Short(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate1Short(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate11Short/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate11Short(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate11Short(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate1Over/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate1Over(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate1Over(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate11Over/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate11Over(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate11Over(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate1Disp/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate1Disp(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate1Disp(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate11Disp/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate11Disp(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate11Disp(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate2/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate2(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate2(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate3/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate3(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate3(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate4/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate4(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate4(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate41/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate41(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate41(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate5/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate5(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate5(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate6/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate6(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate6(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate7/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate7(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate7(txdate);
	}
	
	@RequestMapping(value = "/glatmUpdate8/{txdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void glatmUpdate8(@PathVariable String txdate) 
	{
		glAtmRepo.glatmUpdate8(txdate);
	}
	
	@RequestMapping(value = "/tempstanInsert", method = RequestMethod.GET, headers = "Accept=application/json")
	public void tempstanInsert() 
	{
		tempStanRepo.tempstanInsert();
	}
	
	@RequestMapping(value = "/tempstanInsert2", method = RequestMethod.GET, headers = "Accept=application/json")
	public void tempstanInsert2() 
	{
		tempStanRepo.tempstanInsert2();
	}
	
	@RequestMapping(value = "/tempstanDelete", method = RequestMethod.GET, headers = "Accept=application/json")
	public void tempstanDelete() 
	{
		tempStanRepo.tempstanDelete();
	}
	
	@RequestMapping(value = "/getGL_ATM",method = RequestMethod.GET,headers="Accept=application/json")
	public List<GLAtmReport> getGLATM()
	{
		return glAtmRepo.getGLATMReport();
	}
	
	@RequestMapping(value = "/getAllOvg/{txdate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<GLAtmReport> getAllOvg(@PathVariable String txdate)
	{
		return glAtmRepo.getAllOvg(txdate);
	}
	
	@RequestMapping(value = "/getAllShg/{txdate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<GLAtmReport> getAllShg(@PathVariable String txdate)
	{
		return glAtmRepo.getAllShg(txdate);
	}
	
	
	@RequestMapping(value = "/getGLATMWithoutATMID/{fromdate}/{todate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<GLAtmReport> getGLATMWithoutATMID(@PathVariable String fromdate,@PathVariable String todate)
	{
		return glAtmRepo.getGLATMWithoutATMID(fromdate,todate);
	}
	
	@RequestMapping(value = "/getGLATMWithATMID/{entityId}/{fromdate}/{todate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<GLAtmReport> getGLATMWithATMID(@PathVariable String entityId,@PathVariable String fromdate,@PathVariable String todate)
	{
		return glAtmRepo.getGLATMWithATMID(entityId,fromdate,todate);
	}
	
	@RequestMapping(value = "/recon/getGLAtmReconReport/{fromdate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<GLAtmReport> getGLAtmReport(@PathVariable String fromdate)
	{
		return glAtmRepo.getGLAtmReport(fromdate);
	}
	
	@RequestMapping(value = "/recon/getVaultGLATMTOTALS/{frmdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<Object[]> getVaultGLATMTOTALS(@PathVariable String frmdate)
	{
		 return glAtmRepo.getVaultGLATMTOTALS(frmdate);
	}
	
	@RequestMapping(value = "/recon/getNonVaultGLATMTOTALS/{frmdate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<Object[]> getNonVaultGLATMTOTALS(@PathVariable String frmdate)
	{
		 return glAtmRepo.getNonVaultGLATMTOTALS(frmdate);
	}
}
