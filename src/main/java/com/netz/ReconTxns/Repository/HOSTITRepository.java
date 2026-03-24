package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.HostIT;

public interface HOSTITRepository extends CrudRepository<HostIT, Integer> 
{
	@Transactional
	@Query(value = "select * from HostIT where originicid='RP1' and receiveddate=:curRecDate1 " + 
			"order by sno desc limit 1",nativeQuery=true)
	public HostIT getDMSClosingBalance(@Param("curRecDate1") String curRecDate1);
	
	@Transactional
	@Query(value = "select * from HostIT WHERE txndate=:curRecDate1 " + 
			"and dum7='' and dum1='PRCR' AND dum8='' and (substr(cardNum,1,6)='652237' " + 
			"or substr(cardNum,1,6)='652329' or substr(cardNum,1,6)='817374') and creditacc='0013510200008801'",nativeQuery=true)
	public List<HostIT> GETOVERAGEQUERY(@Param("curRecDate1") String curRecDate1);
	
	@Transactional
	@Query(value = "select * from HostIT WHERE rrn in (select rrn from RUPAYIT where originalTxnType in (21,70) " + 
			"and substr(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and " + 
			"txndate=:curRecDate1 and substr(extractedFrom,1,2)='86' " + 
			"and dum6 in (select dum6 from RupayPresentmentTable))",nativeQuery=true)
	public List<HostIT> GETSHORTAGEQUERY(@Param("curRecDate1") String curRecDate1);
	
	@Query(value="select * from HostIT where manualEntry='T' and originicid='RP1' and receiveddate=:curRecDate ",nativeQuery=true)
	public List<HostIT> getManualEntryForTips(@Param("curRecDate") String curRecDate);
	
