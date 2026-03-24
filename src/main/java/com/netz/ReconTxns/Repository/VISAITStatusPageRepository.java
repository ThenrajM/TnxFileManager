package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.VISAITStatus;

public interface VISAITStatusPageRepository extends PagingAndSortingRepository<VISAITStatus,Integer> 
{
	public Page<VISAITStatus> findAll(Pageable page);
	public long count();
}
