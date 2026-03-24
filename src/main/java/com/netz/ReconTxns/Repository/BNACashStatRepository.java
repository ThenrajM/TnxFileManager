package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BNACashStat;

@Repository
public interface BNACashStatRepository extends CrudRepository<BNACashStat,Integer> 
{

}
