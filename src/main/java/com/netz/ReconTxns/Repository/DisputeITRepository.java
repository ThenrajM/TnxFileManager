package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.DisputeIT;

@Repository
public interface DisputeITRepository extends CrudRepository<DisputeIT, String> 
{

}
