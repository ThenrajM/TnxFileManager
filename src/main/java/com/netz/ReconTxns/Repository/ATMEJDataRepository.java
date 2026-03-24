package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.AtmEJData;

@Repository
public interface ATMEJDataRepository extends CrudRepository<AtmEJData, Integer> 
{

}
