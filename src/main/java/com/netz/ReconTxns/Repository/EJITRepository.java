package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.EJIT;

public interface EJITRepository extends CrudRepository<EJIT, Integer> 
{
	// ForceMatch 
	@Query(value="SELECT * FROM ejit where (txntime between :frmtime and :totime) and amount=:amount "
			+ "and entityId=:atmid and receiveddate=:Ejdate and txntype<>'L'  and  respCode<>'888' and (dum1<>'NA' OR dum5<>'NA')",nativeQuery=true)
	public List<EJIT> getEJTransactionDataUN(@Param("frmtime") String frmtime,@Param("totime") String totime,@Param("amount") String amount,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);
	
	@Query(value="SELECT * FROM ejit where (sno between :frmsno and :tosno) and "
			+ "entityId=:atmid and receiveddate=:Ejdate and txntype<>'L' and  respCode<>'888' and (dum1<>'NA' OR dum5<>'NA') order by sno",nativeQuery=true)
	public List<EJIT> getEJTransactionDataUNSno(@Param("frmsno") String frmsno,@Param("tosno") String tosno,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);
	
	@Query(value="SELECT * FROM ejit where (sno between :frmsno and :tosno)  and amount=:amount  and "
			+ "entityId=:atmid and receiveddate=:Ejdate and txntype<>'L' and  respCode<>'888' and (dum1<>'NA' OR dum5<>'NA') order by sno",nativeQuery=true)
	public List<EJIT> getEJTransactionDataUNSno(@Param("frmsno") String frmsno,@Param("tosno") String tosno,@Param("amount") String amount,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);
	
//	@Query(value="SELECT * FROM ejit where (substr(txntime, 1,4)  between :frmtime and :totime)  and entityId=:atmid and respCode='00'",nativeQuery=true)
//	public List<EJIT> getEJTransactionDataUN(@Param("frmtime") int frmtime,@Param("totime") int totime,@Param("atmid") String atmid);
	
	@Query(value="SELECT * FROM ejit where (txntime  between :frmtime and :totime) "
			+ "and amount=:amount and receiveddate=:Ejdate and txntype<>'L' and entityId=:atmid and respCode='888'",nativeQuery=true)
	public List<EJIT> getEJTransactionDataFM(@Param("frmtime") String frmtime,@Param("totime") String totime,@Param("amount") String amount,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);
	
	@Query(value="SELECT * FROM ejit where (sno between :frmsno and :tosno) and amount=:amount and "
			+ "entityId=:atmid and receiveddate=:Ejdate and txntype<>'L'  and respCode='888' order by sno",nativeQuery=true)
	public List<EJIT> getEJTransactionDataFMSno(@Param("frmsno") String frmsno,@Param("tosno") String tosno,@Param("amount") String amount,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);
	
	@Query(value="SELECT * FROM ejit where txntime>=:frmtime and entityId=:atmid and receiveddate=:Ejdate and txntime<>'NA' and txntype<>'L' order by sno ASC fetch first 1 rows only",nativeQuery=true)
	public EJIT getFromsno(@Param("frmtime") String frmtime,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);
	
	@Query(value="SELECT * FROM ejit where txntime<=:totime and entityId=:atmid  and receiveddate=:Ejdate and txntime<>'NA' and txntype<>'L' order by sno DESC fetch first 1 rows only",nativeQuery=true)
	public EJIT getTosno(@Param("totime") String totime,@Param("atmid") String atmid,@Param("Ejdate") String Ejdate);

	//*****end
	
	
	@Query(value = "SELECT * FROM ejit where sno in "
			+ "(SELECT max(sno) FROM ejit where originicid='A02' and receiveddate=:recddate "
			+ "and  (((txntype='W' or txntype='D') and respcode='00' and revcode='00') or (txntype='L' and respcode='00')) group by entityId)",
            nativeQuery=true
    )
    public List<EJIT> getLastBalances(@Param("recddate") String recddate);
	
