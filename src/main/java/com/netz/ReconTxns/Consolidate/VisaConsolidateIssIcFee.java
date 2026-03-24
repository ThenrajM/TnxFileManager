package com.netz.ReconTxns.Consolidate;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.netz.ReconTxns.Model.VISAITICFEE;
import com.netz.ReconTxns.Model.VisaAllDisputes;
import com.netz.ReconTxns.Repository.VISAITICFEERepository;

public class VisaConsolidateIssIcFee 
{
	public void convert(String name,VISAITICFEERepository visaicfeeRepo,String recDate,String fileDate,String con,String curYear) throws Exception
	{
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
				if(filename.toUpperCase().contains("ICFEE"))
				{
					try
					{						
						File infile=new File(con+"/"+filename);
						FileReader fileReader=new FileReader(infile);
						BufferedReader bufferedReader=new BufferedReader(fileReader);
						
						String readline="";
						String visaData[];
						
						List<VISAITICFEE> visaicfeeList=new ArrayList<VISAITICFEE>();
						
						while((readline=bufferedReader.readLine())!= null)
						{
							visaData=readline.split("\\|");
							if(visaData.length>0)
							{
								VISAITICFEE visaicfee=new VISAITICFEE();
								visaicfee.setIcfeeamount(visaData[1].trim());
								visaicfee.setBywhom(name);
								visaicfee.setArn(visaData[3].trim());
								visaicfee.setOriginalicfeeamount(visaData[4].trim());
								visaicfee.setReceiveddate(recDate);
								visaicfee.setTctrc(visaData[6].trim());
								visaicfee.setCord(visaData[7].trim());
								visaicfeeList.add(visaicfee);
							}							
						}
						
						visaicfeeRepo.save(visaicfeeList);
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
