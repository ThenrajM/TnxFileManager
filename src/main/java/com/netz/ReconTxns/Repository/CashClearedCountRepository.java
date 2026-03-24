package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.CashClearedCount;

@Repository
public interface CashClearedCountRepository extends CrudRepository<CashClearedCount,Integer> 
{
	@Query(value = "SELECT * FROM CashClearedCount t WHERE (t.atmId = :atmid)",nativeQuery=true)
    public CashClearedCount findOneWithAtmid(@Param("atmid") String atmid);

	@Query(value ="SELECT * FROM cashclearedcount where ccdate=:ccdate",nativeQuery=true)
    public List<CashClearedCount> getCashClearedCountList(@Param("ccdate") String ccdate);
	
}