	@Query(value = "select 'JulianDate','ATMID','Stan','Amount','responseCode','CardNumber','TransactionDate' " + 
			"union all " + 
			"select recondate,entityId,substr(stan,2,length(stan)),cast(amount as signed)*0.01,respCode,cardNum, " + 
			"makedate(:currYear,`txndate` % 1000) from EJIT " + 
			"where (recondate between :frmDate and :toDate) and txntype='W' " + 
			"into outfile :filePath fields terminated by ',' ",
            nativeQuery=true
    )
    public void getSuccessFulTxns(@Param("frmDate") String frmDate,@Param("toDate") String toDate,
    		@Param("currYear") String currYear,@Param("filePath") String filePath);
	
	@Query(value = "select 'ATMID','JulianDate','TransactionTime','Narration','responseCode','TransactionDate' " + 
			"union all " + 
			"select entityId,recondate,txntime,narration,respCode, " + 
			"makedate(:currYear,`txndate` % 1000) " + 
			"from KblReconTxns.EJIT " + 
			"where (recondate between :frmDate and :toDate) " + 
			"and ((narration like '%*D*9,M-81,R-0%') OR (narration like '%HOST%') " + 
			"OR (narration like '%POWER INTERRUPTION DURING%') OR (narration like '%UNCERTAIN%') " + 
			"OR (narration like '%CASH PRESENT TIMER EXPIRED%')) "+
			"into outfile :filePath fields terminated by ',' ",
            nativeQuery=true
    )
    public void getFailedTxns(@Param("frmDate") String frmDate,@Param("toDate") String toDate,
    		@Param("currYear") String currYear,@Param("filePath") String filePath);
	
	
	@Query(value = "select 'ATMID','JulianDate','TransactionTime','Narration','responseCode','TransactionDate' " + 
			"union all " + 
			"select entityId,receiveddate,txntime,narration,respCode, " + 
			"makedate(:currYear,`receiveddate` % 1000) " + 
			"from KblReconTxns.EJIT " + 
			"where (receiveddate between :frmDate and :toDate) " + 
			"and ((narration like '%*D*9,M-81,R-0%') OR (narration like '%OUT OF SERVICE%') " + 
			"OR (narration like '%POWER INTERRUPTION DURING%') OR (narration like '%UNCERTAIN%') " + 
			"OR (narration like '%CASH PRESENT TIMER EXPIRED%')) "+
			"into outfile :filePath fields terminated by ',' ",
            nativeQuery=true
    )
    public void getFailedTxnsOLD(@Param("frmDate") String frmDate,@Param("toDate") String toDate,
    		@Param("currYear") String currYear,@Param("filePath") String filePath);
	
	
	
	@Query(value = "select concat(txndate,'|',entityId,'|',substr(stan,2,length(stan)),'|', " + 
			"cast(amount as signed)*0.01,'|',respCode,'|', " + 
			"cardNum,'|',makedate(:currYear,`receiveddate` % 1000)) " + 
			"from EJIT " + 
			"where (recondate between :frmDate and :toDate) and txntype='W' and originicid='A01'",
            nativeQuery=true
    )
    public List<String> getSuccessFulTxnsNew(@Param("frmDate") String frmDate,@Param("toDate") String toDate,
    		@Param("currYear") String currYear);
	
	@Query(value = "select concat(entityId,'|',receiveddate,'|',txntime,'|',narration,'|',respCode,'|', " + 
			"makedate(:currYear,`receiveddate` % 1000)) " + 
			"from EJIT " + 
			"where (recondate between :frmDate and :toDate) and originicid='A01' " + 
			"and ((narration like '%*2*D*9,M%') " + 
			"OR (narration like '%POWER INTERRUPTION DURING%') OR (narration like '%UNCERTAIN%') " + 
			"OR (narration like '%CASH PRESENT TIMER EXPIRED%'))",
            nativeQuery=true
    )
    public List<String> getFailedTxnsNew(@Param("frmDate") String frmDate,@Param("toDate") String toDate,
    		@Param("currYear") String currYear);
	
