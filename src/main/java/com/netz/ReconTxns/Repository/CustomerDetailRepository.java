package com.netz.ReconTxns.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.CBCustomerDetail;

@Repository
public interface CustomerDetailRepository extends CrudRepository<CBCustomerDetail, String> 
{

}
