package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT03INT;

@Repository
public interface RupayFT03RepositoryINT extends CrudRepository<RupayFT03INT,Integer> 
{

}
