package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.PGNetworkIT;

@Repository
public interface PGNetworkITRepository extends CrudRepository<PGNetworkIT,Integer> 
{

}
