package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.NFSAcqTally;

@Repository
public interface NFSAcqTallyRepository extends CrudRepository<NFSAcqTally,Integer>
{
	@Query(value = "SELECT * FROM NFSAcqTally where txndate=:curRecDate and txntype=:txntype",
            nativeQuery=true
    )
    public NFSAcqTally getACQTallyReport(@Param("curRecDate") String curRecDate,@Param("txntype") String txntype);
}
