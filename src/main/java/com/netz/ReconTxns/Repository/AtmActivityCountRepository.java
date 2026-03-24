package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.AtmActivityCount;

@Repository
public interface AtmActivityCountRepository extends CrudRepository<AtmActivityCount,Integer> 
{

}
