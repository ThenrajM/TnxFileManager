package com.Pojo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import com.netz.ReconTxns.Model.JournalEntries;
 
public class JaxbMain
{
    public String xmlConvert(List<JournalEntries> jList) throws Exception
    {    	
    	XmlWriter xml=new XmlWriter();
        
        TALLYMESSAGE tallyMessage = new TALLYMESSAGE();
        tallyMessage.setVOUCHER(xml.getVoucher(jList));
        
        DATA data=new DATA();
        data.setTALLYMESSAGE(tallyMessage);
        
        
        STATICVARIABLES staticVariables=new STATICVARIABLES();
        staticVariables.setIMPORTDUPS("@@DUPCOMBINE");
        
        DESC desc=new DESC();
        desc.setSTATICVARIABLES(staticVariables);
        
        BODY body=new BODY();
        body.setDATA(data);
        body.setDESC(desc);
        
        HEADER header=new HEADER();
        header.setVERSION("1");
        header.setTALLYREQUEST("Import");
        header.setTYPE("Data");
        header.setID("Vouchers");
        
        ENVELOPE envelope=new ENVELOPE();
        envelope.setHEADER(header);
        envelope.setBODY(body);
        
        jaxbObjectToXML(envelope);
		return "CONVERTED";
    }
 
    private static void jaxbObjectToXML(ENVELOPE envelope) throws IOException
    {
        try
        {
            File file=new File("/home/kumar/OUTPUT/HOST/VoucherCreation.xml");
            FileWriter fileOutput=new FileWriter(file);
        	
            JAXBContext jaxbContext = JAXBContext.newInstance(ENVELOPE.class);
            
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
 
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            jaxbMarshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

            StringWriter sw = new StringWriter();
             
            jaxbMarshaller.marshal(envelope, sw);
             
            String xmlContent = sw.toString();
            
            fileOutput.write(xmlContent);

            System.out.println("DONE");
            fileOutput.flush();
            fileOutput.close();
     
        } 
        catch (JAXBException e) 
        {
            e.printStackTrace();
        }
    }
}
