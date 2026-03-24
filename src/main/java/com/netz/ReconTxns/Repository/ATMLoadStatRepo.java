package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.ATMCLStatus;

@Repository
public interface ATMLoadStatRepo extends CrudRepository<ATMCLStatus,Integer>
{

}
