package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BNADenominationCount;

@Repository
public interface BNADenominationCountRepository extends CrudRepository<BNADenominationCount,Integer> 
{

}
