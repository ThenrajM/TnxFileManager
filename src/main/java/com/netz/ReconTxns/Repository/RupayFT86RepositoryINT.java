package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT86INT;

@Repository
public interface RupayFT86RepositoryINT extends CrudRepository<RupayFT86INT,String> 
{
	@Query(value = "select * from RupayFT86INT where filedate=:fileDate",nativeQuery=true)
    public List<RupayFT86INT> getAllForSpecificDate(@Param("fileDate") String fileDate);
	
	@Query(value = "select * from RupayFT86INT where substring(filename,15,5)=:filedate and substring(filename,1,3)='861'",nativeQuery=true)
	public List<RupayFT86INT> getRupayFT861Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RupayFT86INT where substring(filename,15,5)=:filedate and substring(filename,1,3)='862'",nativeQuery=true)
	public List<RupayFT86INT> getRupayFT862Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RupayFT86INT where substring(filename,15,5)=:filedate and substring(filename,1,3)='863'",nativeQuery=true)
	public List<RupayFT86INT> getRupayFT863Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from RupayFT86INT where substring(filename,15,5)=:filedate and substring(filename,1,3)='864'",nativeQuery=true)
	public List<RupayFT86INT> getRupayFT864Data(@Param("filedate") String filedate);
}
