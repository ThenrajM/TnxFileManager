package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.BNACRACLStatus;

@Repository
public interface BNACRACLStatusRepository extends CrudRepository<BNACRACLStatus,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "select * from BNACRACLStatus where DATE1=:curRecDate",
            nativeQuery=true
    )
	public List<BNACRACLStatus> getBNACBRList(@Param("curRecDate") String curRecDate);
}
