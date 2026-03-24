package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.StateWiseTxnDetails;

@Repository
public interface StateWiseTxnDetailsRepository extends CrudRepository<StateWiseTxnDetails,Integer>
{
	@Query(value = "SELECT zone,"
			+ "SUM(CASE WHEN txnYear='2018' THEN txnAmount ELSE 0 END) as dec2018,"
			+ "SUM(CASE WHEN txnYear='2019' THEN txnAmount ELSE 0 END) as jan2019 " + 
			"FROM StateWiseTxnDetails where zone= :zone and entity= :entity group by zone",
            nativeQuery=true
    )
    public String txnCount(@Param("zone") String zone,@Param("entity") String entity);
	
	@Query(value = "SELECT zone,"
			+ "SUM(CASE WHEN txnYear='2018' THEN txnAmount ELSE 0 END) as dec2018,"
			+ "SUM(CASE WHEN txnYear='2019' THEN txnAmount ELSE 0 END) as jan2019 " + 
			"FROM StateWiseTxnDetails where zone= :zone and entity= :entity group by zone",
            nativeQuery=true
    )
    public String txnAmount(@Param("zone") String zone,@Param("entity") String entity);
	
	@Query(value ="SELECT a.state,a.txnAmount as DecTxnAmount,b.txnAmount as JanTxnAmount " + 
			"FROM StateWiseTxnDetails as a " + 
			"join StateWiseTxnDetails as b on " + 
			"a.state=b.state " + 
			"and b.txnYear='2019' and a.txnYear='2018' " + 
			"and a.zone=:zone and b.zone=:zone "+
			"and a.entity= :entity and b.entity= :entity",
            nativeQuery=true
    )
    public List<?> txnAmountForOne(@Param("zone") String zone,@Param("entity") String entity);
	
	@Query(value = "SELECT a.state,a.txnCount as DecTxnCount,b.txnCount as JanTxnCount " + 
			"FROM StateWiseTxnDetails as a " + 
			"join StateWiseTxnDetails as b on " + 
			"a.state=b.state " + 
			"and b.txnYear='2019' and a.txnYear='2018' " + 
			"and a.zone=:zone and b.zone=:zone "+
			"and a.entity= :entity and b.entity= :entity",
            nativeQuery=true
    )
    public List<?> txnCountForOne(@Param("zone") String zone,@Param("entity") String entity);

}
