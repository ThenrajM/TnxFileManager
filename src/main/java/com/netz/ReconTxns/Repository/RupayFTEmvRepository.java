package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTEmv;

@Repository
public interface RupayFTEmvRepository extends CrudRepository<RupayFTEmv,Integer> 
{

}
