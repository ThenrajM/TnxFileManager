package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTAcqIDHeader;

@Repository
public interface RupayFTAcqIDHeaderRepository extends CrudRepository<RupayFTAcqIDHeader,Integer> 
{

}
