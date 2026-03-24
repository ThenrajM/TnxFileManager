package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.BNALastStanReport;

@Repository
public interface BNALastStanReportRepository extends CrudRepository<BNALastStanReport,Integer>
{
	@Modifying
	@Transactional
	@Query(value = "select * from BNALastStanReport where tDate=:tDate",
            nativeQuery=true
    )
    public List<BNALastStanReport> getAllvalues(@Param("tDate") String tDate);
	
	@Query(value = "select * from BNALastStanReport where tDate=:tDate and atmid=:atmid",
            nativeQuery=true
    )
    public List<BNALastStanReport> getBNALastStanValueUsingATM(@Param("tDate") String tDate,@Param("atmid") String atmid);
	
	@Query(value = "select * from BNALastStanReport where tDate=:tDate",
            nativeQuery=true
    )
    public List<BNALastStanReport> getBNALastStanValue(@Param("tDate") String tDate);
	
	@Query(value = "select * from BNALastStanReport where tDate<:tDate and eodPerformance='EOD' and atmid=:atmid order by sno desc limit 1",
            nativeQuery=true
    )
    public BNALastStanReport getLastStanValue(@Param("tDate") String tDate,@Param("atmid") String atmid);
	
	@Query(value = "select * from BNALastStanReport where tDate>:tDate and eodPerformance='EOD' and atmid=:atmid order by sno asc limit 1",
            nativeQuery=true
    )
    public BNALastStanReport getNextStanValue(@Param("tDate") String tDate,@Param("atmid") String atmid);
		
	@Modifying
	@Transactional
	@Query(value = "select atmid," + 
			"max(case when tDate<:currDate then concat(tDate,'|',currStan) else 000000 end) as fromStan," + 
			"max(case when tDate=:currDate then currStan else 000000 end) as toStan,"+
		    "max(case when tDate=:currDate then cashBefore else 0 end) as cashBefore " + 
			"from BNALastStanReport where (eodPerformance='EOD') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanBNANEW(@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid," + 
			"max(case when tDate<:currDate then concat(tDate,'|',lastStan) else 000000 end) as fromStan," + 
			"max(case when tDate=:currDate then lastStan else 000000 end) as toStan,"+
		    "max(case when tDate=:currDate then cashBefore else 0 end) as cashBefore " + 
			"from BNALastStanReport where (eodPerformance='EOD') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanBNAFORDEP(@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid," + 
			"max(case when tDate<:currDate then concat(tDate,'|',currStan) else 000000 end) as fromStan," + 
			"max(case when tDate=:currDate then currStan else 000000 end) as toStan,"+
		    "max(case when tDate<:currDate then concat(substr(tDate,7,2),'-',substr(tDate,5,2),'-',substr(tDate,1,4)) else 0 end) as lastDate, " + 
		    "max(case when tDate=:currDate then cashBefore else 0 end) as cashBefore " + 
			"from BNALastStanReport where (eodPerformance='EOD') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanBNANEWOLD(@Param("currDate") String currDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update KblReconTxns.ATMLastStan set txndate=replace(txndate,'/','') where txndate=:txndateval",
            nativeQuery=true
    )
    public void initialStanUpd(@Param("txndateval") String txndateval);
	
	@Modifying
	@Transactional
	@Query(value = "delete FROM BNALastStanReport where tDate=:dateYFNS",
            nativeQuery=true
    )
    public void deleteBNALastStan(@Param("dateYFNS") String dateYFNS);
	
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNALastStanReport(atmid,location,activityType,tDate,tTime, " + 
			"cashBefore,cashLoad,cashAfter,currStan,lastStan,lastStanDate) " + 
			"(Select atmid,location,typeOfVisit,concat(substr(DATE1,7,4), " + 
			"substr(DATE1,4,2),substr(DATE1,1,2)),lastTxnTime,bClsAmt,loadAmt,clsAmt,"+
			"'000000',lastTxnNo,lastTxnDate " + 
			"from BNACRACLStatus where hopperNo='5' " + 
			"and DATE1=:dateDFWS)",
            nativeQuery=true
    )
    public void insertBNALastStan(@Param("dateDFWS") String dateDFWS);
	
	@Modifying
	@Transactional
	@Query(value = "update BNALastStanReport a set a.currStan= " + 
			"(select (max(b.lastStan)) from ATMLastStan b where b.atmid=a.atmid and b.lastStan<>'' " + 
			"and b.txndate=:dateDFNS) where a.tDate=:dateYFNS and a.currStan='000000'" + 
			"and cashBefore<>'0.0'",
            nativeQuery=true
    )//"'870000','870009','870100','870300') " + 
    public void updateBNALastStan1(@Param("dateYFNS") String dateYFNS,@Param("dateDFNS") String dateDFNS);
	
