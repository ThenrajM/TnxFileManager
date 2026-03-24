package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayMRL;

@Repository
public interface RupayMRLRepository extends CrudRepository<RupayMRL,Integer>
{

}
