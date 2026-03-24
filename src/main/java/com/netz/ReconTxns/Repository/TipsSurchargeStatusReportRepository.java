package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.TSStatusReport;

@Repository
public interface TipsSurchargeStatusReportRepository extends CrudRepository<TSStatusReport,Integer> 
{
	@Query(value = "SELECT * FROM KblReconTxns.TSStatusReport where " + 
			"recondate=:filedate and txncycle=:cycle",nativeQuery=true)
	public List<TSStatusReport> getTSSLIPSValues(
			@Param("filedate") String filedate,
			@Param("cycle") String cycle);
	
	@Query(value = "SELECT * FROM KblReconTxns.TSStatusReport where " + 
			"(dum1 between :frmrange and :torange)",nativeQuery=true)
	public List<TSStatusReport> getRupayTSStatusReportRANGED(
			@Param("frmrange") String frmrange,
			@Param("torange") String torange);
	
	@Query(value = "SELECT * FROM KblReconTxns.TSStatusReport where entriesPending<>'0' ",nativeQuery=true)
	public List<TSStatusReport> getAllPendingTipsRupay();
}
