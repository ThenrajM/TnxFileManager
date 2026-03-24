package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTTrailer;

@Repository
public interface RupayFTTrailerRepository extends CrudRepository<RupayFTTrailer,Integer> 
{

}
