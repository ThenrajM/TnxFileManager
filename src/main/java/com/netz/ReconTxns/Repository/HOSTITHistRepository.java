package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.HostITHist;

@Repository
public interface HOSTITHistRepository extends CrudRepository<HostITHist, Integer> {

}
