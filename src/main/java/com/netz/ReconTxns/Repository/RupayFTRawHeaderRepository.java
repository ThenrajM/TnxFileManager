package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTRawHeader;

@Repository
public interface RupayFTRawHeaderRepository extends CrudRepository<RupayFTRawHeader,Integer> 
{

}
