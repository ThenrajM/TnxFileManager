package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.loadOnlyOther2;

@Repository
public interface SwitchLoadRepo extends CrudRepository<loadOnlyOther2,Integer>
{

}
