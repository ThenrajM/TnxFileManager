package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT01;

@Repository
public interface RupayFT01Repository extends CrudRepository<RupayFT01,Integer> 
{
	@Query(value = "select * from rupayft01 where filedate=:filedate and substr(filename,1,3)='011' and iOrA='I'",nativeQuery=true)
	public List<RupayFT01> getRupayFTI011Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft01 where filedate=:filedate and substr(filename,1,3)='012' and iOrA='I'",nativeQuery=true)
	public List<RupayFT01> getRupayFTI012Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft01 where filedate=:filedate and substr(filename,1,3)='011' and iOrA='A'",nativeQuery=true)
	public List<RupayFT01> getRupayFTA011Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft01 where filedate=:filedate and substr(filename,1,3)='012' and iOrA='A'",nativeQuery=true)
	public List<RupayFT01> getRupayFTA012Data(@Param("filedate") String filedate);
}
