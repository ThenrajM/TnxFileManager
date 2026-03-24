package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.SnoTable;

@Repository
public interface SnoTableRepository extends CrudRepository<SnoTable,Integer> 
{
	@Query(value="SELECT " + 
			"(case when curRecDate=:curRecDate then serialNum else 0 end) " + 
			"FROM KblReconTxns.SnoTable where tableName=:tableName ",
            nativeQuery=true)
	public String getSno(@Param("curRecDate") String curRecDate,@Param("tableName") String tableName);
}
