package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT87INT;

@Repository
public interface RupayFT87RepositoryINT extends CrudRepository<RupayFT87INT,Integer> 
{
	@Query(value = "select * from rupayft87INT where filedate=:filedate and substring(filename,1,3)='871'",nativeQuery=true)
	public List<RupayFT87INT> getRupayFT871Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft87INT where filedate=:filedate and substring(filename,1,3)='872'",nativeQuery=true)
	public List<RupayFT87INT> getRupayFT872Data(@Param("filedate") String filedate);
}
