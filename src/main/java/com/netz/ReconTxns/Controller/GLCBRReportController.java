package com.netz.ReconTxns.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Consolidate.DayOfYear;
import com.netz.ReconTxns.Repository.GLCBRRepository;
import com.netz.ReconTxns.Repository.LastStanReportRepository;

@RestController
@RequestMapping("/GLCBR")
public class GLCBRReportController 
{
	@Autowired
	private GLCBRRepository glStatRepo;
	
	@Autowired
	private LastStanReportRepository lastStanRepo;
	
	@RequestMapping(value = "/insertTxnStat/{currDate}/{currRecDateNC}/{user}", method = RequestMethod.GET)
    public void insertTxnStat(@PathVariable String currDate, @PathVariable String currRecDateNC, @PathVariable String user) 
	{
		DayOfYear doy=new DayOfYear();
        List<Object> stanList = lastStanRepo.getFromStanToStanFORGLCBR(currDate);
        Object[] ete = null;
        for (int i = 0; i < stanList.size(); ++i) 
        {
            ete = (Object[]) stanList.get(i);
            String entityId = String.valueOf(ete[0]);
            String frmStan   = String.valueOf(ete[1]);
            System.out.println(frmStan);
            String zeros = "000000";
            if(frmStan.length()<=6) 
            {
                frmStan = zeros.substring(0, zeros.length() - frmStan.length()) + (Integer.parseInt(frmStan) + 1);
            }
          
            System.out.println(entityId + "," + frmStan);
            glStatRepo.insertTxnStat1(entityId, frmStan, currRecDateNC, doy.dateFirstWS(currRecDateNC), user, LocalDateTime.now().toString());
        }
        System.out.println("DONE");
    }

	@RequestMapping(value="/deleteTxnStat/{currRecDateNC}",method=RequestMethod.GET)
	public void deleteTxnStat(@PathVariable String currRecDateNC)
	{
		glStatRepo.deleteTxnStat(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat1/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat1(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat1(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat2/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat2(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat2(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat3/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat3(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat3(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat4/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat4(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat4(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat5/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat5(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat5(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat6/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat6(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat6(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat7/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat7(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat7(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat8/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat8(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat8(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat9/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat9(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat9(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat10/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat10(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat10(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat11/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat11(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat11(currRecDateNC);
	}
	
	@RequestMapping(value="/updateTxnStat12/{currRecDateNC}",method=RequestMethod.GET)
	public void updateTxnStat12(@PathVariable String currRecDateNC)
	{
		glStatRepo.updateTxnStat12(currRecDateNC);
	}
	
	
	@RequestMapping(value = "/updateTxnStat13/{currDate}/{currRecDateNC}/{user}", method = RequestMethod.GET)
    public void updateTxnStat13(@PathVariable String currDate, @PathVariable String currRecDateNC, @PathVariable String user) 
	{
        List<Object> stanList = lastStanRepo.getFromStanToStanFORGLCBR2(currDate);
        Object[] ete = null;
        for (int i = 0; i < stanList.size(); ++i) 
        {
            ete = (Object[]) stanList.get(i);
            String entityId = String.valueOf(ete[0]);
            
            String details[] =String.valueOf(ete[1]).split("\\|");
            
            String frmStan          = String.valueOf(details[0]);
            String eodPerformance   = String.valueOf(details[1]);
            
            String zeros = "000000";
            
            if(!eodPerformance.contains("No Loading"))
            {
            	if(frmStan.length()<=6) 
                {
                    frmStan = zeros.substring(0, zeros.length() - frmStan.length()) + (Integer.parseInt(frmStan) + 1);
                }
            }
            
            System.out.println(entityId+","+frmStan+","+eodPerformance);
            glStatRepo.updateTxnStat13(entityId, frmStan, currRecDateNC);
        }
        System.out.println("DONE");
    }
}
