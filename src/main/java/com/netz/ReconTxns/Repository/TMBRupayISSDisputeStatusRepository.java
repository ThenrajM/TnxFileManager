package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.TMBRupayISSDisputeStatus;

@Repository
public interface TMBRupayISSDisputeStatusRepository extends CrudRepository<TMBRupayISSDisputeStatus,Integer> 
{
	
	@Query(value="SELECT * FROM RupayISSDisputeStatus where filedate=:date",nativeQuery=true)
	public List<TMBRupayISSDisputeStatus> getUpdatedRupayListDate(@Param("date") String date);
	
	@Query(value="SELECT * FROM RupayISSDisputeStatus where rrn=:number",nativeQuery=true)
	public List<TMBRupayISSDisputeStatus> getUpdatedRupayListRrn(@Param("number") String number);
	
	@Query(value="SELECT * FROM RupayISSDisputeStatus where filedate=:date and rrn=:rrn",nativeQuery=true)
	public List<TMBRupayISSDisputeStatus> getUpdatedRupayListDateAndRrn(@Param("date") String date, @Param("rrn") String rrn);
	
}
