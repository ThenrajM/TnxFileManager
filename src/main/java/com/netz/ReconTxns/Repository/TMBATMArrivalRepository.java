package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.ATMArrival;

public interface TMBATMArrivalRepository extends CrudRepository<ATMArrival, String> 
{
    // ATM ARRIVAL LIST NEW 
    @Query(value="select * from atmarrival where txndate=:fromdate and substr(termid,1,3)=:TerminalType", nativeQuery=true)
    public List<ATMArrival> getAtmArrivalListFull(@Param("fromdate") String fromdate,@Param("TerminalType") String TerminalType);
}
