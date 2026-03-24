package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.AtmAccTally;

@Repository
public interface ATMAccTallyRepository extends CrudRepository<AtmAccTally,Integer> 
{	
	@Transactional
	@Query(value = "select * from AtmAccTally where recondate=:recondate", nativeQuery = true)
	public List<AtmAccTally> getAtmAccTally(@Param("recondate")String recondate);
}
