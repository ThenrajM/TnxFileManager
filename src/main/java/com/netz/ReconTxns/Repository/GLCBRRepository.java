package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.GLCBRReport;

@Repository
public interface GLCBRRepository extends CrudRepository<GLCBRReport,Integer>
{
	@Modifying
	@Transactional
	@Query(value = "delete from GLCBRReport where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void deleteTxnStat(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into GLCBRReport (UID1,txndate,txntime,pan,accNo,refNo,txnAmt,txnType,txnGroup,atmid, " + 
			"tranId,glBalance,originicid,desticid,lastStan,txndateJulian,curRecDate,byWhom,remarks,refNo2) " + 
			"(select concat(entityId,substr(stan,2,length(stan)),round(cast(amount as unsigned)/100)), " + 
			"originalTxnDate,txntime,cardNum,debitAcc,stan,round(cast(amount as unsigned)/100),originalTxnType,txnGroup,entityId,cbsTranId, " + 
			"atmRunningBal,originicid,desticid,:frmStan,txndate,:curRecDate,:username,:remarks,'X' from HostIT " + 
			"where txnType='W' and entityId=:entityId " + 
			"and substr(stan,2,6)>=:frmStan and receiveddate<=:receiveddate) ", 
            nativeQuery=true
    )
	public void insertTxnStat1(@Param("entityId") String entityId    ,@Param("frmStan") String frmStan,
			                   @Param("curRecDate") String curRecDate,@Param("receiveddate") String receiveddate,
			                   @Param("username") String username    ,@Param("remarks") String remarks);

	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport a,SwitchIT b set a.switchStatus=b.originalRespCode, " + 
			"a.switchStatusRev=b.originalRevCode " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and a.txntime=b.txntime and a.refNo=b.stan " + 
			"and a.atmid=b.entityId and (substr(b.entityId,1,3)='KBL') " + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat1(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set switchStatus='NA' where " + 
			"switchStatus is null and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat2(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport a,EJIT b set a.ejStatus=b.respCode " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid " + 
			"and a.txnDateJulian=b.txndate and substr(a.refNo,2,length(a.refNo))=substr(b.stan,2,length(b.stan)) "+
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBL') " + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void updateTxnStat3(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set ejStatus='NA' " + 
			"where ejStatus is null and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat4(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport a,VISAIT b set a.icStatus=b.originalRespCode "+ 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and substr(a.refNo,2,length(a.refNo))=substr(b.stan,length(b.stan)-5,length(b.stan)) " + 
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBL') " + 
			"and a.desticid='V01'and a.curRecDate=:curRecDate and b.i_a='A' ",
            nativeQuery=true
    )
	public void updateTxnStat5(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set icStatus='NA' " + 
			"where icStatus is null and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat6(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport a,NFSIT b set a.icStatus=b.originalRespCode " + 
			"where a.originicid=b.originicid and a.desticid=b.desticid and a.txnDateJulian=b.txndate " + 
			"and substr(a.refNo,2,length(a.refNo))=substr(b.stan,length(b.stan)-5,length(b.stan)) " + 
			"and a.atmid=b.entityId  and (substr(b.entityId,1,3)='KBL') " + 
			"and a.desticid='NF1' and a.curRecDate=:curRecDate and b.i_a='A' ",
            nativeQuery=true
    )
	public void updateTxnStat7(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set icStatus='NA' " + 
			"where icStatus is null and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat8(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set txnChannel='NFS' where desticid='NF1' and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat9(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set txnChannel='OWN' where desticid='H01' and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat10(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set txnChannel='VISA' where desticid='V01' and curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat11(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set currStan='0' where curRecDate=:curRecDate ",
            nativeQuery=true
    )
	public void updateTxnStat12(@Param("curRecDate") String curRecDate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update GLCBRReport set currStan=:frmStan, "
			      +"refNo2=(case when refNo<:frmStan then curRecDate else 'X' end) "
			      +"where curRecDate=:curRecDate and atmid=:entityId",
            nativeQuery=true
    )
	public void updateTxnStat13(@Param("entityId") String entityId    ,@Param("frmStan") String frmStan,
                                @Param("curRecDate") String curRecDate);
	
}
