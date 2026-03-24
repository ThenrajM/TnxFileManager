package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayTxnDateAcqRecon;

@Repository
public interface RupayTxnDateAcqReconRepository extends CrudRepository<RupayTxnDateAcqRecon,Integer> 
{

}
