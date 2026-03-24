package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BQROCTIT;

@Repository
public interface BQROCTITRepository extends CrudRepository<BQROCTIT,Integer> 
{

}