	@Modifying
	@Transactional
	@Query(value = "update BNALastStanReport a set a.currStan='000000' where a.currStan is null "
			+ "and a.tDate=:dateYFNS",
            nativeQuery=true
    )
    public void updateBNALastStan2(@Param("dateYFNS") String dateYFNS);
	
	@Modifying
	@Transactional
	@Query(value = "update BNALastStanReport a set a.currStan='000000' where a.currStan='0' "
			+ "and a.tDate=:dateYFNS",
            nativeQuery=true
    )
    public void updateBNALastStan3(@Param("dateYFNS") String dateYFNS);
	
	@Modifying
	@Transactional
	@Query(value = "Update BNALastStanReport a set a.currStan= " + 
			"(select cast(min(substr(b.stan,2,length(b.stan))) as signed) from SwitchIT b " + 
			"where b.pcode in " + 
			"('970011','970012','970013','970014','970031','970032','970033','970034') " + 
			//"'870000','870009','870100','870300') " + 
			"and (substr(b.entityId,1,3)='KBN') and " + 
			"(b.originicid='A03' or b.originicid='A02') and b.txndate=:JulianDate " + 
			"and a.atmid=b.entityId " + 
			"group by b.entityId) where a.currStan='000000' and a.tDate=:dateYFNS",
            nativeQuery=true
    )
    public void updateBNALastStan4(@Param("JulianDate") String JulianDate,@Param("dateYFNS") String dateYFNS);
	
	
	@Modifying
	@Transactional
	@Query(value = "update BNALastStanReport a set a.currStan='000000' where a.currStan is null "
			+ "and a.tDate=:dateYFNS",
            nativeQuery=true
    )
    public void updateBNALastStan5(@Param("dateYFNS") String dateYFNS);
	
	@Modifying
	@Transactional
	@Query(value = "update KblReconTxns.BNALastStanReport a " + 
			"join KblReconMaster.AtmMaster b " + 
			"on a.atmid=b.atmid " + 
			"set a.accNum=b.cashInAtmAcNo where tDate=:dateYFNS",
            nativeQuery=true
    )
    public void updateBNALastStan6(@Param("dateYFNS") String dateYFNS);
	
	@Modifying
	@Transactional
	@Query(value = "update KblReconTxns.BNALastStanReport a " + 
			"join KblReconTxns.BNABranchDeposit b " + 
			"on a.accNum=b.accNum " + 
			"set a.branchCash=b.evacuatedAmt where a.tDate=:dateYFNS "+
		    "and a.activityType<>'Vaulting' and trim(b.filedate)=:dateDFWS",
            nativeQuery=true
    )
    public void updateBNALastStan7(@Param("dateYFNS") String dateYFNS,@Param("dateDFWS") String dateDFWS);
	
	@Modifying
	@Transactional
	@Query(value = "update BNALastStanReport set eodPerformance= " + 
			"(case when (cashBefore='0.0') " + 
			"then 'NO EOD' else 'EOD' end) " + 
			"where tDate=:dateYFNS and activityType='Vaulting'",
            nativeQuery=true
    )
    public void updateBNALastStan8(@Param("dateYFNS") String dateYFNS);
	
	@Modifying
	@Transactional
	@Query(value = "update BNALastStanReport set eodPerformance= " + 
			"(case when (branchCash='0.0' or branchCash='0') " + 
			"then 'NO EOD' else 'EOD' end) " + 
			"where tDate=:dateYFNS and activityType<>'Vaulting'",
            nativeQuery=true
    )
    public void updateBNALastStan9(@Param("dateYFNS") String dateYFNS);
	
	
	
	
	
	
	
	
	
	////////////GET BNA DETAILS BOOLEAN
	
	
	@Query(value = "select * from BNALastStanReport where tDate=:frmdate",
            nativeQuery=true
    )
    public List<BNALastStanReport> getBNALastStanVal00(@Param("frmdate") String frmdate);
	
	@Query(value = "select * from BNALastStanReport where tDate=:frmdate and atmid=:bnaId",
            nativeQuery=true
    )
    public List<BNALastStanReport> getBNALastStanVal01(@Param("frmdate") String frmdate,@Param("bnaId") String bnaId);
	
	@Query(value = "select * from BNALastStanReport where (tDate between :frmdate and :todate)",
            nativeQuery=true
    )
    public List<BNALastStanReport> getBNALastStanVal10(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value = "select * from BNALastStanReport where (tDate between :frmdate and :todate) and atmid=:bnaId",
            nativeQuery=true
    )
    public List<BNALastStanReport> getBNALastStanVal11(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("bnaId") String bnaId);
}
