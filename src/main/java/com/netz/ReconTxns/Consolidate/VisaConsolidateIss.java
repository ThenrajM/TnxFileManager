package com.netz.ReconTxns.Consolidate;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Repository.VISAITRepository;

public class VisaConsolidateIss 
{
	public void convert(String name,VISAITRepository visaRepo,String recDate,String fileDate,String con,String curYear) throws Exception
	{
		List<String> revList=new ArrayList<String>();
		revList.add("025");
		revList.add("026");
		revList.add("027");
		revList.add("035");
		revList.add("036");
		revList.add("037");
		DecimalFormat formatter     = new DecimalFormat("0000000000000.00");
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
				if(!filename.toUpperCase().contains("DISPUTE")&&!filename.toUpperCase().contains("ICFEE")
						&&!filename.toUpperCase().contains("VISASETTLEMENT"))
				{
					try
					{
						DayOfYear doy=new DayOfYear();
						//List<VisaIssFile> issFileList=visaIssFileRepo.getSMSIss(fileDate);
						
						File infile=new File(con+"/"+filename);
						FileReader fileReader=new FileReader(infile);
						BufferedReader bufferedReader=new BufferedReader(fileReader);
						
						String readline="";
						String visaData[];
						
						List<VISAIT> visaitlist=new ArrayList<VISAIT>();

						int sno=1;
						int txnNum=0;
						int defaultCount=0;
						System.out.println(defaultCount);
						//String recNum="2";
						//int tcTcr=0;
						List<String> visaIssData=new ArrayList<String>();
						
						
						while((readline=bufferedReader.readLine())!= null)
						{
							visaData=readline.split("\\|");
							
							//System.out.println(readline);
							if(Integer.parseInt(visaData[7])==sno)
							{
								visaIssData.add(readline);
								sno=Integer.parseInt(visaData[7]);
							}
							else
							{
								//System.out.println(visaIssData.size());
								VISAIT visait=new VISAIT();
								for(int k=0;k<visaIssData.size();k++)
								{
									String[] vis=visaIssData.get(k).split("\\|");

									//System.out.println(vis[0]+vis[3]);
									String columnName=vis[3];
									String tc=vis[1].substring(0,2);
									
									switch(columnName)
									{
										case "AccountNumber":
											//System.out.println(vis[4]);
											visait.setCardNum(vis[4].trim());
											visait.setExtractedFrom(vis[0]);
											visait.setCorrection(vis[6]+vis[5]+vis[1]);
											break;
										case "MerchantCategoryCode":
											visait.setMcc(vis[4].trim());
											break;
										case "PurchaseDateMMDD":
											visait.setTxndate(doy.yearFirst(curYear+vis[4].trim()));
											visait.setOriginalPurchaseDate(vis[4].trim());
											break;
										case "DestinationAmount": 
											//visait.setDestinationAmount(String.format("%015d",vis[4].trim()));
											visait.setDestinationAmount(formatter.format(Double.parseDouble(vis[4].trim())*0.01).replaceAll("\\.",""));
											break;
										case "DestinationCurrencyCode":
											visait.setDefaultcurr(vis[4].trim());
											visait.setDestinationCurr(vis[4].trim());
											break;
										case "SourceAmount": 
											//visait.setAmount(String.format("%015d",vis[4].trim()));
											//visait.setSourceAmount(String.format("%015d",vis[4].trim()));
											visait.setAmount(formatter.format(Double.parseDouble(vis[4].trim())*0.01).replaceAll("\\.",""));
											visait.setSourceAmount(formatter.format(Double.parseDouble(vis[4].trim())*0.01).replaceAll("\\.",""));
											break;
										case "SourceCurrencyCode":
											visait.setSourceCurr(vis[4].trim());
											break;
										case "UsageCode":
											visait.setUsageCode(vis[4].trim());
											break;
										case "ReasonCode":
											visait.setReasonCode(vis[4].trim());
											break;
										case "AuthorizationCode":
											visait.setAuthCode(vis[4].trim());
											
											if(revList.contains(tc))
											{
												visait.setStan("4"+vis[4].trim());
											}
											else
											{
												visait.setStan("2"+vis[4].trim());
											}
											
											break;
										case "SpecialChargebackIndicator":
											visait.setSpecialChargebackInd(vis[4].trim());
											break;
										case "TerminalID":
											//visait.setEntityId(vis[4].trim());
											if(vis[4].trim().length()<8)
											{
												String zeros="00000000";
												visait.setEntityId(zeros.substring(0,8-vis[4].trim().length())+vis[4].trim());
											}
											else
											{
												visait.setEntityId(vis[4].trim());
											}
											break;
										case "AcquirerReferenceNumber":
											visait.setArn(vis[4].trim());
											visait.setRrn(vis[4].trim().substring(7,11)+vis[4].trim().substring(14,22));
											break;
										case "TransactionIdentifier":
											visait.setTxnid(vis[4].trim());
											break;
										case "TimeofPurchase":
											visait.setTxntime(vis[4].trim());
											break;
										case "MerchantName":
											visait.setMerchantName(vis[4].trim());
											break;
										case "MerchantCity":
											visait.setMerchantCity(vis[4].trim());
											break;
										case "MerchantCountryCode":
											visait.setMerchantCountryCode(vis[4].trim());
											break;
										case "MerchantZIPCode":
											visait.setMerchantZipCode(vis[4].trim());
											break;
										case "MerchantStateProvinceCode":
											visait.setMerchantState(vis[4].trim());
											break;
										case "SettlementFlag":
											visait.setSettlementFlag(vis[4].trim());
											break;
										case "POSTerminalCapability":
											visait.setPostermcap(vis[4].trim());
											break;
										case "POSEntryMode":
											visait.setPosentrymode(vis[4].trim());
											break;
										case "CentralProcessingDateYDDD":
											visait.setCentralProcDate(vis[4].trim());
											break;
										case "ReimbursementAttribute":
											visait.setReimbursementAttr(vis[4].trim());
											break;
										case "SpecialConditionIndicators":
											visait.setSpecialCondInd(vis[4].trim());
											break;
										default:
											defaultCount++;
											//System.out.println("DefaultCount="+defaultCount);
									}	
								}	
								visait.setRecondate(recDate);
								visait.setReceiveddate(fileDate);
								
								
								if(visait.getMcc().equals("6011"))
								{
									visait.setTxntype("W");
								}
								else
								{
									visait.setTxntype("P");
								}
								visait.setoReconStatus("0");
                                visait.setdReconStatus("0");
                                visait.setDum4("NA");
								visait.setI_a("I");
								visait.setOriginicid("V01");
								visait.setDesticid("H01");
								///////////////////
								String num = "0000000";
								String strSno = Integer.toString(txnNum);
								
								visait.setKeyId( visait.getTxndate() + "01" + num.substring(0, 8 - strSno.trim().length()) + strSno
										+ "I");
								
								if(visait.getExtractedFrom().trim().contains("ISSCCCTF"))
								{
									visait.setOriginalTxnType("CC");
								}
								
								visaitlist.add(visait);
								
								
								//////////////////////////////////
								////ADDING NEXT VALUE
								visaIssData.removeAll(visaIssData);
								//System.out.println(visaIssData.size());
								sno=Integer.parseInt(visaData[7]);
								
								visaData=readline.split("\\|");
								visaIssData.add(readline);
									
								}
								
							}
						
						if(visaIssData.size()>0)
						{
							VISAIT visait=new VISAIT();
							for(int k=0;k<visaIssData.size();k++)
							{
								String[] vis=visaIssData.get(k).split("\\|");

								//System.out.println(vis[0]+vis[3]);
								String columnName=vis[3];
								String tc=vis[1].substring(0,2);
								
								switch(columnName)
								{
									case "AccountNumber":
										//System.out.println(vis[4]);
										visait.setCardNum(vis[4].trim());
										visait.setExtractedFrom(vis[0]);
										visait.setCorrection(vis[6]+vis[5]+vis[1]);
										break;
									case "MerchantCategoryCode":
										visait.setMcc(vis[4].trim());
										break;
									case "PurchaseDateMMDD":
										visait.setTxndate(doy.yearFirst(curYear+vis[4].trim()));
										visait.setOriginalPurchaseDate(vis[4].trim());
										break;
									case "DestinationAmount": 
										visait.setDestinationAmount(formatter.format(Double.parseDouble(vis[4].trim())*0.01).replaceAll("\\.",""));
										break;
									case "DestinationCurrencyCode":
										visait.setDefaultcurr(vis[4].trim());
										visait.setDestinationCurr(vis[4].trim());
										break;
									case "SourceAmount": 
										visait.setAmount(formatter.format(Double.parseDouble(vis[4].trim())*0.01).replaceAll("\\.",""));
										visait.setSourceAmount(formatter.format(Double.parseDouble(vis[4].trim())*0.01).replaceAll("\\.",""));
										break;
									case "SourceCurrencyCode":
										visait.setSourceCurr(vis[4].trim());
										break;
									case "UsageCode":
										visait.setUsageCode(vis[4].trim());
										break;
									case "ReasonCode":
										visait.setReasonCode(vis[4].trim());
										break;
									case "AuthorizationCode":
										visait.setAuthCode(vis[4].trim());
										if(revList.contains(tc))
										{
											visait.setStan("4"+vis[4].trim());
										}
										else
										{
											visait.setStan("2"+vis[4].trim());
										}
										break;
									case "SpecialChargebackIndicator":
										visait.setSpecialChargebackInd(vis[4].trim());
										break;
									case "TerminalID":
										//visait.setEntityId(vis[4].trim());
										if(vis[4].trim().length()<8)
										{
											String zeros="00000000";
											visait.setEntityId(zeros.substring(0,8-vis[4].trim().length())+vis[4].trim());
										}
										else
										{
											visait.setEntityId(vis[4].trim());
										}
										break;
									case "AcquirerReferenceNumber":
										visait.setArn(vis[4].trim());
										visait.setRrn(vis[4].trim().substring(7,11)+vis[4].trim().substring(14,22));
										break;
									case "TransactionIdentifier":
										visait.setTxnid(vis[4].trim());
										break;
									case "TimeofPurchase":
										visait.setTxntime(vis[4].trim());
										break;
									case "MerchantName":
										visait.setMerchantName(vis[4].trim());
										break;
									case "MerchantCity":
										visait.setMerchantCity(vis[4].trim());
										break;
									case "MerchantCountryCode":
										visait.setMerchantCountryCode(vis[4].trim());
										break;
									case "MerchantZIPCode":
										visait.setMerchantZipCode(vis[4].trim());
										break;
									case "MerchantStateProvinceCode":
										visait.setMerchantState(vis[4].trim());
										break;
									case "SettlementFlag":
										visait.setSettlementFlag(vis[4].trim());
										break;
									case "POSTerminalCapability":
										visait.setPostermcap(vis[4].trim());
										break;
									case "POSEntryMode":
										visait.setPosentrymode(vis[4].trim());
										break;
									case "CentralProcessingDateYDDD":
										visait.setCentralProcDate(vis[4].trim());
										break;
									case "ReimbursementAttribute":
										visait.setReimbursementAttr(vis[4].trim());
										break;
									case "SpecialConditionIndicators":
										visait.setSpecialCondInd(vis[4].trim());
										break;
									default:
										defaultCount++;
										//System.out.println("DefaultCount="+defaultCount);
								}			
							}	
							
							visait.setRecondate(recDate);
							visait.setReceiveddate(fileDate);
							//visait.setExtractedFrom("VisaIssFile_Table");
							if(visait.getMcc().equals("6011"))
							{
								visait.setTxntype("W");
							}
							else
							{
								visait.setTxntype("P");
							}
							visait.setoReconStatus("0");
                            visait.setdReconStatus("0");
                            visait.setDum4("NA");
							visait.setI_a("I");
							visait.setOriginicid("V01");
							visait.setDesticid("H01");
							/////
							String num = "0000000";
							String strSno = Integer.toString(txnNum);
							
							visait.setKeyId( visait.getTxndate() + "01" + num.substring(0, 8 - strSno.trim().length()) + strSno
									+ "I");
							
							if(visait.getExtractedFrom().trim().contains("ISSCCCTF"))
							{
								visait.setOriginalTxnType("CC");
							}
							
							visaitlist.add(visait);	
								
						}
										
						visaRepo.save(visaitlist);
						bufferedReader.close();
						fileReader.close();
						
						if(infile.delete())
						{
							System.out.println("File "+infile.getAbsolutePath()+" deleted successfully");
						}
						else
						{
							System.out.println("failed to delete the file "+infile.getAbsolutePath());
						}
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
