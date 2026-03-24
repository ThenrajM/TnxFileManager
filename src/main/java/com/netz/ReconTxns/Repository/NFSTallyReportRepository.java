package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.NFSTallyReport;

@Repository
public interface NFSTallyReportRepository extends CrudRepository<NFSTallyReport,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "delete from NFSTallyReport where fileDate=:txndate and iOrA=:iOrA",
            nativeQuery=true
    )
    public void deleteTallyEntry(@Param("txndate") String txndate,@Param("iOrA") String iOrA);
	
	@Query(value = "select * from NFSTallyReport where fileDate=:txndate",
            nativeQuery=true
    )
    public List<NFSTallyReport> getAllTally(@Param("txndate") String txndate);
    
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from NFSIT where txntype='W' " + 
			"and receiveddate=:txndate " + 
			"and i_a='A' " + 
			"and originalRespCode='00' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getNFSCountAcq(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from NFSIT where txntype='W' " + 
			"and receiveddate=:txndate " + 
			"and i_a='I' " + 
			"and originalRespCode='00' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getNFSCountIss(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(reqAmt) as signed)) is null then 0 else (cast(sum(reqAmt) as signed)) end) from NFSVERIFREVERSALS_2 " + 
			"where txndate=:txndate and acq='KTB' ", 
            nativeQuery=true
    )
    public List<Object[]> getNFSRevAcq(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(reqAmt) as signed)) is null then 0 else (cast(sum(reqAmt) as signed)) end) from NFSVERIFREVERSALS_2 " + 
			"where txndate=:txndate and iss='KTB' ",
            nativeQuery=true
    )
    public List<Object[]> getNFSRevIss(@Param("txndate") String txndate);
	
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where cbsFileDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and cOrD='C' " + 
			"order by txndate,txntime ",
            nativeQuery=true
    )
    public List<Object[]> getGLCrCountAcq(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where cbsFileDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and cOrD='D' " + 
			"order by txndate,txntime ",
            nativeQuery=true
    )
    public List<Object[]> getGLDrCountAcq(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where cbsFileDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and cOrD='C' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLCrCountIss(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where cbsFileDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and cOrD='D' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLDrCountIss(@Param("txndate") String txndate);
	
//////////////////////////////////////////////////////////	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountAcqDR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountAcqRR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate2 " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountAcqDR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate2 " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountAcqRR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
	
/////////////////////////////////////////////////////////////
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountIssDR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountIssRR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate2 " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountIssDR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate2 " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLNextCountIssRR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
////////////////////////////////////////////////////////////////
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountAcqDR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountAcqRR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate2 " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountAcqDR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate2 " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='A' " + 
			"and desticid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountAcqRR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
//////////////////////////////////////////////////////////
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountIssDR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'230000' "+
			"and cbsFileDate=:txndate " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountIssRR(@Param("txndate") String txndate);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate2 " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWDR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountIssDR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
	
	
	@Transactional
	@Query(value = "select (case when count(*) is null then 0 else count(*) end),(case when (cast(sum(amount) as signed)) is null then 0 else (cast(sum(amount) as signed)) end) from HostIT where txntime>'000000' "+
			"and cbsFileDate=:txndate2 " + 
			"and originalTxnDate=:txndate " + 
			"and txnType='W' " + 
			"and i_a='I' " + 
			"and originicid='NF1' " + 
			"and originalTxnType like '%CWRR%' " + 
			"order by txndate,txntime",
            nativeQuery=true
    )
    public List<Object[]> getGLPrvCountIssRR(@Param("txndate") String txndate,@Param("txndate2") String txndate2);
///////////////////////////////////	
}
