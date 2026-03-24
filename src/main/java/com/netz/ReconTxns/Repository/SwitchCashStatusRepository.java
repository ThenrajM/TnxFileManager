package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.SwitchCashStatus;

@Repository
public interface SwitchCashStatusRepository extends CrudRepository<SwitchCashStatus,Integer> 
{

}
