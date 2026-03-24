package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VisaIssControlFile;

@Repository
public interface VisaIssControlFileRepository extends CrudRepository<VisaIssControlFile,Integer> 
{

}
