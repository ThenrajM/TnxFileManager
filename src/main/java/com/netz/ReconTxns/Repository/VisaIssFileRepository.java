package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VisaIssFile;

@Repository
public interface VisaIssFileRepository extends CrudRepository<VisaIssFile, Integer> 
{
	@Query(value = "SELECT * FROM visaIssFile order by sno",
            nativeQuery=true
    )
    public List<VisaIssFile> getAll();
	
	@Query(value = "SELECT * FROM visaIssFile where tcTcr='330' and columnName='ReportText' and fileDate=:txdate order by sno",
            nativeQuery=true
    )
    public List<VisaIssFile> getSMSData(@Param("txdate") String txdate);
	
	@Query(value = "SELECT * FROM KblReconTxns.visaIssFile where " + 
			       "(substr(tcTcr,1,2)='27' or substr(tcTcr,1,2)='07') and fileDate=:txdate order by sno",
            nativeQuery=true
    )
    public List<VisaIssFile> getSMSIss(@Param("txdate") String txdate);
}
