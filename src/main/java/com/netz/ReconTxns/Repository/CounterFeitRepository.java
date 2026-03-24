package com.netz.ReconTxns.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.EJIT;

@Repository
public interface CounterFeitRepository extends CrudRepository<EJIT,Integer> 
{
	@Query(value =" select a.sno,b.txndate,b.txntime,a.dum5,a.dum2,b.cdecdate,b.cardnum,b.amount*0.01,b.entityid,b.rrn,b.destinationamount,a.dum3,a.dum4 "
			+ "FROM EJIT a, EJIT b "
			+ "where a.sno<>b.sno and a.dum2=b.dum2 and "
			+ "(a.dum5 like'%Serial No.%' OR a.dum5 like'%SERIAL NO.%') "
			+ "and a.receiveddate=:receiveddate and b.receiveddate=:receiveddate"
			,nativeQuery=true)
    public List<Object[]> getCounterFietList(@Param("receiveddate") String receiveddate);
    
    @Query(value =" select * from EJIT b where b.receiveddate=:receiveddate",nativeQuery=true)
    public List<EJIT> getCounterList(@Param("receiveddate") String receiveddate);
	
}
