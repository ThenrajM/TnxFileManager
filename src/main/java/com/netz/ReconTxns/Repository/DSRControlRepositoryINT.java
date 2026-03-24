package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.DSRcontrolTotalsFileINT;

@Repository
public interface DSRControlRepositoryINT extends CrudRepository<DSRcontrolTotalsFileINT,Integer> 
{
	@Query(value = "SELECT (case when sum(amtDr) is null then 0 else cast(sum(amtDr) as char) end) "+
			"from dsrcontroltotalsfileINT " + 
			"where txnstage='SMS Tip & Surcharge Adjustment' " + 
			"and setlDate=:filedate and txncycle=:cycle and funcCode=:iOrA",nativeQuery=true)
	public String getDSRTIPSAMT(@Param("filedate") String filedate,
			@Param("cycle") String cycle,@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT (case when sum(amtDr) is null then 0 else cast(sum(amtDr) as char) end) "+
			"from dsrcontroltotalsfileINT " + 
			"where txnstage='Presentment (With Auth)' " + 
			"and setlDate=:filedate and txncycle=:cycle and funcCode=:iOrA",nativeQuery=true)
	public String getPRESENTAMT(@Param("filedate") String filedate,
			@Param("cycle") String cycle,@Param("iOrA") String iOrA);
}
