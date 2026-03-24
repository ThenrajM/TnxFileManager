package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.ComplaintMaster;

@Repository
public interface ComplaintMasterRepository extends CrudRepository<ComplaintMaster,String> 
{

}
