package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.CRACLStatus;

@Repository
public interface CLALoadStatRepo extends CrudRepository<CRACLStatus,Integer>
{
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM CRACLStatus where DATE1= :curRecDate",
            nativeQuery=true
    )
    public List<CRACLStatus> getCRACLStat(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM CRACLStatus where DATE1= :curRecDate and denomination='Total' ",
            nativeQuery=true
    )
    public List<CRACLStatus> getTotalRep(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "select distinct(zone),sum(cast(replace(loadAmt,',','') as signed)) " + 
			"from CRACLStatus where denomination='Total' and DATE1= :curRecDate " + 
			"and (substr(zone,1,9)<>'NON-VAULT' and substr(zone,1,9)<>'NON VAULT') group by zone",
            nativeQuery=true
    )
    public List<Object[]> getTotalVault(@Param("curRecDate") String curRecDate);
    
  
	@Transactional
	@Query(value = "select sum(cast(replace(loadAmt,',','') as signed)) " + 
			"from CRACLStatus where denomination='Total' and DATE1= :curRecDate " + 
			"and (substr(zone,1,9)='NON-VAULT' or substr(zone,1,9)='NON VAULT')",
            nativeQuery=true
    )
    public String getTotalNonVault(@Param("curRecDate") String curRecDate);
}
