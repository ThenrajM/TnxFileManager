package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BNACashCount;

@Repository
public interface BNACashCountRepository extends CrudRepository<BNACashCount,Integer> 
{

}
