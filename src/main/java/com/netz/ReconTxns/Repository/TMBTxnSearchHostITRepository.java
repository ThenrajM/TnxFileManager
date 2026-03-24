package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.HostIT;


public interface TMBTxnSearchHostITRepository extends CrudRepository<HostIT, String> 
{	
	// Rupay TxnsSearch
    @Query(value="select * from HostIT where keyid=:keyval and txndate=:txndate  and originicid='RP1' ", nativeQuery=true)
    public List<HostIT> getRupayGlTxns(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
    @Query(value="select * from HostIT where stan=:keyval and txndate=:txndate  and originicid='RP1' ", nativeQuery=true)
    public List<HostIT> getRupayGlTxnsNK(@Param("txndate") String txndate,@Param("keyval") String keyval);
    
}


