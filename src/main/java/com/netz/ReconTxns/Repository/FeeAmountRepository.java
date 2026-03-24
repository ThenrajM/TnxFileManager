package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.FeeAmount;

@Repository
public interface FeeAmountRepository extends CrudRepository<FeeAmount,Integer> 
{
	@Transactional
	@Query(value="SELECT rate FROM FeeAmount where txnType= :txn and feeType= :fee"
	,nativeQuery=true)
	public String getFee(@Param("txn") String txn,@Param("fee") String fee);

}
