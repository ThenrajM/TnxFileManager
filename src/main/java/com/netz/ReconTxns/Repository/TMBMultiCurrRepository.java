package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.MASTERIT;


public interface TMBMultiCurrRepository extends CrudRepository<MASTERIT, Integer> {
	
	@Query(value = "select * from masterit where receiveddate=:rcvdate and substr(cardnum,1,6)='529080'", nativeQuery = true)

	public List<MASTERIT> getDate(@Param("rcvdate") String rcvdate);

}