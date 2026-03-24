package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.TempObjSend;

@Repository
public interface TempObjRepository extends CrudRepository<TempObjSend, String> 
{

}
