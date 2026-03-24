package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.MPLUSIT;

@Repository
public interface MPLUSITRepository extends CrudRepository<MPLUSIT,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table MPLUSIT fields terminated by '|'",
            nativeQuery=true
    )
	public void loadmplusData(@Param("path") String path);
}
