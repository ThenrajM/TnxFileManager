package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.SwitchIT;

public interface SWITCHITRepository extends CrudRepository<SwitchIT,String> 
{
	
	@Modifying
	@Transactional
	@Query(value = "select * from SwitchIT where receiveddate=:curRecDate and msgType='430'",
            nativeQuery=true
    )
    public List<SwitchIT> getSwitchRevTxns(@Param("curRecDate") String curRecDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchIT t set t.correction='R',t.encPan=:recddate WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (substr(t.stan,2,length(t.stan))= :rrn) and (t.amount= :amount) and (t.cardNum= :cardNum) and msgType='210' ",
            nativeQuery=true
    )
    public void getSwitchOriginalTxn(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("rrn") String rrn,@Param("amount") String amount,@Param("cardNum") String cardNum,@Param("recddate") String recddate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from SwitchIT " + 
			"where originicid='A01' " + 
			"and entityId=:entityId and txntype='W' " + 
			"and (substr(stan,2,6) between :frmStan and :toStan) " + 
			"and oReconStatus='0' and dReconStatus='9' and originalRespCode='0' " + 
			"and txndate<=:curRecDate and msgType='210' "+
			"and substr(cardNum,1,6)<>'962729' " + 
			"order by stan",
            nativeQuery=true
    )
    public List<SwitchIT> getOvgReport(@Param("entityId") String entityId,@Param("frmStan") String frmStan,
    		@Param("toStan") String toStan,@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "select * from SwitchIT " + 
			"where originicid='A01' " + 
			"and entityId=:entityId " + 
			"and (substr(stan,2,6) between :frmStan and :toStan) " + 
			"and dReconStatus2='0' and originalRespCode='0' and originalRevCode='0' " + 
			"order by stan",
            nativeQuery=true
    )
    public List<SwitchIT> getShgReport(@Param("entityId") String entityId,
    		@Param("frmStan") String frmStan,
    		@Param("toStan") String toStan);
	
	@Transactional
	@Query(value = "select sum(cast(amount as unsigned integer)) from SwitchIT where entityId=:entityId and txntype='W' " + 
			"and (stan between :frmStan and :toStan)",
            nativeQuery=true
    )
    public String getSumAmountFrStan(@Param("entityId") String entityId,@Param("frmStan") String frmStan,@Param("toStan") String toStan);
	
	@Transactional
	@Query(value = "SELECT * FROM SwitchIT t WHERE (t.entityId = :entityId) and (t.txndate= :txndate) "
			+ "and (t.txntime= :txntime) and (t.stan= :stan) and (t.amount= :amount) and (t.cardNum= :cardNum) order by entityId,txndate,txntime,stan,amount,cardNum",
            nativeQuery=true
    )
    public List<SwitchIT> getRevTxns(@Param("entityId") String entityId,@Param("txndate") String txndate,@Param("txntime") String txntime,
    		                       @Param("stan") String stan,@Param("amount") String amount,@Param("cardNum") String cardNum);
	
