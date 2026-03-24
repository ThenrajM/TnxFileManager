package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTBINTrailer;

@Repository
public interface RupayFTBINTrailerRepository extends CrudRepository<RupayFTBINTrailer,Integer> 
{

}
