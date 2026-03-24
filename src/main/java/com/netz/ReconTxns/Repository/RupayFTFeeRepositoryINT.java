package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTFeeINT;

@Repository
public interface RupayFTFeeRepositoryINT extends CrudRepository<RupayFTFeeINT,Integer> 
{

}
