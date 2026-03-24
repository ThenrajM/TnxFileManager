package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.DisputeTxns;

@Repository
public interface DisputeRepository extends CrudRepository<DisputeTxns,String> 
{

}
