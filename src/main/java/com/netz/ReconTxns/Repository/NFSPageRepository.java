package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.NFSIT;

public interface NFSPageRepository extends PagingAndSortingRepository<NFSIT,Integer> 
{
	public Page<NFSIT> findAll(Pageable page);
	public long count();
}
