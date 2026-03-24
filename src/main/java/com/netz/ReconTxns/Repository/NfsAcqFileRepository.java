package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.NfsAcqFile;

@Repository
public interface NfsAcqFileRepository extends CrudRepository<NfsAcqFile, Integer> 
{

}
