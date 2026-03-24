package com.netz.ReconTxns.Consolidate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Model.VisaSMSData;
import com.netz.ReconTxns.Repository.VISAITRepository;
import com.netz.ReconTxns.Repository.VisaSMSDataRepository;

public class VisaConsolidateAcq 
{
	public void convert(String name,VisaSMSDataRepository visaSMSRepo,VISAITRepository visaRepo,String recDate,String fileDate) throws Exception
	{
		
		Map<String,Integer> visaAmtFields=new HashMap<String,Integer>();
		visaAmtFields.put("{",0);
		visaAmtFields.put("A",1);
		visaAmtFields.put("B",2);
		visaAmtFields.put("C",3);
		visaAmtFields.put("D",4);
		visaAmtFields.put("E",5);
		visaAmtFields.put("F",6);
		visaAmtFields.put("G",7);
		visaAmtFields.put("H",8);
		visaAmtFields.put("I",9);
		
		visaAmtFields.put("}",10);
		visaAmtFields.put("J",11);
		visaAmtFields.put("K",12);
		visaAmtFields.put("L",13);
		visaAmtFields.put("M",14);
		visaAmtFields.put("N",15);
		visaAmtFields.put("O",16);
		visaAmtFields.put("P",17);
		visaAmtFields.put("Q",18);
		visaAmtFields.put("R",19);
		
		
		try
		{
			DayOfYear doy=new DayOfYear();
			List<VisaSMSData> rawDataList=visaSMSRepo.getSMSData(fileDate);
			List<VisaSMSData> visaList=new ArrayList<VisaSMSData>();
			List<VISAIT> visaitlist=new ArrayList<VISAIT>();
			String txnRecord="";
			String pCode="";
			int sno=0;
			for(int i=0;i<rawDataList.size();i++)
			{
				VisaSMSData visaData=rawDataList.get(i);
				
				if(visaData.getColumnValue().equals("V22200"))
				{
					txnRecord=visaData.getTxnNum().trim();
					
					if(Integer.parseInt(txnRecord)>1)
					{
						VISAIT visait=new VISAIT();
						sno++;
						for(int k=0;k<visaList.size();k++)
						{
							VisaSMSData vis=visaList.get(k);

							if(vis.getColumnName().equals("IssuerAcquirerIndicator") & vis.getRecordSubType().equals("200"))
							{
								visait.setI_a(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("RetrievalReferenceNumber") & vis.getRecordSubType().equals("200"))
							{
								visait.setRrn(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("TraceNumber") & vis.getRecordSubType().equals("200"))
							{
								visait.setStan(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("ResponseCode") & vis.getRecordSubType().equals("200"))
							{
								visait.setOriginalRespCode(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("ProcessingCode") & vis.getRecordSubType().equals("200"))
							{
								pCode=vis.getColumnValue().trim();
								visait.setPcode(pCode);
							}
							else if(vis.getColumnName().equals("CardNumber") & vis.getRecordSubType().equals("200"))
							{
								visait.setCardNum(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("TransactionAmount") & vis.getRecordSubType().equals("200"))
							{
								int amtValue=Integer.parseInt(vis.getColumnValue().substring(0,vis.getColumnValue().length()-1));
								String amtCharacter=vis.getColumnValue().substring(vis.getColumnValue().length()-1,vis.getColumnValue().length());
								
								if(visaAmtFields.get(amtCharacter)>9)
								{
									amtValue=amtValue+(visaAmtFields.get(amtCharacter)-10);
									visait.setaOrD("D");
								}
								else
								{
									amtValue=amtValue+visaAmtFields.get(amtCharacter);
									visait.setaOrD("C");
								}
								
								visait.setAmount(String.format("%015d",amtValue));
							}
							else if(vis.getColumnName().equals("CurrencyCodeTransactionAmount") & vis.getRecordSubType().equals("200"))
							{
								visait.setDefaultcurr(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("LocalTransactionDate") & vis.getRecordSubType().equals("210"))
							{
								visait.setTxndate(doy.yearFirst("2021"+vis.getColumnValue().trim()));
							}
							else if(vis.getColumnName().equals("LocalTransactionTime") & vis.getRecordSubType().equals("210"))
							{
								visait.setTxntime(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("CardAcceptorTerminalID") & vis.getRecordSubType().equals("220"))
							{
								visait.setEntityId(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("SettlementCurrencyCode") & vis.getRecordSubType().equals("260"))
							{
								visait.setSettlementCurrCode(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("RequestMessageType") & vis.getRecordSubType().equals("200"))
							{
								visait.setMsgType(vis.getColumnValue().trim());
							}
							else if(vis.getColumnName().equals("SettlementDate") & vis.getRecordSubType().equals("200"))
							{
								String clDate=vis.getColumnValue().trim();
								visait.setClaimDate(doy.dateFirst(clDate.substring(2,4)+clDate.substring(0,2)+"20"+clDate.substring(4,6)));
							}
							else if(vis.getColumnName().equals("SettlementAmount") & vis.getRecordSubType().equals("260"))
							{
								visait.setSettlementAmount(vis.getColumnValue().trim());
							}
							
							visait.setRecondate(recDate);
							visait.setReceiveddate(fileDate);
							visait.setExtractedFrom("VisaSMSData_Table");
							if(!pCode.equals(""))
							{
								switch(pCode)
								{
									case "000000":
										visait.setTxntype("P");
										break;
									case "001000":
										visait.setTxntype("P");
										break;
									case "002000":
										visait.setTxntype("P");
										break;
									case "003000":
										visait.setTxntype("P");
										break;
									case "004000":
										visait.setTxntype("P");
										break;
									case "010000":
										visait.setTxntype("W");
										break;
									case "010001":
										visait.setTxntype("W");
										break;
									case "011000":
										visait.setTxntype("W");
										break;
									case "012000":
										visait.setTxntype("W");
										break;
									case "013000":
										visait.setTxntype("W");
										break;
									case "090000":
										visait.setTxntype("P");
										break;
									case "091000":
										visait.setTxntype("P");
										break;
									case "200000":
										visait.setTxntype("D");
										break;
									case "210004":
										visait.setTxntype("D");
										break;
									case "210005":
										visait.setTxntype("D");
										break;
									case "260000":
										visait.setTxntype("F");
										break;
									case "410070":
										visait.setTxntype("F");
										break;
									case "490001":
										visait.setTxntype("F");
										break;
									case "490004":
										visait.setTxntype("F");
										break;
									case "830000":
										visait.setTxntype("F");
										break;
									default:
										visait.setTxntype("NA");
										
									}
							}
						}
						
						if(visait.getEntityId().contains("KBN"))
						{
							visait.setOriginicid("A02");
							visait.setDesticid("V01");
						}
						else if(visait.getEntityId().contains("KBL"))
						{
							visait.setOriginicid("A01");
							visait.setDesticid("V01");
						}
						
						if(visait.getMsgType().equals("0200"))
						{
							visait.setStan("2"+visait.getStan());
						}
						else if(visait.getMsgType().equals("0420"))
						{
							visait.setStan("4"+visait.getStan());
						}
						
						visait.setTxnid(visait.getEntityId()+visait.getTxndate()+visait.getTxntime().substring(0,2)+
								        visait.getStan() + visait.getOriginicid() +visait.getDesticid());
						
						String num = "0000000";
						String strSno = Integer.toString(sno);
						
						visait.setKeyId( visait.getTxndate() + "01" + num.substring(0, 8 - strSno.trim().length()) + strSno
								+ "A");
						
						if(visait.getTxntype().equals("W"))
						{
							visaitlist.add(visait);
							//System.out.println("LIST SIZE:"+visaitlist.size());
							pCode="";
						}
						
					}
				}
				else if(visaData.getColumnValue().equals("V22900"))
				{
					VISAIT visait=new VISAIT();
					sno++;
					for(int k=0;k<visaList.size();k++)
					{
						VisaSMSData vis=visaList.get(k);

						if(vis.getColumnName().equals("IssuerAcquirerIndicator") & vis.getRecordSubType().equals("200"))
						{
							visait.setI_a(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("RetrievalReferenceNumber") & vis.getRecordSubType().equals("200"))
						{
							visait.setRrn(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("TraceNumber") & vis.getRecordSubType().equals("200"))
						{
							visait.setStan(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("ResponseCode") & vis.getRecordSubType().equals("200"))
						{
							visait.setOriginalRespCode(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("ProcessingCode") & vis.getRecordSubType().equals("200"))
						{
							pCode=vis.getColumnValue().trim();
							visait.setPcode(pCode);
						}
						else if(vis.getColumnName().equals("CardNumber") & vis.getRecordSubType().equals("200"))
						{
							visait.setCardNum(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("TransactionAmount") & vis.getRecordSubType().equals("200"))
						{
							int amtValue=Integer.parseInt(vis.getColumnValue().substring(0,vis.getColumnValue().length()-1));
							String amtCharacter=vis.getColumnValue().substring(vis.getColumnValue().length()-1,vis.getColumnValue().length());
							
							if(visaAmtFields.get(amtCharacter)>9)
							{
								amtValue=amtValue+(visaAmtFields.get(amtCharacter)-10);
								visait.setaOrD("D");
							}
							else
							{
								amtValue=amtValue+visaAmtFields.get(amtCharacter);
								visait.setaOrD("C");
							}
							
							visait.setAmount(String.format("%015d",amtValue));
						}
						else if(vis.getColumnName().equals("CurrencyCodeTransactionAmount") & vis.getRecordSubType().equals("200"))
						{
							visait.setDefaultcurr(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("LocalTransactionDate") & vis.getRecordSubType().equals("210"))
						{
							visait.setTxndate(doy.yearFirst("2021"+vis.getColumnValue().trim()));
						}
						else if(vis.getColumnName().equals("LocalTransactionTime") & vis.getRecordSubType().equals("210"))
						{
							visait.setTxntime(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("CardAcceptorTerminalID") & vis.getRecordSubType().equals("220"))
						{
							visait.setEntityId(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("SettlementCurrencyCode") & vis.getRecordSubType().equals("260"))
						{
							visait.setSettlementCurrCode(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("RequestMessageType") & vis.getRecordSubType().equals("200"))
						{
							visait.setMsgType(vis.getColumnValue().trim());
						}
						else if(vis.getColumnName().equals("SettlementDate") & vis.getRecordSubType().equals("200"))
						{
							String clDate=vis.getColumnValue().trim();
							visait.setClaimDate(doy.dateFirst(clDate.substring(2,4)+clDate.substring(0,2)+"20"+clDate.substring(4,6)));
						}
						else if(vis.getColumnName().equals("SettlementAmount") & vis.getRecordSubType().equals("260"))
						{
							visait.setSettlementAmount(vis.getColumnValue().trim());
						}
						
						visait.setRecondate(recDate);
						visait.setReceiveddate(fileDate);
						visait.setExtractedFrom("VisaSMSData_Table");
						if(!pCode.equals(""))
						{
							switch(pCode)
							{
								case "000000":
									visait.setTxntype("P");
									break;
								case "001000":
									visait.setTxntype("P");
									break;
								case "002000":
									visait.setTxntype("P");
									break;
								case "003000":
									visait.setTxntype("P");
									break;
								case "004000":
									visait.setTxntype("P");
									break;
								case "010000":
									visait.setTxntype("W");
									break;
								case "010001":
									visait.setTxntype("W");
									break;
								case "011000":
									visait.setTxntype("W");
									break;
								case "012000":
									visait.setTxntype("W");
									break;
								case "013000":
									visait.setTxntype("W");
									break;
								case "090000":
									visait.setTxntype("P");
									break;
								case "091000":
									visait.setTxntype("P");
									break;
								case "200000":
									visait.setTxntype("D");
									break;
								case "210004":
									visait.setTxntype("D");
									break;
								case "210005":
									visait.setTxntype("D");
									break;
								case "260000":
									visait.setTxntype("F");
									break;
								case "410070":
									visait.setTxntype("F");
									break;
								case "490001":
									visait.setTxntype("F");
									break;
								case "490004":
									visait.setTxntype("F");
									break;
								case "830000":
									visait.setTxntype("F");
									break;
								default:
									visait.setTxntype("NA");
									
								}
						}
					}
					
					if(visait.getEntityId().contains("KBN"))
					{
						visait.setOriginicid("A02");
						visait.setDesticid("V01");
					}
					else if(visait.getEntityId().contains("KBL"))
					{
						visait.setOriginicid("A01");
						visait.setDesticid("V01");
					}

					if(visait.getMsgType().equals("0200"))
					{
						visait.setStan("2"+visait.getStan());
					}
					else if(visait.getMsgType().equals("0420"))
					{
						visait.setStan("4"+visait.getStan());
					}
					
					visait.setTxnid(visait.getEntityId()+visait.getTxndate()+visait.getTxntime().substring(0,2)+
							        visait.getStan() + visait.getOriginicid() +visait.getDesticid());
					
					String num = "0000000";
					String strSno = Integer.toString(sno);
					
					visait.setKeyId( visait.getTxndate() + "01" + num.substring(0, 8 - strSno.trim().length()) + strSno
							+ "A");
					
					if(visait.getTxntype().equals("W"))
					{
						visaitlist.add(visait);
						//System.out.println("LIST SIZE:"+visaitlist.size());
						pCode="";
					}
				}
				
				if(visaData.getTxnNum().equals(txnRecord))
				{
					visaList.add(visaData);
				}
 			}
			System.out.println("VISA CONSOLIDATED");
			visaRepo.save(visaitlist);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
}
