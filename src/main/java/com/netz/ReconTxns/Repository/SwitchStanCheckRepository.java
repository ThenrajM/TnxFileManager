package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.SwitchStanCheck;

@Repository
public interface SwitchStanCheckRepository extends CrudRepository<SwitchStanCheck,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "insert into SwitchStanCheck (DATE1,atmid,stan) " + 
			"SELECT txndate,entityId,stan FROM SwitchIT where originicid='A03' " + 
			"and substr(entityId,1,3)='KBL' and txndate=:txdate ",
            nativeQuery=true
    )
    public void lastStanInsert1(@Param("txdate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "insert into SwitchStanCheck (DATE1,atmid,stan) " + 
			"SELECT DATE1,atmId,srlNo FROM SwitchCashStatus where DATE1=:txdate",
            nativeQuery=true
    )
    public void lastStanInsert2(@Param("txdate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "insert into SwitchStanCheck (DATE1,atmid,stan) " + 
			"SELECT DATE1,atmId,srlNo FROM SwitchMidPointAdj where DATE1=:txdate ",
            nativeQuery=true
    )
    public void lastStanInsert3(@Param("txdate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchStanCheck set DATE1=:condate where DATE1=:txdate ",
            nativeQuery=true
    )
    public void lastStanUpdate(@Param("txdate") String txndate,@Param("condate") String condate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid,DATE1,max(stan) from SwitchStanCheck where DATE1=:txdate group by atmid,date ",
            nativeQuery=true
    )
    public void lastStanSelect(@Param("txdate") String txndate);
	
	@Modifying
	@Transactional
	@Query(value = "delete from SwitchStanCheck where DATE1=:txdate",
            nativeQuery=true
    )
    public void lastStanDelete(@Param("txdate") String txndate);
}