	@Query(value="select COUNT(*) from HostIT b where " + 
			"(substr(b.cardNum,1,6)='652237' or substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') and b.creditAcc='0013510200008801' " + 
			"and b.txndate=:curRecDate and b.originicid='RP1' and dum1 like '%PRCR%'",nativeQuery=true)
	public Integer getRPHOSTCountDR(@Param("curRecDate") String curRecDate);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			"(substr(stan,2,6) between :frmStan and :toStan) and originalTxnType like '%CRTR%'",nativeQuery=true)
	public String getBNAGLDEPOAmt1Old(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			 "(substr(stan,2,6)>=:frmStan and substr(stan,2,6)<=:toStan) and (txndate>=:frmdate and txndate<=:todate) "+
			 "and originalTxnType like '%CRTR%'",nativeQuery=true)
	public String getBNAGLDEPOAmt1OLD1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan
			,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			 "(concat(txndate,substr(stan,2,6)) between concat(:frmdate,:frmStan) and concat(:todate,:toStan)) "+
			 "and originalTxnType like '%CRTR%'",nativeQuery=true)
	public String getBNAGLDEPOAmt1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan
			,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " +
			"(substr(stan,2,6)>=:frmStan and substr(stan,2,6)<=:toStan) and (txndate>=:frmdate and txndate<=:todate) "+
			"and originalTxnType like '%CWDR%'",nativeQuery=true)
	public String getBNAGLCWDRAmt1OLD1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan
			,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " +
			"(concat(txndate,substr(stan,2,6)) between concat(:frmdate,:frmStan) and concat(:todate,:toStan)) "+
			"and originalTxnType like '%CWDR%'",nativeQuery=true)
	public String getBNAGLCWDRAmt1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan
			,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " +
			"(substr(stan,2,6)>=:frmStan and substr(stan,2,6)<=:toStan) and (txndate>=:frmdate and txndate<=:todate) "+
			"and originalTxnType like '%CWRR%'",nativeQuery=true)
	public String getBNAGLCWRRAmt1OLD1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan
			,@Param("frmdate") String frmdate,@Param("todate") String todate);

	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " +
			"(concat(txndate,substr(stan,2,6)) between concat(:frmdate,:frmStan) and concat(:todate,:toStan)) "+
			"and originalTxnType like '%CWRR%'",nativeQuery=true)
	public String getBNAGLCWRRAmt1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan
			,@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			"(substr(stan,2,6)<=:toStan) and originalTxnType like '%CRTR%' and txndate>=:eodDateCon ",nativeQuery=true)
	public String getBNAGLDEPOAmt2(@Param("entityId") String entityId,@Param("eodDateCon") String eodDateCon,@Param("toStan") String toStan);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			"(substr(stan,2,6) between :frmStan and :toStan) and originalTxnType like '%CWDR%'",nativeQuery=true)
	public String getBNAGLCWDRAmt1Old(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);

	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			"(substr(stan,2,6)<=:toStan) and originalTxnType like '%CWDR%' and txndate>=:eodDateCon ",nativeQuery=true)
	public String getBNAGLCWDRAmt2(@Param("entityId") String entityId,@Param("eodDateCon") String eodDateCon,@Param("toStan") String toStan);

	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			"(substr(stan,2,6) between :frmStan and :toStan) and originalTxnType like '%CWRR%'",nativeQuery=true)
	public String getBNAGLCWRRAmt1Old(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Query(value="select sum(cast(amount as signed)) from HostIT where entityId=:entityId and " + 
			"(substr(stan,2,6)<=:toStan) and originalTxnType like '%CWRR%' and txndate>=:eodDateCon ",nativeQuery=true)
	public String getBNAGLCWRRAmt2(@Param("entityId") String entityId,@Param("eodDateCon") String eodDateCon,@Param("toStan") String toStan);
	

	@Query(value="select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from HostIT b where " + 
			"(substr(b.cardNum,1,6)='652237' or substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') and b.creditAcc='0013510200008801' " + 
			"and b.txndate=:curRecDateNC and b.originicid='RP1' and dum1 like '%PRCR%'",nativeQuery=true)
	public Double getRPHOSTAmountDR(@Param("curRecDateNC") String curRecDateNC);
	

	@Query(value="select COUNT(*) from HostIT b where " + 
			"(substr(b.cardNum,1,6)='652237' or substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') and b.debitAcc='0013510200008801' " + 
			"and b.txndate=:curRecDate and b.originicid='RP1' and dum1 like '%PRRR%'",nativeQuery=true)
	public Integer getRPHOSTCountRR(@Param("curRecDate") String curRecDate);
	

	@Query(value="select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from HostIT b where " + 
			"(substr(b.cardNum,1,6)='652237' or substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') and b.debitAcc='0013510200008801' " + 
			"and b.txndate=:curRecDateNC and b.originicid='RP1' and dum1 like '%PRRR%'",nativeQuery=true)
	public Double getRPHOSTAmountRR(@Param("curRecDateNC") String curRecDateNC);
	
	
	@Modifying
	@Transactional
	@Query(value = "update HostIT b set b.sourceAmount= " + 
			"if( " + 
			"substr(b.amount,length(b.amount)-1,length(b.amount))='00', " + 
			"concat(substr(cast(b.amount as signed),1,length(cast(b.amount as signed))-2),'.', " + 
			"substr(b.amount,length(b.amount)-1,length(b.amount))), " + 
			"concat(substr(cast(b.amount as signed),1,length(cast(b.amount as signed))-2),'.', " + 
			"substr(b.amount,length(b.amount)-1,length(b.amount))) " + 
			") " + 
			"where (substr(b.cardNum,1,6)='652237' or substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') " + 
			"and b.txndate<=:curRecDate and b.originicid='RP1' and len(b.sourceAmount)<=0;",
            nativeQuery=true
    )
    public void updateRupayDMS4(@Param("curRecDate") String curRecDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update HostIT t set t.fee='R',t.encPan=:recddate WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (substr(t.stan,2,length(t.stan))= :rrn) and (t.amount= :amount) and (t.cardNum= :cardNum) and (t.originalTxnType like '%CWDR%') ",
            nativeQuery=true
    )
    public void getRevTxns(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("rrn") String rrn,@Param("amount") String amount,@Param("cardNum") String cardNum,@Param("recddate") String recddate);
	
	@Modifying
	@Transactional
	@Query(value = "update HostIT t set t.fee='R',t.encPan=:recddate WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (substr(t.stan,2,length(t.stan))= :rrn) and (t.amount= :amount) and (t.cardNum= :cardNum) and (t.originalTxnType like '%CWDR%') ",
            nativeQuery=true
    )
    public void getRevTxnsOldOld(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("rrn") String rrn,@Param("amount") String amount,@Param("cardNum") String cardNum,@Param("recddate") String recddate);
	
	
	@Transactional
	@Query(value = "SELECT * FROM HostIT t WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (t.rrn= :rrn) and (t.amount= :amount) and (t.cardNum= :cardNum) and (t.originalTxnType='CWDR') ",
            nativeQuery=true
    )
    public List<HostIT> getRevTxnsOWN(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("rrn") String rrn,@Param("amount") String amount,@Param("cardNum") String cardNum);
	
	@Transactional
	@Query(value = "SELECT * FROM HostIT t WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (t.rrn= :rrn) and (t.amount= :amount) and (t.cardNum= :cardNum) and (t.originalTxnType='NFS-CWDR') ",
            nativeQuery=true
    )
    public List<HostIT> getRevTxnsNFS(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("rrn") String rrn,@Param("amount") String amount,@Param("cardNum") String cardNum);
	
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM HostIT WHERE (manualEntry = 'T' ) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public void removeManualTxns(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM HostIT WHERE (manualEntry = 'T' ) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public List<HostIT> getManualTxns(@Param("date") String date);
	
	@Transactional
	@Query(value = "select sum(cast(amount as signed)) from HostIT where "
			     + "(stan between :frmStan and :toStan) and entityId=:entityId",
            nativeQuery=true
    )
    public String getSumAmountFrStan1Old(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Transactional
	@Query(value = "select sum(cast(amount as signed)) from HostIT where "
			     + "(stan between :frmStan and :toStan) and entityId=:entityId",
            nativeQuery=true
    )
    public String getSumAmountFrStan2Old(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	
	@Transactional
	@Query(value = "select sum(cast(amount as signed)) from HostIT where "
			     + "(stan between :frmStan and :toStan) and (originalTxnType='CWDR' or originalTxnType='NFS-CWDR') and txntype='W' and entityId=:entityId",
            nativeQuery=true
    )
    public String getSumAmountFrStan1Old1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Transactional
	@Query(value = "select sum(cast(amount as signed)) from HostIT where "
			     + "(stan between :frmStan and :toStan) and (originalTxnType='CWRR' or originalTxnType='NFS-CWRR') and txntype='W' and entityId=:entityId",
            nativeQuery=true
    )
    public String getSumAmountFrStan2Old1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	
	@Transactional
	@Query(value = "select sum(cast(amount as signed)) from HostIT where "
			     + "(stan>=:frmStan and stan<=:toStan) and (txndate>=:frmdate and txndate<=:todate) "
			     + "and (originalTxnType='CWDR' or originalTxnType='NFS-CWDR') and txntype='W' and entityId=:entityId",
            nativeQuery=true
    )
    public String getSumAmountFrStan1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan,
    		@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Transactional
	@Query(value = "select sum(cast(amount as signed)) from HostIT where "
			     + "(stan>=:frmStan and stan<=:toStan) and (txndate>=:frmdate and txndate<=:todate) "
			     + "and (originalTxnType='CWRR' or originalTxnType='NFS-CWRR') and txntype='W' and entityId=:entityId",
            nativeQuery=true
    )
    public String getSumAmountFrStan2(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan,
    		@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "Select * from HostIT where originalTxnType like '%CWRR%' and receiveddate=:txndate",
            nativeQuery=true
    )
    public List<HostIT> getRevRespTxns(@Param("txndate") String txndate);
	
	/*
	 * @Modifying
	 * 
	 * @Transactional
	 * 
	 * @Query(value =
	 * "Select * from HostIT where originalTxnType like '%CWRR%' and txndate=:txndate"
	 * , nativeQuery=true ) public List<HostIT> getRevRespTxnsNew(@Param("txndate")
	 * String txndate);
	 */
	
	@Modifying
	@Transactional
	@Query(value = "Select * from HostIT where (originalTxnType='CWRR') and receiveddate=:date ",
            nativeQuery=true
    )
    public List<HostIT> getRevRespTxnsOWN(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "Select * from HostIT where (originalTxnType='NFS-CWRR') and receiveddate=:date ",
            nativeQuery=true
    )
    public List<HostIT> getRevRespTxnsNFS(@Param("date") String date);
	
	
	
	@Query(value = "SELECT * FROM HostIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public List<HostIT> findByTitle(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	
	@Query(value = "SELECT * FROM HostIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (CONCAT(t.entityId,t.txndate,t.txntime)= :entKey)"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public HostIT findKeyPair(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate,@Param("entKey") String entKey);
	
	@Modifying
	@Transactional
	@Query(value="update HostIT a, TempChildMC1H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentMC1H01();
	@Modifying
	@Transactional
	@Query(value="update HostIT a, TempChildV01H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentV01H01();
	@Modifying
	@Transactional
	@Query(value="update HostIT a, TempChildA01H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentA01H01();	
	@Modifying
	@Transactional
	@Query(value="update HostIT a, TempChildNF1H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentNF1H01();	
	@Modifying
	@Transactional
	@Query(value="update HostIT a, TempChildP01H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentP01H01();
	
	
	@Query(value = "SELECT * FROM HostIT t WHERE (t.txndate between :frmdate and :todate)"
			+ "and (t.txntime between :frmtime and :totime)"
			+ "and (t.amount = :amnt)"
			+ "ORDER by t.txnDate,t.txntime,t.entityId asc",
            nativeQuery=true)
    public List<HostIT> oTabSave(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmtime") String frmtime,
    		@Param("totime") String totime,@Param("amnt") String amnt);
	
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table HostIT fields terminated by '|'",
            nativeQuery=true
    )
	public void loadHostData(@Param("path") String path);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from HostIT where (dReconday=:rDay or dReconday='0000') and (reconDate<=:rDay) "
			+ "and (desticid= 'H01') and (originicid=:ent) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<HostIT> hostDestStat(@Param("rDay") String rDay,@Param("ent") String ent);
	
	@Modifying
	@Transactional
	@Query(value = "insert into HostITHist(`HostITHist`.`sno`,`HostITHist`.`amount`,`HostITHist`.`byWhom`,`HostITHist`.`cardNum`,`HostITHist`.`dReconStatus`,`HostITHist`.`dUpdCount`,`HostITHist`.`defaultcurr`,`HostITHist`.`desticid`,`HostITHist`.`entityId`,`HostITHist`.`extractedFrom`,`HostITHist`.`forwardTo`,`HostITHist`.`i_a`,`HostITHist`.`instid`,`HostITHist`.`KEYID`,`HostITHist`.`oReconStatus`,`HostITHist`.`oUpdCount`,`HostITHist`.`originicid`,`HostITHist`.`receivedFrm`,`HostITHist`.`receiveddate`,`HostITHist`.`reconStage`,`HostITHist`.`recondate`,`HostITHist`.`remarks`,`HostITHist`.`rrn`,`HostITHist`.`stan`,`HostITHist`.`txndate`,`HostITHist`.`txnid`,`HostITHist`.`txntime`,`HostITHist`.`txntype`,`HostITHist`.`dParamMatch`,`HostITHist`.`oParamMatch`,`HostITHist`.`dReconday`,`HostITHist`.`oReconday`,`HostITHist`.`correction`,`HostITHist`.`CDecDate`,`HostITHist`.`Checker`,`HostITHist`.`MDecDate`,`HostITHist`.`Maker`,`HostITHist`.`revisedDate`,`HostITHist`.`fee`,`HostITHist`.`encPan`)" + 
			"SELECT`HostIT`.`sno`,`HostIT`.`amount`,`HostIT`.`byWhom`,`HostIT`.`cardNum`,`HostIT`.`dReconStatus`,`HostIT`.`dUpdCount`,`HostIT`.`defaultcurr`,`HostIT`.`desticid`,`HostIT`.`entityId`,`HostIT`.`extractedFrom`,`HostIT`.`forwardTo`,`HostIT`.`i_a`,`HostIT`.`instid`,`HostIT`.`KEYID`,`HostIT`.`oReconStatus`,`HostIT`.`oUpdCount`,`HostIT`.`originicid`,`HostIT`.`receivedFrm`,`HostIT`.`receiveddate`,`HostIT`.`reconStage`,`HostIT`.`recondate`,`HostIT`.`remarks`,`HostIT`.`rrn`,`HostIT`.`stan`,`HostIT`.`txndate`,`HostIT`.`txnid`,`HostIT`.`txntime`,`HostIT`.`txntype`,`HostIT`.`dParamMatch`,`HostIT`.`oParamMatch`,`HostIT`.`dReconday`,`HostIT`.`oReconday`,`HostIT`.`correction`,`HostIT`.`CDecDate`,`HostIT`.`Checker`,`HostIT`.`MDecDate`,`HostIT`.`Maker`,`HostIT`.`revisedDate`,`HostIT`.`fee`,`HostIT`.`encPan`" + 
			"FROM `ReconTxns`.`HostIT` where dReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHist(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from HostIT where dReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEnd(@Param("rDay") String rDay);
	
	@Transactional
	@Query(value = "select max(sno) from HostIT",
            nativeQuery=true
    )
	public int getMaxSno();
	
	@Transactional
	@Query(value = "select * from HostIT where "
			     + "(substr(stan,1,length(stan)) between :frmStan and :toStan) and txntype='W' and entityId=:entityId",
            nativeQuery=true
    )
    public List<HostIT> getHostStatus(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	
	@Transactional
	@Query(value = "select * from HostIT where entityId=:entityId and substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<HostIT> ejDataQuery1(@Param("entityId") String  entityId,@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from HostIT where entityId=:entityId and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<HostIT> ejDataQuery2(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from HostIT where entityId=:entityId and txndate=:frmDate and substr(stan,2,length(stan))=:stan)",nativeQuery=true)
	public List<HostIT> ejDataQuery3(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from HostIT where entityId=:entityId and txndate=:frmDate",nativeQuery=true)
	public List<HostIT> ejDataQuery4(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select * from HostIT where substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<HostIT> ejDataQuery5(@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from HostIT where (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<HostIT> ejDataQuery6(
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from HostIT where txndate=:frmDate and stan=:stan",nativeQuery=true)
	public List<HostIT> ejDataQuery7(
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from HostIT where txndate=:frmDate",nativeQuery=true)
	public List<HostIT> ejDataQuery8(
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select (cast(settlementRunningBal as unsigned integer) " + 
			"-(cast(amount as unsigned integer)*0.01)) " + 
			"from HostIT where receiveddate=:receiveddate " + 
			"and extractedFrom like '%nfs_atm_issuer%' order by sno asc limit 1",nativeQuery=true)
	public Integer getFinnacleOpeningBal(@Param("receiveddate") String  receiveddate);
	
	@Transactional
	@Query(value = "select (cast(settlementRunningBal as unsigned integer)) " + 
			"from HostIT where receiveddate=:receiveddate " + 
			"and extractedFrom like '%nfs_atm_issuer%' order by sno desc limit 1",nativeQuery=true)
	public Integer getFinnacleClosingBal(@Param("receiveddate") String  receiveddate);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from HostIT " + 
			"where (receiveddate=:receiveddate) " + 
			"and manualEntry='T' and cOrD='C' and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleManualCreditAdj(@Param("receiveddate") String  receiveddate);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from HostIT where receiveddate=:receiveddate " + 
			"and cOrD='D' and txntype='E' and settlementRunningBal not like '%NFS TXNS%' and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleUCSettled(@Param("receiveddate") String  receiveddate);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from HostIT where receiveddate=:receiveddate " + 
			"and cOrD='D' and txntype='E' and settlementRunningBal like '%NFS TXNS%' and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleReconAmt(@Param("receiveddate") String  receiveddate);
	
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:prvRecDateNC " + 
			"and originalTxnDate=:curRecDateNC and originalTxnType like '%CWDR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleBF1(@Param("curRecDateNC") String  curRecDateNC,@Param("prvRecDateNC") String prvRecDateNC);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:prvRecDateNC " + 
			"and originalTxnDate=:curRecDateNC and originalTxnType like '%CWRR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleBF2(@Param("curRecDateNC") String  curRecDateNC,@Param("prvRecDateNC") String prvRecDateNC);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:curRecDateNC " + 
			"and originalTxnDate=:prvRecDateNC and originalTxnType like '%CWDR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleBF3(@Param("curRecDateNC") String  curRecDateNC,@Param("prvRecDateNC") String prvRecDateNC);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:curRecDateNC " + 
			"and originalTxnDate=:prvRecDateNC and originalTxnType like '%CWRR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleBF4(@Param("curRecDateNC") String  curRecDateNC,@Param("prvRecDateNC") String prvRecDateNC);

	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:curRecDateNC " + 
			"and originalTxnDate=:nextRecDateNC and originalTxnType like '%CWDR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleCF1(@Param("curRecDateNC") String  curRecDateNC,@Param("nextRecDateNC") String nextRecDateNC);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:curRecDateNC " + 
			"and originalTxnDate=:nextRecDateNC and originalTxnType like '%CWRR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleCF2(@Param("curRecDateNC") String  curRecDateNC,@Param("nextRecDateNC") String nextRecDateNC);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:nextRecDateNC " + 
			"and originalTxnDate=:curRecDateNC and originalTxnType like '%CWDR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleCF3(@Param("curRecDateNC") String  curRecDateNC,@Param("nextRecDateNC") String nextRecDateNC);
	
	@Transactional
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) " + 
			"from HostIT where cbsFileDate=:nextRecDateNC " + 
			"and originalTxnDate=:curRecDateNC and originalTxnType like '%CWRR%' " + 
			"and extractedFrom like '%nfs_atm_issuer%' ",nativeQuery=true)
	public Integer getFinnacleCF4(@Param("curRecDateNC") String  curRecDateNC,@Param("nextRecDateNC") String nextRecDateNC);
	
	
	@Transactional
	@Query(value = "select * from HostIT " + 
			"where manualEntry='T' and receiveddate=:curRecDateNC and originicid='RP1' ",nativeQuery=true)
	public List<HostIT> getManualEntriesRUPAY(@Param("curRecDateNC") String  curRecDateNC);
	
}