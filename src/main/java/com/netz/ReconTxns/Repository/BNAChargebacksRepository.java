package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.BNAChargebacks;

@Repository
public interface BNAChargebacksRepository extends CrudRepository<BNAChargebacks,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where bnaId=:bnaid and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport001(@Param("bnaid") String bnaid,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where recondate=:todate and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport010(@Param("todate") String todate,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where recondate=:todate and bnaId=:bnaid and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport011(@Param("todate") String todate,@Param("bnaid") String bnaid,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where recondate=:frmdate and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport100(@Param("frmdate") String frmdate,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);

	
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where recondate=:frmdate and bnaId=:bnaid and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport101(@Param("frmdate") String frmdate,@Param("bnaid") String bnaid,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where (recondate between :frmdate and :todate) and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport110(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);
	
	@Modifying
	@Transactional
	@Query(value = "select * from BNAChargebacks where bnaId=:bnaid and (recondate between :frmdate and :todate) and activityType=:txnType and settleStatus=:txnStatus ",
            nativeQuery=true
    )
    public List<BNAChargebacks> getBNAClaimReport111(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("bnaid") String bnaid,@Param("txnType") String txnType,@Param("txnStatus") String txnStatus);
}
