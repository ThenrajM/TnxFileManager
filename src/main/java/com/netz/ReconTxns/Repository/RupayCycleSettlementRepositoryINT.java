package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayCycleSettlementINT;

@Repository
public interface RupayCycleSettlementRepositoryINT extends CrudRepository<RupayCycleSettlementINT,Integer> 
{

}
