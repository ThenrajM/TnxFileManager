package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.RupayNCMC;

@Repository
public interface RUPAYNCMCRepository extends CrudRepository<RupayNCMC,String>
{	

	@Transactional
	@Query(value = "select max(sno) from RupayNCMC",nativeQuery=true)
	public int getMaxSno();
	
	@Query(value = "select count(*) from RupayNCMC where extractedfrom=:filename",nativeQuery=true)
	public int getfilename(@Param("filename") String filename);

}
