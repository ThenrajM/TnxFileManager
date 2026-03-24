
package com.netz.ReconTxns.Consolidate;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import com.netz.ReconTxns.Model.MASTERIT;
import com.netz.ReconTxns.Repository.TMBMASTERCARDISSRepository;

public class MasterConsolidateIss 
{
    public void convert(String name, TMBMASTERCARDISSRepository visaRepo, String recDate, String con) throws Exception
     {
    	  System.out.println(con+"<<<<");
        File in = new File(con);
        ArrayList<String> names = new ArrayList<String>(Arrays.asList(in.list()));
        Collections.sort(names);
        if (names.size() == 0) 
        {
            System.out.println("No files available to Consolidate");
        } 
        else 
        {
            for (int i = 0; i < names.size(); ++i) 
            {
                String filename = names.get(i);
                if (!filename.toUpperCase().contains("DISPUTE")) 
                {
                    try 
                    {
                        DayOfYear doy = new DayOfYear();
                        File infile = new File(con + "/" + filename);
                        FileReader fileReader = new FileReader(infile);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        
                        File outfile = new File(con + "/Val_Master.txt");
                        FileWriter fileWriter = new FileWriter(outfile,true);
                        BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                        
                        int txnCount=0;
                        String readline = "";
                        ArrayList<MASTERIT> visaitlist = new ArrayList<MASTERIT>();
                        while ((readline = bufferedReader.readLine()) != null) 
                        {
                            String[] visaData = readline.split("\\|");
                            if (visaData[0].equals("mti,1240")) 
                            {
                            	txnCount++;
                                MASTERIT visait = new MASTERIT();
                                for (int z = 0; z < visaData.length; ++z) 
                                {
                                    String[] minorSplit = visaData[z].split(",");
                                    switch (minorSplit[0]) 
                                    {
                                    case "mti": 
                                    break;
                                    case "2": 
                                        visait.setCardNum(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                        break;
                                    case "3": 
                                   
                                        visait.setPcode(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                        break;
                                    
                                    case "4":
                                        visait.setAmount("00" + minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                        break;
                                    
                                    case "5": 
                                   
                                        visait.setSourceAmount("00" + minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "6": 
                                    
                                        visait.setDestinationAmount("00" + minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                       
                                    case "9": 
                                        
                                        visait.setSourceconvrate(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                       
                                    case "10": 
                                        
                                        visait.setDestconvrate(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "12": 
                                        
                                    	visait.setTxndate(doy.yearFirst("20" + minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", "").substring(0, 6)));
                                        visait.setTxntime(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", "").substring(6, 12));
                                       
                                        break;
                                    case "14": 
                                        visait.setCardexpdate(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "22": 
                                    
                                        visait.setPosentrymode(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "23": 
                                    	 visait.setCardseqnumber(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "24": 
                                    
                                        visait.setMsgType(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "25": 
                                    
                                        visait.setReasonCode(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "26": 
                                    
                                        visait.setMcc(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                       
                                    case "30": 
                                        visait.setSettlementAmount(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                       
                                    case "31": 
                                    
                                        visait.setArn(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "32": 
                                    
                                        visait.settSource(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "33": 
                                        visait.settDestination(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "37": 
                                        visait.setRrn(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "38": 
                                        visait.setAuthCode(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "40":
                                    
                                        visait.setUsageCode(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "41": 
                                    
                                        visait.setEntityId(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "42": 
                                    
                                    	visait.setMerchantName(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                    
                                       break;
                                    
                                    case "43":
                                        visait.setMerchantCity(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "48": 
                                    
                                        visait.setaOrD(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "49":
                                        visait.setSourceCurr(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    case "50":
                                        
                                        visait.setReconcurrcode(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                       
                                    case "51":
                                        visait.setDestinationCurr(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    case "55":
                                    	
                                    	break;                                        
                                    case "63": 
                                    
                                        visait.setTxnid(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                    
                                    case "71": 
                                    
                                       break;
                                    
                                    case "94": 
                                    
                                        visait.setInstid(minorSplit[1].trim().replaceAll("[^\\x00-\\x7F]", ""));
                                       break;
                                        
                                    }
                                }
                                
                                visait.setRecondate(recDate);
                                visait.setReceiveddate(recDate);
                                visait.setStan(visait.getAuthCode());
                                visait.setoReconStatus("0");
                                visait.setdReconStatus("0");
                                visait.setExtractedFrom(filename);
                                visait.setTxntype("P");
                                visait.setI_a("I");
                                visait.setOriginicid("M01");
                                visait.setDesticid("H01");
                                visait.setKeyId("NA");
                                visait.setDum1("NA");
                                visait.setDum2("NA");
                                visait.setDum3("NA");
                                visait.setDum4("NA");
                                visaitlist.add(visait);
                                
                            }
                        }
                        
                        String outline="TxnCount: "+txnCount+",   filename : "+filename;
                        
                        bufferedWriter.write(outline+"\r\n");
                        
                       visaRepo.save(visaitlist);
                        bufferedReader.close();
                        fileReader.close();
                        
                        bufferedWriter.flush();
                        fileWriter.flush();
                        bufferedWriter.close();
                        fileWriter.close();
                        
                        if (infile.delete())
                        {
                            System.out.println("File " + infile.getAbsolutePath() + " deleted successfully");
                        }else
                        {
                            System.out.println("failed to delete the file " + infile.getAbsolutePath());
                        }
                    }
                    catch (Exception e)
                   {
                        e.printStackTrace();
                    }
                }

            }
        }
    }
}

