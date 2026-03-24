package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFTHeader;

@Repository
public interface RupayFTHeaderRepository extends CrudRepository<RupayFTHeader,Integer> 
{

}
