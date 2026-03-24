package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.ATMLastStan;

@Repository
public interface ATMLastStanRepository extends CrudRepository<ATMLastStan,Integer> 
{

}
