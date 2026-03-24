package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VISAITHist;
@Repository
public interface VISAITHistRepository extends CrudRepository<VISAITHist, Integer> {

}
