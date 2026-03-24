package com.netz.ReconTxns.Controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.sql.rowset.serial.SerialException;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Consolidate.VisaConsolidateAcq;
import com.netz.ReconTxns.Consolidate.VisaConsolidateIss;
import com.netz.ReconTxns.Consolidate.VisaConsolidateIssDispute;
import com.netz.ReconTxns.Consolidate.VisaConsolidateIssIcFee;
import com.netz.ReconTxns.Model.ATMIT;
import com.netz.ReconTxns.Model.ATMITStatus;
import com.netz.ReconTxns.Model.AuditTable;
import com.netz.ReconTxns.Model.CBCustomerDetail;
import com.netz.ReconTxns.Model.ComplaintHistory;
import com.netz.ReconTxns.Model.ComplaintMaster;
import com.netz.ReconTxns.Model.ComplaintTxns;
import com.netz.ReconTxns.Model.DisputeIT;
import com.netz.ReconTxns.Model.DisputeITAdditional;
import com.netz.ReconTxns.Model.DisputeITStatus;
import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.HostITStatus;
import com.netz.ReconTxns.Model.IssuerCbTxn;
import com.netz.ReconTxns.Model.MRLSwitchIT;
import com.netz.ReconTxns.Model.NFSAllDisputes;
import com.netz.ReconTxns.Model.NFSIT;
import com.netz.ReconTxns.Model.NFSITStatus;
import com.netz.ReconTxns.Model.NFSJCBTxns;
import com.netz.ReconTxns.Model.NFSVerifReversals;
import com.netz.ReconTxns.Model.NFSsettlementSummary;
import com.netz.ReconTxns.Model.NfsAcqFile;
import com.netz.ReconTxns.Model.NfsTtum;
import com.netz.ReconTxns.Model.POSIT;
import com.netz.ReconTxns.Model.SwitchIT;
import com.netz.ReconTxns.Model.SwitchITStatus;
import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Model.VISAITStatus;
import com.netz.ReconTxns.Model.VisaIssControlFile;
import com.netz.ReconTxns.Model.VisaIssControlFileTotals;
import com.netz.ReconTxns.Model.VisaIssFile;
import com.netz.ReconTxns.Model.VisaSMSData;
import com.netz.ReconTxns.Repository.ATMITRepository;
import com.netz.ReconTxns.Repository.ATMITSTATUSRepository;
import com.netz.ReconTxns.Repository.AuditTableRepository;
import com.netz.ReconTxns.Repository.DisputeITAdditionalRepository;
import com.netz.ReconTxns.Repository.DisputeITRepository;
import com.netz.ReconTxns.Repository.DisputeITStatusRepository;
import com.netz.ReconTxns.Repository.EJITRepository;
import com.netz.ReconTxns.Repository.FeeAmountRepository;
import com.netz.ReconTxns.Repository.HOSTITRepository;
import com.netz.ReconTxns.Repository.HOSTITSTATUSRepository;
import com.netz.ReconTxns.Repository.IssuerCbRepository;
import com.netz.ReconTxns.Repository.JournalByChannelRepository;
import com.netz.ReconTxns.Repository.MPLUSITRepository;
import com.netz.ReconTxns.Repository.MRLSWITCHITRepository;
import com.netz.ReconTxns.Repository.NFSAllDisputesRepository;
import com.netz.ReconTxns.Repository.NFSITRepository;
import com.netz.ReconTxns.Repository.NFSITSTATUSRepository;
import com.netz.ReconTxns.Repository.NFSJCBTxnsRepository;
import com.netz.ReconTxns.Repository.NFSSettlementSummaryRepository;
import com.netz.ReconTxns.Repository.NFSVerifRepository;
import com.netz.ReconTxns.Repository.NfsAcqFileRepository;
import com.netz.ReconTxns.Repository.NfsTtumRepository;
import com.netz.ReconTxns.Repository.POSITRepository;
import com.netz.ReconTxns.Repository.SWITCHITRepository;
import com.netz.ReconTxns.Repository.SWITCHITSTATUSRepository;
import com.netz.ReconTxns.Repository.TaxAmountRepository;
import com.netz.ReconTxns.Repository.VISAITICFEERepository;
import com.netz.ReconTxns.Repository.VISAITRepository;
import com.netz.ReconTxns.Repository.VISAITSTATUSRepository;
import com.netz.ReconTxns.Repository.VisaAllDisputesRepository;
import com.netz.ReconTxns.Repository.VisaIssControlFileRepository;
import com.netz.ReconTxns.Repository.VisaIssControlFileTotalsRepository;
import com.netz.ReconTxns.Repository.VisaIssFileRepository;
import com.netz.ReconTxns.Repository.VisaSMSDataRepository;
import com.netz.ReconTxns.Service.ATMITService;
import com.netz.ReconTxns.Service.ComplaintHistService;
import com.netz.ReconTxns.Service.ComplaintMasterService;
import com.netz.ReconTxns.Service.ComplaintService;
import com.netz.ReconTxns.Service.CustomerDetailService;
import com.netz.ReconTxns.Service.EJITService;
import com.netz.ReconTxns.Service.HOSTITService;
import com.netz.ReconTxns.Service.NFSITService;
import com.netz.ReconTxns.Service.SWITCHITService;
import com.netz.ReconTxns.Service.VISAITService;

@RestController
@RequestMapping("/recon")
public class MainController
{
	private Logger log=Logger.getLogger(MainController.class);
	
	@Autowired
	private Environment env;
	
	@Autowired
	
	private MRLSWITCHITRepository mrlSwitchRepo;
	
	@Autowired
	private POSITRepository positRepo;
	
	@Autowired
	private VisaAllDisputesRepository visaDispRepo;

	@Autowired
	private ATMITService ATMITServ;
	
	@Autowired
	private EJITService EJITServ;
	
	@Autowired
	private SWITCHITService SwitchITserv;
	
	@Autowired
	private HOSTITService HostITServ;
	
	@Autowired
	private MPLUSITRepository mplusRepo;
	
	@Autowired
	private NFSITService NfsITServ;

	@Autowired
	private ComplaintService compServ;
	
	@Autowired
	private ComplaintMasterService compMasServ;
	
	@Autowired
	private ComplaintHistService compHistServ;
	
	@Autowired
	private DisputeITRepository disputeItRepo;
	
	@Autowired
	private DisputeITStatusRepository disputeItStatRepo;
	
	@Autowired
	private DisputeITAdditionalRepository disputeItAddRepo;
	
	@Autowired
	private CustomerDetailService cusDetServ;
	
	@Autowired
	private ATMITRepository atmitRepo;
	
	@Autowired
	private EJITRepository ejitRepo;
	
	@Autowired
	private SWITCHITRepository swRepo;
	
	@Autowired
	private HOSTITRepository hostRepo;
	
	@Autowired
	private NFSITRepository nfsRepo;
	
	@Autowired
	private NFSJCBTxnsRepository nfsjcbRepo;
	
	@Autowired
	private ATMITSTATUSRepository atmStatRepo;	
	
	@Autowired
	private NFSITSTATUSRepository nfsStatRepo;
	
	@Autowired
	private SWITCHITSTATUSRepository switchStatRepo;
	
	@Autowired
	private HOSTITSTATUSRepository hostStatRepo;
	
	@Autowired
	private AuditTableRepository auditRepo;
	
	@Autowired
	private NfsAcqFileRepository nfsAcqFileRepo;
	
	@Autowired
	private IssuerCbRepository issuerRepo;
	
	@Autowired
	private JournalByChannelRepository journalByChannelRepo;
	
	@Autowired
	private FeeAmountRepository feeAmountRepo;
	
	@Autowired
	private TaxAmountRepository taxAmountRepo;
	
	@Autowired
	private VISAITService VISAITServ;
	
	@Autowired
	private VISAITRepository visaRepo;
	
	@Autowired
	private VISAITICFEERepository visaicfeeRepo;
	
	@Autowired
	private VISAITSTATUSRepository visaStatRepo;
	
	@Autowired
	private VisaIssControlFileTotalsRepository visaIssControlFileTotalsRepository;
	
	@Autowired
	private VisaIssControlFileRepository visaIssControlFileRepository;
	
	@Autowired
	private VisaIssFileRepository visaIssFileRepository;
	
	@Autowired
	private VisaSMSDataRepository visaSMSDataRepo;
	
	@Autowired
	private NFSSettlementSummaryRepository nfsSettleRepo;
	
	@Autowired
	private NFSVerifRepository nfsVerifRepo;
	
	@Autowired
	private NFSAllDisputesRepository nfsAllDispRepo;
	
	@Autowired
	private NfsTtumRepository nfsttumRepo;
	
	@Autowired
	private DiscoveryClient discoveryClient;
	
