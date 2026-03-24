package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.ATMChargebacks;

@Repository
public interface ATMChargebacksRepository extends CrudRepository<ATMChargebacks,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where atmid=:bnaid and txnChannel=:txnChannel and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport001(@Param("bnaid") String bnaid
    		,@Param("txnChannel") String txnChannel);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:todate and txnChannel=:txnChannel and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport010(@Param("todate") String todate
    		,@Param("txnChannel") String txnChannel);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:todate and atmid=:bnaid and txnChannel=:txnChannel and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport011(@Param("todate") String todate,@Param("bnaid") String bnaid
    		,@Param("txnChannel") String txnChannel);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:frmdate and txnChannel=:txnChannel and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport100(@Param("frmdate") String frmdate,@Param("txnChannel") String txnChannel);

	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:frmdate and atmid=:bnaid and txnChannel=:txnChannel and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport101(@Param("frmdate") String frmdate
    		,@Param("bnaid") String bnaid,@Param("txnChannel") String txnChannel);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where (recondate between :frmdate and :todate) and txnChannel=:txnChannel  and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport110(@Param("frmdate") String frmdate
    		,@Param("todate") String todate,@Param("txnChannel") String txnChannel);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where atmid=:bnaid and (recondate between :frmdate and :todate) and txnChannel=:txnChannel and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMClaimReport111(@Param("frmdate") String frmdate
    		,@Param("todate") String todate,@Param("bnaid") String bnaid,@Param("txnChannel") String txnChannel);
	
	
	
	
	/////////////////////FULL CLAIMS
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where atmid=:bnaid and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport001(@Param("bnaid") String bnaid);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:todate and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport010(@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:todate and atmid=:bnaid and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport011(@Param("todate") String todate,@Param("bnaid") String bnaid);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:frmdate and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport100(@Param("frmdate") String frmdate);

	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where recondate=:frmdate and atmid=:bnaid and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport101(@Param("frmdate") String frmdate
    		,@Param("bnaid") String bnaid);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where (recondate between :frmdate and :todate) and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport110(@Param("frmdate") String frmdate
    		,@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from ATMChargebacks where atmid=:bnaid and (recondate between :frmdate and :todate) and settleStatus<>'DELETED'",
            nativeQuery=true
    )
    public List<ATMChargebacks> getATMALLClaimReport111(@Param("frmdate") String frmdate
    		,@Param("todate") String todate,@Param("bnaid") String bnaid);


}
