package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.RupayPresentmentTable;


public interface TMBTxnSearchRupayPresentmentRepository extends CrudRepository<RupayPresentmentTable, String> 
{	
	// Rupay TxnsSearch
	 @Query(value="select * from rupaypresentmenttable where rrn=:keyval and txndateupdate=:txndate ", nativeQuery=true)
	    public List<RupayPresentmentTable> getRupayRPTxns(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
}


