package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.HostIT;
import com.netz.ReconTxns.Model.RUPAYIT;
import com.netz.ReconTxns.Model.RupayPresentmentTable;
import com.netz.ReconTxns.Model.SwitchIT;


public interface TMBTransactionSearchRupayRepository extends CrudRepository<RUPAYIT, String> 
{	
	
 //RUPAYIT
    @Query(value="select * from Rupayit where txndate=:txndate and substr(rrn,2,12)=:keyval ", nativeQuery=true)
	    public List<RUPAYIT> getTxnSearchRupayIt(@Param("txndate") String txndate,@Param("keyval") String keyval);
		 
 //HOSTIT    
    
	@Query(value="select amount*0.01,originaltxntype,cbstranid,debitacc,dum2 from hostit where keyid=:keyval and  originicid='RP1'", nativeQuery=true)
    public List<Object[]> getTxnSearchhostIt(@Param("keyval") String keyval);
       
 //SWITCHIT  
    
	@Query(value="select amount*0.01,fee from switchit where keyid=:keyval and  originicid='RP1'", nativeQuery=true)
    public List<Object[]> getTxnSearchswitchIt(@Param("keyval") String keyval);
    
 //RupayPresentment table  
    
  	@Query(value="select substr(ARN,1,23),dum3*0.01,dum2*0.01 from rupaypresentmenttable where rrn=:keyval ", nativeQuery=true)
    public List<Object[]> getTxnSearchRprstIt(@Param("keyval") String keyval);
    
 //RupayAlldisputes table  
    
  	@Query(value="select functioncodeanddescr,disputeamount from Rupayalldisputes where RRN=:keyval order by txndate ", nativeQuery=true)
    public List<Object[]> getTxnSearchRalldispIt(@Param("keyval") String keyval);
    
//RupayIT
    
    //rrn
	@Query(value="select * from Rupayit where txndate=:txndate and substr(rrn,8,6)=:keyval ", nativeQuery=true)
    public List<RUPAYIT> getTxnSearchRupayIt1(@Param("txndate") String txndate,@Param("keyval") String keyval);


// RupayPresentment table

	@Query(value = "select substr(ARN,1,23),dum3*0.01,dum2*0.01 from rupaypresentmenttable where substr(rrn,8,6)=:keyval ", nativeQuery = true)
	public List<Object[]> getTxnSearchRprstIt1(@Param("keyval") String keyval);

// RupayAlldisputes table

	@Query(value = "select functioncodeanddescr,disputeamount from Rupayalldisputes where substr(rrn,8,6)=:keyval order by txndate ", nativeQuery = true)
	public List<Object[]> getTxnSearchRalldispIt1(@Param("keyval") String keyval);

	
	//*************** New ONE******************
	
	// Based On Rupay Presentment Table
	@Query(value="select rrn,terminalid,dum6,dum4 from rupaypresentmenttable where txndateupdate=:txndate and substr(arn,1,23)=:keyval ", nativeQuery=true)
    public List<Object[]> getTxnsRPARN(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
    @Query(value="select * from Rupayit where txndate=:txndate and substr(rrn,2,12)=:keyval ", nativeQuery=true)
    public List<RUPAYIT> getRupayTxns(@Param("txndate") String txndate,@Param("keyval") String keyval);
	
    @Query(value="select functioncodeanddescr,disputeamount from Rupayalldisputes where rrn=:keyval and txndate2=:txndate order by filedate ", nativeQuery=true)
    public List<Object[]> getTxnsRPDisp(@Param("txndate") String txndate,@Param("keyval") String keyval);
	
    @Query(value="select amount*0.01,originaltxntype,cbstranid,debitacc,dum2 from hostit where keyid=:keyval and  originicid='RP1' and txndate=:txndate", nativeQuery=true)
    public List<Object[]> getTxnsGLObj(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
    @Query(value="select amount*0.01,originaltxntype,cbstranid,debitacc,dum2 from hostit where stan=:keyval and entityid=:EntityId and  originicid='RP1' and txndate=:txndate", nativeQuery=true)
    public List<Object[]> getTxnsGLObjNK(@Param("txndate") String txndate,@Param("keyval") String keyval,@Param("EntityId") String EntityId);
    
    @Query(value="select amount*0.01,fee from SwitchIT where stan=:keyval and txndate=:txndate and entityid=:EntityId and originicid='RP1' ", nativeQuery=true)
    public List<Object[]>  getTxnsSwitchObjSTAN(@Param("txndate") String txndate,@Param("keyval") String keyval,@Param("EntityId") String EntityId);
    
	@Query(value = "select amount*0.01,fee from switchit where keyid=:keyval and  originicid='RP1' and txndate=:txndate", nativeQuery = true)
	public List<Object[]> getTxnsSwitchObj(@Param("txndate") String txndate,@Param("keyval") String keyval);
	
	@Query(value="select substr(ARN,1,23),dum2*0.01,dum3*0.01,rrn,terminalid,dum6,dum4 from rupaypresentmenttable where rrn=:keyval and txndateupdate=:txndate ", nativeQuery=true)
    public List<Object[]> getTxnsRPObj(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
    // GL
    @Query(value="select * from SwitchIT where stan=:keyval and txndate=:txndate and entityid=:EntityId and originicid='RP1' ", nativeQuery=true)
    public List<SwitchIT> getRupaySWTxns(@Param("txndate") String txndate,@Param("keyval") String keyval,@Param("EntityId") String EntityId);
    
    @Query(value="select * from HostIT where keyid=:keyval and txndate=:txndate ", nativeQuery=true)
    public List<HostIT> getRupayGlTxns(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
    @Query(value="select * from rupaypresentmenttable where rrn=:keyval and txndateupdate=:txndate ", nativeQuery=true)
    public List<RupayPresentmentTable> getRupayRPTxns(@Param("txndate") String txndate,@Param("keyval") String keyval);
     
}


