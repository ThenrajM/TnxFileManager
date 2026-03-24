package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.LastStanReport;

public interface LastStanReportRepository extends CrudRepository<LastStanReport,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "delete FROM LastStanReport where tDate=:txdate",
            nativeQuery=true
    )
    public void lastStanDelete(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into LastStanReport(atmid,location,eodPerformance,tDate,tTime,cashBefore,cashLoad,cashAfter) " + 
			"(Select atmid,location,typeOfVisit,concat(substr(DATE1,7,4),substr(DATE1,4,2),substr(DATE1,1,2)),time,bClsAmt,dispAmt,clsAmt from CRACLStatus where hopperNo='5' " +   
			"and DATE1=:txdate)",
            nativeQuery=true
    )
    public void lastStanInsert(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "Update LastStanReport a set a.lastStan= " + 
			"(select cast(min(substr(b.stan,2,length(b.stan))) as signed) from SwitchIT b where b.pcode in " + 
			"('970011','970012','970013','970014','970031','970032','970033','970034', " + 
			"'870000','870009','870100','870300') " + 
			"and (substr(b.entityId,1,3)='KBL') and (b.originicid='A03' or b.originicid='A01') and b.txndate=:txdate " + 
			"and a.atmid=b.entityId " + 
			"group by b.entityId) where a.tDate=:txdate1",
            nativeQuery=true
    )
    public void lastStanUpdate1(@Param("txdate") String txdate,@Param("txdate1") String txdate1);
	
	@Modifying
	@Transactional
	@Query(value = "Update LastStanReport set lastStan=0 where ((lastStan is null) " + 
			"or eodPerformance='No Loading / No EOD') and tDate=:txdate",
            nativeQuery=true
    )
    public void lastStanUpdate2(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update LastStanReport set " + 
			       "tDate=concat(substr(tdate,7,4),substr(tDate,4,2),substr(tDate,1,2))",
            nativeQuery=true
    )
    public void lastStanUpdate3();
	
	@Modifying
	@Transactional
	@Query(value = "update LastStanReport set eodPerformance='loading/CbrDispZero' " + 
			       "where cashLoad='0' and eodPerformance='Loading' and tDate=:txdate",
            nativeQuery=true
    )
    public void lastStanUpdate4(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "select @atm\\:=atmid as atmid, " + 
			"@var\\:=(select max(tDate) from LastStanReport where tDate<:currDate " + 
			"and (eodPerformance='Loading' or eodPerformance='Only EOD' " + 
			"or eodPerformance='Cash Removal') and lastStan<>'0' and atmid=@atm) as frmDate, " + 
			"max(case when @var=tDate then lastStan else 0 end) as fromStan, " + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan " + 
			"from LastStanReport where (eodPerformance='Loading' or eodPerformance='Only EOD' " + 
			"or eodPerformance='Cash Removal') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanOld(@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select @atm\\:=atmid as atmid, " + 
			"@var\\:=(select max(tDate) from LastStanReport where tDate<:currDate " + 
			"and (eodPerformance='Loading' or eodPerformance='Only EOD' " + 
			"or eodPerformance='Cash Removal') and lastStan<>'0' and atmid=@atm) as frmDate, " + 
			"max(case when @var=tDate then lastStan else 0 end) as fromStan, " + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan " + 
			"from LastStanReport where atmid=:entityId and (eodPerformance='Loading' or eodPerformance='Only EOD' " + 
			"or eodPerformance='Cash Removal') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStan1Old(@Param("entityId") String entityId,@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid, " + 
			"max(case when tDate= " + 
			"(select max(tDate) from LastStanReport where tDate<:currDate " + 
			"and (eodPerformance='Loading' " + 
			"or eodPerformance='Only EOD' or eodPerformance='Cash Removal')) " + 
			"then lastStan else 0 end) as fromStan, " + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan " + 
			"from LastStanReport where (eodPerformance='Loading' " + 
			"or eodPerformance='Only EOD' or eodPerformance='Cash Removal') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanOldVer1(@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid," + 
			"max(case when tDate<:currDate then lastStan else 0 end) as fromStan," + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan " + 
			"from LastStanReport where (eodPerformance='Loading' or eodPerformance='Only EOD' or eodPerformance='Cash Removal') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStan(@Param("currDate") String currDate);
	
	
	  @Modifying
	  
	  @Transactional
	  
	  @Query(value = "select atmid," +
	  "max(case when tDate<:currDate then concat(tDate,'|',lastStan) else 0 end) as fromStan,"
	+ "max(case when tDate=:currDate then lastStan else 0 end) as toStan " +
	  "from LastStanReport where (eodPerformance='Loading' or eodPerformance='Only EOD' or eodPerformance='Cash Removal') "
    + "group by atmid", nativeQuery=true ) 
	  public List<Object> getFromStanToStanUDPATE(@Param("currDate") String currDate);
	 
	
	@Modifying
	@Transactional
	@Query(value = "select atmid, " + 
			"max(case when tDate<:currDate then lastStan " + 
			"else 0 end) as fromStan " + 
			"from LastStanReport where (eodPerformance='Loading' or eodPerformance='Only EOD' or eodPerformance='Cash Removal') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanFORGLCBR(@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid, " + 
			"max(case when tDate=:currDate then concat(lastStan,'|',eodPerformance) " + 
			"else concat(0,'|NEWATM') end) as fromStan " + 
			"from LastStanReport " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanFORGLCBR2(@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select " + 
			"max(case when tDate<:currDate then concat(tDate,'|',lastStan) else 0 end) as fromStan, "    + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan "       + 
			"from LastStanReport where atmid=:entityId and (eodPerformance='Loading' " + 
			"or eodPerformance='Only EOD' " + 
			"or eodPerformance='Cash Removal')",
            nativeQuery=true
    )
    public List<Object> getFromStanToStan1(@Param("entityId") String entityId,@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select " + 
			"max(case when tDate<:currDate then lastStan else 0 end) as fromStan, "    + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan "       + 
			"from LastStanReport where atmid=:entityId and (eodPerformance='Loading' " + 
			"or eodPerformance='Only EOD' " + 
			"or eodPerformance='Cash Removal')",
            nativeQuery=true
    )
    public List<Object> getFromStanToStan1OLD(@Param("entityId") String entityId,@Param("currDate") String currDate);
	
	@Modifying
	@Transactional
	@Query(value = "select atmid," + 
			"max(case when tDate=:prvDate then lastStan else 0 end) as fromStan," + 
			"max(case when tDate=:currDate then lastStan else 0 end) as toStan " + 
			"from LastStanReport where (eodPerformance='Loading' or eodPerformance='Only EOD') " + 
			"group by atmid",
            nativeQuery=true
    )
    public List<Object> getFromStanToStanOld(@Param("prvDate") String prvDate,@Param("currDate") String currDate);
	
	@Query(value = "select * from LastStanReport",nativeQuery=true)
	public List<LastStanReport> getLastStan();
	
	@Query(value = "select * from LastStanReport where (tDate between :fromdate and :todate)",nativeQuery=true)
	public List<LastStanReport> getLastStanDateRange(@Param("fromdate") String fromdate,@Param("todate") String todate);
	
	@Query(value = "select * from LastStanReport where (tDate between :fromdate and :todate) and atmid=:atmid",nativeQuery=true)
	public List<LastStanReport> getLastStanDateRangeATMID(@Param("fromdate") String fromdate,@Param("todate") String todate,@Param("atmid") String atmid);
	
	@Query(value = "SELECT * FROM LastStanReport " + 
			"where atmId=:atmId  and tDate=:tDate and lastStan=:lastStan",nativeQuery = true)
	public LastStanReport getOldImg(@Param("atmId") String atmId,@Param("tDate") String tDate,@Param("lastStan")String lastStan);
	
	@Query(value = "select * from LastStanReport " + 
			       "where (eodPerformance='Loading' or eodPerformance='Only EOD') "+
			       "and tDate=:tDate",nativeQuery = true)
	public List<LastStanReport> getLastStanReport(@Param("tDate") String tDate);
}
