package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTRawHeaderINT;

@Repository
public interface RupayFTRawHeaderRepositoryINT extends CrudRepository<RupayFTRawHeaderINT,Integer> 
{

}
