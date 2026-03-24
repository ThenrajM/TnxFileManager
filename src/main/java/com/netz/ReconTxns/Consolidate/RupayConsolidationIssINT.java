package com.netz.ReconTxns.Consolidate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.netz.ReconTxns.Model.RUPAYITINT;
import com.netz.ReconTxns.Model.RupayFT86INT;
import com.netz.ReconTxns.Repository.RUPAYITRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT86RepositoryINT;
import com.netz.ReconTxns.Repository.SnoTableRepository;

public class RupayConsolidationIssINT 
{
	public void convert(String name,RupayFT86RepositoryINT rp86Repo,String curRecDate,String fileDate,RUPAYITRepositoryINT rupayitRepo,SnoTableRepository snoTabRepo) throws Exception
	{
		try
		{		
			HashMap<String,String> txnTypes=new HashMap<String,String>();
			txnTypes.put("25", "P");
			txnTypes.put("21", "P");
			txnTypes.put("04", "P");
			txnTypes.put("70", "P");
			txnTypes.put("05", "NA");
			txnTypes.put("24", "NA");
			txnTypes.put("26", "NA");
			txnTypes.put("23", "NA");
			txnTypes.put("CB", "NA");
			
			DayOfYear doy=new DayOfYear();		

			List<RupayFT86INT> rupayFT86List=rp86Repo.getAllForSpecificDate(fileDate);
			List<RUPAYITINT> rupayitList=new ArrayList<RUPAYITINT>();
			int sno=0;
			for(int i=0;i<rupayFT86List.size();i++)
			{
				sno++;
				RupayFT86INT rupayFT86=rupayFT86List.get(i);
				RUPAYITINT rupayit=new RUPAYITINT();
				
				rupayit.setSno(rupayFT86.getSno());
				rupayit.setAmount(rupayFT86.getTxnAmt());
				rupayit.setDefaultcurr(rupayFT86.getTxnCcy());
				rupayit.setAcquirerId(rupayFT86.getAcqId());
				rupayit.setaOrD("A");
				rupayit.setCardNum(rupayFT86.getPan());
				rupayit.setDesticid("H01");
					
				if(rupayFT86.getTermId().trim().length()<8)
				{
					String zeros="00000000";
					rupayit.setEntityId(zeros.substring(0,8-rupayFT86.getTermId().trim().length())+rupayFT86.getTermId().trim());
				}
				else
				{
					rupayit.setEntityId(rupayFT86.getTermId());
				}
				
				rupayit.setExtractedFrom(rupayFT86.getFilename());
				rupayit.setForwardTo(rupayit.getDesticid());
				rupayit.setI_a("I");
				rupayit.setInstid("1");
				rupayit.setOriginalRespCode(rupayFT86.getRespCode());
				rupayit.setOriginalTxnType(rupayFT86.getTxnType());
				rupayit.setOriginicid("RP1");
				rupayit.setReceiveddate(rupayFT86.getFiledate());
				rupayit.setReceivedFrm(rupayit.getOriginicid());
				rupayit.setRecondate(curRecDate);
				rupayit.setReconStage("10");
				rupayit.setRespCode(rupayFT86.getRespCode());
				rupayit.setRrn(rupayFT86.getRrn());
				rupayit.setStan(rupayFT86.getApprCode());
				rupayit.setTxndate(doy.yearFirst("20"+rupayFT86.getTxndate().substring(1,rupayFT86.getTxndate().length())));
				rupayit.setTxntime(rupayFT86.getTxntime());
				rupayit.setTxntype(txnTypes.get(rupayFT86.getTxnType()));
				rupayit.setMti(rupayFT86.getMti());
				if(rupayit.getRespCode().equals("00"))
				{
					rupayit.setRevCode("F");
					rupayit.setRrn("2"+rupayit.getRrn());
					rupayit.setStan("2"+rupayit.getStan());
				}
				else
				{
					rupayit.setRevCode("F");
					rupayit.setRrn("4"+rupayit.getRrn());
					rupayit.setStan("4"+rupayit.getStan());
				}
				
				String num="0000000";
				String strSno=Integer.toString(sno);
				rupayit.setKeyId(rupayit.getReceiveddate()+"01"+num.substring(0,8-strSno.trim().length())+strSno+"I");
				rupayit.setDum3(rupayit.getTxndate()+rupayit.getEntityId()+rupayit.getRrn().substring(7,rupayit.getRrn().length())+rupayit.getTxntime());
				rupayit.setTxnid(rupayit.getEntityId()+rupayit.getReceiveddate()+rupayit.getTxntime().substring(0,2)+rupayit.getStan()+rupayit.getOriginicid()+rupayit.getDesticid());
				rupayitList.add(rupayit);
				//System.out.println("rupayList:"+rupayitList.size());
			}
			rupayitRepo.save(rupayitList);	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
