package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.VISAITICFEE;

public interface VISAITICFEERepository extends CrudRepository<VISAITICFEE, Integer> 
{
	@Query(value = "select * from VISAITICFEE where receiveddate=:curRecDate ",nativeQuery=true)
    public List<VISAITICFEE> getInterchangeFeeTxns(@Param("curRecDate") String curRecDate);

}
