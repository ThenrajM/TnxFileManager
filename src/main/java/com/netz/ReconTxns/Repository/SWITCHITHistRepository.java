package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.SwitchITHist;
@Repository
public interface SWITCHITHistRepository extends CrudRepository<SwitchITHist, Integer> {

}