	@Modifying
	@Transactional
	@Query(value = "Select * from SwitchIT where ((originalRespCode not in (0,112) and originalRevCode not in (0,112)) "
			+ "or (originalRespCode not in (0,112) and originalRevCode not in (112)))  and substr(entityId,1,3)='KBL' "
			+ "and receiveddate=:date order by entityId,txndate,txntime,stan,amount,cardNum",
            nativeQuery=true
    )
    public List<SwitchIT> getRevRespTxns(@Param("date") String date);
	
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM SwitchIT where originalRespCode='0' and originalRevCode not in (0,112) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public void removeFailed1(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchIT set originalRespCode='0' and originalRespCode<>'0' and receiveddate=:date",
            nativeQuery=true
    )
    public void updateSwitchStatus1(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchIT set originalRevCode='0' and originalRevCode<>'0' and receiveddate=:date",
            nativeQuery=true
    )
    public void updateSwitchStatus2(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT *  FROM SwitchIT where originalRespCode='0' and originalRevCode not in (0,112) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public List<SwitchIT> getFailed1(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM SwitchIT where originalRespCode not in (0,112) and originalRevCode='0' and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public void removeFailed2(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM SwitchIT where originalRespCode not in (0,112) and originalRevCode='0' and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public List<SwitchIT> getFailed2(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM SwitchIT where originalRespCode not in (0,112) and originalRevCode not in (0,112) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public void removeFailed3(@Param("date") String date);
	
	@Modifying
	@Transactional
	@Query(value = "SELECT * FROM SwitchIT where originalRespCode not in (0,112) and originalRevCode not in (0,112) and txntype='W' and receiveddate=:date",
            nativeQuery=true
    )
    public List<SwitchIT> getFailed3(@Param("date") String date);
	
	@Query(value = "SELECT * FROM SwitchIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (CONCAT(t.entityId,t.txndate,t.txntime)= :entKey)"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public SwitchIT findByTitle(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate,@Param("entKey") String entKey);
	
	@Query(value = "SELECT * FROM SwitchIT t WHERE (t.originicid = :origin) "
			+ "and (t.desticid= :dest ) and (t.oReconday='0000' or t.recondate= :curRecDate ) "
			+ "and (t.oReconStatus='' or t.dReconStatus='')"
			+ "ORDER by t.entityId,t.txnDate,t.txntime asc",
            nativeQuery=true
    )
    public List<SwitchIT> findByTitleNF(@Param("origin") String origin,@Param("dest") String dest,@Param("curRecDate") String curRecDate);	
	
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentA01H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGA01H01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentA01NF1 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGA01NF1();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentP01H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGP01H01();
	
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentP01V01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGP01V01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentP01MC1 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGP01MC1();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentV01H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGV01H01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentMC1H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGMC1H01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentNF1H01 b set a.oUpdCount=b.oUpdCount,a.oReconStatus=b.oReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.oParamMatch=b.oParamMatch,a.oReconday=b.oReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentORGNF1H01();
	
	
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentA01H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTA01H01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentA01NF1 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTA01NF1();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentP01H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTP01H01();
	
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentP01V01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTP01V01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentP01MC1 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTP01MC1();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentV01H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTV01H01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentMC1H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTMC1H01();
	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, TempParentNF1H01 b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDESTNF1H01();

	@Modifying
	@Transactional
	@Query(value="update SwitchIT a, :channel b set a.dUpdCount=b.dUpdCount,a.dReconStatus=b.dReconStatus,a.reconStage=b.reconStage,"
			+ "a.remarks=b.remarks,a.byWhom=b.byWhom,a.dParamMatch=b.dParamMatch,a.dReconday=b.dReconday where a.keyId=b.KeyId"
			,nativeQuery=true
			)
	public void updateParentDEST(@Param("channel") String channel);
	
	@Query(value = "SELECT * FROM SwitchIT t WHERE (t.txndate between :frmdate and :todate)"
			+ "and (t.txntime between :frmtime and :totime)"
			+ "and (t.amount = :amnt)"
			+ "ORDER by t.txnDate,t.txntime,t.entityId asc",
            nativeQuery=true)
    public List<SwitchIT> oTabSave(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmtime") String frmtime,
    		@Param("totime") String totime,@Param("amnt") String amnt);
	
	@Modifying
	@Transactional
	@Query(value = "load data infile :path into table SwitchIT fields terminated by ',' ",
            nativeQuery=true
    )
	public void loadSwData(@Param("path") String path);
	
	@Modifying
	@Transactional
	@Query(value = "select * from SwitchIT where (((oReconday=:rDay or oReconday='0000') and (reconDate<=:rDay)) or (revisedDate=:rDay or oReconDay=:rDay)) "
			+ "and (originicid = :org) and (desticid= :dest) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<SwitchIT> swOrgStat(@Param("rDay") String rDay,@Param("org") String org,@Param("dest") String dest);
	
	@Modifying
	@Transactional
	@Query(value = "select * from SwitchIT where (((dReconday=:rDay or dReconday='0000') and (reconDate<=:rDay)) or (revisedDate=:rDay or dReconDay=:rDay)) "
			+ "and (originicid = :org) and (desticid= :dest) ORDER by entityId,txnDate,txntime asc",
            nativeQuery=true
    )
	public List<SwitchIT> swDestStat(@Param("rDay") String rDay,@Param("org") String org,@Param("dest") String dest);
	
	
	@Query(value="SELECT count(*) FROM SwitchIT "
			+ "where originicid=:org and desticid=:dest  and (oReconday='0000' or recondate=:curRecDate)",
			nativeQuery=true
	)
	public long getORGCount(@Param("org") String org,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	
	@Query(value="SELECT count(*) FROM SwitchIT "
			+ "where originicid=:org and desticid=:dest  and (dReconday='0000' or recondate=:curRecDate)",
			nativeQuery=true
	)
	public long getDESTCount(@Param("org") String org,@Param("dest") String dest,@Param("curRecDate") String curRecDate);
	@Modifying
	@Transactional
	@Query(value="INSERT INTO MCIT(amount,byWhom,cardNum,dReconStatus,dUpdCount," + 
			"defaultcurr,desticid,entityId,extractedFrom,forwardTo,i_a,instid," + 
			"KEYID,oReconStatus,oUpdCount,originicid,receivedFrm,receiveddate," + 
			"reconStage,recondate,remarks,rrn,stan,txndate,txnid,txntime,txntype," + 
			"dParamMatch,oParamMatch,dReconday,oReconday,correction,CDecDate,Checker," + 
			"MDecDate,Maker,revisedDate,fee,encPan) " + 
			"select amount,byWhom,cardNum,dReconStatus,dUpdCount," + 
			"defaultcurr,desticid,entityId,extractedFrom,forwardTo,i_a,instid," + 
			"KEYID,oReconStatus,oUpdCount,originicid,receivedFrm,receiveddate," + 
			"reconStage,recondate,remarks,rrn,stan,txndate,txnid,txntime,txntype," + 
			"dParamMatch,oParamMatch,dReconday,oReconday,correction,CDecDate,Checker," + 
			"MDecDate,Maker,revisedDate,fee,encPan " + 
			"FROM SwitchIT WHERE desticid='MC1' and dReconStatus=''",
			nativeQuery=true
	)
	public void saveMC();
	
	@Modifying
	@Transactional
	@Query(value="INSERT INTO VISAIT(amount,byWhom,cardNum,dReconStatus,dUpdCount,defaultcurr," + 
			"desticid,entityId,extractedFrom,forwardTo,i_a,instid,KEYID,oReconStatus,oUpdCount," + 
			"originicid,receivedFrm,receiveddate,reconStage,recondate,remarks,rrn,stan,txndate," + 
			"txnid,txntime,txntype,dParamMatch,oParamMatch,dReconday,oReconday,correction,CDecDate," + 
			"Checker,MDecDate,Maker,revisedDate,fee,encPan) " + 
			"SELECT amount,byWhom,cardNum,dReconStatus,dUpdCount,defaultcurr," + 
			"desticid,entityId,extractedFrom,forwardTo,i_a,instid,KEYID,oReconStatus,oUpdCount," + 
			"originicid,receivedFrm,receiveddate,reconStage,recondate,remarks,rrn,stan,txndate," + 
			"txnid,txntime,txntype,dParamMatch,oParamMatch,dReconday,oReconday,correction,CDecDate," + 
			"Checker,MDecDate,Maker,revisedDate,fee,encPan " + 
			"FROM SwitchIT WHERE desticid='V01' and dReconStatus=''",
			nativeQuery=true
	)
	public void saveVISA();
	
	@Modifying
	@Transactional
	@Query(value = "insert into SwitchITHist(`SwitchITHist`.`sno`,`SwitchITHist`.`amount`,`SwitchITHist`.`byWhom`,`SwitchITHist`.`cardNum`,`SwitchITHist`.`dReconStatus`,`SwitchITHist`.`dUpdCount`,`SwitchITHist`.`defaultcurr`,`SwitchITHist`.`desticid`,`SwitchITHist`.`entityId`,`SwitchITHist`.`extractedFrom`,`SwitchITHist`.`forwardTo`,`SwitchITHist`.`i_a`,`SwitchITHist`.`instid`,`SwitchITHist`.`KEYID`,`SwitchITHist`.`oReconStatus`,`SwitchITHist`.`oUpdCount`,`SwitchITHist`.`originicid`,`SwitchITHist`.`receivedFrm`,`SwitchITHist`.`receiveddate`,`SwitchITHist`.`reconStage`,`SwitchITHist`.`recondate`,`SwitchITHist`.`remarks`,`SwitchITHist`.`rrn`,`SwitchITHist`.`stan`,`SwitchITHist`.`txndate`,`SwitchITHist`.`txnid`,`SwitchITHist`.`txntime`,`SwitchITHist`.`txntype`,`SwitchITHist`.`dParamMatch`,`SwitchITHist`.`oParamMatch`,`SwitchITHist`.`dReconday`,`SwitchITHist`.`oReconday`,`SwitchITHist`.`correction`,`SwitchITHist`.`CDecDate`,`SwitchITHist`.`Checker`,`SwitchITHist`.`MDecDate`,`SwitchITHist`.`Maker`,`SwitchITHist`.`revisedDate`,`SwitchITHist`.`fee`,`SwitchITHist`.`encPan`)" + 
			"SELECT`SwitchIT`.`sno`,`SwitchIT`.`amount`,`SwitchIT`.`byWhom`,`SwitchIT`.`cardNum`,`SwitchIT`.`dReconStatus`,`SwitchIT`.`dUpdCount`,`SwitchIT`.`defaultcurr`,`SwitchIT`.`desticid`,`SwitchIT`.`entityId`,`SwitchIT`.`extractedFrom`,`SwitchIT`.`forwardTo`,`SwitchIT`.`i_a`,`SwitchIT`.`instid`,`SwitchIT`.`KEYID`,`SwitchIT`.`oReconStatus`,`SwitchIT`.`oUpdCount`,`SwitchIT`.`originicid`,`SwitchIT`.`receivedFrm`,`SwitchIT`.`receiveddate`,`SwitchIT`.`reconStage`,`SwitchIT`.`recondate`,`SwitchIT`.`remarks`,`SwitchIT`.`rrn`,`SwitchIT`.`stan`,`SwitchIT`.`txndate`,`SwitchIT`.`txnid`,`SwitchIT`.`txntime`,`SwitchIT`.`txntype`,`SwitchIT`.`dParamMatch`,`SwitchIT`.`oParamMatch`,`SwitchIT`.`dReconday`,`SwitchIT`.`oReconday`,`SwitchIT`.`correction`,`SwitchIT`.`CDecDate`,`SwitchIT`.`Checker`,`SwitchIT`.`MDecDate`,`SwitchIT`.`Maker`,`SwitchIT`.`revisedDate`,`SwitchIT`.`fee`,`SwitchIT`.`encPan`" + 
			"FROM SwitchIT where (oReconday=:prvDay or oReconday=:rDay )and (dReconday=:prvDay or dReconday=:rDay)",
            nativeQuery=true
    )
	public void moveToHist(@Param("rDay") String rDay,@Param("prvDay") String prvDay);
	
	@Modifying
	@Transactional
	@Query(value = "delete from SwitchIT where oReconday=:rDay and dReconday=:rDay",
            nativeQuery=true
    )
	public void deleteDayEnd(@Param("rDay") String rDay);
	
	@Transactional
	@Query(value = "select max(sno) from SwitchIT",
            nativeQuery=true
    )
	public int getMaxSno();
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchIT set fee='EJNR' where originicid='A01' and receiveddate=:reconDateC",
            nativeQuery=true
    )
	public void updateEJStat(@Param("reconDateC") String reconDateC);
	
	
	@Modifying
	@Transactional
	@Query(value = "update KblReconTxns.SwitchIT a,KblReconciliation.downloadstatistics b set a.fee='EJRD' " + 
			"where a.entityId=substr(b.fileName,1,8) " + 
			"and substr(b.fileName,9,19)=:reconDate " + 
			"and a.originicid='A01' and a.fee='EJNR' AND a.receiveddate=:reconDateC",
            nativeQuery=true
    )
	public void updateEJStat2(@Param("reconDateC") String reconDateC,@Param("reconDate") String reconDate);
	
	
	
	
	
	
	@Transactional
	@Query(value = "select * from SwitchIT where entityId=:entityId and substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<SwitchIT> ejDataQuery1(@Param("entityId") String  entityId,@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from SwitchIT where entityId=:entityId and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<SwitchIT> ejDataQuery2(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from SwitchIT where entityId=:entityId and txndate=:frmDate and substr(stan,2,length(stan))=:stan)",nativeQuery=true)
	public List<SwitchIT> ejDataQuery3(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from SwitchIT where entityId=:entityId and txndate=:frmDate",nativeQuery=true)
	public List<SwitchIT> ejDataQuery4(@Param("entityId") String  entityId,
			@Param("frmDate") String  frmDate);
	
	@Transactional
	@Query(value = "select * from SwitchIT where substr(stan,2,length(stan))=:stan and (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<SwitchIT> ejDataQuery5(@Param("stan") String  stan,
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from SwitchIT where (txndate between :frmDate and :toDate)",nativeQuery=true)
	public List<SwitchIT> ejDataQuery6(
			@Param("frmDate") String  frmDate,@Param("toDate") String  toDate);
	
	@Transactional
	@Query(value = "select * from SwitchIT where txndate=:frmDate and stan=:stan",nativeQuery=true)
	public List<SwitchIT> ejDataQuery7(
			@Param("frmDate") String  frmDate,@Param("stan") String  stan);
	
	@Transactional
	@Query(value = "select * from SwitchIT where txndate=:frmDate",nativeQuery=true)
	public List<SwitchIT> ejDataQuery8(
			@Param("frmDate") String  frmDate);
}