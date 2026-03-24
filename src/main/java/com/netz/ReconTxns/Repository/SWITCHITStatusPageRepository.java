package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.SwitchITStatus;

public interface SWITCHITStatusPageRepository extends PagingAndSortingRepository<SwitchITStatus,Integer> 
{
	public Page<SwitchITStatus> findAll(Pageable page);
	public long count();
}
