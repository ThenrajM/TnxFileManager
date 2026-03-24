package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.TaxAmount;

@Repository
public interface TaxAmountRepository extends CrudRepository<TaxAmount,Integer> 
{
	@Transactional
	@Query(value="SELECT rate FROM TaxAmount where txnType= :txn and taxType= :tax"
	,nativeQuery=true)
	public String getTax(@Param("txn") String txn,@Param("tax") String tax);

}
