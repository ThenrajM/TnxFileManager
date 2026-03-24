package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.NFSsettlementSummary;

public interface NFSSettlementSummaryRepository extends CrudRepository<NFSsettlementSummary,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "Select * from nfssettlementsummary where filedate=:date",
            nativeQuery=true
    )
    public List<NFSsettlementSummary> getDateWise(@Param("date") String date);
}
