package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT88;

@Repository
public interface RupayFT88Repository extends CrudRepository<RupayFT88,Integer> 
{
	@Query(value = "select * from rupayft88 where filedate=:filedate and substr(filename,1,3)='881'",nativeQuery=true)
	public List<RupayFT88> getRupayFT881Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft88 where filedate=:filedate and substr(filename,1,3)='882'",nativeQuery=true)
	public List<RupayFT88> getRupayFT882Data(@Param("filedate") String filedate);
}
