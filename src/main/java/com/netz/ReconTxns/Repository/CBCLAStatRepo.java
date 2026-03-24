package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.CBCLAStat;

@Repository
public interface CBCLAStatRepo extends CrudRepository<CBCLAStat,Integer>
{
	

}
