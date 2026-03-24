package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.ComplaintHistory;

@Repository
public interface ComplaintHistRepository extends CrudRepository<ComplaintHistory,String> 
{

}
