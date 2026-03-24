package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT84INT;

@Repository
public interface RupayFT84RepositoryINT extends CrudRepository<RupayFT84INT,Integer> 
{
	@Query(value = "select * from rupayft84INT where filedate=:filedate and substring(filename,1,3)='841'",nativeQuery=true)
	public List<RupayFT84INT> getRupayFT841Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft84INT where filedate=:filedate and substring(filename,1,3)='842'",nativeQuery=true)
	public List<RupayFT84INT> getRupayFT842Data(@Param("filedate") String filedate);
}
