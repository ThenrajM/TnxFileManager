package com.netz.ReconTxns.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Model.NFSBulkClaimRep;
import com.netz.ReconTxns.Model.NFSTallyReport;
import com.netz.ReconTxns.Repository.NFSBulkClaimRepository;
import com.netz.ReconTxns.Repository.NFSTallyReportRepository;

@RestController
public class NFSTallyReportController 
{
	@Autowired
	private NFSTallyReportRepository nfsTallyRepo;
	
	@Autowired
	private NFSBulkClaimRepository nfsBulkClaimRepo;
	
	
	@RequestMapping(value="/saveAllNFSBulkClaimRepo",method=RequestMethod.POST,headers="Accept=application/json")
	public void saveAllNFSBulkClaimRepo(@RequestBody List<NFSBulkClaimRep> list)
	{
		nfsBulkClaimRepo.save(list);
	}
	
	@RequestMapping(value = "/getNFSTally/{curDate}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<NFSTallyReport> glatmInsert(@PathVariable String curDate) 
	{
		return nfsTallyRepo.getAllTally(curDate);
	}
	
	@RequestMapping(value = "/generateTallySheet/{curDate}/{prvDate}/{dayBefr}/{iOrA}/{user}", method = RequestMethod.GET, headers = "Accept=application/json")
	public String glatmInsert(@PathVariable String curDate,@PathVariable String prvDate,
			@PathVariable String dayBefr,@PathVariable String iOrA,@PathVariable String user) 
	{
		DayOfYear doy=new DayOfYear();
		
		if(iOrA.equals("A"))
		{
			nfsTallyRepo.deleteTallyEntry(curDate,"A");
			
			NFSTallyReport ntr=new NFSTallyReport();
			
			ntr.setByWhom(user);
			ntr.setCycle("BOTH");
			ntr.setiOrA("A");
			ntr.setRemarks(LocalDateTime.now().toString());
			ntr.setFileDate(curDate);
			ntr.setTxndate(prvDate);
			ntr.setFilename("");
			
			List<Object[]> nfsCountAcq=nfsTallyRepo.getNFSCountAcq(doy.dateFirstWS(prvDate));
			ntr.setNfsCount(nfsCountAcq.get(0)[0].toString());
			
			if(nfsCountAcq.get(0)[1].toString().length()>2)
			{
				ntr.setNfsAmount(nfsCountAcq.get(0)[1].toString().substring(0,nfsCountAcq.get(0)[1].toString().length()-2));
			}
			else
			{
				ntr.setNfsAmount(nfsCountAcq.get(0)[1].toString());
			}
			
			List<Object[]> nfsRevAcq=nfsTallyRepo.getNFSRevAcq(prvDate);
			ntr.setNfsRevCount(nfsRevAcq.get(0)[0].toString());
			ntr.setNfsRevAmount(nfsRevAcq.get(0)[1].toString());
			
			List<Object[]> glCrCountAcq=nfsTallyRepo.getGLCrCountAcq(prvDate);
			ntr.setGlCreditCount(glCrCountAcq.get(0)[0].toString());
			
			if(glCrCountAcq.get(0)[1].toString().length()>2)
			{
				ntr.setGlCreditAmount(glCrCountAcq.get(0)[1].toString().substring(0,glCrCountAcq.get(0)[1].toString().length()-2));
			}
			else
			{
				ntr.setGlCreditAmount(glCrCountAcq.get(0)[1].toString());
			}
			
			List<Object[]> glDrCountAcq=nfsTallyRepo.getGLDrCountAcq(prvDate);
			ntr.setGlDebitCount(glDrCountAcq.get(0)[0].toString());
			
			if(glDrCountAcq.get(0)[1].toString().length()>2)
			{
				ntr.setGlDebitAmount(glDrCountAcq.get(0)[1].toString().substring(0,glDrCountAcq.get(0)[1].toString().length()-2));
			}
			else
			{
				ntr.setGlDebitAmount(glDrCountAcq.get(0)[1].toString());
			}
			
			
			List<Object[]> glNxtCountAcqDR=nfsTallyRepo.getGLNextCountAcqDR(prvDate);
			
			int nxtDrCount=Integer.parseInt(glNxtCountAcqDR.get(0)[0].toString());
			int nxtDrAmount=0;
			
			if(glNxtCountAcqDR.get(0)[1].toString().length()>2)
			{
				nxtDrAmount=Integer.parseInt(glNxtCountAcqDR.get(0)[1].toString().substring(0,glNxtCountAcqDR.get(0)[1].toString().length()-2));
			}
			else
			{
				nxtDrAmount=Integer.parseInt(glNxtCountAcqDR.get(0)[1].toString());
			}
			
			List<Object[]> glNxtCountAcqRR=nfsTallyRepo.getGLNextCountAcqRR(prvDate);
			int nxtRrCount=Integer.parseInt(glNxtCountAcqRR.get(0)[0].toString());
			int nxtRrAmount=0;
			
			if(glNxtCountAcqRR.get(0)[1].toString().length()>2)
			{
				nxtRrAmount=Integer.parseInt(glNxtCountAcqRR.get(0)[1].toString().substring(0,glNxtCountAcqRR.get(0)[1].toString().length()-2));	
			}
			else
			{
				nxtRrAmount=Integer.parseInt(glNxtCountAcqRR.get(0)[1].toString());	
			}
			
			int nxtCount=nxtDrCount-nxtRrCount;
			int nxtAmount=nxtDrAmount-nxtRrAmount;

			List<Object[]> glNxtCountAcqDR1=nfsTallyRepo.getGLNextCountAcqDR(prvDate,curDate);
			int nxtDrCount1=Integer.parseInt(glNxtCountAcqDR1.get(0)[0].toString());
			int nxtDrAmount1=0;
			
			if(glNxtCountAcqDR1.get(0)[1].toString().length()>2)
			{
				nxtDrAmount1=Integer.parseInt(glNxtCountAcqDR1.get(0)[1].toString().substring(0,glNxtCountAcqDR1.get(0)[1].toString().length()-2));	
			}
			else
			{
				nxtDrAmount1=Integer.parseInt(glNxtCountAcqDR1.get(0)[1].toString());
			}
			
			List<Object[]> glNxtCountAcqRR1=nfsTallyRepo.getGLNextCountAcqRR(prvDate,curDate);
			int nxtRrCount1=Integer.parseInt(glNxtCountAcqRR1.get(0)[0].toString());
			int nxtRrAmount1=0;
			
			if(glNxtCountAcqRR1.get(0)[1].toString().length()>2)
			{
				nxtRrAmount1=Integer.parseInt(glNxtCountAcqRR1.get(0)[1].toString().substring(0,glNxtCountAcqRR1.get(0)[1].toString().length()-2));
			}
			else
			{
				nxtRrAmount1=Integer.parseInt(glNxtCountAcqRR1.get(0)[1].toString());
			}
			
			int nxtCount1=nxtDrCount1-nxtRrCount1;
			int nxtAmount1=nxtDrAmount1-nxtRrAmount1;
			
			ntr.setGlNextBalCount(String.valueOf(nxtCount+nxtCount1));
			ntr.setGlNextBalAmount(String.valueOf(nxtAmount+nxtAmount1));
			
			List<Object[]> glPrvCountAcqDR=nfsTallyRepo.getGLPrvCountAcqDR(dayBefr);
			int PrvDrCount=Integer.parseInt(glPrvCountAcqDR.get(0)[0].toString());
			int PrvDrAmount=0;
			
			if(glPrvCountAcqDR.get(0)[1].toString().length()>2)
			{
				PrvDrAmount=Integer.parseInt(glPrvCountAcqDR.get(0)[1].toString().substring(0,glPrvCountAcqDR.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvDrAmount=Integer.parseInt(glPrvCountAcqDR.get(0)[1].toString());
			}
			
			List<Object[]> glPrvCountAcqRR=nfsTallyRepo.getGLPrvCountAcqRR(dayBefr);
			int PrvRrCount=Integer.parseInt(glPrvCountAcqRR.get(0)[0].toString());
			int PrvRrAmount=0;
			
			if(glPrvCountAcqRR.get(0)[1].toString().length()>2)
			{
				PrvRrAmount=Integer.parseInt(glPrvCountAcqRR.get(0)[1].toString().substring(0,glPrvCountAcqRR.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvRrAmount=Integer.parseInt(glPrvCountAcqRR.get(0)[1].toString());
			}
			
			int prvCount=PrvDrCount-PrvRrCount;
			int prvAmount=PrvDrAmount-PrvRrAmount;

			List<Object[]> glPrvCountAcqDR1=nfsTallyRepo.getGLPrvCountAcqDR(prvDate,dayBefr);
			int PrvDrCount1=Integer.parseInt(glPrvCountAcqDR1.get(0)[0].toString());
			int PrvDrAmount1=0;
			
			if(glPrvCountAcqDR1.get(0)[1].toString().length()>2)
			{
				PrvDrAmount1=Integer.parseInt(glPrvCountAcqDR1.get(0)[1].toString().substring(0,glPrvCountAcqDR1.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvDrAmount1=Integer.parseInt(glPrvCountAcqDR1.get(0)[1].toString());
			}
			
			List<Object[]> glPrvCountAcqRR1=nfsTallyRepo.getGLPrvCountAcqRR(prvDate,dayBefr);
			int PrvRrCount1=Integer.parseInt(glPrvCountAcqRR1.get(0)[0].toString());
			int PrvRrAmount1=0;
			
			if(glPrvCountAcqRR1.get(0)[1].toString().length()>2)
			{
				PrvRrAmount1=Integer.parseInt(glPrvCountAcqRR1.get(0)[1].toString().substring(0,glPrvCountAcqRR1.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvRrAmount1=Integer.parseInt(glPrvCountAcqRR1.get(0)[1].toString());
			}
			
			int prvCount1=PrvDrCount1-PrvRrCount1;
			int prvAmount1=PrvDrAmount1-PrvRrAmount1;
			
			ntr.setGlPrvBalCount(String.valueOf(prvCount+prvCount1));
			ntr.setGlPrvBalAmount(String.valueOf(prvAmount+prvAmount1));
			
			int diffCount=Integer.parseInt(ntr.getNfsCount())-Integer.parseInt(ntr.getNfsRevCount());
			int diffCount2=Integer.parseInt(ntr.getGlCreditCount())-Integer.parseInt(ntr.getGlDebitCount())-Integer.parseInt(ntr.getGlNextBalCount())+Integer.parseInt(ntr.getGlPrvBalCount());
				
			int diffAmount=Integer.parseInt(ntr.getNfsAmount())-Integer.parseInt(ntr.getNfsRevAmount());
			int diffAmount2=Integer.parseInt(ntr.getGlCreditAmount())-Integer.parseInt(ntr.getGlDebitAmount())-Integer.parseInt(ntr.getGlNextBalAmount())+Integer.parseInt(ntr.getGlPrvBalAmount());
			
			ntr.setDiff(String.valueOf(diffCount-diffCount2));
			ntr.setDiffAmount(String.valueOf(diffAmount-diffAmount2));
			
			nfsTallyRepo.save(ntr);
		}
		else
		{
			nfsTallyRepo.deleteTallyEntry(curDate,"I");
			
			NFSTallyReport ntr=new NFSTallyReport();
			
			ntr.setByWhom(user);
			ntr.setCycle("BOTH");
			ntr.setiOrA("I");
			ntr.setRemarks(LocalDateTime.now().toString());
			ntr.setFileDate(curDate);
			ntr.setTxndate(prvDate);
			ntr.setFilename("");
			
			List<Object[]> nfsCountIss=nfsTallyRepo.getNFSCountIss(doy.dateFirstWS(prvDate));
			ntr.setNfsCount(nfsCountIss.get(0)[0].toString());
			
			if(nfsCountIss.get(0)[1].toString().length()>2)
			{
				ntr.setNfsAmount(nfsCountIss.get(0)[1].toString().substring(0,nfsCountIss.get(0)[1].toString().length()-2));
			}
			else
			{
				ntr.setNfsAmount(nfsCountIss.get(0)[1].toString());
			}
			
			List<Object[]> nfsRevIss=nfsTallyRepo.getNFSRevIss(prvDate);
			ntr.setNfsRevCount(nfsRevIss.get(0)[0].toString());
			ntr.setNfsRevAmount(nfsRevIss.get(0)[1].toString());
			
			List<Object[]> glCrCountIss=nfsTallyRepo.getGLCrCountIss(prvDate);
			ntr.setGlCreditCount(glCrCountIss.get(0)[0].toString());
			
			if(glCrCountIss.get(0)[1].toString().length()>2)
			{
				ntr.setGlCreditAmount(glCrCountIss.get(0)[1].toString().substring(0,glCrCountIss.get(0)[1].toString().length()-2));
			}
			else
			{
				ntr.setGlCreditAmount(glCrCountIss.get(0)[1].toString());
			}
			
			List<Object[]> glDrCountIss=nfsTallyRepo.getGLDrCountIss(prvDate);
			ntr.setGlDebitCount(glDrCountIss.get(0)[0].toString());
			
			if(glDrCountIss.get(0)[1].toString().length()>2)
			{
				ntr.setGlDebitAmount(glDrCountIss.get(0)[1].toString().substring(0,glDrCountIss.get(0)[1].toString().length()-2));
			}
			else
			{
				ntr.setGlDebitAmount(glDrCountIss.get(0)[1].toString());
			}
			
			
			List<Object[]> glNxtCountIssDR=nfsTallyRepo.getGLNextCountIssDR(prvDate);
			
			int nxtDrCount=Integer.parseInt(glNxtCountIssDR.get(0)[0].toString());
			int nxtDrAmount=0;
			
			if(glNxtCountIssDR.get(0)[1].toString().length()>2)
			{
				nxtDrAmount=Integer.parseInt(glNxtCountIssDR.get(0)[1].toString().substring(0,glNxtCountIssDR.get(0)[1].toString().length()-2));
			}
			else
			{
				nxtDrAmount=Integer.parseInt(glNxtCountIssDR.get(0)[1].toString());
			}
			
			List<Object[]> glNxtCountIssRR=nfsTallyRepo.getGLNextCountIssRR(prvDate);
			int nxtRrCount=Integer.parseInt(glNxtCountIssRR.get(0)[0].toString());
			int nxtRrAmount=0;
			
			if(glNxtCountIssRR.get(0)[1].toString().length()>2)
			{
				nxtRrAmount=Integer.parseInt(glNxtCountIssRR.get(0)[1].toString().substring(0,glNxtCountIssRR.get(0)[1].toString().length()-2));	
			}
			else
			{
				nxtRrAmount=Integer.parseInt(glNxtCountIssRR.get(0)[1].toString());	
			}
			
			int nxtCount=nxtDrCount-nxtRrCount;
			int nxtAmount=nxtDrAmount-nxtRrAmount;

			List<Object[]> glNxtCountIssDR1=nfsTallyRepo.getGLNextCountIssDR(prvDate,curDate);
			int nxtDrCount1=Integer.parseInt(glNxtCountIssDR1.get(0)[0].toString());
			int nxtDrAmount1=0;
			
			if(glNxtCountIssDR1.get(0)[1].toString().length()>2)
			{
				nxtDrAmount1=Integer.parseInt(glNxtCountIssDR1.get(0)[1].toString().substring(0,glNxtCountIssDR1.get(0)[1].toString().length()-2));	
			}
			else
			{
				nxtDrAmount1=Integer.parseInt(glNxtCountIssDR1.get(0)[1].toString());
			}
			
			List<Object[]> glNxtCountIssRR1=nfsTallyRepo.getGLNextCountIssRR(prvDate,curDate);
			int nxtRrCount1=Integer.parseInt(glNxtCountIssRR1.get(0)[0].toString());
			int nxtRrAmount1=0;
			
			if(glNxtCountIssRR1.get(0)[1].toString().length()>2)
			{
				nxtRrAmount1=Integer.parseInt(glNxtCountIssRR1.get(0)[1].toString().substring(0,glNxtCountIssRR1.get(0)[1].toString().length()-2));
			}
			else
			{
				nxtRrAmount1=Integer.parseInt(glNxtCountIssRR1.get(0)[1].toString());
			}
			
			int nxtCount1=nxtDrCount1-nxtRrCount1;
			int nxtAmount1=nxtDrAmount1-nxtRrAmount1;
			
			ntr.setGlNextBalCount(String.valueOf(nxtCount+nxtCount1));
			ntr.setGlNextBalAmount(String.valueOf(nxtAmount+nxtAmount1));
			
			List<Object[]> glPrvCountIssDR=nfsTallyRepo.getGLPrvCountIssDR(dayBefr);
			int PrvDrCount=Integer.parseInt(glPrvCountIssDR.get(0)[0].toString());
			int PrvDrAmount=0;
			
			if(glPrvCountIssDR.get(0)[1].toString().length()>2)
			{
				PrvDrAmount=Integer.parseInt(glPrvCountIssDR.get(0)[1].toString().substring(0,glPrvCountIssDR.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvDrAmount=Integer.parseInt(glPrvCountIssDR.get(0)[1].toString());
			}
			
			List<Object[]> glPrvCountIssRR=nfsTallyRepo.getGLPrvCountIssRR(dayBefr);
			int PrvRrCount=Integer.parseInt(glPrvCountIssRR.get(0)[0].toString());
			int PrvRrAmount=0;
			
			if(glPrvCountIssRR.get(0)[1].toString().length()>2)
			{
				PrvRrAmount=Integer.parseInt(glPrvCountIssRR.get(0)[1].toString().substring(0,glPrvCountIssRR.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvRrAmount=Integer.parseInt(glPrvCountIssRR.get(0)[1].toString());
			}
			
			int prvCount=PrvDrCount-PrvRrCount;
			int prvAmount=PrvDrAmount-PrvRrAmount;

			List<Object[]> glPrvCountIssDR1=nfsTallyRepo.getGLPrvCountIssDR(prvDate,dayBefr);
			int PrvDrCount1=Integer.parseInt(glPrvCountIssDR1.get(0)[0].toString());
			int PrvDrAmount1=0;
			
			if(glPrvCountIssDR1.get(0)[1].toString().length()>2)
			{
				PrvDrAmount1=Integer.parseInt(glPrvCountIssDR1.get(0)[1].toString().substring(0,glPrvCountIssDR1.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvDrAmount1=Integer.parseInt(glPrvCountIssDR1.get(0)[1].toString());
			}
			
			List<Object[]> glPrvCountIssRR1=nfsTallyRepo.getGLPrvCountIssRR(prvDate,dayBefr);
			int PrvRrCount1=Integer.parseInt(glPrvCountIssRR1.get(0)[0].toString());
			int PrvRrAmount1=0;
			
			if(glPrvCountIssRR1.get(0)[1].toString().length()>2)
			{
				PrvRrAmount1=Integer.parseInt(glPrvCountIssRR1.get(0)[1].toString().substring(0,glPrvCountIssRR1.get(0)[1].toString().length()-2));
			}
			else
			{
				PrvRrAmount1=Integer.parseInt(glPrvCountIssRR1.get(0)[1].toString());
			}
			
			int prvCount1=PrvDrCount1-PrvRrCount1;
			int prvAmount1=PrvDrAmount1-PrvRrAmount1;
			
			ntr.setGlPrvBalCount(String.valueOf(prvCount+prvCount1));
			ntr.setGlPrvBalAmount(String.valueOf(prvAmount+prvAmount1));
			
			int diffCount=Integer.parseInt(ntr.getNfsCount())-Integer.parseInt(ntr.getNfsRevCount());
			int diffCount2=Integer.parseInt(ntr.getGlCreditCount())-Integer.parseInt(ntr.getGlDebitCount())-Integer.parseInt(ntr.getGlNextBalCount())+Integer.parseInt(ntr.getGlPrvBalCount());
				
			int diffAmount=Integer.parseInt(ntr.getNfsAmount())-Integer.parseInt(ntr.getNfsRevAmount());
			int diffAmount2=Integer.parseInt(ntr.getGlCreditAmount())-Integer.parseInt(ntr.getGlDebitAmount())-Integer.parseInt(ntr.getGlNextBalAmount())+Integer.parseInt(ntr.getGlPrvBalAmount());
			
			ntr.setDiff(String.valueOf(diffCount-diffCount2));
			ntr.setDiffAmount(String.valueOf(diffAmount-diffAmount2));
			
			nfsTallyRepo.save(ntr);
		}

		return "Generated Successfully";
	}
}
