package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.NFSBulkClaimRep;

@Repository
public interface NFSBulkClaimRepository extends CrudRepository<NFSBulkClaimRep,Integer>
{

}
