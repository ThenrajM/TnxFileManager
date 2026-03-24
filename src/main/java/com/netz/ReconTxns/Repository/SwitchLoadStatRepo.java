package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.SwitchCLStatus;

@Repository
public interface SwitchLoadStatRepo extends CrudRepository<SwitchCLStatus,Integer>
{

}
