package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BQRHOSTIT;

@Repository
public interface BQRHOSTITRepository extends CrudRepository<BQRHOSTIT,Integer> 
{
	@Query(value = "SELECT * FROM BQRHOSTIT WHERE cbsTranId=:tranid",nativeQuery=true)
	public BQRHOSTIT checkNIN(@Param("tranid") String tranid);
	
	@Query(value = "SELECT * " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='M' and substr(narration,1,6)='RBQRUC'",nativeQuery=true)
	public List<BQRHOSTIT> getHOSTOVGMAN(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT * " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='M' and substr(narration,1,6)='RBQRRC'",nativeQuery=true)
	public List<BQRHOSTIT> getHOSTSHGMAN(@Param("reconDate") String reconDate);
	
	@Query(value = "select * from BQRHOSTIT " + 
			"where (octstatus='NA' or switchstatus='NA' or mplusstatus='NA') " + 
			"and entryType='S' and recondate=:reconDate ",nativeQuery=true)
	public List<BQRHOSTIT> getBQROVERAGETDY(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT * " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='M' and narration like '%Stlmnt%' ",nativeQuery=true)
	public List<BQRHOSTIT> getBQRSTLMNTTDY(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT (case when runningBal is null then 0 else cast(runningBal as char) end) FROM KblReconTxns.BQRHOSTIT WHERE " + 
			"sno=(SELECT max(sno) FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate)",nativeQuery=true)
	public String getGLCLOSINGBAL(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT (case when runningBal is null then 0 else cast(runningBal as char) end) FROM KblReconTxns.BQRHOSTIT WHERE " + 
			"sno=(SELECT max(sno) FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate)",nativeQuery=true)
	public String getNOTINNPCI(@Param("reconDate") String reconDate);
	
	
}
