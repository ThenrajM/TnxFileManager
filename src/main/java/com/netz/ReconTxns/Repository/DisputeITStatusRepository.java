package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.DisputeITStatus;

@Repository
public interface DisputeITStatusRepository extends CrudRepository<DisputeITStatus, Integer> 
{

}
