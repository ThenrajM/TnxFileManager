package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.CBREJReport;

@Repository
public interface CBREJReportRepository extends CrudRepository<CBREJReport,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "delete from CBREJReport where DATE1=:txdate",
            nativeQuery=true
    )
    public void cbrejDelete(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "insert into CBREJReport " + 
			"(DATE1,cra,zone,craSno,location,atmid,typeOfVisit," + 
			"time,hopperNo,currencyCode,denomination,CBROpngBill," + 
			"CBROpngAmt,EJOpngBill,EJOpngAmt,CBRDispBill,CBRDispAmt," + 
			"EJDispBill,EJDispAmt,CBRPurgeBill,CBRPurgeAmt,EJPurgeBill," + 
			"EJPurgeAmt,CBROvrgBill,CBROvrgAmt,EJOvrgBill,EJOvrgAmt,CBRShtgBill," + 
			"CBRShtgAmt,EJShtgBill,EJShtgAmt,CBRBefrclosingBill,CBRBefrclosingAmt," + 
			"EJBefrclosingBill,EJBefrclosingAmt,CBRLoadBill,CBRLoadAmt,EJLoadBill," + 
			"EJLoadAmt,CBRClosingBill,CBRClosingAmt,EJClosingBill,EJClosingAmt,CBRPrvBill," + 
			"CBRPrvAmt,EJPrvBill,EJPrvAmt) " + 
			"SELECT a.DATE1,a.cra,a.zone,a.craSno,a.location,a.atmid,a.typeOfVisit," + 
			"a.time,a.hopperNo,a.currencyCode,a.denomination,a.opngBill as CBROpngBill,a.opngAmt as CBROpngAmt,b.opngBill as EJOpngBill,b.opngAmt as EJOpngAmt," + 
			"a.dispBill as CBRDispBill,a.dispAmt as CBRDispAmt,b.dispBill as EJDispBill,b.dispAmt as EJDispAmt," + 
			"a.purgeBill as CBRPurgeBill,a.purgeAmt as CBRPurgeAmt,b.purgeBill as EJPurgeBill,b.purgeAmt as EJPurgeAmt," + 
			"a.ovrgBill as CBROvrgBill,a.ovrgAmt as CBROvrgAmt,b.ovrgBill as EJOvrgBill,b.ovrgAmt as EJOvrgAmt," + 
			"a.shtgBill as CBRShtgBill,a.shtgAmt as CBRShtgAmt,b.shtgBill as EJShtgBill,b.shtgAmt as EJShtgAmt," + 
			"a.bclsBill as CBRBefrclosingBill,a.bclsAmt as CBRBefrclosingAmt,b.bclsBill as EJBefrclosingBill,b.bclsAmt as EJBefrclosingAmt," + 
			"a.loadBill as CBRLoadBill,a.loadAmt as CBRLoadAmt,b.loadBill as EJLoadBill,b.loadAmt as EJLoadAmt," + 
			"a.clsBill as CBRClosingBill,a.clsAmt as CBRClosingAmt,b.clsBill as EJClosingBill,b.clsAmt as EJClosingAmt," + 
			"a.prvBill as CBRPrvBill,a.prvAmt as CBRPrvAmt,b.prvBill as EJPrvBill,b.prvAmt as EJPrvAmt " + 
			"FROM CRACLStatus a,ATMCLStatus b where a.atmid=b.atmid and a.DATE1=b.DATE1 and a.denomination=b.denomination " + 
			"and a.DATE1=:txdate and b.DATE1=:txdate",
            nativeQuery=true
    )
    public void cbrejInsert(@Param("txdate") String txdate);
	
	@Query(value = "select * from CBREJReport",nativeQuery = true)
	public List<CBREJReport> getCBREJ();
	
	@Query(value = "select * from CBREJReport where DATE1=:fromdate",nativeQuery = true)
	public List<CBREJReport> getCBREJREPORT00(@Param("fromdate") String fromdate);
	
	@Query(value = "select * from CBREJReport where (concat(substr(DATE1,7,4),substr(DATE1,4,2),substr(DATE1,1,2)) between " 
			+ ":fromdate and :todate) ",nativeQuery = true)
	public List<CBREJReport> getCBREJREPORT01(@Param("fromdate") String fromdate,@Param("todate") String todate);
	
	@Query(value = "select * from CBREJReport where DATE1=:fromdate and atmid=:termid",nativeQuery = true)
	public List<CBREJReport> getCBREJREPORT10(@Param("fromdate") String fromdate,@Param("termid") String termid);
	
	@Query(value = "select * from CBREJReport where (concat(substr(DATE1,7,4),substr(DATE1,4,2),substr(DATE1,1,2)) between "
			+ ":fromdate and :todate) and atmid=:termid",nativeQuery = true)
	public List<CBREJReport> getCBREJREPORT11(@Param("fromdate") String fromdate,@Param("todate") String todate,
			@Param("termid") String termid);

}
