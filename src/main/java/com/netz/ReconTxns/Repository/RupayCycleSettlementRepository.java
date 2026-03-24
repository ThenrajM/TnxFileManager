package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayCycleSettlement;

@Repository
public interface RupayCycleSettlementRepository extends CrudRepository<RupayCycleSettlement,Integer> 
{

}
