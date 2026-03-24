package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.DashBoard1Columns;
import com.netz.ReconTxns.Model.loadOnlyCRADB;

@Repository
public interface LoadOnlyCRADBRepository extends CrudRepository<loadOnlyCRADB, Integer> 
{
	@Modifying
	@Transactional
	@Query(value="SELECT DATE1," + 
			"SUM(IF(cra ='Brinks',1,0)) AS brinks," + 
			"SUM(IF(cra ='SIS',1,0)) AS sis," + 
			"SUM(IF(cra ='Secure',1,0)) AS secure " + 
			"FROM loadOnlyCRADB WHERE typeOfVisit='Loading' " + 
			"GROUP BY DATE1"
			,nativeQuery=true
			)
	public List<DashBoard1Columns> getDB1();
	
	
	@Modifying
	@Transactional
	@Query(value="SELECT DATE1," + 
			"SUM(IF(atmid ='BNOE0005',loadTotal,0)) AS BNOE0005," + 
			"SUM(IF( atmid ='BNOE0006',loadTotal,0)) AS BNOE0006," + 
			"SUM(IF( atmid ='BNOE0015',loadTotal,0)) AS BNOE0015," + 
			"SUM(IF( atmid ='BNOE0016',loadTotal,0)) AS BNOE0016," + 
			"SUM(IF( atmid ='BNOE0025',loadTotal,0)) AS BNOE0025," + 
			"SUM(IF( atmid ='BNOE0026',loadTotal,0)) AS BNOE0026 " + 
			"FROM loadOnlyCRADB WHERE typeOfVisit='Loading' " + 
			"GROUP BY DATE1"
			,nativeQuery=true
			)
	public List<Object[]> getDB2();
	
	
	@Modifying
	@Transactional
	@Query(value="SELECT atmid," + 
			"SUM(IF(date ='12/01/2015',dispTotal,0)) AS '12/01/2015'," + 
			"SUM(IF(date ='13/01/2015',dispTotal,0)) AS '13/01/2015'," + 
			"SUM(IF(date ='14/01/2015',dispTotal,0)) AS '14/01/2015' " + 
			"FROM loadOnlyCRADB " + 
			"GROUP BY atmid"
			,nativeQuery=true
			)
	public List<Object[]> getDB3();
	
	
	@Modifying
	@Transactional
	@Query(value="SELECT DATE1," + 
			"SUM(IF(cra ='Brinks',1,0)) AS Brinks," + 
			"SUM(IF(cra ='SIS',1,0)) AS SIS," + 
			"SUM(IF(cra ='Secure',1,0)) AS Secure " + 
			"FROM loadOnlyCRADB WHERE typeOfVisit='EOD' " + 
			"GROUP BY DATE1"
			,nativeQuery=true
			)
	public List<Object[]> getDB4();

}
