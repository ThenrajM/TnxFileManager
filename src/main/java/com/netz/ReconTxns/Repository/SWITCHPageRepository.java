package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.SwitchIT;

public interface SWITCHPageRepository extends PagingAndSortingRepository<SwitchIT,Integer> 
{
	public Page<SwitchIT> findAll(Pageable page);
	public long count();
}
