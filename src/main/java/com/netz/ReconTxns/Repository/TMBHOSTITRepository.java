package com.netz.ReconTxns.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.HostIT;

@Repository
public interface TMBHOSTITRepository extends CrudRepository<HostIT, Integer> 
{
	@Query(value ="select * from HostIT where originicid='RP1' and dReconStatus='7' and txntype='21' and "
			+ "(receiveddate between :frmdate and :Todate)",nativeQuery=true)
    public List<HostIT> getRupayPendingList(@Param("frmdate") String frmdate,@Param("Todate") String Todate);
	
	@Query(value ="select * from HostIT where originicid='RP1' and dReconStatus='8' and settlementStatus='MANUAL CREDIT' and"
			+ "(oreconday between :frmdate and :Todate)",nativeQuery=true)
    public List<HostIT> getRupayRefundlist(@Param("frmdate") String frmdate,@Param("Todate") String Todate);
	
	@Query(value ="select debitAcc,'C',amount*0.01,entityId,receiveddate,'VOID',stan,cardNum,txndate from HostIT where "
			+ " originicid='RP1' and dReconStatus='8' and settlementStatus='MANUAL CREDIT' and"
			+ " (oreconday between :frmdate and :Todate)",nativeQuery=true)
    public List<Object[]> getRupayRefundTTUMlist(@Param("frmdate") String frmdate,@Param("Todate") String Todate);
    
    @Query(value ="select count(*),sum(amount*0.01),txndate from HostIT where originicid='RP1' and dReconStatus='8' and"
			+ " settlementStatus='MANUAL CREDIT' and (oreconday between :frmdate and :Todate)group by txndate",nativeQuery=true)
    public List<Object[]> getRupayRefundTTUMCountlist(@Param("frmdate") String frmdate,@Param("Todate") String Todate);
    
    @Query(value="select * from HostIT where originicid='RP1'  and receiveddate<=:frmdate and "
			+ "(stan || substr(cardNum,1,6) || substr(cardNum,13,4)) in (select (substr(rrn,7,6)|| substr(pan,1,6) || substr(pan,16,4))"
			+ " from RupayAllDisputes where substr(dum1,1,5)=:frmdate)",nativeQuery=true)
	public List<HostIT> getHostDisputesList (@Param("frmdate") String frmdate);
	
}