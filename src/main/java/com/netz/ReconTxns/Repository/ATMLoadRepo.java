package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.loadOnlyATM;

@Repository
public interface ATMLoadRepo extends CrudRepository<loadOnlyATM,Integer>
{

}
