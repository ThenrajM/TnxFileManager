package com.netz.ReconTxns.Consolidate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.netz.ReconTxns.Model.RUPAYITINT;
import com.netz.ReconTxns.Model.RupayFT85INT;
import com.netz.ReconTxns.Repository.RUPAYITRepositoryINT;
import com.netz.ReconTxns.Repository.RupayFT85RepositoryINT;

public class RupayConsolidationAcqINT 
{
	public void convert(String name,RupayFT85RepositoryINT rp85Repo,String curRecDate,String fileDate,RUPAYITRepositoryINT rupayitRepo) throws Exception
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
			List<RupayFT85INT> rupayFT85List=rp85Repo.getAllForSpecificDate(fileDate);
			List<RUPAYITINT> rupayitList=new ArrayList<RUPAYITINT>();
			int sno=0;
			for(int i=0;i<rupayFT85List.size();i++)
			{
				sno++;
				RupayFT85INT rupayFT85=rupayFT85List.get(i);
				RUPAYITINT rupayit=new RUPAYITINT();
				
				rupayit.setSno(rupayFT85.getSno());
				rupayit.setAmount(rupayFT85.getTxnAmt());
				rupayit.setDefaultcurr(rupayFT85.getTxnCcy());
				rupayit.setAcquirerId(rupayFT85.getAcqId());
				rupayit.setaOrD("A");
				rupayit.setCardNum(rupayFT85.getPan());
				rupayit.setDesticid("RP1");
					
				if(rupayFT85.getTermId().trim().length()<8)
				{
					String zeros="00000000";
					rupayit.setEntityId(zeros.substring(0,8-rupayFT85.getTermId().trim().length())+rupayFT85.getTermId().trim());
				}
				else
				{
					rupayit.setEntityId(rupayFT85.getTermId());
				}
				
				rupayit.setExtractedFrom(rupayFT85.getFilename());
				rupayit.setForwardTo(rupayit.getDesticid());
				rupayit.setI_a("A");
				rupayit.setInstid("1");
				rupayit.setOriginalRespCode(rupayFT85.getRespCode());
				rupayit.setOriginalTxnType(rupayFT85.getTxnType());
				rupayit.setOriginicid("P01");
				rupayit.setReceiveddate(rupayFT85.getFiledate());
				rupayit.setReceivedFrm(rupayit.getOriginicid());
				rupayit.setRecondate(curRecDate);
				rupayit.setReconStage("10");
				rupayit.setRespCode(rupayFT85.getRespCode());
				rupayit.setRrn(rupayFT85.getRrn());
				rupayit.setStan(rupayFT85.getApprCode());
				rupayit.setTxndate(doy.yearFirst("20"+rupayFT85.getTxndate().substring(1,rupayFT85.getTxndate().length())));
				rupayit.setTxntime(rupayFT85.getTxntime());
				rupayit.setTxntype(txnTypes.get(rupayFT85.getTxnType()));
				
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
				rupayit.setKeyId(rupayit.getReceiveddate()+"01"+num.substring(0,8-strSno.trim().length())+strSno+"A");
				
				rupayit.setTxnid(rupayit.getEntityId()+rupayit.getReceiveddate()+rupayit.getTxntime().substring(0,2)+rupayit.getStan()+rupayit.getOriginicid()+rupayit.getDesticid());;
				rupayitList.add(rupayit);
			}
			rupayitRepo.save(rupayitList);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
