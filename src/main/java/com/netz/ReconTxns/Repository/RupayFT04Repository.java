package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT04;

@Repository
public interface RupayFT04Repository extends CrudRepository<RupayFT04,Integer> 
{

}