	@Query(value = "select concat(entityId,'|',receiveddate,'|',txntime,'|',dum1,'|',respCode,'|', " + 
			"makedate(:currYear,`receiveddate` % 1000)) " + 
			"from EJIT " + 
			"where (recondate between :frmDate and :toDate) and originicid='A01' " + 
			"and (dum1 like '%UNCERTAIN%')",
            nativeQuery=true
    )
    public List<String> getFailedTxnsNew1(@Param("frmDate") String frmDate,@Param("toDate") String toDate,
    		@Param("currYear") String currYear);
	
	@Modifying
	@Transactional
	@Query(value = "update EJIT a,SwitchIT b set a.desticid='V01',a.forwardTo='V01' where b.originicid='A01' "
			+ "and b.desticid='V01' and a.entityId=b.entityId and a.amount=b.amount "
			+ "and a.stan=b.stan and a.receiveddate=:txdate and b.receiveddate=:txdate",
            nativeQuery=true
    )
    public void updateVISA(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update EJIT a,SwitchIT b set a.desticid='V01',a.forwardTo='V01' where b.originicid='A02' "
			+ "and b.desticid='V01' and a.entityId=b.entityId and a.amount=b.amount "
			+ "and a.stan=b.stan and a.receiveddate=:txdate and b.receiveddate=:txdate",
            nativeQuery=true
    )
    public void updateVISABNA(@Param("txdate") String txdate);
	
