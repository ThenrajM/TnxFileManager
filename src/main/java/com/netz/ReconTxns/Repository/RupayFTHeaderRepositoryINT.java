package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTHeaderINT;

@Repository
public interface RupayFTHeaderRepositoryINT extends CrudRepository<RupayFTHeaderINT,Integer> 
{

}
