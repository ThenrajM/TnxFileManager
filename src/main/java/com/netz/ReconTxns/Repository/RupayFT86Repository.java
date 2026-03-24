package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT86;

@Repository
public interface RupayFT86Repository extends CrudRepository<RupayFT86,String> 
{
	@Query(value = "select * from RUPAYFT86_1 where filedate=:fileDate",
            nativeQuery=true
    )
    public List<RupayFT86> getAllForSpecificDate(@Param("fileDate") String fileDate);
	
	@Query(value = "select * from RUPAYFT86_1 where substr(filename,15,5)=:filedate and substr(filename,1,3)='861'",nativeQuery=true)
	public List<RupayFT86> getRupayFT861Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RUPAYFT86_1 where substr(filename,15,5)=:filedate and substr(filename,1,3)='862'",nativeQuery=true)
	public List<RupayFT86> getRupayFT862Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RUPAYFT86_1 where substr(filename,15,5)=:filedate and substr(filename,1,3)='863'",nativeQuery=true)
	public List<RupayFT86> getRupayFT863Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RUPAYFT86_1 where substr(filename,15,5)=:filedate and substr(filename,1,3)='864'",nativeQuery=true)
	public List<RupayFT86> getRupayFT864Data(@Param("filedate") String filedate);
}
