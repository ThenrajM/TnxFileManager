package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.SwiTestTable;

@Repository
public interface SwitchTestRepository extends CrudRepository<SwiTestTable,Integer>
{
	@Query(value = "select de55 from switestmc",
            nativeQuery=true
    )
    public List<String> getAllEmv();
	
	
	@Modifying
	@Transactional
	@Query(value = "truncate switestmc",nativeQuery=true)
	public void switestmc();
	
	@Modifying
	@Transactional
	@Query(value = "truncate visaIssFile",nativeQuery=true)
	public void visaIssFile();
	
	@Modifying
	@Transactional
	@Query(value = "truncate visaIssControlFile",nativeQuery=true)
	public void visaIssControlFile();
	
	@Modifying
	@Transactional
	@Query(value = "truncate visaIssControlFileTotals",nativeQuery=true)
	public void visaIssControlFileTotals();
	
	@Modifying
	@Transactional
	@Query(value = "truncate visaAcqFile",nativeQuery=true)
	public void visaAcqFile();
	
	@Modifying
	@Transactional
	@Query(value = "truncate mcAcqFile",nativeQuery=true)
	public void mcAcqFile();
	
	@Modifying
	@Transactional
	@Query(value = "truncate mcIssFile",nativeQuery=true)
	public void mcIssFile();
	
	@Modifying
	@Transactional
	@Query(value = "truncate mcIssControlFile",nativeQuery=true)
	public void mcIssControlFile();
}