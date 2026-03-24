package com.netz.ReconTxns.Repository;

import java.util.List;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayAllDisputes;


@Repository
public interface TMBRupayAllDisputesRepository extends CrudRepository<RupayAllDisputes, Integer>
{
	
	@Query(value="SELECT * FROM RupayAllDisputes where functionCode='450' and filedate=:date",nativeQuery=true)
	public List<RupayAllDisputes> getAllList1(@Param("date") String date);
	
	@Query(value="SELECT * FROM RupayAllDisputes where functionCode!='450' and filedate=:date",nativeQuery=true)
	public List<RupayAllDisputes> getAllList2(@Param("date") String date);
	
	@Query(value="SELECT * FROM RupayAllDisputes where filedate=:frmdate",nativeQuery=true)
	public List<RupayAllDisputes> getRupayDisputesList(@Param("frmdate") String frmdate);

	// Update ChargeBack 
	@Query(value="select * from RupayAllDisputes  where substr(dum1,1,5)<:frmdate and functionCode='450' and rrn in (select rrn from RupayAllDisputes where"
			+ " substr(dum1,1,5)<=:frmdate group by rrn having count(rrn)>1) order by rrn",nativeQuery=true)
	public List<RupayAllDisputes> getDisputeFullList(@Param("frmdate") String frmdate);
	
	@Query(value="select * from RupayAllDisputes where filedate=:frmdate and functionCode not in ('450','262')",nativeQuery=true)
	public List<RupayAllDisputes> getDisputeDayList(@Param("frmdate") String frmdate);


	// DisputeReports
	@Query(value="select * from RupayAllDisputes where functionCode in('450','470','465','273') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getChargeBack_Report(@Param("frmdate") String frmdate, @Param("todate") String todate);

	@Query(value="select * from RupayAllDisputes where functionCode in('680','681','682','683','803') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getGood_Faith(@Param("frmdate") String frmdate, @Param("todate") String todate);
	
	@Query(value="select * from RupayAllDisputes where functionCode in('471','473','474','475') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getPre_Arbitration(@Param("frmdate") String frmdate, @Param("todate") String todate);
	
	@Query(value="select * from RupayAllDisputes where functionCode in('266','267','268','762','763') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getADJ_Others(@Param("frmdate") String frmdate, @Param("todate") String todate);
	
	// Dispute Report With RRN
	@Query(value="select * from RupayAllDisputes where rrn=:RRN and functionCode in('450','470','465','273') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getChargeBack_ReportWithRRN(@Param("frmdate") String frmdate, @Param("todate") String todate
			,@Param("RRN") String RRN);

	@Query(value="select * from RupayAllDisputes where rrn=:RRN and functionCode in('680','681','682','683','803') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getGood_FaithWithRRN(@Param("frmdate") String frmdate, @Param("todate") String todate
			,@Param("RRN") String RRN);
	
	@Query(value="select * from RupayAllDisputes where rrn=:RRN and functionCode in('471','473','474','475') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getPre_ArbitrationWithRRN(@Param("frmdate") String frmdate, @Param("todate") String todate
			,@Param("RRN") String RRN);
	
	@Query(value="select * from RupayAllDisputes where rrn=:RRN and functionCode in('266','267','268','762','763') and (substr(dum1,1,5) between :frmdate and :todate)",nativeQuery=true)
	public List<RupayAllDisputes> getADJ_OthersWithRRN(@Param("frmdate") String frmdate, @Param("todate") String todate
			,@Param("RRN") String RRN);

}
