package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RUPAYIT;

@Repository
public interface TMBPrepaidCardRepository extends CrudRepository<RUPAYIT, String> 
{
	
    // Rupay prepaid Card Transactions
	
    @Query(value="select sno,substr(pan,4,16),substr(txndate,2,6),txntime,txnamt*0.01,termid,rrn,apprcode ,panentrymode,'NA' as txntype "
    		+ " from rupayft86_1 where substr(pan,4,6)='607950' and respcode='00' and actioncode='A' and msgsys=:frmdate", nativeQuery=true)
    public List<Object[]> GetRupayPrepaidTxns(@Param("frmdate") String frmdate);
    
  // NFS prepaid Card Transactions
	
    @Query(value="select sno,cardnum,txndate,txntime,amount*0.01,entityid,substr(rrn,2,12),substr(rrn,8,6) from NFSIT where receiveddate=:frmdate "
    		+ " and i_a='I' and originalRespCode='00' and originicid='NF1' and substr(cardNum,1,6)='607950'"
    		+ " and substr(entityid,1,3) not in ('TMB','BNA')",nativeQuery=true)
    public List<Object[]> GetNfsPrepaidTxns(@Param("frmdate") String frmdate);
  
}

