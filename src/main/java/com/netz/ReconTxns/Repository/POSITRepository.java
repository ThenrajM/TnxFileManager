package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.POSIT;

@Repository
public interface POSITRepository extends CrudRepository<POSIT,Integer>
{
	@Query(value = "select count(*), " + 
			"sum(case when amount is null then 0 else (amount)*0.01 end), " + 
			"sum(case when netAmt is null then 0 else (netAmt)*0.01 end) " + 
			"from POSIT  where (receiveddate=:fromdate) " + 
			"and association<>''",nativeQuery=true)
	public Object[] getSetldateWise(@Param("fromdate") String fromdate);
	
	@Query(value = "select count(*), " + 
			"sum(case when amount is null then 0 else (amount)*0.01 end), " + 
			"sum(case when netAmt is null then 0 else (netAmt)*0.01 end) " + 
			"from POSIT where txndate=:filedate " + 
			"and association<>''",nativeQuery=true)
	public Object[] getTxndateWise(@Param("filedate") String filedate);
	
	@Query(value = "select substr(rrn,2,12),amount*0.01,association,entityId,'SHORTAGE',paymentType " + 
			"from POSIT where txndate=:filedate " + 
			"and association<>'' and dum5='0'",nativeQuery=true)
	public List<Object[]> getOvgShgList(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update POSIT set dum5=(case when (dum2='' and dum3='' and dum4='') then 0 else 1 end)",nativeQuery=true)
	public void genACQTALLYREPORT6();
}
