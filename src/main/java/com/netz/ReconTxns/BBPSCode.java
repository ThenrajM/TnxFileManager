package com.netz.ReconTxns;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DecimalFormat;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.netz.ReconTxns.Model.BBPSWRK;
public class BBPSCode {
		public static void main(String[] args) 
		{
			startConvert();
		}
		
		public static String startConvert() 
		{
			
		    SessionFactory sessionFactory = new Configuration().configure("hibernate.bbps.xml").buildSessionFactory();
			Session session        = sessionFactory.openSession();
			Transaction txn        = session.beginTransaction();
					
			String infilename = "00007TM112026030900.csv";
			String datas        = "";
			DecimalFormat formatter     = new DecimalFormat("0000000000000.00");
			String[] rc         = null;
			String inpath = "/home/kumar/TestFolder/input";
			
			try 
			{
				File file                   = new File(inpath + "/" + infilename);
				FileReader fr               = new FileReader(file);
				BufferedReader fReadContent = new BufferedReader(fr);
				
				fReadContent.readLine();
				
				while ((datas = fReadContent.readLine()) != null) 
				{

					if(infilename.toUpperCase().contains("TM11"))
					{
						rc=datas.split(",", -1);                                          //split(",", -1)
					}				
					if(rc.length>1)
					{
					    BBPSWRK list = new  BBPSWRK();
						list.setOuid(rc[0].trim().isEmpty() ? "NA" : rc[0].trim());
						list.setMsgid(rc[1].trim().isEmpty() ? "NA" : rc[1].trim());
						list.setRefid(rc[2].trim().isEmpty() ? "NA" : rc[2].trim());
						list.setOrigrefid(rc[3].trim().isEmpty() ? "NA" : rc[3].trim());
						list.setMti(rc[4].trim().isEmpty() ? "NA" : rc[4].trim());
						list.setTxnreferenceid(rc[5].trim().isEmpty() ? "NA" : rc[5].trim());
						list.setTxntype(rc[6].trim().isEmpty() ? "NA" : rc[6].trim());
						list.setTxndate(rc[7].trim().isEmpty() ? "NA" : rc[7].trim().replaceAll("/", "-"));  
						list.setCustomerouid(rc[8].trim().isEmpty() ? "NA" : rc[8].trim());
						list.setBillerouid(rc[9].trim().isEmpty() ? "NA" : rc[9].trim());
						list.setResponsecode(rc[10].trim().isEmpty() ? "NA" : rc[10].trim());
						list.setTxncurrencycode(rc[11].trim().isEmpty() ? "NA" : rc[11].trim());
						//list.setTxnamount(formatter.format(rc[12].trim().isEmpty() ? "000000000000000" : rc[12].trim()));
						list.setTxnamount(rc[12].trim().isEmpty() ? "000000000000000" : formatter.format(Double.parseDouble(rc[12].trim())).replace(".", ""));
						list.setCustconfee(rc[13].trim().isEmpty() ? "NA" : rc[13].trim());
						list.setBillerfee(rc[14].trim().isEmpty() ? "0" : rc[14].trim());
						list.setBillerouswfee(rc[15].trim().isEmpty() ? "0" : rc[15].trim());
						list.setPenaltyfee(rc[16].trim().isEmpty() ? "0" : rc[16].trim());
						list.setClearingtimestamp(rc[17].trim().isEmpty() ? "NA" : rc[17].trim());
						list.setPaymentchannel(rc[18].trim().isEmpty() ? "NA" : rc[18].trim());
						list.setPaymentmode(rc[19].trim().isEmpty() ? "NA" : rc[19].trim());
						list.setBilleroucountmonth(rc[20].trim().isEmpty() ? "NA" : rc[20].trim());
						list.setBillerid(rc[21].trim().isEmpty() ? "NA" : rc[21].trim());
						list.setBillercategory(rc[22].trim().isEmpty() ? "NA" : rc[22].trim());
						list.setSplitpay(rc[23].trim().isEmpty() ? "NA" : rc[23].trim());
						list.setReversal(rc[24].trim().isEmpty() ? "NA" : rc[24].trim());
						list.setDecline(rc[25].trim().isEmpty() ? "NA" : rc[25].trim());
						list.setCasprocessed(rc[26].trim().isEmpty() ? "NA" : rc[26].trim());
						list.setSettlementcycleid(rc[27].trim().isEmpty() ? "NA" : rc[27].trim());
						list.setCustconfeecgst(rc[28].trim().isEmpty() ? "NA" : rc[28].trim());
						list.setCustconfeeigst(rc[29].trim().isEmpty() ? "NA" : rc[29].trim());
						list.setCustconfeesutgst(rc[30].trim().isEmpty() ? "NA" : rc[30].trim());
						list.setBillerfeecgst(rc[31].trim().isEmpty() ? "NA" : rc[31].trim());
						list.setBillerfeeigst(rc[32].trim().isEmpty() ? "NA" : rc[32].trim());
						list.setBillerfeesutgst(rc[33].trim().isEmpty() ? "NA" : rc[33].trim());
						list.setBillerouswfeecgst(rc[34].trim().isEmpty() ? "NA" : rc[34].trim());
						list.setBillerouswfeeigst(rc[35].trim().isEmpty() ? "NA" : rc[35].trim());
						list.setBillerouswfeesutgst(rc[36].trim().isEmpty() ? "NA" : rc[36].trim());
						list.setPenaltyfeecgst(rc[37].trim().isEmpty() ? "NA" : rc[37].trim());
						list.setPenaltyfeeigst(rc[38].trim().isEmpty() ? "NA" : rc[38].trim());
						list.setPenaltyfeesutgst(rc[39].trim().isEmpty() ? "NA" : rc[39].trim());
						list.setOffuspay(rc[40].trim().isEmpty() ? "NA" : rc[40].trim());
						list.setRemarks(rc[41].trim().isEmpty() ? "NA" : rc[41].trim());
						list.setCompliancecode(rc[42].trim().isEmpty() ? "NA" : rc[42].trim());
						list.setServfee(rc[43].trim().isEmpty() ? "NA" : rc[43].trim());
						list.setServfeedesc(rc[44].trim().isEmpty() ? "NA" : rc[44].trim());
						list.setServfeecgst(rc[45].trim().isEmpty() ? "NA" : rc[45].trim());
						list.setServfeeigst(rc[46].trim().isEmpty() ? "NA" : rc[46].trim());
						list.setServfeesutgst(rc[47].trim().isEmpty() ? "NA" : rc[47].trim());
						session.save(list);				

					}
				}
				
				txn.commit();
			    session.flush();
			    session.close();
			    sessionFactory.close();

			    fReadContent.close();
				fr.close();
				System.out.println("FILE CONVERTED SUCCESSFULLY");
				
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
			}
					
			String success =" FILE CONVERTED SUCCESSFULLY";
			return success;
			
		}
	}



