package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.EjCashLoad;

@Repository
public interface EjCashLoadRepository extends CrudRepository<EjCashLoad, Integer> 
{

}
