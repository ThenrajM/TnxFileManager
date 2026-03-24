package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTRawTrailer;

@Repository
public interface RupayFTRawTrailerRepository extends CrudRepository<RupayFTRawTrailer,Integer> 
{

}