	@RequestMapping(value = "/mrlswitchlistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void mrlswitchlistsave(@RequestBody List<MRLSwitchIT> stit) 
	{
		log.info("MRLSwitch is Saved");
		mrlSwitchRepo.save(stit);
	}
	
	@RequestMapping(value = "/poslistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void poslistsave(@RequestBody List<POSIT> stit) 
	{
		log.info("POSIT is Saved");
		positRepo.save(stit);
	}
	
	@RequestMapping(value = "/atmlistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void addListStat(@RequestBody List<ATMIT> atit) 
	{
		log.info("ATMIT is Saved");
		ATMITServ.save(atit);
	}
	
	@RequestMapping(value = "/ejlistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void ejlistsave(@RequestBody List<EJIT> atit) 
	{
		log.info("ATMIT is Saved");
		EJITServ.save(atit);
	}
	
	@RequestMapping(value = "/swlistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void swListStat(@RequestBody List<SwitchIT> swit) 
	{
		log.info("SwitchIT is Saved");
		SwitchITserv.save(swit);
	}
	
	@RequestMapping(value = "/nflistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void nfListStat(@RequestBody List<NFSIT> nfit) 
	{
		log.info("NFSIT is Saved");
		NfsITServ.save(nfit);
	}
	
	@RequestMapping(value = "/holistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void hoListStat(@RequestBody List<HostIT> hoit) 
	{
		log.info("HostIT is Saved");
		HostITServ.save(hoit);
	}
	
	@RequestMapping(value = "/loadatmdata/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadatmdata(@PathVariable String path) 
	{
		path=path.replaceAll("\\|","/");
		atmitRepo.loadAtmData(path);
	}
	
	@RequestMapping(value = "/loadejdata/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadejdata(@PathVariable String path) 
	{
		path=path.replaceAll("\\|","/");
		ejitRepo.loadAtmData(path);
	}
	
	@RequestMapping(value = "/loadnfsdata/{PvrDate}/{CurrecDate}/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadnfsdata(@PathVariable String PvrDate,@PathVariable String CurrecDate,@PathVariable String path) throws Exception  
	{
       String passval = env.getProperty("spring.datasource.password");
		
        String filename=path.split("\\|")[5];
        
        System.out.println(PvrDate+": DATE :"+CurrecDate);
		System.out.println(filename+">>>NFS FilePATH :"+path);

		path=path.replaceAll("\\|","/");
	
		String [] NdcFileDate= {PvrDate,CurrecDate};
		
		if(passval.equals("nand123"))
		{
			nfsRepo.loadNfsData(path);
		}
		else
		{
			System.out.println("filename :"+filename);
			File file                   = new File(path);
			FileReader fr               = new FileReader(file);
			BufferedReader fReadContent = new BufferedReader(fr);

			DayOfYear doy = new DayOfYear(); 
			String datas                = "";
			String[] rc;
			List<NFSIT> upihostlist = new ArrayList<NFSIT>();
			List<NFSJCBTxns> nfsjcblist = new ArrayList<NFSJCBTxns>();
			HashMap<String,String[]> ndcmap = new HashMap<String,String[]>();
			
			if(filename.contains("ACQJC")||filename.contains("ACQPL"))
			{
				String filetype="NA";
				if(filename.contains("ACQPL"))
				{
					filetype="DFS";
				}
				while ((datas = fReadContent.readLine()) != null) 
				{
					rc=datas.split("\\,");
					NFSJCBTxns nfsjcb = new NFSJCBTxns();
					nfsjcb.setSno(Integer.parseInt(rc[0].trim()));
					nfsjcb.setAmount(rc[1].trim());
					nfsjcb.setByWhom(rc[2].trim());
					nfsjcb.setCardNum(rc[3].trim());
					nfsjcb.setdReconStatus("0");
					nfsjcb.setdUpdCount(0);
					nfsjcb.setDefaultcurr(rc[6].trim());
					nfsjcb.setDesticid(rc[7].trim());
					nfsjcb.setEntityId(rc[8].trim());
					nfsjcb.setExtractedFrom(rc[9].trim());
					nfsjcb.setForwardTo(rc[10].trim());
					nfsjcb.setI_a(rc[11].trim());
					nfsjcb.setInstid(rc[12].trim());
					nfsjcb.setKeyId(rc[13].trim());
					nfsjcb.setoReconStatus("0");
					nfsjcb.setoUpdCount(0);
					nfsjcb.setOriginicid(rc[16].trim());
					nfsjcb.setReceivedFrm(rc[17].trim());
					nfsjcb.setReceiveddate(rc[18].trim());
					nfsjcb.setReconStage(rc[19].trim());
					nfsjcb.setRecondate(rc[20].trim());
					nfsjcb.setRemarks(LocalDateTime.now().toString());
					nfsjcb.setRrn(rc[22].trim());
					nfsjcb.setStan(rc[23].trim());
					nfsjcb.setTxndate(rc[24].trim());
					nfsjcb.setTxnid(rc[25].trim());
					nfsjcb.setTxntime(rc[26].trim());
					nfsjcb.setTxntype(rc[27].trim());
					nfsjcb.setdParamMatch("NA");
					nfsjcb.setoParamMatch("NA");
					nfsjcb.setdReconday("00000");
					nfsjcb.setoReconday("00000");
					nfsjcb.setCorrection(rc[32].trim());
					nfsjcb.setCDecDate(rc[33].trim());
					nfsjcb.setChecker(rc[34].trim());
					nfsjcb.setMDecDate(rc[35].trim());
					nfsjcb.setMaker(rc[36].trim());
					nfsjcb.setRevisedDate(rc[37].trim());
					nfsjcb.setFee(rc[38].trim());
					nfsjcb.setEncPan(rc[39].trim());
					nfsjcb.setSettlementStatus(rc[40].trim());
					nfsjcb.setSettlementDate(rc[41].trim());
					nfsjcb.setRespCode(rc[42].trim());
					nfsjcb.setRevCode(rc[43].trim());
					nfsjcb.setOriginalTxnType(rc[44].trim());
					nfsjcb.setOriginalRespCode(rc[45].trim());
					nfsjcb.setOriginalRevCode(rc[46].trim());
					nfsjcb.setCassette(rc[47].trim());
					nfsjcb.setaOrD(rc[48].trim());
					nfsjcb.setSourceAmount(rc[49].trim());
					nfsjcb.setDestinationAmount(rc[50].trim());
					nfsjcb.setSourceCurr(rc[51].trim());
					nfsjcb.setDestinationCurr(rc[52].trim());
					nfsjcb.setAcquirerId(rc[53].trim());
					nfsjcb.setDum5(rc[58].trim());
					nfsjcb.setCorrection(filetype);
					nfsjcblist.add(nfsjcb);
					
					if(nfsjcb.getByWhom().trim().length()<1) {nfsjcb.setByWhom("NA");}
					if(nfsjcb.getCorrection().trim().length()<1) {nfsjcb.setCorrection("NA");}
					if(nfsjcb.getReconStage().trim().length()<1) {nfsjcb.setReconStage("NA");}
					if(nfsjcb.getCDecDate().trim().length()<1) {nfsjcb.setCDecDate("NA");}
					if(nfsjcb.getChecker().trim().length()<1) {nfsjcb.setChecker("NA");}
					if(nfsjcb.getMaker().trim().length()<1) {nfsjcb.setMaker("NA");}
					if(nfsjcb.getRevisedDate().trim().length()<1) {nfsjcb.setRevisedDate("NA");}
					if(nfsjcb.getFee().trim().length()<1) {nfsjcb.setFee("0");}
					if(nfsjcb.getSettlementStatus().trim().length()<1) {nfsjcb.setSettlementStatus("NA");}
					if(nfsjcb.getSettlementDate().trim().length()<1) {nfsjcb.setSettlementDate("NA");}
					if(nfsjcb.getOriginalRevCode().trim().length()<1) {nfsjcb.setOriginalRevCode("NA");}
					
					
				}
				
				fReadContent.close();
				fr.close();
				nfsjcbRepo.save(nfsjcblist);
				
			}else
			{
				if(filename.contains("ACQ"))
				{
									
					for(int j=0;j<NdcFileDate.length;j++)
					{
						String username   = System.getProperty("user.name");
						String path1      = "/home/"+username+"/TEMP/ATMSWITCH/"+NdcFileDate[j];
			 	        System.out.println("NDC File Path:"+path1);
						
					 	File in                   = new File(path1);
			 			ArrayList<String> names   = new ArrayList<String>(Arrays.asList(in.list()));
			 	        Collections.sort(names);
			 	        
			 			if(names.size()==0)
			 			{
			 				System.out.println("No files available to Convert"); 
			 			}
			 			else
			 			{
			 				for(int i=0;i<names.size();i++)
			 			    {
			 					String basename=names.get(i);
			 		 			System.out.println(basename);
			 		 			FileReader fr1                   = new FileReader(in+"/"+basename);
			 		 			BufferedReader br1               = new BufferedReader(fr1);
			 		 			String readl="";
			 		 			while((readl=br1.readLine())!=null)
			 		 			{
			 		 				String rc1[]=readl.split("\\|");	
			 		 				if(rc1.length>10)
			 		 				{
			 		 					String key   = rc1[2].trim()+rc1[3].trim();
			 		 					String val[] = new String[4];
			 		 					val[0]       = rc1[10].trim();
			 		 					val[1]       = rc1[11].trim();
			 		 					if(rc1.length>12)
			 		 					{
			 		 						val[2]       = rc1[12].trim();
			 		 					}
			 		 					else
			 		 					{
			 		 						val[2]       = "NA";
			 		 					}
			 		 					if(rc1.length>13)
			 		 					{
			 		 						val[3]       = rc1[13].trim();
			 		 					}
			 		 					else
			 		 					{
			 		 						val[3]       = "NA";
			 		 					}
			 		 					ndcmap.put(key, val);
			 		 				}	
			 		 			}
			 		 			br1.close();
			 		 			fr1.close();
			 			    }
			 			}
					}
		 			
				}
				
	 			
				while ((datas = fReadContent.readLine()) != null) 
				{
					rc=datas.split("\\,");
					NFSIT upihost=new NFSIT();
					upihost.setSno(Integer.parseInt(rc[0].trim()));
					upihost.setAmount(rc[1].trim());
					upihost.setByWhom(rc[2].trim());
					upihost.setCardNum(rc[3].trim());
					upihost.setdReconStatus("0");
					upihost.setdUpdCount(0);
					upihost.setDefaultcurr(rc[6].trim());
					upihost.setDesticid(rc[7].trim());
					upihost.setEntityId(rc[8].trim());
					upihost.setExtractedFrom(rc[9].trim());
					upihost.setForwardTo(rc[10].trim());
					upihost.setI_a(rc[11].trim());
					upihost.setInstid(rc[12].trim());
					upihost.setKeyId(rc[13].trim());
					upihost.setoReconStatus("0");
					upihost.setoUpdCount(0);
					upihost.setOriginicid(rc[16].trim());
					upihost.setReceivedFrm(rc[17].trim());
					upihost.setReceiveddate(rc[18].trim());
					upihost.setReconStage(rc[19].trim());
					upihost.setRecondate(rc[20].trim());
					upihost.setRemarks(LocalDateTime.now().toString());
					upihost.setRrn(rc[22].trim());
					upihost.setStan(rc[23].trim());
					upihost.setTxndate(rc[24].trim());
					upihost.setTxnid(rc[25].trim());
					upihost.setTxntime(rc[26].trim());
					upihost.setTxntype(rc[27].trim());
					upihost.setdParamMatch("NA");
					upihost.setoParamMatch("NA");
					upihost.setdReconday("00000");
					upihost.setoReconday("00000");
					upihost.setCorrection(rc[32].trim());
					upihost.setCDecDate(rc[33].trim());
					upihost.setChecker(rc[34].trim());
					upihost.setMDecDate(rc[35].trim());
					upihost.setMaker(rc[36].trim());
					upihost.setRevisedDate(rc[37].trim());
					upihost.setFee(rc[38].trim());
					upihost.setEncPan(rc[39].trim());
					upihost.setSettlementStatus(rc[40].trim());
					upihost.setSettlementDate(rc[41].trim());
					upihost.setRespCode(rc[42].trim());
					upihost.setRevCode(rc[43].trim());
					upihost.setOriginalTxnType(rc[44].trim());
					upihost.setOriginalRespCode(rc[45].trim());
					upihost.setOriginalRevCode(rc[46].trim());
					upihost.setCassette(rc[47].trim());
					upihost.setaOrD(rc[48].trim());
					upihost.setSourceAmount(rc[49].trim());
					upihost.setDestinationAmount(rc[50].trim());
					upihost.setSourceCurr(rc[51].trim());
					upihost.setDestinationCurr(rc[52].trim());
					upihost.setAcquirerId(rc[53].trim());
					//System.out.println(rc[22].trim());
					if(rc.length>58)
					{
						upihost.setDum5(rc[58].trim());
					}else
					{
						upihost.setDum5("NA");
					}
					
					 if(upihost.getI_a().equals("A"))
					 {
						 String rrn="NA";
						 
						 if(upihost.getRrn().trim().length()>1)
						 {
							 rrn=upihost.getRrn().trim().substring(1, upihost.getRrn().trim().length());
						 }
						 
						 String switchkey=upihost.getEntityId().trim()+rrn;
				 			if(ndcmap.containsKey(switchkey))
				 			{
				 				String[] arr=ndcmap.get(switchkey);
				 				upihost.setDum1(arr[0]+"-"+arr[1]+"-"+arr[2]+"-"+arr[3]);
				 			}
					 }
					 
					upihostlist.add(upihost);
				}
				
				fReadContent.close();
				fr.close();
				nfsRepo.save(upihostlist);
			}
			
		}
	}
	
	@RequestMapping(value = "/loadhostdata/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadhostdata(@PathVariable String path) 
	{
		path=path.replaceAll("\\|","/");
		hostRepo.loadHostData(path);
	}
	
	@RequestMapping(value = "/loadmplusdata/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadmplusdata(@PathVariable String path) 
	{
		path=path.replaceAll("\\|","/");
		mplusRepo.loadmplusData(path);
	}
	
	@RequestMapping(value = "/loadswitchdata/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadswitchdata(@PathVariable String path) 
	{
		path=path.replaceAll("\\|","/");
		swRepo.loadSwData(path);
	}
	
	@RequestMapping(value = "/complaintsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void complaintsave(@RequestBody ComplaintTxns ct) 
	{
		compServ.save(ct);
	}

	@RequestMapping(value = "/comphistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void comphistsave(@RequestBody ComplaintHistory ch) 
	{
		compHistServ.saveAll(ch);
	}
	
	@RequestMapping(value = "/complaintMastrSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void complaintMastrSave(@RequestBody ComplaintMaster ct) 
	{
		compMasServ.save(ct);
	}
	
	@RequestMapping(value = "/cusDetSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void cusDetSave(@RequestBody CBCustomerDetail cbcd) 
	{
		cusDetServ.cusSave(cbcd);
	}
	
	@RequestMapping(value = "/getComp/{compId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public ComplaintMaster getcomp(@PathVariable String compId) 
	{
		return compMasServ.getOne(compId);
	}
	
	@RequestMapping(value = "/atmMax", method = RequestMethod.GET)
	public long atmMax() 
	{
		return ATMITServ.getCount();
	}
	
	@RequestMapping(value = "/ejMax", method = RequestMethod.GET)
	public long ejMax() 
	{
		return EJITServ.getCount();
	}
	
	@RequestMapping(value = "/nfsMax", method = RequestMethod.GET)
	public long nfsMax() 
	{	
		if(nfsRepo.count()>1)
		{
			return nfsRepo.getMaxSno();
		}
		else
		{
			return 0;
		}		
	}
	
	@RequestMapping(value = "/hostMax", method = RequestMethod.GET)
	public long hostMax() 
	{
		if(hostRepo.count()>1)
		{
			return hostRepo.getMaxSno();
		}
		else
		{
			return 0;
		}
	}
	
	@RequestMapping(value = "/switchMax", method = RequestMethod.GET)
	public long switchMax() 
	{
		if(swRepo.count()>1)
		{
			return swRepo.getMaxSno();
		}
		else
		{
			return 0;
		}
	}
	
	@RequestMapping(value = "/visaMax", method = RequestMethod.GET)
	public long visaMax() 
	{
		return visaRepo.count();
	}
	/*
	 * @RequestMapping(value = "/max", method = RequestMethod.GET) public long
	 * getMaX2() { return EJITServ.getCount(); }
	 */

	@RequestMapping(value = "/maxComp", method = RequestMethod.GET)
	public long getMaXComp() 
	{
		return compMasServ.getCount();
	}
	
	@RequestMapping(value = "/getAllComp", method = RequestMethod.GET)
	public Iterable<ComplaintTxns> getAllComp() 
	{
		return compServ.getallComp();
	}
	
	@RequestMapping(value = "/getComplaintTxn/{id}", method = RequestMethod.GET)
	public ComplaintTxns getAllComp(@PathVariable String id) 
	{
		return compServ.getOne(id);
	}
	
	@RequestMapping(value = "/getAllCompMastr", method = RequestMethod.GET)
	public Iterable<ComplaintMaster> getAllCompMastr() 
	{
		return compMasServ.getallComp();
	}
	
	@RequestMapping(value = "/getCompHist", method = RequestMethod.GET)
	public Iterable<ComplaintHistory> getCompHist() 
	{
		return compHistServ.findAll();
	}
	
	@RequestMapping(value = "/getTxn/{date}/{timeFrm}/{timeTo}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getTxn(@PathVariable String date,@PathVariable int timeFrm,@PathVariable int timeTo) throws IOException 
	{
		List<ATMIT> list=ATMITServ.getTxn(date, timeFrm, timeTo);
		return list;
	}
	
	@RequestMapping(value = "/ATMIT/{origin}/{dest}/{curRecDate}/{oOrD}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getAtitTxn(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String oOrD) throws IOException 
	{
		List<ATMIT> list=ATMITServ.getAtitTxn(origin,dest,curRecDate,oOrD);
		return list;
	}
	
	@RequestMapping(value = "/getAtit/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public ATMIT getOne(@PathVariable int id) throws IOException 
	{
		ATMIT list=ATMITServ.getOne(id);
		return list;
	}
	
	@RequestMapping(value = "/getTxn1/{date}/{timeFrm}/{timeTo}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getTxn1(@PathVariable String date,@PathVariable int timeFrm,@PathVariable int timeTo) throws IOException 
	{
		List<EJIT> list=EJITServ.getTxn(date, timeFrm, timeTo);
		return list;
	}
	
	@RequestMapping(value = "/EJIT/{origin}/{dest}/{curRecDate}/{oOrD}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getAtitTxn1(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String oOrD) throws IOException 
	{
		List<EJIT> list=EJITServ.getAtitTxn(origin,dest,curRecDate,oOrD);
		return list;
	}
	
	@RequestMapping(value = "/getEjit/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public EJIT getOne1(@PathVariable int id) throws IOException 
	{
		EJIT list=EJITServ.getOne(id);
		return list;
	}
	
	@RequestMapping(value = "/getSwitTxn", method = RequestMethod.GET, headers = "Accept=application/json")
	public Iterable<SwitchIT> getSwitTxn() throws IOException 
	{
		Iterable<SwitchIT> list=SwitchITserv.getSwitTxn();
		return list;
	}
	
	@RequestMapping(value = "/ATMITQuery/{origin}/{dest}/{curRecDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getATMQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate) throws IOException 
	{
	
		List<ATMIT> list=atmitRepo.findByTitle(origin,dest,curRecDate);
		return list;
	}
	
	@RequestMapping(value = "/EJITQuery/{origin}/{dest}/{curRecDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getEJQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate) throws IOException 
	{
	
		List<EJIT> list=ejitRepo.findByTitle(origin,dest,curRecDate);
		return list;
	}
	
	@RequestMapping(value = "/HostITQuery/{origin}/{dest}/{curRecDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getHostQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate) throws IOException 
	{
		List<HostIT> list=hostRepo.findByTitle(origin,dest,curRecDate);
		return list;
	}
	
	@RequestMapping(value = "/NFSITQuery/{origin}/{dest}/{curRecDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getNFSQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate) throws IOException 
	{
		List<NFSIT> list=nfsRepo.findByTitle(origin,dest,curRecDate);
		return list;
	}
	
	@RequestMapping(value = "/SwitchITQuery/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public SwitchIT getSwQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
		SwitchIT list=swRepo.findByTitle(origin,dest,curRecDate,entKey);
	    return list;
	}
	
	@RequestMapping(value = "/SwitchITQueryNF/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public String getSwQueriedNF(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
		SwitchIT list=swRepo.findByTitle(origin,dest,curRecDate,entKey);
		if(list!=null)
		{
			return "FOUND";
		}else 
		{
			return "NOT FOUND";
		}
	}
	
	@RequestMapping(value = "/SwitchITQueryNFVal/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getSwQueriedNF2(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
		List<SwitchIT> list=swRepo.findByTitleNF(origin,dest,curRecDate);
	    return list;
	}
	
	@RequestMapping(value = "/ATMITQuery/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public ATMIT getATMQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
	
		ATMIT list=atmitRepo.findKeyPair(origin, dest, curRecDate, entKey);
		return list;
	}
	
	@RequestMapping(value = "/EJITQuery/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public EJIT getEJQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
	
		EJIT list=ejitRepo.findKeyPair(origin, dest, curRecDate, entKey);
		return list;
	}
	
	@RequestMapping(value = "/NFSITQuery/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public NFSIT getNFSQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
	
		NFSIT list=nfsRepo.findKeyPair(origin, dest, curRecDate, entKey);
		return list;
	}
	@RequestMapping(value = "/HostITQuery/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public HostIT getHOSTQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
	
		HostIT list=hostRepo.findKeyPair(origin, dest, curRecDate, entKey);
		return list;
	}
	
	@RequestMapping(value = "/getAttachment/{complaintId}", method = RequestMethod.GET)
	public BufferedOutputStream getImageAsResponseEntity(@PathVariable String complaintId,HttpServletResponse response) throws SerialException, SQLException, UnsupportedEncodingException 
	{
		byte[] thumb = cusDetServ.getAttachment(complaintId).getDocs();
        response.setContentType("image/jpeg");
        response.setContentLength(thumb.length);
        BufferedInputStream input = null;
        BufferedOutputStream output = null;
        try 
        {
	        input = new BufferedInputStream(new ByteArrayInputStream(thumb));
	        output = new BufferedOutputStream(response.getOutputStream());
	        byte[] buffer = new byte[100000];
	        int length;
	            while ((length = input.read(buffer)) > 0) 
	            {
	                output.write(buffer, 0, length);
	            }
         } 
         catch (IOException e) 
         {
            System.out.println("There are errors in reading/writing image stream "
                    + e.getMessage());
         } finally 
           {
	          if (output != null)
	            try {
	                    output.close();
	                } catch (IOException ignore) {
	                }
	          if (input != null)
	            try {
	                    input.close();
	                } catch (IOException ignore) {
	                }
            }
	    return output;
	}
	
	
	@RequestMapping(value = "/ATMITMaintain/{frmdate}/{todate}/{frmtime}/{totime}/{amnt}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getATMITMaintain(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String frmtime,
			@PathVariable String totime,@PathVariable String amnt) throws IOException 
	{
	
		List<ATMIT> list=atmitRepo.oTabSave(frmdate,todate,frmtime,totime,amnt);
		return list;
	}
	
	@RequestMapping(value = "/EJITMaintain/{frmdate}/{todate}/{frmtime}/{totime}/{amnt}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getEJITMaintain(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String frmtime,
			@PathVariable String totime,@PathVariable String amnt) throws IOException 
	{
	
		List<EJIT> list=ejitRepo.oTabSave(frmdate,todate,frmtime,totime,amnt);
		return list;
	}
	
	@RequestMapping(value = "/HostITMaintain/{frmdate}/{todate}/{frmtime}/{totime}/{amnt}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getHostITMaintain(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String frmtime,
			@PathVariable String totime,@PathVariable String amnt) throws IOException 
	{
	
		List<HostIT> list=hostRepo.oTabSave(frmdate,todate,frmtime,totime,amnt);
		return list;
	}
	
	@RequestMapping(value = "/NFSITMaintain/{frmdate}/{todate}/{frmtime}/{totime}/{amnt}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getNFSITMaintain(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String frmtime,
			@PathVariable String totime,@PathVariable String amnt) throws IOException 
	{
	
		List<NFSIT> list=nfsRepo.oTabSave(frmdate,todate,frmtime,totime,amnt);
		return list;
	}
	
	@RequestMapping(value = "/SwitchITMaintain/{frmdate}/{todate}/{frmtime}/{totime}/{amnt}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getSwitchITMaintain(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String frmtime,
			@PathVariable String totime,@PathVariable String amnt) throws IOException 
	{
	
		List<SwitchIT> list=swRepo.oTabSave(frmdate,todate,frmtime,totime,amnt);
		return list;
	}	
	
	/*@RequestMapping(value = "/ATMITMaintainUpd/{key}", method = RequestMethod.GET, headers = "Accept=application/json")
	public ATMIT getATMITMaintainUpd(@PathVariable String key) throws IOException 
	{
	
		ATMIT getDate=atmitRepo.updateParent(key);
		return getDate;
	}
	
	@RequestMapping(value = "/HostITMaintainUpd/{key}", method = RequestMethod.GET, headers = "Accept=application/json")
	public HostIT getHostITMaintainUpd(@PathVariable String key) throws IOException 
	{
	
		HostIT getDate=hostRepo.updateParent(key);
		return getDate;
	}
	
	@RequestMapping(value = "/NFSITMaintainUpd/{key}", method = RequestMethod.GET, headers = "Accept=application/json")
	public NFSIT getNFSITMaintainUpd(@PathVariable String key) throws IOException 
	{
	
		NFSIT getDate=nfsRepo.updateParent(key);
		return getDate;
	}
	
	@RequestMapping(value = "/SwitchITMaintainUpd/{key}", method = RequestMethod.GET, headers = "Accept=application/json")
	public SwitchIT getSwitchITMaintainUpd(@PathVariable String key) throws IOException 
	{
	
		SwitchIT getDate=swRepo.updateParent(key);
		return getDate;
	}*/
		
	@RequestMapping(value = "/ATMITMaintainSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getATMITMaintainSave(@RequestBody ATMIT atit) throws IOException 
	{
		atmitRepo.save(atit);
	}
	
	@RequestMapping(value = "/EJITMaintainSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getEJITMaintainSave(@RequestBody EJIT atit) throws IOException 
	{
		ejitRepo.save(atit);
	}
	
	@RequestMapping(value = "/HostITMaintainSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getHostITMaintainSave(@RequestBody HostIT hoit) throws IOException 
	{
		hostRepo.save(hoit);
	}
	
	@RequestMapping(value = "/NFSITMaintainSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getNFSITMaintainSave(@RequestBody NFSIT nfit) throws IOException 
	{
		nfsRepo.save(nfit);
	}
	
	@RequestMapping(value = "/SwitchITMaintainSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getSwitchITMaintainSave(@RequestBody SwitchIT swit) throws IOException 
	{
		swRepo.save(swit);
	}
	
	@RequestMapping(value = "/ATMITMaintainDel", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getATMITMaintainDel(@RequestBody ATMIT atit) throws IOException 
	{
		atmitRepo.delete(atit);
	}
	
	@RequestMapping(value = "/EJITMaintainDel", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getEJITMaintainDel(@RequestBody EJIT atit) throws IOException 
	{
		ejitRepo.delete(atit);
	}
	
	@RequestMapping(value = "/HostITMaintainDel", method = RequestMethod.POST, headers = "Accept=application/json")
	public void getHostITMaintainDel(@RequestBody HostIT hoit) throws IOException 
	{
		hostRepo.delete(hoit);
	}
	
	@RequestMapping(value = "/NFSITMaintainDel", method = RequestMethod.POST, headers = "Accept=application/json")
	public void NFSITMaintainDel(@RequestBody NFSIT nfit) throws IOException 
	{
		nfsRepo.delete(nfit);
	}
	
	@RequestMapping(value = "/SwitchITMaintainDel", method = RequestMethod.POST, headers = "Accept=application/json")
	public void SwitchITMaintainDel(@RequestBody SwitchIT swit) throws IOException 
	{
		swRepo.delete(swit);
	}
	
	@RequestMapping(value="/atmOrgStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<ATMIT> atmOrgStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return atmitRepo.atmOrgStat(rDay, ent);
	}
	
	@RequestMapping(value="/ejOrgStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<EJIT> ejOrgStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return ejitRepo.atmOrgStat(rDay, ent);
	}
	
	@RequestMapping(value="/hostDestStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<HostIT> hostDestStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return hostRepo.hostDestStat(rDay, ent);
	}
	
	@RequestMapping(value="/nfsOrgStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<NFSIT> nfsOrgStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return nfsRepo.nfsOrgStat(rDay, ent);
	}
	
	@RequestMapping(value="/nfsDestStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<NFSIT> nfsDestStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return nfsRepo.nfsDestStat(rDay, ent);
	}
	
	@RequestMapping(value="/swOrgStat/{rDay}/{org}/{dest}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> swOrgStat(@PathVariable String rDay,@PathVariable String org,@PathVariable String dest)
	{
		return swRepo.swOrgStat(rDay,org,dest);
	}
	
	@RequestMapping(value="/swDestStat/{rDay}/{org}/{dest}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> swDestStat(@PathVariable String rDay,@PathVariable String org,@PathVariable String dest)
	{
		return swRepo.swDestStat(rDay,org,dest);
	}

	@RequestMapping(value="/saveHOSTITSTATUS",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveHOSTITSTATUS(@RequestBody List<HostITStatus> his)
	{
		hostStatRepo.save(his);
	}
	
	@RequestMapping(value="/saveATMITSTATUS",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveATMITSTATUS(@RequestBody List<ATMITStatus> ais)
	{
		atmStatRepo.save(ais);
	}
	
	@RequestMapping(value="/saveNFSITSTATUS",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveNFSITSTATUS(@RequestBody List<NFSITStatus> nis)
	{
		nfsStatRepo.save(nis);
	}
	
	@RequestMapping(value="/saveSWITCHITSTATUS",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveSWITCHITSTATUS(@RequestBody List<SwitchITStatus> sis)
	{
		switchStatRepo.save(sis);
	}
	
	@RequestMapping(value = "/disputeSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void disputeSave(@RequestBody DisputeIT cbcd) 
	{
		disputeItRepo.save(cbcd);
	}
	
	@RequestMapping(value = "/getAllDispute", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<DisputeIT> getAllDispute() 
	{
		return (List<DisputeIT>) disputeItRepo.findAll();
	}
	
	@RequestMapping(value = "/getDispute/{disputeId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public DisputeIT getDispute(@PathVariable String disputeId) 
	{
		return disputeItRepo.findOne(disputeId);
	}
	
	@RequestMapping(value = "/disputeAddSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void disputeAddSave(@RequestBody DisputeITAdditional cbcd) 
	{
		disputeItAddRepo.save(cbcd);
	}
	
	@RequestMapping(value = "/getDisputeAddAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<DisputeITAdditional> getDisputeAddAll() 
	{
		return (List<DisputeITAdditional>) disputeItAddRepo.findAll();
	}
	
	@RequestMapping(value = "/getDisputeAdd/{disputeId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public DisputeITAdditional getDisputeAdd(@PathVariable String disputeId) 
	{
		return disputeItAddRepo.findOne(disputeId);
	}
	
	@RequestMapping(value = "/disputeStatSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void disputeStatSave(@RequestBody DisputeITStatus cbcd) 
	{
		disputeItStatRepo.save(cbcd);
	}
	
	@RequestMapping(value = "/getATMITList", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<ATMIT> getATMITList() 
	{
		return (List<ATMIT>) atmitRepo.findAll();
	}
	
	@RequestMapping(value = "/getEJITList", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<EJIT> getEJITList() 
	{
		return (List<EJIT>) ejitRepo.findAll();
	}
	
	@RequestMapping(value = "/getHostITList", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<HostIT> getHostITList() 
	{
		return (List<HostIT>) hostRepo.findAll();
	}
	
	@RequestMapping(value = "/getSwitchITList", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<SwitchIT> getSwitchITList() 
	{
		return (List<SwitchIT>) swRepo.findAll();
	}
	
	@RequestMapping(value = "/getNFSITList", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSIT> getNFSITList() 
	{
		return (List<NFSIT>) nfsRepo.findAll();
	}
	
	@RequestMapping(value = "/saveATMITone", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveATMITone(@RequestBody ATMIT atm) 
	{
		atmitRepo.save(atm);
	}
	
	@RequestMapping(value = "/saveEJITone", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveEJITone(@RequestBody EJIT atm) 
	{
		ejitRepo.save(atm);
	}
	
	@RequestMapping(value = "/saveHostITone", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveHostITone(@RequestBody HostIT host) 
	{
		hostRepo.save(host);
	}
	
	@RequestMapping(value = "/saveSwitchITone", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveSwitchITone(@RequestBody SwitchIT sw) 
	{
		swRepo.save(sw);
	}
	
	@RequestMapping(value = "/saveNFSITone", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveNFSITone(@RequestBody NFSIT nfs) 
	{
		nfsRepo.save(nfs);
	}
	
	@RequestMapping(value = "/saveAuditTable", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveAuditTable(@RequestBody AuditTable at) 
	{
		auditRepo.save(at);
	}
	
	@RequestMapping(value = "/saveOneNfsAcqFile", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveOneNfsAcqFile(@RequestBody NfsAcqFile naf) 
	{
		nfsAcqFileRepo.save(naf);
	}
	
	@RequestMapping(value = "/saveAllNfsAcqFile", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveAllNfsAcqFile(@RequestBody List<NfsAcqFile> naf) 
	{
		nfsAcqFileRepo.save(naf);
	}
	
	@RequestMapping(value = "/getAllNfsAcqFile", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NfsAcqFile> getAllNfsAcqFile() 
	{
		return (List<NfsAcqFile>) nfsAcqFileRepo.findAll();
	}

	@RequestMapping(value = "/HostITFinalQuery/{ord}/{channel}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void HostITFinalQuery(@PathVariable String ord,@PathVariable String channel) throws Exception 
	{	
		Method[] methods=HOSTITRepository.class.getMethods();
		for(int i=0;i<methods.length;i++)
		{
			if(methods[i].getName().contains(channel))
			{
				methods[i].invoke(hostRepo,HostIT.class);
			}
		}
	}
	
	@RequestMapping(value = "/SwitchITFinalQuery/{ord}/{channel}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void SwitchITFinalQuery(@PathVariable String ord,@PathVariable String channel) throws Exception 
	{	
		Method[] methods=SWITCHITRepository.class.getMethods();
		if(ord.equals("O"))
		{
			for(int i=0;i<methods.length;i++)
			{
				if(methods[i].getName().contains("ORG"+channel))
				{
					methods[i].invoke(swRepo,SwitchIT.class);
				}
			}
		}
		else
		{
			for(int i=0;i<methods.length;i++)
			{
				if(methods[i].getName().contains("DEST"+channel))
				{
					methods[i].invoke(swRepo,SwitchIT.class);
				}
			}
		}
	}
	
	@RequestMapping(value = "/issCbList", method = RequestMethod.POST, headers = "Accept=application/json")
	public void issuerCbList(@RequestBody List<IssuerCbTxn> ict)
	{
		issuerRepo.save(ict);
	}

	@RequestMapping(value="/updateHostIT",method=RequestMethod.GET,headers="Accept=application/json")
	public void updateHostIT()
	{
		List<HostIT> list=(List<HostIT>) hostRepo.findAll();
		Iterator<HostIT> itr=list.listIterator();
		HostIT hoit=null;
		List<HostIT> hostList=new ArrayList<HostIT>();
		while(itr.hasNext())
		{
			hoit=(HostIT) itr.next();
			hoit.setSno(hoit.getSno());
			hoit.setCardNum(hoit.getCardNum().trim());
			hoit.setAmount(String.format("%012d",Integer.parseInt(hoit.getAmount())));
			hostList.add(hoit);
		}
		hostRepo.save(hostList);
	}
	
	@RequestMapping(value="/moveToHist/{recDay}/{ic}",method=RequestMethod.GET,headers="Accept=application/json")
	public void moveToHist(@PathVariable String recDay,@PathVariable String ic)
	{
		if(ic.equals("MC"))
		{
		
		}
		else if(ic.equals("VISA"))
		{
			
		}
		else if(ic.equals("SWITCH"))
		{
			String prvDay=String.valueOf(Integer.parseInt(recDay)-1);
			swRepo.moveToHist(recDay,prvDay);
			swRepo.deleteDayEnd(recDay);
			
			switchStatRepo.moveToHist();
			switchStatRepo.deleteDayEnd();
		}
		else if(ic.equals("HOST"))
		{
			hostRepo.moveToHist(recDay);
			hostRepo.deleteDayEnd(recDay);
			
			hostStatRepo.moveToHist();
			hostStatRepo.deleteDayEnd();
		}
		else if(ic.equals("POS"))
		{
			
		}
		else if(ic.equals("ATM"))
		{
			atmitRepo.moveToHist(recDay);
			atmitRepo.deleteDayEnd(recDay);
			
			atmStatRepo.moveToHist();
			atmStatRepo.deleteDayEnd();
		}
		else if(ic.equals("NFS"))
		{
			nfsRepo.moveToHistORG(recDay);
			nfsRepo.moveToHistDEST(recDay);
			nfsRepo.deleteDayEndORG(recDay);
			nfsRepo.deleteDayEndDEST(recDay);
			
			nfsStatRepo.moveToHist();
			nfsStatRepo.deleteDayEnd();
		}
	}
	
	@RequestMapping(value="/journalBackup/{recDay}",method=RequestMethod.GET,headers="Accept=application/json")
	public void journalBackup(@PathVariable String recDay)
	{
		journalByChannelRepo.moveToHist();
		journalByChannelRepo.deleteDayEnd();
	}
	
	@RequestMapping(value="/getFeeAmount/{txnType}/{feeType}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getFeeAmount(@PathVariable String txnType,@PathVariable String feeType)
	{
		return feeAmountRepo.getFee(txnType,feeType);
	}
	
	@RequestMapping(value="/getTaxAmount/{txnType}/{taxType}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getTaxAmount(@PathVariable String txnType,@PathVariable String taxType)
	{
		return taxAmountRepo.getTax(txnType,taxType);
	}
	
	@RequestMapping(value="/hostDelete",method=RequestMethod.POST,headers="Accept=application/json")
	public String hostDelete(@RequestBody List<HostIT> list)
	{
		hostRepo.delete(list);
		return "Host Values are deleted";
	}
	
	@RequestMapping(value="/hostRevTxns/{entityId}/{txndate}/{txntime}/{rrn}/{amount}/{cardNum}/{recddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void hostRevTxns(@PathVariable String entityId,@PathVariable String txndate,
			@PathVariable String txntime,@PathVariable String rrn,@PathVariable String amount,
			@PathVariable String cardNum,@PathVariable String recddate)
	{
		hostRepo.getRevTxns(entityId, txndate, txntime, rrn, amount, cardNum,recddate);
	}
	
	@RequestMapping(value="/hostRevRespTxns/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<HostIT> hostRevRespTxns(@PathVariable String date)
	{
		return hostRepo.getRevRespTxns(date);	
	}
	
	
	@RequestMapping(value="/atmDelete",method=RequestMethod.POST,headers="Accept=application/json")
	public String atmDelete1(@RequestBody List<ATMIT> list)
	{
		atmitRepo.delete(list);
		return "Host Values are deleted";
	}
	
	@RequestMapping(value="/atmRevTxns/{entityId}/{txndate}/{txntime}/{rrn}/{amount}/{cardNum}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<ATMIT> atmRevTxns(@PathVariable String entityId,@PathVariable String txndate,@PathVariable String txntime,@PathVariable String rrn,@PathVariable String amount,@PathVariable String cardNum)
	{
		return atmitRepo.getRevTxns(entityId, txndate, txntime, rrn, amount, cardNum);
	}
	
	@RequestMapping(value="/atmRevRespTxns/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<ATMIT> atmRevRespTxns(@PathVariable String date)
	{
		return atmitRepo.getRevRespTxns(date);	
	}
	
	@RequestMapping(value="/swDelete",method=RequestMethod.POST,headers="Accept=application/json")
	public String swDelete(@RequestBody List<SwitchIT> list)
	{
		swRepo.delete(list);
		return "Switch Values are deleted";
	}
	
	@RequestMapping(value="/swDeleteByOne/{sno}",method=RequestMethod.GET,headers="Accept=application/json")
	public String swDelete(@PathVariable String sno)
	{
		swRepo.delete(sno);
		return "Switch Values are deleted";
	}
	
	@RequestMapping(value="/hoDeleteByOne/{sno}",method=RequestMethod.GET,headers="Accept=application/json")
	public String hoDeleteByOne(@PathVariable int sno)
	{
		hostRepo.delete(sno);
		return "Host Values are deleted";
	}
	
	@RequestMapping(value="/atmDeleteByOne/{sno}",method=RequestMethod.GET,headers="Accept=application/json")
	public String atmDeleteByOne(@PathVariable int sno)
	{
		atmitRepo.delete(sno);
		return "Host Values are deleted";
	}
	
	@RequestMapping(value="/ejDeleteByOne/{sno}",method=RequestMethod.GET,headers="Accept=application/json")
	public String ejDeleteByOne(@PathVariable int sno)
	{
		ejitRepo.delete(sno);
		return "Host Values are deleted";
	}
	
	@RequestMapping(value="/swRevTxns/{entityId}/{txndate}/{txntime}/{rrn}/{amount}/{cardNum}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> swRevTxns(@PathVariable String entityId,@PathVariable String txndate,@PathVariable String txntime,@PathVariable String rrn,@PathVariable String amount,@PathVariable String cardNum)
	{
		return swRepo.getRevTxns(entityId, txndate, txntime, rrn, amount, cardNum);
	}
	
	@RequestMapping(value="/swRevRespTxns/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> swRevRespTxns(@PathVariable String date)
	{
		return swRepo.getRevRespTxns(date);
				
	}
	
	@RequestMapping(value="/nfsDelete",method=RequestMethod.GET,headers="Accept=application/json")
	public void nfsDelete(@RequestBody List<NFSIT> list)
	{
		nfsRepo.delete(list);
	}
	
	@RequestMapping(value="/ejDelete",method=RequestMethod.GET,headers="Accept=application/json")
	public void atmDelete(@RequestBody List<EJIT> list)
	{
		ejitRepo.delete(list);
	}
	
	@RequestMapping(value="/ejFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void atmFailedDelete(@PathVariable String date)
	{
		ejitRepo.removeFailedTxns(date);
	}
	
	@RequestMapping(value="/getejFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<EJIT> getatmFailedDelete(@PathVariable String date)
	{
		return ejitRepo.getFailedTxns(date);
	}
	
	@RequestMapping(value="/hostFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void hostFailedDelete(@PathVariable String date)
	{
		hostRepo.removeManualTxns(date);
	}
	
	@RequestMapping(value="/gethostFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<HostIT> gethostFailedDelete(@PathVariable String date)
	{
		return hostRepo.getManualTxns(date);
	}
	
	@RequestMapping(value="/atmFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void atmFailedDelete1(@PathVariable String date)
	{
		atmitRepo.removeManualTxns(date);
	}
	
	@RequestMapping(value="/getAtmFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<ATMIT> getAtmFailedDelete(@PathVariable String date)
	{
		return atmitRepo.getManualTxns(date);
	}
	
	@RequestMapping(value="/nfsFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void nfsFailedDelete(@PathVariable String date)
	{
		nfsRepo.removeFailed(date);
	}
	
	@RequestMapping(value="/getnfsFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<NFSIT> getnfsFailedDelete(@PathVariable String date)
	{
		return nfsRepo.getFailed(date);
	}
	
	@RequestMapping(value="/swFailed1Delete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void swFailed1Delete(@PathVariable String date)
	{
		swRepo.removeFailed1(date);
	}

	@RequestMapping(value="/getswFailed1Delete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> getswFailed1Delete(@PathVariable String date)
	{
		return swRepo.getFailed1(date);
	}
	
	@RequestMapping(value="/swFailed2Delete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void swFailed2Delete(@PathVariable String date)
	{
		swRepo.removeFailed2(date);
	}
	
	@RequestMapping(value="/getswFailed2Delete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> getswFailed2Delete(@PathVariable String date)
	{
		return swRepo.getFailed2(date);
	}
	
	@RequestMapping(value="/swFailed3Delete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void swFailed3Delete(@PathVariable String date)
	{
		swRepo.removeFailed3(date);
	}
	
	@RequestMapping(value="/getswFailed3Delete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> getswFailed3Delete(@PathVariable String date)
	{
		return swRepo.getFailed3(date);
	}
	
	@RequestMapping(value="/getAllEjTxns/{termId}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<EJIT> getAllEjTxns(@PathVariable String termId)
	{
		return (List<EJIT>) ejitRepo.findAtmWise(termId);
	}
	
	@RequestMapping(value = "/getVISAITList", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> getVISAITList() 
	{
		return (List<VISAIT>) visaRepo.findAll();
	}
	
	@RequestMapping(value = "/saveVISAITone", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveVISAITone(@RequestBody VISAIT nfs) 
	{
		visaRepo.save(nfs);
	}
	
	@RequestMapping(value = "/loadvisadata/({path})", method = RequestMethod.GET, headers = "Accept=application/json")
	public void loadvisadata(@PathVariable String path) 
	{
		path=path.replaceAll("\\|","/");
		visaRepo.loadPosData(path);
	}
	
	@RequestMapping(value = "/visalistsave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void visalistsave(@RequestBody List<VISAIT> hoit) 
	{
		log.info("HostIT is Saved");
		VISAITServ.save(hoit);
	}
	
	@RequestMapping(value = "/VISAITQuery/{origin}/{dest}/{curRecDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VISAIT> VISAITQuery(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate) throws IOException 
	{
		List<VISAIT> list=visaRepo.findByTitle(origin,dest,curRecDate);
	    return list;
	}
	
	@RequestMapping(value = "/VISAITQuery/{origin}/{dest}/{curRecDate}/{entKey}", method = RequestMethod.GET, headers = "Accept=application/json")
	public VISAIT getVISAQueried(@PathVariable String origin,@PathVariable String dest,@PathVariable String curRecDate,@PathVariable String entKey) throws IOException 
	{
	
		VISAIT list=visaRepo.findKeyPair(origin, dest, curRecDate, entKey);
		return list;
	}
	
	@RequestMapping(value = "/VISAITFinalQuery/{ord}/{channel}", method = RequestMethod.GET, headers = "Accept=application/json")
	public void VISAITFinalQuery(@PathVariable String ord,@PathVariable String channel) throws Exception 
	{	
		Method[] methods=VISAITRepository.class.getMethods();
		if(ord.equals("O"))
		{
			for(int i=0;i<methods.length;i++)
			{
				if(methods[i].getName().contains("ORG"+channel))
				{
					methods[i].invoke(visaRepo,VISAIT.class);
				}
			}
		}
		else
		{
			for(int i=0;i<methods.length;i++)
			{
				if(methods[i].getName().contains("DEST"+channel))
				{
					methods[i].invoke(visaRepo,VISAIT.class);
				}
			}
		}
	}
	
	@RequestMapping(value = "/saveVisaIssControlFileTotals", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveVisaTemp(@RequestBody List<VisaIssControlFileTotals> vicft)
	{
		visaIssControlFileTotalsRepository.save(vicft);
	}
	
	@RequestMapping(value = "/saveVisaIssControlFile", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveVisaTempControl(@RequestBody List<VisaIssControlFile> vicf)
	{
		visaIssControlFileRepository.save(vicf);
	}
	
	@RequestMapping(value = "/saveVisaIssFile", method = RequestMethod.POST, headers = "Accept=application/json")
	public void saveVisaIssuerFile(@RequestBody List<VisaIssFile> vif)
	{
		visaIssFileRepository.save(vif);
	}
	
	@RequestMapping(value = "/getAllVisaIssFile/", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<VisaIssFile> getAllVisaIssFile()
	{
		List<VisaIssFile> vList=(List<VisaIssFile>) visaIssFileRepository.getAll();
		//List<VisaIssFile> newlist= vList.stream().sorted().collect(Collectors.toList());
		return vList;
	}
	
	@RequestMapping(value="/getAllVisaTxns",method=RequestMethod.GET,headers="Accept=application/json")
	public List<VISAIT> getallvisa()
	{
		return (List<VISAIT>) visaRepo.findAll();
	}
	
	@RequestMapping(value="/getAllVisaTxnsStat",method=RequestMethod.GET,headers="Accept=application/json")
	public List<VISAITStatus> getAllVisaTxnsStat()
	{
		return (List<VISAITStatus>) visaStatRepo.findAll();
	}
	
	@RequestMapping(value="/visaOrgStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<VISAIT> visaOrgStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return visaRepo.visaOrgStat(rDay, ent);
	}
	
	@RequestMapping(value="/visaDestStat/{rDay}/{ent}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<VISAIT> visaDestStat(@PathVariable String rDay,@PathVariable String ent)
	{
		return visaRepo.visaDestStat(rDay, ent);
	}
	
	@RequestMapping(value="/saveVISAITSTATUS",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveVISAITSTATUS(@RequestBody List<VISAITStatus> vis)
	{
		visaStatRepo.save(vis);
	}
	
	@RequestMapping(value="/getAllVisaSMSData/{txdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<VisaIssFile> getAllVisaSMSData(@PathVariable String txdate)
	{
		return visaIssFileRepository.getSMSData(txdate);
	}
	
	@RequestMapping(value="/saveAllVisaSMSData",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllVisaSMS(@RequestBody List<VisaSMSData> vsd)
	{
		visaSMSDataRepo.save(vsd);
	}
	
	@RequestMapping(value="/visaAcqConsolidation/{recDate}/{fileDate}/{name}",method=RequestMethod.GET,headers="Accept=application/json")
	public String visaAcqConsolidation(@PathVariable String recDate,@PathVariable String fileDate,@PathVariable String name) throws Exception
	{
		VisaConsolidateAcq vca=new VisaConsolidateAcq();
		vca.convert(name,visaSMSDataRepo,visaRepo,recDate,fileDate);
		
		return "DONE";
	}
	
	@RequestMapping(value="/visaIssConsolidation/{recDate}/{fileDate}/{name}/{con}/{currYear}",method=RequestMethod.GET,headers="Accept=application/json")
	public String visaAcqConsolidation(@PathVariable String recDate,@PathVariable String fileDate,
			@PathVariable String name,@PathVariable String con,@PathVariable String currYear) throws Exception
	{
		con=con.replaceAll("\\|", "\\/");
		
		VisaConsolidateIss vca=new VisaConsolidateIss();
		vca.convert(name,visaRepo,recDate,fileDate,con,currYear);
		
		VisaConsolidateIssDispute vcad=new VisaConsolidateIssDispute();
		vcad.convert(name,visaDispRepo,recDate,fileDate,con,currYear);
		
		VisaConsolidateIssIcFee vcaIcFee=new VisaConsolidateIssIcFee();
		vcaIcFee.convert(name,visaicfeeRepo,recDate,fileDate,con,currYear);
		
		return "DONE";
	}
	
	@RequestMapping(value="/updateVISAInEJ/{txdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void updateVISAInEJ(@PathVariable String txdate)
	{
		ejitRepo.updateVISA(txdate);
	}

	@RequestMapping(value="/updateVISAInBNAEJ/{txdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void updateVISAInBNAEJ(@PathVariable String txdate)
	{
		ejitRepo.updateVISABNA(txdate);
	}
	
	@RequestMapping(value="/updateEJTime/{txdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void updateEJTime(@PathVariable String txdate)
	{
		ejitRepo.updateEJTime(txdate);
	}

	
	@RequestMapping(value="/updateSwitchStatus1/{txdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void updateSwitchStatus1(@PathVariable String txdate)
	{
		swRepo.updateSwitchStatus1(txdate);
	}
	
	@RequestMapping(value="/updateSwitchStatus2/{txdate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void updateSwitchStatus2(@PathVariable String txdate)
	{
		swRepo.updateSwitchStatus2(txdate);
	}
	
	@RequestMapping(value="/getvisaFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void getFailedTxns(@PathVariable String date)
	{
		visaRepo.getFailedTxns(date);
	}
	
	@RequestMapping(value="/visaFailedDelete/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public void visaFailedDelete(@PathVariable String date)
	{
		visaRepo.removeFailedTxns(date);
	}
	
	@RequestMapping(value = "/getallejfile/{txndate}",method = RequestMethod.GET,headers="Accept=application/json")
	public List<EJIT> getallejfile(@PathVariable String txndate){
		return ejitRepo.getallejfile(txndate);
		
	}
	
	@RequestMapping(value="/SwEjStatUpdate1/{reconDateC}",method=RequestMethod.GET,headers="Accept=application/json")
	public void SwEjStatUpdate1(@PathVariable String reconDateC)
	{
		swRepo.updateEJStat(reconDateC);
	}
	
	@RequestMapping(value="/SwEjStatUpdate2/{reconDateC}/{reconDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void SwEjStatUpdate2(@PathVariable String reconDateC,@PathVariable String reconDate)
	{
		swRepo.updateEJStat2(reconDateC, "ej"+reconDate);
	}
	
	@RequestMapping(value="/nfsSettleSummary",method=RequestMethod.POST,headers="Accept=application/json")
	public void nfsSettleSummary(@RequestBody List<NFSsettlementSummary> list)
	{
		 nfsSettleRepo.save(list);
	}
	
	@RequestMapping(value="/getNFSSettlementSummary/{date}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<NFSsettlementSummary> getNFSSettlementSummary(@PathVariable String date)
	{
		 return nfsSettleRepo.getDateWise(date);
	}
	
	@RequestMapping(value="/nfsVerifReversalSave",method=RequestMethod.POST,headers="Accept=application/json")
	public void nfsVerifReversalSave(@RequestBody List<NFSVerifReversals> list)
	{
		nfsVerifRepo.save(list);
	}
	
	@RequestMapping(value="/nfsAllDisputesSave",method=RequestMethod.POST,headers="Accept=application/json")
	public void nfsAllDisputesSave(@RequestBody List<NFSAllDisputes> list)
	{
		nfsAllDispRepo.save(list);
	}
	
	@RequestMapping(value="/getSwitchRevTxns/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<SwitchIT> getSwitchRevTxns(@PathVariable String curRecDate)
	{
		return swRepo.getSwitchRevTxns(curRecDate);
	}
	
	@RequestMapping(value="/getSwitchOriginalTxn/{entityId}/{txndate}/{txntime}/{rrn}/{amount}/{cardNum}/{recddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public void getSwitchOriginalTxn(@PathVariable String entityId,@PathVariable String txndate,@PathVariable String txntime,
			@PathVariable String rrn,@PathVariable String amount,@PathVariable String cardNum,@PathVariable String recddate)
	{
		swRepo.getSwitchOriginalTxn(entityId, txndate, txntime, rrn, amount, cardNum, recddate);
	}
	
	
	@RequestMapping(value="/getSumAmountFrStan1Old1/{entityId}/{frmStan}/{toStan}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getSumAmountFrStan1Old1(@PathVariable String entityId,@PathVariable String frmStan,@PathVariable String toStan)
	{
		return hostRepo.getSumAmountFrStan1Old1(entityId, frmStan, toStan);
	}
	
	@RequestMapping(value="/getSumAmountFrStan2Old1/{entityId}/{frmStan}/{toStan}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getSumAmountFrStan2Old1(@PathVariable String entityId,@PathVariable String frmStan,@PathVariable String toStan)
	{
		return hostRepo.getSumAmountFrStan2Old1(entityId, frmStan, toStan);
	}
	
	@RequestMapping(value="/getSumAmountFrStan1/{entityId}/{frmStan}/{toStan}/{frmdate}/{todate}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getSumAmountFrStan1(@PathVariable String entityId,@PathVariable String frmStan,@PathVariable String toStan
			,@PathVariable String frmdate,@PathVariable String todate)
	{
		return hostRepo.getSumAmountFrStan1(entityId,frmStan,toStan,frmdate,todate);
	}
	
	@RequestMapping(value="/getSumAmountFrStan2/{entityId}/{frmStan}/{toStan}/{frmdate}/{todate}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getSumAmountFrStan2(@PathVariable String entityId,@PathVariable String frmStan,@PathVariable String toStan
			,@PathVariable String frmdate,@PathVariable String todate)
	{
		return hostRepo.getSumAmountFrStan2(entityId,frmStan,toStan,frmdate,todate);
	}
	
	@RequestMapping(value="/getEJSuccess/{frmdate}/{todate}/{currYear}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<String> getEJSuccess(@PathVariable String frmdate,@PathVariable String todate,@PathVariable String currYear)
	{
		return ejitRepo.getSuccessFulTxnsNew(frmdate, todate, currYear);
	}
	
	@RequestMapping(value="/getVISAITACQCTFQUERY/{filedate}",method=RequestMethod.GET,headers="Accept=application/json")
	public List<VISAIT> getVISAITACQCTFQUERY(@PathVariable String filedate)
	{
		return visaRepo.getVISAITACQCTFQUERY(filedate);
	}
	
	@RequestMapping(value="/getEJSuccessfulTxns/{frmdate}/{todate}/{currYear}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getEJSuccessfulTxns(@PathVariable String frmdate,@PathVariable String todate,
			@PathVariable String currYear) throws IOException
	{
		RestTemplate restTemplate=new RestTemplate();
		List<ServiceInstance> dwldInstance=discoveryClient.getInstances("ReconciliationManager");
		if(dwldInstance.isEmpty())
		{
			throw new IllegalStateException("No instance found of ReconciliationManager");
		}
		ServiceInstance dwldServiceInstance=dwldInstance.get(0);
		String baseUrl1=dwldServiceInstance.getUri().toString();
		
		String genConvert=restTemplate.getForObject(baseUrl1+"/validation/con/GENERAL",String.class);
		
		String path=genConvert;
		System.out.println(path +"::"+frmdate+"::"+todate+"::"+currYear);
		String fileName="EJSuccessTxns"+frmdate+".csv";
		File file = new File(path+fileName);
		if(file.exists())
	    {
	    	System.out.println("file already exists");
	    	if(file.delete())
			{
	    		System.out.println("File "+file.getAbsolutePath()+" deleted successfully");
			}
	    }
	    FileWriter fileWriter=new FileWriter(file);
	    BufferedWriter buffWriter=new BufferedWriter(fileWriter);
	    
	    List<String> list=ejitRepo.getSuccessFulTxnsNew(frmdate, todate, currYear);
	    System.out.println(list.size());
		buffWriter.write("JULDATE|ATMID|STAN|AMOUNT|RESPCODE|CARDNUMBER|TRANSACTIONDATE"+"\r\n");
	    
	    for(int i=0;i<list.size();i++)
	    {
	    	String value=list.get(i);
	    	System.out.println(value);
	    	buffWriter.write(value+"\r\n");
	    }
		
		buffWriter.flush();
		buffWriter.close();
		fileWriter.close();
		
		return fileName;
	}
	
	@RequestMapping(value="/getEJFailedTxns/{frmdate}/{todate}/{currYear}",method=RequestMethod.GET,headers="Accept=application/json")
	public String getEJFailedTxns(@PathVariable String frmdate,@PathVariable String todate,
			@PathVariable String currYear) throws IOException
	{
		RestTemplate restTemplate=new RestTemplate();
		List<ServiceInstance> dwldInstance=discoveryClient.getInstances("ReconciliationManager");
		if(dwldInstance.isEmpty())
		{
			throw new IllegalStateException("No instance found of ReconciliationManager");
		}
		ServiceInstance dwldServiceInstance=dwldInstance.get(0);
		String baseUrl1=dwldServiceInstance.getUri().toString();
		
		String genConvert=restTemplate.getForObject(baseUrl1+"/validation/con/GENERAL",String.class);
		
		String path=genConvert;
		System.out.println(path);
		String fileName="EJFailedTxns"+frmdate+".csv";
		File file = new File(path+fileName);
		if(file.exists())
	    {
	    	System.out.println("file already exists");
	    	if(file.delete())
			{
	    		System.out.println("File "+file.getAbsolutePath()+" deleted successfully");
			}
	    }
		
		FileWriter fileWriter=new FileWriter(file);
	    BufferedWriter buffWriter=new BufferedWriter(fileWriter);
	    
		List<String> list=ejitRepo.getFailedTxnsNew(frmdate, todate, currYear);
		buffWriter.write("ATMID|JULDATE|TXNTIME|NARRATION|RESPCODE|TRANSACTIONDATE"+"\r\n");
		
		for(int i=0;i<list.size();i++)
	    {
	    	String value=list.get(i);
	    	buffWriter.write(value+"\r\n");
	    }
		
		List<String> list1=ejitRepo.getFailedTxnsNew1(frmdate, todate, currYear);		
		for(int i=0;i<list1.size();i++)
	    {
	    	String value=list1.get(i);
	    	buffWriter.write(value+"\r\n");
	    }
		
		buffWriter.flush();
		buffWriter.close();
		fileWriter.close();

		return fileName;
	}
	
	@RequestMapping(value="/getFinnacleOpeningBal/{receiveddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleOpeningBal(@PathVariable String receiveddate)
	{
		return hostRepo.getFinnacleOpeningBal(receiveddate);
	}
	
	@RequestMapping(value="/getFinnacleClosingBal/{receiveddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleClosingBal(@PathVariable String receiveddate)
	{
		return hostRepo.getFinnacleClosingBal(receiveddate);
	}
	
	@RequestMapping(value="/getFinnacleManualCreditAdj/{receiveddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleManualCreditAdj(@PathVariable String receiveddate)
	{
		return hostRepo.getFinnacleManualCreditAdj(receiveddate);
	}
	
	@RequestMapping(value="/getFinnacleUCSettled/{receiveddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleUCSettled(@PathVariable String receiveddate)
	{
		return hostRepo.getFinnacleUCSettled(receiveddate);
	}
	
	@RequestMapping(value="/getFinnacleReconAmt/{receiveddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleReconAmt(@PathVariable String receiveddate)
	{
		return hostRepo.getFinnacleReconAmt(receiveddate);
	}
	
	
	@RequestMapping(value="/getFinnacleBF1/{curRecDateNC}/{prvRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleBF1(@PathVariable String curRecDateNC,@PathVariable String prvRecDateNC)
	{
		return hostRepo.getFinnacleBF1(curRecDateNC,prvRecDateNC);
	}
	
	@RequestMapping(value="/getFinnacleBF2/{curRecDateNC}/{prvRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleBF2(@PathVariable String curRecDateNC,@PathVariable String prvRecDateNC)
	{
		return hostRepo.getFinnacleBF2(curRecDateNC,prvRecDateNC);
	}
	
	@RequestMapping(value="/getFinnacleBF3/{curRecDateNC}/{prvRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleBF3(@PathVariable String curRecDateNC,@PathVariable String prvRecDateNC)
	{
		return hostRepo.getFinnacleBF3(curRecDateNC,prvRecDateNC);
	}
	
	@RequestMapping(value="/getFinnacleBF4/{curRecDateNC}/{prvRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleBF4(@PathVariable String curRecDateNC,@PathVariable String prvRecDateNC)
	{
		return hostRepo.getFinnacleBF4(curRecDateNC,prvRecDateNC);
	}
	
	
	@RequestMapping(value="/getFinnacleCF1/{curRecDateNC}/{nextRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleCF1(@PathVariable String curRecDateNC,@PathVariable String nextRecDateNC)
	{
		return hostRepo.getFinnacleCF1(curRecDateNC,nextRecDateNC);
	}
	
	@RequestMapping(value="/getFinnacleCF2/{curRecDateNC}/{nextRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleCF2(@PathVariable String curRecDateNC,@PathVariable String nextRecDateNC)
	{
		return hostRepo.getFinnacleCF2(curRecDateNC,nextRecDateNC);
	}
	
	@RequestMapping(value="/getFinnacleCF3/{curRecDateNC}/{nextRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleCF3(@PathVariable String curRecDateNC,@PathVariable String nextRecDateNC)
	{
		return hostRepo.getFinnacleCF3(curRecDateNC,nextRecDateNC);
	}
	
	@RequestMapping(value="/getFinnacleCF4/{curRecDateNC}/{nextRecDateNC}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getFinnacleCF4(@PathVariable String curRecDateNC,@PathVariable String nextRecDateNC)
	{
		return hostRepo.getFinnacleCF4(curRecDateNC,nextRecDateNC);
	}

	
	
	
	
	
	
	
	@RequestMapping(value="/getNFSCashWDLBothCycles/{receiveddate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getNFSCashWDLBothCycles(@PathVariable String receiveddate)
	{
		return nfsRepo.getNFSCashWDLBothCycles(receiveddate);
	}
	
	@RequestMapping(value="/getNFSCF/{curRecDate}/{nextRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getNFSCF(@PathVariable String curRecDate,@PathVariable String nextRecDate)
	{
		return nfsRepo.getNFSCF(curRecDate,nextRecDate);
	}
	
	@RequestMapping(value="/getNFSBF/{curRecDate}/{prvRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Integer getNFSBF(@PathVariable String curRecDate,@PathVariable String prvRecDate)
	{
		return nfsRepo.getNFSBF(curRecDate,prvRecDate);
	}
	
	@RequestMapping(value="/getNFSKBLTotals/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Double getNFSKBLTotals(@PathVariable String curRecDate)
	{
		return nfsRepo.getNFSKBLTotals(curRecDate);
	}
	
	@RequestMapping(value="/getNFSKBNATotals/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Double getNFSKBNATotals(@PathVariable String curRecDate)
	{
		return nfsRepo.getNFSKBNATotals(curRecDate);
	}
	
	@RequestMapping(value="/getNFSKBLLateRevTotals/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Double getNFSKBLLateRevTotals(@PathVariable String curRecDate)
	{
		return nfsVerifRepo.getNFSKBLLateRevTotals(curRecDate);
	}
	
	@RequestMapping(value="/getNFSKBNALateRevTotals/{curRecDate}",method=RequestMethod.GET,headers="Accept=application/json")
	public Double getNFSKBNALateRevTotals(@PathVariable String curRecDate)
	{
		return nfsVerifRepo.getNFSKBNALateRevTotals(curRecDate);
	}
	
	@RequestMapping(value = "/nfsttumListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void nfsttumListSave(@RequestBody List<NfsTtum> list) 
	{
		nfsttumRepo.save(list);
	}
	
	@RequestMapping(value = "/nfsSettleListSave", method = RequestMethod.POST, headers = "Accept=application/json")
	public void nfsSettleRepo(@RequestBody List<NFSsettlementSummary> list) 
	{
		nfsSettleRepo.save(list);
	}

}