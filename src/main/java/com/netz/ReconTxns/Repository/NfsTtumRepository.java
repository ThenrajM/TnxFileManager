package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.NfsTtum;

@Repository
public interface NfsTtumRepository extends CrudRepository<NfsTtum,Integer>
{
	
}
