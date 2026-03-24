package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT85INT;

@Repository
public interface RupayFT85RepositoryINT extends CrudRepository<RupayFT85INT,String> 
{
	@Query(value = "select * from RupayFT85INT where filedate=:fileDate",
            nativeQuery=true
    )
    public List<RupayFT85INT> getAllForSpecificDate(@Param("fileDate") String fileDate);
	
	@Query(value = "select * from RupayFT85INT where substring(filename,15,5)=:filedate and substring(filename,1,3)='851'",nativeQuery=true)
	public List<RupayFT85INT> getRupayFT851Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RupayFT85INT where substring(filename,15,5)=:filedate and substring(filename,1,3)='852'",nativeQuery=true)
	public List<RupayFT85INT> getRupayFT852Data(@Param("filedate") String filedate);
}
