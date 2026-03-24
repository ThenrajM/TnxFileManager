package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT03;

@Repository
public interface RupayFT03Repository extends CrudRepository<RupayFT03,Integer> 
{

}
