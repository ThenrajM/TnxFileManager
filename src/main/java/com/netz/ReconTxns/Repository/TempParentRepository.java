package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.TempParentIT;

@Repository
public interface TempParentRepository extends CrudRepository<TempParentIT, Integer> 
{

}
