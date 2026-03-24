package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayPresentmentTableCCINT;

@Repository
public interface RupayPresentmentTableRepositoryCCINT extends CrudRepository<RupayPresentmentTableCCINT,Integer>
{
	
}
