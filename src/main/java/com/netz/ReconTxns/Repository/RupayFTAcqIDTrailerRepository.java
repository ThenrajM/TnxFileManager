package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTAcqIDTrailer;

@Repository
public interface RupayFTAcqIDTrailerRepository extends CrudRepository<RupayFTAcqIDTrailer,Integer> 
{

}
