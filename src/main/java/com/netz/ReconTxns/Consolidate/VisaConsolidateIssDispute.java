package com.netz.ReconTxns.Consolidate;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.netz.ReconTxns.Model.VisaAllDisputes;
import com.netz.ReconTxns.Repository.VisaAllDisputesRepository;

public class VisaConsolidateIssDispute 
{
	public void convert(String name,VisaAllDisputesRepository visaDispRepo,String recDate,String fileDate,String con,String curYear) throws Exception
	{
		List<String> revList=new ArrayList<String>();
		revList.add("025");
		revList.add("026");
		revList.add("027");
		revList.add("035");
		revList.add("036");
		revList.add("037");
		
		File in = new File(con);
        ArrayList<String> names = new ArrayList<String>(Arrays.asList(in.list()));
        Collections.sort(names);
		if(names.size()==0)
		{
			System.out.println("No files available to Consolidate");
		}
		else
		{
			for(int i=0;i<names.size();i++)
		    {
				String filename=names.get(i);
				if(filename.toUpperCase().contains("DISPUTE"))
				{
					try
					{						
						File infile=new File(con+"/"+filename);
						FileReader fileReader=new FileReader(infile);
						BufferedReader bufferedReader=new BufferedReader(fileReader);
						
						String readline="";
						String visaData[];
						String oldDataNum="1";
						String dataDetails="";
						String dispdata[];
						
						List<VisaAllDisputes> visaDispList=new ArrayList<VisaAllDisputes>();
						
						while((readline=bufferedReader.readLine())!= null)
						{
							visaData=readline.split("\\|");
							
							String dataNum=visaData[0];
							String details=visaData[1];
							//System.out.println(dataNum+","+oldDataNum);
							
							if(dataNum.equals(oldDataNum))
							{
								dataDetails=dataDetails+"|"+details;
								oldDataNum=dataNum;
							}
							else
							{
								dispdata=dataDetails.split("\\|");
								VisaAllDisputes visaDisp=new VisaAllDisputes();
								visaDisp.setFiledate(fileDate);
								visaDisp.setFilename(filename);
								visaDisp.setRemarks(LocalDateTime.now().toString());
								visaDisp.setBywhom("root");
								visaDisp.setDestinationIdentifier(dispdata[1].substring(4,10));
								visaDisp.setSourceIdentifier(dispdata[1].substring(10,16));
								visaDisp.setVcrRecordIdentifier(dispdata[1].substring(16,19));
								visaDisp.setDisputeStatus(dispdata[1].substring(19,21));
								visaDisp.setDisputeTxnCode(dispdata[1].substring(21,23));
								visaDisp.setDisputeTxnCodeQual(dispdata[1].substring(23,24));
								visaDisp.setOriginatorRecInd(dispdata[1].substring(24,25));
								visaDisp.setAccountNum(dispdata[1].substring(25,41));
								visaDisp.setAccountNumExt(dispdata[1].substring(41,44));
								visaDisp.setArn(dispdata[1].substring(44,67));
								visaDisp.setPurDate(dispdata[1].substring(67,71));
								visaDisp.setSourceAmount(dispdata[1].substring(71,83));
								visaDisp.setSourceCurrCode(dispdata[1].substring(83,86));
								visaDisp.setMerchantName(dispdata[1].substring(86,111));
								visaDisp.setMerchantCity(dispdata[1].substring(111,124));
								visaDisp.setMerchantCountryCode(dispdata[1].substring(124,127));
								visaDisp.setMcc(dispdata[1].substring(127,131));
								visaDisp.setMerchantState(dispdata[1].substring(131,134));
								visaDisp.setMerchantZip(dispdata[1].substring(134,139));
								visaDisp.setReqPaymentService(dispdata[1].substring(139,140));
								visaDisp.setAuthCode(dispdata[1].substring(140,146));
								visaDisp.setPosEntryMode(dispdata[1].substring(146,148));
								visaDisp.setCentralProcDate(dispdata[1].substring(148,152));
								visaDisp.setCardAcceptorId(dispdata[1].substring(152,167));
								visaDisp.setReimburseAttr(dispdata[1].substring(167,168));

								  visaDisp.setNetworkIdCode(dispdata[2].substring(4,8));
								  visaDisp.setDispCondition(dispdata[2].substring(8,11));
								  visaDisp.setVrolFinId(dispdata[2].substring(11,22));
								  visaDisp.setVrolCaseNumber(dispdata[2].substring(22,32));
								  visaDisp.setVrolBundleCaseNumber(dispdata[2].substring(32,42));
								  visaDisp.setClientCaseNumber(dispdata[2].substring(42,62));
								  visaDisp.setMultClearingSeqNum(dispdata[2].substring(66,68));
								  visaDisp.setMultClearingSeqCount(dispdata[2].substring(68,70));
								  visaDisp.setProdId(dispdata[2].substring(70,72));
								  visaDisp.setSpendQualInd(dispdata[2].substring(72,73));
								  visaDisp.setDispFinReasonCode(dispdata[2].substring(73,75));
								  visaDisp.setSettlementFlag(dispdata[2].substring(75,76));
								  visaDisp.setUsageCode(dispdata[2].substring(76,77));
								  visaDisp.setTxnIdenfier(dispdata[2].substring(77,92));
								  visaDisp.setAcqBusinessId(dispdata[2].substring(92,100));
								  visaDisp.setOrgTxnAmount(dispdata[2].substring(100,112));
								  visaDisp.setOrgTxnCurrCode(dispdata[2].substring(112,115));
								  visaDisp.setSpecialCbInd(dispdata[2].substring(115,116));
								  visaDisp.setDestsourceSetlAmt(dispdata[2].substring(116,128));
								  visaDisp.setDestsourceSetlCurr(dispdata[2].substring(128,131));
								  visaDisp.setSourceSetlAmtSign(dispdata[2].substring(131,132));
								 
								visaDispList.add(visaDisp);
								dataDetails="";
								dataDetails=dataDetails+"|"+details;
								oldDataNum=dataNum;
							}							
						}
						
						if(dataDetails.length()>0)
						{
							dispdata=dataDetails.split("\\|");
							VisaAllDisputes visaDisp=new VisaAllDisputes();
							visaDisp.setFiledate(fileDate);
							visaDisp.setFilename(filename);
							visaDisp.setRemarks(LocalDateTime.now().toString());
							visaDisp.setBywhom("root");
							visaDisp.setDestinationIdentifier(dispdata[1].substring(4,10));
							visaDisp.setSourceIdentifier(dispdata[1].substring(10,16));
							visaDisp.setVcrRecordIdentifier(dispdata[1].substring(16,19));
							visaDisp.setDisputeStatus(dispdata[1].substring(19,21));
							visaDisp.setDisputeTxnCode(dispdata[1].substring(21,23));
							visaDisp.setDisputeTxnCodeQual(dispdata[1].substring(23,24));
							visaDisp.setOriginatorRecInd(dispdata[1].substring(24,25));
							visaDisp.setAccountNum(dispdata[1].substring(25,41));
							visaDisp.setAccountNumExt(dispdata[1].substring(41,44));
							visaDisp.setArn(dispdata[1].substring(44,67));
							visaDisp.setPurDate(dispdata[1].substring(67,71));
							visaDisp.setSourceAmount(dispdata[1].substring(71,83));
							visaDisp.setSourceCurrCode(dispdata[1].substring(83,86));
							visaDisp.setMerchantName(dispdata[1].substring(86,111));
							visaDisp.setMerchantCity(dispdata[1].substring(111,124));
							visaDisp.setMerchantCountryCode(dispdata[1].substring(124,127));
							visaDisp.setMcc(dispdata[1].substring(127,131));
							visaDisp.setMerchantState(dispdata[1].substring(131,134));
							visaDisp.setMerchantZip(dispdata[1].substring(134,139));
							visaDisp.setReqPaymentService(dispdata[1].substring(139,140));
							visaDisp.setAuthCode(dispdata[1].substring(140,146));
							visaDisp.setPosEntryMode(dispdata[1].substring(146,148));
							visaDisp.setCentralProcDate(dispdata[1].substring(148,152));
							visaDisp.setCardAcceptorId(dispdata[1].substring(152,167));
							visaDisp.setReimburseAttr(dispdata[1].substring(167,168));

							  visaDisp.setNetworkIdCode(dispdata[2].substring(4,8));
							  visaDisp.setDispCondition(dispdata[2].substring(8,11));
							  visaDisp.setVrolFinId(dispdata[2].substring(11,22));
							  visaDisp.setVrolCaseNumber(dispdata[2].substring(22,32));
							  visaDisp.setVrolBundleCaseNumber(dispdata[2].substring(32,42));
							  visaDisp.setClientCaseNumber(dispdata[2].substring(42,62));
							  visaDisp.setMultClearingSeqNum(dispdata[2].substring(66,68));
							  visaDisp.setMultClearingSeqCount(dispdata[2].substring(68,70));
							  visaDisp.setProdId(dispdata[2].substring(70,72));
							  visaDisp.setSpendQualInd(dispdata[2].substring(72,73));
							  visaDisp.setDispFinReasonCode(dispdata[2].substring(73,75));
							  visaDisp.setSettlementFlag(dispdata[2].substring(75,76));
							  visaDisp.setUsageCode(dispdata[2].substring(76,77));
							  visaDisp.setTxnIdenfier(dispdata[2].substring(77,92));
							  visaDisp.setAcqBusinessId(dispdata[2].substring(92,100));
							  visaDisp.setOrgTxnAmount(dispdata[2].substring(100,112));
							  visaDisp.setOrgTxnCurrCode(dispdata[2].substring(112,115));
							  visaDisp.setSpecialCbInd(dispdata[2].substring(115,116));
							  visaDisp.setDestsourceSetlAmt(dispdata[2].substring(116,128));
							  visaDisp.setDestsourceSetlCurr(dispdata[2].substring(128,131));
							  visaDisp.setSourceSetlAmtSign(dispdata[2].substring(131,132));
							visaDispList.add(visaDisp);
						}
						
						visaDispRepo.save(visaDispList);
						bufferedReader.close();
						fileReader.close();
						
						
						  if(infile.delete()) {
						  System.out.println("File "+infile.getAbsolutePath()+" deleted successfully");
						  } else {
						  System.out.println("failed to delete the file "+infile.getAbsolutePath()); }
						 
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
				}
		    }
		}
	}
}
