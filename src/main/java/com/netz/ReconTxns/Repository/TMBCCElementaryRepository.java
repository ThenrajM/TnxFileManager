package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.netz.ReconTxns.Model.CreditCardElementary;


@Repository
public interface TMBCCElementaryRepository extends CrudRepository<CreditCardElementary,Integer> 
{
	@Query(value = "SELECT atosdesc,count(*),sum(txnamount)*0.01,txncode,recdfrom FROM ccelementary where receiveddate=:txndate and originicid=:mcc and txncode<>'REV' group by atosdesc,recdfrom,txncode order by txncode asc",nativeQuery=true)
	public List<Object[]> getDayTransTotalList(@Param("txndate") String txndate,@Param("mcc") String mcc);
	
	@Query(value = "SELECT atosdesc,count(*),sum(txnamount)*0.01,txncode,recdfrom FROM ccelementary where receiveddate=:txndate and txncode<>'REV' group by atosdesc,recdfrom,txncode order by txncode asc",nativeQuery=true)
	public List<Object[]> getDayTransAllTotalList(@Param("txndate") String txndate);
}
