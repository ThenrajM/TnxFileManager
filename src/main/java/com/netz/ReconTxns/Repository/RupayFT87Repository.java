package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT87;

@Repository
public interface RupayFT87Repository extends CrudRepository<RupayFT87,Integer> 
{
	@Query(value = "select * from rupayft87 where filedate=:filedate and substr(filename,1,3)='871'",nativeQuery=true)
	public List<RupayFT87> getRupayFT871Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft87 where filedate=:filedate and substr(filename,1,3)='872'",nativeQuery=true)
	public List<RupayFT87> getRupayFT872Data(@Param("filedate") String filedate);
}
