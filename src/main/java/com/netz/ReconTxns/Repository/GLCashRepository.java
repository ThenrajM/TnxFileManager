package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.GLCash;

@Repository
public interface GLCashRepository extends CrudRepository<GLCash, Integer> 
{

}
