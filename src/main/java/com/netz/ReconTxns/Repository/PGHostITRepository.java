package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.PGHostIT;

@Repository
public interface PGHostITRepository extends CrudRepository<PGHostIT,Integer> 
{

}
