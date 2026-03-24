package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.VISAIT;

public interface VISAITRepository extends CrudRepository<VISAIT, Integer> 
{
	@Query(value = "select * from VISAIT where substr(correction,length(correction)-2,length(correction))='060' "
			+ "and settlementFlag='8' and originicid='V01' and receiveddate=:curRecDate ",
            nativeQuery=true
    )
    public List<VISAIT> getMerchantCredits(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from VISAIT where substr(correction,length(correction)-2,length(correction))='260' "
			+ "and settlementFlag='8' and originicid='V01' and receiveddate=:curRecDate ",
            nativeQuery=true
    )
    public List<VISAIT> getMerchantCreditsReversals(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from VISAIT where substr(correction,length(correction)-2,length(correction))='250' "
			+ "and settlementFlag='8' and originicid='V01' and receiveddate=:curRecDate ",
            nativeQuery=true
    )
    public List<VISAIT> getSaleDraftReversals(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select * from VISAIT where substr(correction,length(correction)-2,length(correction))=:revtype "
			+ "and settlementFlag=:domint and originicid='V01' and receiveddate=:curRecDate ",
            nativeQuery=true
    )
    public List<VISAIT> getVISAREVERSALS(@Param("revtype") String revtype,@Param("domint") String domint,
    		@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value="select * from VISAIT where receiveddate=:filedate "
			+ "and originalRespCode='00'",nativeQuery=true)
	public List<VISAIT> getVISAITACQCTFQUERY(@Param("filedate") String filedate);
	
