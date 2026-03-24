package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupaySettleDateAcqRecon;

@Repository
public interface RupaySettleDateAcqReconRepository extends CrudRepository<RupaySettleDateAcqRecon,Integer> 
{

}
