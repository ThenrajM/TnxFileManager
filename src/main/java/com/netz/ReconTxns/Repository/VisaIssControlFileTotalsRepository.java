package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VisaIssControlFileTotals;

@Repository
public interface VisaIssControlFileTotalsRepository extends CrudRepository<VisaIssControlFileTotals,Integer> 
{

}
