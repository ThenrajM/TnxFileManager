package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.NFSVerifReversals;

public interface NFSVerifRepository extends CrudRepository<NFSVerifReversals,Integer> 
{
	@Query(value = "select (case when sum(reqAmt) is null then 0 else sum(reqAmt) end) from NFSVERIFREVERSALS_2 where acq='KTB' and txndate=:curRecDate and substr(atmid,1,3)='KBL'",
            nativeQuery=true
    )
    public Double getNFSKBLLateRevTotals(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select (case when sum(reqAmt) is null then 0 else sum(reqAmt) end) from NFSVERIFREVERSALS_2 where acq='KTB' and txndate=:curRecDate and substr(atmid,1,3)='KBN'",
            nativeQuery=true
    )
    public Double getNFSKBNALateRevTotals(@Param("curRecDate") String curRecDate);
}
