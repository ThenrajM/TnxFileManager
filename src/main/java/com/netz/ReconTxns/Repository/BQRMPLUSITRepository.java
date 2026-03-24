package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BQRMPLUSIT;

@Repository
public interface BQRMPLUSITRepository extends CrudRepository<BQRMPLUSIT,Integer> 
{

}
