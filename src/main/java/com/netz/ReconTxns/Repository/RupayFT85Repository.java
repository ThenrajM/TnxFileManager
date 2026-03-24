package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT85;

@Repository
public interface RupayFT85Repository extends CrudRepository<RupayFT85,String> 
{
	@Query(value = "select * from RUPAYFT85_1 where filedate=:fileDate",
            nativeQuery=true
    )
    public List<RupayFT85> getAllForSpecificDate(@Param("fileDate") String fileDate);
	
	@Query(value = "select * from RUPAYFT85_1 where substr(filename,15,5)=:filedate and substr(filename,1,3)='851'",nativeQuery=true)
	public List<RupayFT85> getRupayFT851Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RUPAYFT85_1 where substr(filename,15,5)=:filedate and substr(filename,1,3)='852'",nativeQuery=true)
	public List<RupayFT85> getRupayFT852Data(@Param("filedate") String filedate);
}