	@Query(value = "SELECT * FROM VISAIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public List<VISAIT> findByTitle(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	
	
	@Query(value = "SELECT * FROM VISAIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (CONCAT(t.entityId,t.txndate,t.txntime)= :entKey)"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public VISAIT findKeyPair(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate,@Param("entKey") String entKey);
	
	@Modifying
	@Transactional
	@Query(value="update VISAIT a, TempChildV01H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGV01H01();
	
	@Modifying
	@Transactional
	@Query(value="update VISAIT a, TempChildP01V01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTP01V01();
	
	
	@Query(value = "SELECT * FROM VISAIT t WHERE (t.txndate between :frmdate and :todate)"
			+ "and (t.txntime between :frmtime and :totime)"
			+ "and (t.amount = :amnt)"
			+ "ORDER by t.txnDate,t.txntime,t.entityId asc",
            nativeQuery=true)
    public List<VISAIT> oTabSave(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmtime") String frmtime,
    		@Param("totime") String totime,@Param("amnt") String amnt);
	
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table VISAIT fields terminated by ','",
            nativeQuery=true
    )
	public void loadPosData(@Param("path") String path);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from VISAIT where (oReconday=:rDay or oReconday='0000') and (reconDate<=:rDay) "
			+ "and (originicid = 'V01') and (desticid=:ent) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<VISAIT> visaOrgStat(@Param("rDay") String rDay,@Param("ent") String ent);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * from VISAIT where (dReconday=:rDay or dReconday='0000') and (reconDate<=:rDay) "
			+ "and (originicid = :ent) and (desticid= 'V01') ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<VISAIT> visaDestStat(@Param("rDay") String rDay,@Param("ent") String ent);
	
	@Modifying
	@Transactional
	@Query(value = "insert into VISAITHist(`VISAITHist`.`sno`,`VISAITHist`.`amount`,`VISAITHist`.`byWhom`,`VISAITHist`.`cardNum`,`VISAITHist`.`dReconStatus`,`VISAITHist`.`dUpdCount`,`VISAITHist`.`defaultcurr`,`VISAITHist`.`desticid`,`VISAITHist`.`entityId`,`VISAITHist`.`extractedFrom`,`VISAITHist`.`forwardTo`,`VISAITHist`.`i_a`,`VISAITHist`.`instid`,`VISAITHist`.`KEYID`,`VISAITHist`.`oReconStatus`,`VISAITHist`.`oUpdCount`,`VISAITHist`.`originicid`,`VISAITHist`.`receivedFrm`,`VISAITHist`.`receiveddate`,`VISAITHist`.`reconStage`,`VISAITHist`.`recondate`,`VISAITHist`.`remarks`,`VISAITHist`.`rrn`,`VISAITHist`.`stan`,`VISAITHist`.`txndate`,`VISAITHist`.`txnid`,`VISAITHist`.`txntime`,`VISAITHist`.`txntype`,`VISAITHist`.`dParamMatch`,`VISAITHist`.`oParamMatch`,`VISAITHist`.`dReconday`,`VISAITHist`.`oReconday`,`VISAITHist`.`correction`,`VISAITHist`.`CDecDate`,`VISAITHist`.`Checker`,`VISAITHist`.`MDecDate`,`VISAITHist`.`Maker`,`VISAITHist`.`revisedDate`,`VISAITHist`.`fee`,`VISAITHist`.`encPan`)" + 
			"SELECT`VISAIT`.`sno`,`VISAIT`.`amount`,`VISAIT`.`byWhom`,`VISAIT`.`cardNum`,`VISAIT`.`dReconStatus`,`VISAIT`.`dUpdCount`,`VISAIT`.`defaultcurr`,`VISAIT`.`desticid`,`VISAIT`.`entityId`,`VISAIT`.`extractedFrom`,`VISAIT`.`forwardTo`,`VISAIT`.`i_a`,`VISAIT`.`instid`,`VISAIT`.`KEYID`,`VISAIT`.`oReconStatus`,`VISAIT`.`oUpdCount`,`VISAIT`.`originicid`,`VISAIT`.`receivedFrm`,`VISAIT`.`receiveddate`,`VISAIT`.`reconStage`,`VISAIT`.`recondate`,`VISAIT`.`remarks`,`VISAIT`.`rrn`,`VISAIT`.`stan`,`VISAIT`.`txndate`,`VISAIT`.`txnid`,`VISAIT`.`txntime`,`VISAIT`.`txntype`,`VISAIT`.`dParamMatch`,`VISAIT`.`oParamMatch`,`VISAIT`.`dReconday`,`VISAIT`.`oReconday`,`VISAIT`.`correction`,`VISAIT`.`CDecDate`,`VISAIT`.`Checker`,`VISAIT`.`MDecDate`,`VISAIT`.`Maker`,`VISAIT`.`revisedDate`,`VISAIT`.`fee`,`VISAIT`.`encPan`" + 
			"FROM `ReconTxns`.`VISAIT` where dReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHistDEST(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from VISAIT where dReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEndDEST(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "insert into VISAITHist(`VISAITHist`.`sno`,`VISAITHist`.`amount`,`VISAITHist`.`byWhom`,`VISAITHist`.`cardNum`,`VISAITHist`.`dReconStatus`,`VISAITHist`.`dUpdCount`,`VISAITHist`.`defaultcurr`,`VISAITHist`.`desticid`,`VISAITHist`.`entityId`,`VISAITHist`.`extractedFrom`,`VISAITHist`.`forwardTo`,`VISAITHist`.`i_a`,`VISAITHist`.`instid`,`VISAITHist`.`KEYID`,`VISAITHist`.`oReconStatus`,`VISAITHist`.`oUpdCount`,`VISAITHist`.`originicid`,`VISAITHist`.`receivedFrm`,`VISAITHist`.`receiveddate`,`VISAITHist`.`reconStage`,`VISAITHist`.`recondate`,`VISAITHist`.`remarks`,`VISAITHist`.`rrn`,`VISAITHist`.`stan`,`VISAITHist`.`txndate`,`VISAITHist`.`txnid`,`VISAITHist`.`txntime`,`VISAITHist`.`txntype`,`VISAITHist`.`dParamMatch`,`VISAITHist`.`oParamMatch`,`VISAITHist`.`dReconday`,`VISAITHist`.`oReconday`,`VISAITHist`.`correction`,`VISAITHist`.`CDecDate`,`VISAITHist`.`Checker`,`VISAITHist`.`MDecDate`,`VISAITHist`.`Maker`,`VISAITHist`.`revisedDate`,`VISAITHist`.`fee`,`VISAITHist`.`encPan`)" + 
			"SELECT`VISAIT`.`sno`,`VISAIT`.`amount`,`VISAIT`.`byWhom`,`VISAIT`.`cardNum`,`VISAIT`.`dReconStatus`,`VISAIT`.`dUpdCount`,`VISAIT`.`defaultcurr`,`VISAIT`.`desticid`,`VISAIT`.`entityId`,`VISAIT`.`extractedFrom`,`VISAIT`.`forwardTo`,`VISAIT`.`i_a`,`VISAIT`.`instid`,`VISAIT`.`KEYID`,`VISAIT`.`oReconStatus`,`VISAIT`.`oUpdCount`,`VISAIT`.`originicid`,`VISAIT`.`receivedFrm`,`VISAIT`.`receiveddate`,`VISAIT`.`reconStage`,`VISAIT`.`recondate`,`VISAIT`.`remarks`,`VISAIT`.`rrn`,`VISAIT`.`stan`,`VISAIT`.`txndate`,`VISAIT`.`txnid`,`VISAIT`.`txntime`,`VISAIT`.`txntype`,`VISAIT`.`dParamMatch`,`VISAIT`.`oParamMatch`,`VISAIT`.`dReconday`,`VISAIT`.`oReconday`,`VISAIT`.`correction`,`VISAIT`.`CDecDate`,`VISAIT`.`Checker`,`VISAIT`.`MDecDate`,`VISAIT`.`Maker`,`VISAIT`.`revisedDate`,`VISAIT`.`fee`,`VISAIT`.`encPan`" + 
			"FROM `ReconTxns`.`VISAIT` where oReconday=:rDay",
            nativeQuery=true
    )
	public void moveToHistORG(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from VISAIT where oReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEndORG(@Param("rDay") String rDay);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM VISAIT WHERE (originalRespCode <> '00' ) and receiveddate=:date",
            nativeQuery=true
    )
    public void removeFailedTxns(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM VISAIT WHERE (originalRespCode <> '00' ) and receiveddate=:date",
            nativeQuery=true
    )
    public List<VISAIT> getFailedTxns(@Param("date") String date);
	
	@Transactional
	@Query(value = "select * from VISAIT where entityId=:entityId and substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<VISAIT> ejDataQuery1(@Param("entityId") String  entityId,@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from VISAIT where entityId=:entityId and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<VISAIT> ejDataQuery2(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from VISAIT where entityId=:entityId and txndate=:frmDate and substr(stan,2,length(stan))=:stan)",nativeQuery=true)
	public List<VISAIT> ejDataQuery3(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from VISAIT where entityId=:entityId and txndate=:frmDate",nativeQuery=true)
	public List<VISAIT> ejDataQuery4(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select * from VISAIT where substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<VISAIT> ejDataQuery5(@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from VISAIT where (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<VISAIT> ejDataQuery6(
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from VISAIT where txndate=:frmDate and stan=:stan",nativeQuery=true)
	public List<VISAIT> ejDataQuery7(
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from VISAIT where txndate=:frmDate",nativeQuery=true)
	public List<VISAIT> ejDataQuery8(
			@Param("frmDate") String  frmDate);
	
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0200' and settlementCurrCode='356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBL' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRDOMSUCCKBL(@Param("txdate") String  txdate);
	
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0420' and settlementCurrCode='356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBL' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRDOMREVKBL(@Param("txdate") String  txdate);
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0200' and settlementCurrCode<>'356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBL' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRINTSUCCKBL(@Param("txdate") String  txdate);
	
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0420' and settlementCurrCode<>'356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBL' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRINTREVKBL(@Param("txdate") String  txdate);
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0200' and settlementCurrCode='356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBN' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRDOMSUCCKBN(@Param("txdate") String  txdate);
	
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0420' and settlementCurrCode='356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBN' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRDOMREVKBN(@Param("txdate") String  txdate);
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0200' and settlementCurrCode<>'356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBN' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRINTSUCCKBN(@Param("txdate") String  txdate);
	
	
	@Transactional
	@Query(value = "select txndate,count(*),sum(amount)*0.1 from VISAIT " + 
			"where receiveddate=:txdate and msgType='0420' and settlementCurrCode<>'356' and originalRespCode='00' " + 
			"and substr(entityId,1,3)='KBN' group by txndate ",nativeQuery=true)
	public List<Object[]> visaRRINTREVKBN(@Param("txdate") String  txdate);
	
	
///////////////////////QUERIES TO GET REPRESENT REPORTS
@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT000
(@Param("frmdate") String frmdate,@Param("todate") String todate);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) "
+ "and (cast(amount as char)*0.01=:toamt)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT001
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("toamt") String toamt);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13')  "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) and (cast(amount as char)*0.01=:frmamt)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT010
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) and (cast(amount as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT011
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) and cardNum=:cardnum",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT100
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) and cardNum=:cardnum and (cast(amount as char)*0.01=:toamt)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT101
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("toamt") String toamt);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) and cardNum=:cardnum and (cast(amount as char)*0.01=:frmamt)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT110
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt);

@Query(value = "SELECT * FROM VISAIT where reasonCode in ('10','11','12','13') "
+ "and originicid='V01' "
+ "and (txndate between :frmdate and :todate) and cardNum=:cardnum and (cast(amount as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
public List<VISAIT> getVISAISSREPRESENT111
(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt,@Param("toamt") String toamt);


}
