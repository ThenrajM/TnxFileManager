package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.BNABranchDeposit;

@Repository
public interface BNABranchDepositRepository extends CrudRepository<BNABranchDeposit,Integer> 
{

}
