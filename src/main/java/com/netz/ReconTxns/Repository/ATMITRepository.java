package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.ATMIT;

public interface ATMITRepository extends CrudRepository<ATMIT, Integer> 
{
	@Transactional
	@Query(value = "SELECT * FROM ATMIT t WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (t.rrn= :rrn) and (t.amount= :amount) and (t.cardNum= :cardNum) and (t.originalTxnType='CWDR' or t.originalTxnType='NFS-CWDR') ",
            nativeQuery=true
    )
    public List<ATMIT> getRevTxns(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("rrn") String rrn,@Param("amount") String amount,@Param("cardNum") String cardNum);
	
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM ATMIT WHERE (manualEntry = 'T' ) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public void removeManualTxns(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM ATMIT WHERE (manualEntry = 'T' ) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public List<ATMIT> getManualTxns(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "Select * from ATMIT where (originalTxnType='CWRR'or originalTxnType='NFS-CWRR') and receiveddate=:date ",
            nativeQuery=true
    )
    public List<ATMIT> getRevRespTxns(@Param("date") String date);
	
	
	@Transactional
	@Query(value = "select sum(cast(amount as unsigned integer)) from ATMIT where entityId=:entityId and txntype='W' " + 
			"and (stan between :frmStan and :toStan)",
            nativeQuery=true
    )
    public String getSumAmountFrStan(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Query(value = "SELECT * FROM ATMIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public List<ATMIT> findByTitle(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM ATMIT WHERE (txntype = 'W' ) "
			+ "and (respCode<>'0')",
            nativeQuery=true
    )
    public void removeFailedTxns();
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM ATMIT WHERE (txntype = 'W' ) "
			+ "and (respCode<>'0')",
            nativeQuery=true
    )
    public List<ATMIT> getFailedTxns();
	
	
	@Query(value = "SELECT * FROM ATMIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (CONCAT(t.entityId,t.txndate,t.txntime)= :entKey)"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public ATMIT findKeyPair(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate,@Param("entKey") String entKey);
	
	@Modifying
	@Transactional
	@Query(value="update ATMIT a, TempChildA01H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentA01H01();
	
	@Modifying
	@Transactional
	@Query(value="update ATMIT a, TempChildA01NF1 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentA01NF1();

	
	@Query(value = "SELECT * FROM ATMIT t WHERE (t.txndate between :frmdate and :todate)"
			+ "and (t.txntime between :frmtime and :totime)"
			+ "and (t.amount = :amnt)"
			+ "ORDER by t.txnDate,t.txntime,t.entityId asc",
            nativeQuery=true)
    public List<ATMIT> oTabSave(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmtime") String frmtime,
    		@Param("totime") String totime,@Param("amnt") String amnt);
	
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table ATMIT fields terminated by ','",
            nativeQuery=true
    )
	public void loadAtmData(@Param("path") String path);
	
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from ATMIT where (oReconday= :rDay or oReconday='0000') and (reconDate<=:rDay) "
			+ "and (originicid = 'A01') and (desticid = :ent ) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<ATMIT> atmOrgStat(@Param("rDay") String rDay,@Param("ent") String ent);
	
	@Modifying
	@Transactional
	@Query(value = "insert into ATMITHist(`ATMITHist`.`sno`,`ATMITHist`.`amount`,`ATMITHist`.`byWhom`,`ATMITHist`.`cardNum`,`ATMITHist`.`dReconStatus`,`ATMITHist`.`dUpdCount`,`ATMITHist`.`defaultcurr`,`ATMITHist`.`desticid`,`ATMITHist`.`entityId`,`ATMITHist`.`extractedFrom`,`ATMITHist`.`forwardTo`,`ATMITHist`.`i_a`,`ATMITHist`.`instid`,`ATMITHist`.`KEYID`,`ATMITHist`.`oReconStatus`,`ATMITHist`.`oUpdCount`,`ATMITHist`.`originicid`,`ATMITHist`.`receivedFrm`,`ATMITHist`.`receiveddate`,`ATMITHist`.`reconStage`,`ATMITHist`.`recondate`,`ATMITHist`.`remarks`,`ATMITHist`.`rrn`,`ATMITHist`.`stan`,`ATMITHist`.`txndate`,`ATMITHist`.`txnid`,`ATMITHist`.`txntime`,`ATMITHist`.`txntype`,`ATMITHist`.`dParamMatch`,`ATMITHist`.`oParamMatch`,`ATMITHist`.`dReconday`,`ATMITHist`.`oReconday`,`ATMITHist`.`correction`,`ATMITHist`.`CDecDate`,`ATMITHist`.`Checker`,`ATMITHist`.`MDecDate`,`ATMITHist`.`Maker`,`ATMITHist`.`revisedDate`,`ATMITHist`.`fee`,`ATMITHist`.`encPan`)" + 
			"SELECT`ATMIT`.`sno`,`ATMIT`.`amount`,`ATMIT`.`byWhom`,`ATMIT`.`cardNum`,`ATMIT`.`dReconStatus`,`ATMIT`.`dUpdCount`,`ATMIT`.`defaultcurr`,`ATMIT`.`desticid`,`ATMIT`.`entityId`,`ATMIT`.`extractedFrom`,`ATMIT`.`forwardTo`,`ATMIT`.`i_a`,`ATMIT`.`instid`,`ATMIT`.`KEYID`,`ATMIT`.`oReconStatus`,`ATMIT`.`oUpdCount`,`ATMIT`.`originicid`,`ATMIT`.`receivedFrm`,`ATMIT`.`receiveddate`,`ATMIT`.`reconStage`,`ATMIT`.`recondate`,`ATMIT`.`remarks`,`ATMIT`.`rrn`,`ATMIT`.`stan`,`ATMIT`.`txndate`,`ATMIT`.`txnid`,`ATMIT`.`txntime`,`ATMIT`.`txntype`,`ATMIT`.`dParamMatch`,`ATMIT`.`oParamMatch`,`ATMIT`.`dReconday`,`ATMIT`.`oReconday`,`ATMIT`.`correction`,`ATMIT`.`CDecDate`,`ATMIT`.`Checker`,`ATMIT`.`MDecDate`,`ATMIT`.`Maker`,`ATMIT`.`revisedDate`,`ATMIT`.`fee`,`ATMIT`.`encPan`" + 
			"FROM `ReconTxns`.`ATMIT` where oReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHist(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from ATMIT where oReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEnd(@Param("rDay") String rDay);
	
}
