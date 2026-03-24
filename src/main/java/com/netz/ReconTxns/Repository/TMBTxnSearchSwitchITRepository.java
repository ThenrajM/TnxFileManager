package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.SwitchIT;


public interface TMBTxnSearchSwitchITRepository extends CrudRepository<SwitchIT, String> 
{	
	// Rupay TxnsSearch
	  @Query(value="select * from SwitchIT where stan=:keyval and txndate=:txndate and entityid=:EntityId and originicid='RP1' ", nativeQuery=true)
	  public List<SwitchIT> getRupaySWTxns(@Param("txndate") String txndate,@Param("keyval") String keyval,@Param("EntityId") String EntityId);
    
	// Rupay TxnsSearch
	  @Query(value="select * from SwitchIT where rrn=:keyval and txndate=:txndate and originicid='RP1' ", nativeQuery=true)
	  public List<SwitchIT> getRupaySWTxnsRRN(@Param("txndate") String txndate,@Param("keyval") String keyval);

}


