package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTRawTrailerINT;

@Repository
public interface RupayFTRawTrailerRepositoryINT extends CrudRepository<RupayFTRawTrailerINT,Integer> 
{

}
