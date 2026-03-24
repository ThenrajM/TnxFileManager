package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.ATMIT;

public interface ATMPageRepository extends PagingAndSortingRepository<ATMIT,Integer> 
{
	public Page<ATMIT> findAll(Pageable page);
	public long count();
}
