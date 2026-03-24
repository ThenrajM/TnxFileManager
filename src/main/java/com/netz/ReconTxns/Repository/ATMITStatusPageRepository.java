package com.netz.ReconTxns.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.netz.ReconTxns.Model.ATMITStatus;

public interface ATMITStatusPageRepository extends PagingAndSortingRepository<ATMITStatus,Integer> 
{
	public Page<ATMITStatus> findAll(Pageable page);
	public long count();
}
