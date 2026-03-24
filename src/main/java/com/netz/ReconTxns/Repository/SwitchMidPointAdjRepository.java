package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.SwitchMidPointAdj;

@Repository
public interface SwitchMidPointAdjRepository extends CrudRepository<SwitchMidPointAdj,Integer> 
{

}
