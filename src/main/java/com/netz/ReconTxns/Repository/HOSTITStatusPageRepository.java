package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.HostITStatus;

public interface HOSTITStatusPageRepository extends PagingAndSortingRepository<HostITStatus,Integer> 
{
	public Page<HostITStatus> findAll(Pageable page);
	public long count();
}
