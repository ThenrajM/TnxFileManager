package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.loadOnlyCRA;

@Repository
public interface CLALoadRepo extends CrudRepository<loadOnlyCRA,Integer>
{

}
