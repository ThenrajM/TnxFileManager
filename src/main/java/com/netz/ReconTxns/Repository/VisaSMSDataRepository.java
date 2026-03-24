package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VisaSMSData;

@Repository
public interface VisaSMSDataRepository extends CrudRepository<VisaSMSData,Integer> 
{
	@Query(value = "SELECT * FROM VisaSMSData where fileDate=:txdate order by sno",
            nativeQuery=true
    )
    public List<VisaSMSData> getSMSData(@Param("txdate") String txdate);
}
