package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT88INT;

@Repository
public interface RupayFT88RepositoryINT extends CrudRepository<RupayFT88INT,Integer> 
{
	@Query(value = "select * from rupayft88INT where filedate=:filedate and substring(filename,1,3)='881'",nativeQuery=true)
	public List<RupayFT88INT> getRupayFT881Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft88INT where filedate=:filedate and substring(filename,1,3)='882'",nativeQuery=true)
	public List<RupayFT88INT> getRupayFT882Data(@Param("filedate") String filedate);
}