	@Transactional
	@Query(value = "select sum(cast(amount as unsigned integer)) from EJIT where entityId=:entityId and txntype='W' " + 
			"and (stan between :frmStan and :toStan)",
            nativeQuery=true
    )
    public String getSumAmountFrStan(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Query(value = "SELECT * FROM EJIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public List<EJIT> findByTitle(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM EJIT WHERE (txntype = 'W' ) "
			+ "and (respCode<>'0') and receiveddate=:date",
            nativeQuery=true
    )
    public void removeFailedTxns(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM EJIT WHERE (txntype = 'W' ) "
			+ "and (respCode<>'0') and receiveddate=:date",
            nativeQuery=true
    )
    public List<EJIT> getFailedTxns(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM EJIT WHERE (entityId = :termId ) ",
            nativeQuery=true
    )
    public List<EJIT> findAtmWise(@Param("termId") String termId);
	
	
	@Query(value = "SELECT * FROM EJIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (CONCAT(t.entityId,t.txndate,t.txntime)= :entKey)"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public EJIT findKeyPair(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate,@Param("entKey") String entKey);
	
	@Modifying
	@Transactional
	@Query(value="update EJIT a, TempChildA01H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentA01H01();
	
	@Modifying
	@Transactional
	@Query(value="update EJIT a, TempChildA01NF1 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentA01NF1();

	
	@Query(value = "SELECT * FROM EJIT t WHERE (t.txndate between :frmdate and :todate)"
			+ "and (t.txntime between :frmtime and :totime)"
			+ "and (t.amount = :amnt)"
			+ "ORDER by t.txnDate,t.txntime,t.entityId asc",
            nativeQuery=true)
    public List<EJIT> oTabSave(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmtime") String frmtime,
    		@Param("totime") String totime,@Param("amnt") String amnt);
	
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table EJIT fields terminated by ','",
            nativeQuery=true
    )
	public void loadAtmData(@Param("path") String path);
	
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from EJIT where (oReconday= :rDay or oReconday='0000') and (reconDate<=:rDay) "
			+ "and (originicid = 'A01') and (desticid = :ent ) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<EJIT> atmOrgStat(@Param("rDay") String rDay,@Param("ent") String ent);
	
	@Modifying
	@Transactional
	@Query(value = "insert into EJITHist(`EJITHist`.`sno`,`EJITHist`.`amount`,`EJITHist`.`byWhom`,`EJITHist`.`cardNum`,`EJITHist`.`dReconStatus`,`EJITHist`.`dUpdCount`,`EJITHist`.`defaultcurr`,`EJITHist`.`desticid`,`EJITHist`.`entityId`,`EJITHist`.`extractedFrom`,`EJITHist`.`forwardTo`,`EJITHist`.`i_a`,`EJITHist`.`instid`,`EJITHist`.`KEYID`,`EJITHist`.`oReconStatus`,`EJITHist`.`oUpdCount`,`EJITHist`.`originicid`,`EJITHist`.`receivedFrm`,`EJITHist`.`receiveddate`,`EJITHist`.`reconStage`,`EJITHist`.`recondate`,`EJITHist`.`remarks`,`EJITHist`.`rrn`,`EJITHist`.`stan`,`EJITHist`.`txndate`,`EJITHist`.`txnid`,`EJITHist`.`txntime`,`EJITHist`.`txntype`,`EJITHist`.`dParamMatch`,`EJITHist`.`oParamMatch`,`EJITHist`.`dReconday`,`EJITHist`.`oReconday`,`EJITHist`.`correction`,`EJITHist`.`CDecDate`,`EJITHist`.`Checker`,`EJITHist`.`MDecDate`,`EJITHist`.`Maker`,`EJITHist`.`revisedDate`,`EJITHist`.`fee`,`EJITHist`.`encPan`)" + 
			"SELECT`EJIT`.`sno`,`EJIT`.`amount`,`EJIT`.`byWhom`,`EJIT`.`cardNum`,`EJIT`.`dReconStatus`,`EJIT`.`dUpdCount`,`EJIT`.`defaultcurr`,`EJIT`.`desticid`,`EJIT`.`entityId`,`EJIT`.`extractedFrom`,`EJIT`.`forwardTo`,`EJIT`.`i_a`,`EJIT`.`instid`,`EJIT`.`KEYID`,`EJIT`.`oReconStatus`,`EJIT`.`oUpdCount`,`EJIT`.`originicid`,`EJIT`.`receivedFrm`,`EJIT`.`receiveddate`,`EJIT`.`reconStage`,`EJIT`.`recondate`,`EJIT`.`remarks`,`EJIT`.`rrn`,`EJIT`.`stan`,`EJIT`.`txndate`,`EJIT`.`txnid`,`EJIT`.`txntime`,`EJIT`.`txntype`,`EJIT`.`dParamMatch`,`EJIT`.`oParamMatch`,`EJIT`.`dReconday`,`EJIT`.`oReconday`,`EJIT`.`correction`,`EJIT`.`CDecDate`,`EJIT`.`Checker`,`EJIT`.`MDecDate`,`EJIT`.`Maker`,`EJIT`.`revisedDate`,`EJIT`.`fee`,`EJIT`.`encPan`" + 
			"FROM `ReconTxns`.`EJIT` where oReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHist(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from EJIT where oReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEnd(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "update EJIT a,SwitchIT b set a.txntime=b.txntime where a.entityId=b.entityId and a.txndate=b.txndate "
			+ "and a.stan=b.stan and a.receiveddate=:txdate and b.receiveddate=:txdate",
            nativeQuery=true
    )
	public void updateEJTime(@Param("txdate") String txdate);
	
	@Transactional
	@Query(value = "select * from EJIT where txndate=:txndate",nativeQuery=true)
	public List<EJIT> getallejfile(@Param("txndate") String  txndate);
	
	
	
	@Transactional
	@Query(value = "select * from EJIT where entityId=:entityId and substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<EJIT> ejDataQuery1(@Param("entityId") String  entityId,@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from EJIT where entityId=:entityId and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<EJIT> ejDataQuery2(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from EJIT where entityId=:entityId and txndate=:frmDate and substr(stan,2,length(stan))=:stan)",nativeQuery=true)
	public List<EJIT> ejDataQuery3(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from EJIT where entityId=:entityId and txndate=:frmDate",nativeQuery=true)
	public List<EJIT> ejDataQuery4(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select * from EJIT where substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<EJIT> ejDataQuery5(@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from EJIT where (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<EJIT> ejDataQuery6(@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from EJIT where txndate=:frmDate and stan=:stan",nativeQuery=true)
	public List<EJIT> ejDataQuery7(
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from EJIT where txndate=:frmDate",nativeQuery=true)
	public List<EJIT> ejDataQuery8(
			@Param("frmDate") String  frmDate);

}
