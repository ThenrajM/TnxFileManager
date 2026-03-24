package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.NFSIT;

public interface NFSITRepository extends CrudRepository<NFSIT, Integer> 
{
	@Query(value = "SELECT * FROM NFSIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public List<NFSIT> findByTitle(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from NFSIT where receiveddate=:curRecDate "
			+ "and originalTxnType='04' and originicid='A01' and desticid='NF1' and originalRespCode='00' and extractedFrom like '%ACQRPKTB%'",
            nativeQuery=true
    )
    public Double getNFSKBLTotals(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from NFSIT where receiveddate=:curRecDate "
			+ "and originalTxnType='04' and originicid='A02' and desticid='NF1' and originalRespCode='00' and extractedFrom like '%ACQRPKTB%'",
            nativeQuery=true
    )
    public Double getNFSKBNATotals(@Param("curRecDate") String curRecDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM NFSIT where originalTxnType='04' and originalRespCode<>'00' and receiveddate=:date",
            nativeQuery=true
    )
    public void removeFailed(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM NFSIT where originalTxnType='04' and originalRespCode<>'00' and receiveddate=:date",
            nativeQuery=true
    )
    public List<NFSIT> getFailed(@Param("date") String date);
	
	@Query(value = "SELECT * FROM NFSIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (CONCAT(t.entityId,t.txndate,t.txntime)= :entKey)"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public NFSIT findKeyPair(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate,@Param("entKey") String entKey);
	
	@Modifying
	@Transactional
	@Query(value="update NFSIT a, TempChildNF1H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGNF1H01();
	
	@Modifying
	@Transactional
	@Query(value="update NFSIT a, TempChildA01NF1 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTA01NF1();
	
	@Query(value = "SELECT * FROM NFSIT t WHERE (t.txndate between :frmdate and :todate)"
			+ "and (t.txntime between :frmtime and :totime)"
			+ "and (t.amount = :amnt)"
			+ "ORDER by t.txnDate,t.txntime,t.entityId asc",
            nativeQuery=true)
    public List<NFSIT> oTabSave(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmtime") String frmtime,
    		@Param("totime") String totime,@Param("amnt") String amnt);
	
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table NFSIT fields terminated by ','",
            nativeQuery=true
    )
	public void loadNfsData(@Param("path") String path);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from NFSIT where (oReconday=:rDay or oReconday='0000') and (reconDate<=:rDay) "
			+ "and (originicid = 'NF1') and (desticid=:ent) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<NFSIT> nfsOrgStat(@Param("rDay") String rDay,@Param("ent") String ent);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from NFSIT where (dReconday=:rDay or dReconday='0000') and (reconDate<=:rDay) "
			+ "and (originicid =:ent) and (desticid= 'NF1')ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<NFSIT> nfsDestStat(@Param("rDay") String rDay,@Param("ent") String ent);

	@Modifying
	@Transactional
	@Query(value = "insert into NFSITHist(`NFSITHist`.`sno`,`NFSITHist`.`amount`,`NFSITHist`.`byWhom`,`NFSITHist`.`cardNum`,`NFSITHist`.`dReconStatus`,`NFSITHist`.`dUpdCount`,`NFSITHist`.`defaultcurr`,`NFSITHist`.`desticid`,`NFSITHist`.`entityId`,`NFSITHist`.`extractedFrom`,`NFSITHist`.`forwardTo`,`NFSITHist`.`i_a`,`NFSITHist`.`instid`,`NFSITHist`.`KEYID`,`NFSITHist`.`oReconStatus`,`NFSITHist`.`oUpdCount`,`NFSITHist`.`originicid`,`NFSITHist`.`receivedFrm`,`NFSITHist`.`receiveddate`,`NFSITHist`.`reconStage`,`NFSITHist`.`recondate`,`NFSITHist`.`remarks`,`NFSITHist`.`rrn`,`NFSITHist`.`stan`,`NFSITHist`.`txndate`,`NFSITHist`.`txnid`,`NFSITHist`.`txntime`,`NFSITHist`.`txntype`,`NFSITHist`.`dParamMatch`,`NFSITHist`.`oParamMatch`,`NFSITHist`.`dReconday`,`NFSITHist`.`oReconday`,`NFSITHist`.`correction`,`NFSITHist`.`CDecDate`,`NFSITHist`.`Checker`,`NFSITHist`.`MDecDate`,`NFSITHist`.`Maker`,`NFSITHist`.`revisedDate`,`NFSITHist`.`fee`,`NFSITHist`.`encPan`)" + 
			"SELECT`NFSIT`.`sno`,`NFSIT`.`amount`,`NFSIT`.`byWhom`,`NFSIT`.`cardNum`,`NFSIT`.`dReconStatus`,`NFSIT`.`dUpdCount`,`NFSIT`.`defaultcurr`,`NFSIT`.`desticid`,`NFSIT`.`entityId`,`NFSIT`.`extractedFrom`,`NFSIT`.`forwardTo`,`NFSIT`.`i_a`,`NFSIT`.`instid`,`NFSIT`.`KEYID`,`NFSIT`.`oReconStatus`,`NFSIT`.`oUpdCount`,`NFSIT`.`originicid`,`NFSIT`.`receivedFrm`,`NFSIT`.`receiveddate`,`NFSIT`.`reconStage`,`NFSIT`.`recondate`,`NFSIT`.`remarks`,`NFSIT`.`rrn`,`NFSIT`.`stan`,`NFSIT`.`txndate`,`NFSIT`.`txnid`,`NFSIT`.`txntime`,`NFSIT`.`txntype`,`NFSIT`.`dParamMatch`,`NFSIT`.`oParamMatch`,`NFSIT`.`dReconday`,`NFSIT`.`oReconday`,`NFSIT`.`correction`,`NFSIT`.`CDecDate`,`NFSIT`.`Checker`,`NFSIT`.`MDecDate`,`NFSIT`.`Maker`,`NFSIT`.`revisedDate`,`NFSIT`.`fee`,`NFSIT`.`encPan`" + 
			"FROM `ReconTxns`.`NFSIT` where dReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHistDEST(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from NFSIT where dReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEndDEST(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "insert into NFSITHist(`NFSITHist`.`sno`,`NFSITHist`.`amount`,`NFSITHist`.`byWhom`,`NFSITHist`.`cardNum`,`NFSITHist`.`dReconStatus`,`NFSITHist`.`dUpdCount`,`NFSITHist`.`defaultcurr`,`NFSITHist`.`desticid`,`NFSITHist`.`entityId`,`NFSITHist`.`extractedFrom`,`NFSITHist`.`forwardTo`,`NFSITHist`.`i_a`,`NFSITHist`.`instid`,`NFSITHist`.`KEYID`,`NFSITHist`.`oReconStatus`,`NFSITHist`.`oUpdCount`,`NFSITHist`.`originicid`,`NFSITHist`.`receivedFrm`,`NFSITHist`.`receiveddate`,`NFSITHist`.`reconStage`,`NFSITHist`.`recondate`,`NFSITHist`.`remarks`,`NFSITHist`.`rrn`,`NFSITHist`.`stan`,`NFSITHist`.`txndate`,`NFSITHist`.`txnid`,`NFSITHist`.`txntime`,`NFSITHist`.`txntype`,`NFSITHist`.`dParamMatch`,`NFSITHist`.`oParamMatch`,`NFSITHist`.`dReconday`,`NFSITHist`.`oReconday`,`NFSITHist`.`correction`,`NFSITHist`.`CDecDate`,`NFSITHist`.`Checker`,`NFSITHist`.`MDecDate`,`NFSITHist`.`Maker`,`NFSITHist`.`revisedDate`,`NFSITHist`.`fee`,`NFSITHist`.`encPan`)" + 
			"SELECT`NFSIT`.`sno`,`NFSIT`.`amount`,`NFSIT`.`byWhom`,`NFSIT`.`cardNum`,`NFSIT`.`dReconStatus`,`NFSIT`.`dUpdCount`,`NFSIT`.`defaultcurr`,`NFSIT`.`desticid`,`NFSIT`.`entityId`,`NFSIT`.`extractedFrom`,`NFSIT`.`forwardTo`,`NFSIT`.`i_a`,`NFSIT`.`instid`,`NFSIT`.`KEYID`,`NFSIT`.`oReconStatus`,`NFSIT`.`oUpdCount`,`NFSIT`.`originicid`,`NFSIT`.`receivedFrm`,`NFSIT`.`receiveddate`,`NFSIT`.`reconStage`,`NFSIT`.`recondate`,`NFSIT`.`remarks`,`NFSIT`.`rrn`,`NFSIT`.`stan`,`NFSIT`.`txndate`,`NFSIT`.`txnid`,`NFSIT`.`txntime`,`NFSIT`.`txntype`,`NFSIT`.`dParamMatch`,`NFSIT`.`oParamMatch`,`NFSIT`.`dReconday`,`NFSIT`.`oReconday`,`NFSIT`.`correction`,`NFSIT`.`CDecDate`,`NFSIT`.`Checker`,`NFSIT`.`MDecDate`,`NFSIT`.`Maker`,`NFSIT`.`revisedDate`,`NFSIT`.`fee`,`NFSIT`.`encPan`" + 
			"FROM `ReconTxns`.`NFSIT` where oReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHistORG(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from NFSIT where oReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEndORG(@Param("rDay") String rDay);
	
	@Transactional
	@Query(value = "select max(sno) from NFSIT",
            nativeQuery=true
    )
	public int getMaxSno();
	
	
	@Transactional
	@Query(value = "select * from NFSIT where entityId=:entityId and substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<NFSIT> ejDataQuery1(@Param("entityId") String  entityId,@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from NFSIT where entityId=:entityId and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<NFSIT> ejDataQuery2(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from NFSIT where entityId=:entityId and txndate=:frmDate and substr(stan,2,length(stan))=:stan)",nativeQuery=true)
	public List<NFSIT> ejDataQuery3(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from NFSIT where entityId=:entityId and txndate=:frmDate",nativeQuery=true)
	public List<NFSIT> ejDataQuery4(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select * from NFSIT where substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<NFSIT> ejDataQuery5(@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from NFSIT where (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<NFSIT> ejDataQuery6(
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from NFSIT where txndate=:frmDate and stan=:stan",nativeQuery=true)
	public List<NFSIT> ejDataQuery7(
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from NFSIT where txndate=:frmDate",nativeQuery=true)
	public List<NFSIT> ejDataQuery8(
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select sum(amount)*0.01 from NFSIT where receiveddate=:receiveddate " + 
			"and originalTxnType='04' " + 
			"and originalRespCode='00' " + 
			"and extractedFrom like '%ISSRPKTB%' ",nativeQuery=true)
	public Integer getNFSCashWDLBothCycles(@Param("receiveddate") String  receiveddate);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from NFSIT where receiveddate=:nextRecDate " + 
			"and txndate=:curRecDate and originalTxnType='04' " + 
			"and originalRespCode='00' and extractedFrom like '%ISSRPKTB%' ",nativeQuery=true)
	public Integer getNFSCF(@Param("curRecDate") String  curRecDate,@Param("nextRecDate") String nextRecDate);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from NFSIT where receiveddate=:curRecDate " + 
			"and txndate=:prvRecDate and originalTxnType='04' " + 
			"and originalRespCode='00' and extractedFrom like '%ISSRPKTB%' ",nativeQuery=true)
	public Integer getNFSBF(@Param("curRecDate") String  curRecDate,@Param("prvRecDate") String prvRecDate);
}
