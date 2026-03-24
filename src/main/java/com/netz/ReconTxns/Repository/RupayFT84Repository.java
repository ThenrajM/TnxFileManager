package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT84;

@Repository
public interface RupayFT84Repository extends CrudRepository<RupayFT84,Integer> 
{
	@Query(value = "select * from rupayft84 where filedate=:filedate and substr(filename,1,3)='841'",nativeQuery=true)
	public List<RupayFT84> getRupayFT841Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft84 where filedate=:filedate and substr(filename,1,3)='842'",nativeQuery=true)
	public List<RupayFT84> getRupayFT842Data(@Param("filedate") String filedate);
}
