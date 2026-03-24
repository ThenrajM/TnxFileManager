package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.AtmCashStatus;

@Repository
public interface AtmCashStatusRepository extends CrudRepository<AtmCashStatus,Integer> 
{
	@Transactional
	@Query(value = "select * from AtmCashStatus order by atmId,DATE1,time",
            nativeQuery=true
    )
	public List<AtmCashStatus> listAllSorted();
	
	@Transactional
	@Query(value = "select * from AtmCashStatus where DATE1=:dateVal order by atmId,DATE1,time",
            nativeQuery=true
    )
	public List<AtmCashStatus> listAllSortedUsingDate(@Param("dateVal") String dateVal);
}
