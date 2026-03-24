package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT01INT;

@Repository
public interface RupayFT01RepositoryINT extends CrudRepository<RupayFT01INT,Integer> 
{
	@Query(value = "select * from rupayft01INT where filedate=:filedate and substring(filename,1,3)='011' and iOrA='I'",nativeQuery=true)
	public List<RupayFT01INT> getRupayFTI011Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft01INT where filedate=:filedate and substring(filename,1,3)='012' and iOrA='I'",nativeQuery=true)
	public List<RupayFT01INT> getRupayFTI012Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft01INT where filedate=:filedate and substring(filename,1,3)='011' and iOrA='A'",nativeQuery=true)
	public List<RupayFT01INT> getRupayFTA011Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft01INT where filedate=:filedate and substring(filename,1,3)='012' and iOrA='A'",nativeQuery=true)
	public List<RupayFT01INT> getRupayFTA012Data(@Param("filedate") String filedate);
}
