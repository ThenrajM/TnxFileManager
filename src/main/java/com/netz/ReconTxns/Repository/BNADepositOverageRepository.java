package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.BNADepositOverage;

@Repository
public interface BNADepositOverageRepository extends CrudRepository<BNADepositOverage,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "delete from BNADepositOverage where curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void bnadepoovg1(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNADepositOverage (amount,atmid,txndate,txntime,errorcodes,narration," + 
			"txntype,originicid,desticid,stan,cardNum,debitacc,curRecDate) " + 
			"(select (amount)*0.01 as amount,entityId,makedate('2020',`txndate` % 1000),txntime,dum5 as errcodes, " + 
			"narration,txntype,originicid,desticid,substr(stan,2,6) as stan,cardNum,CDecDate,:curRecDate from KblReconTxns.EJIT " + 
			"where substr(entityId,1,3)='KBN' and " + 
			"(dum5 like '%CODE 0172%'                   or dum1 like '%CODE 0172%'                  or narration like '%CODE 0172%'" + 
			"or dum5 like '%CASH RETRACT%'              or dum1 like '%CASH RETRACT%'               or narration like '%CASH RETRACT%'  " + 
			"or dum5 like '%ISSUER TIMEOUT%'            or dum1 like '%ISSUER TIMEOUT%'             or narration like '%ISSUER TIMEOUT%' " + 
			"or dum5 like '%SWITCH NOT AVAILABLE%'      or dum1 like '%SWITCH NOT AVAILABLE%'       or narration like '%SWITCH NOT AVAILABLE%' " + 
			"or dum5 like '% JAM%'                      or dum1 like '% JAM%'                       or narration like '% JAM%' " + 
			"or dum5 like '%RETAINED%'                  or dum1 like '%RETAINED%'                   or narration like '%RETAINED%' " + 
			"or dum5 like '%SYSTEM ERROR%'              or dum1 like '%SYSTEM ERROR%'               or narration like '%SYSTEM ERROR%' " + 
			"or dum5 like '%HARDWARE ERROR%'            or dum1 like '%HARDWARE ERROR%'             or narration like '%HARDWARE ERROR%' " + 
			"or dum5 like '%JOURNALING STARTED%'        or dum1 like '%JOURNALING STARTED%'         or narration like '%JOURNALING STARTED%' " + 
			"or dum5 like '%MACHINE IS OUT OF SERVICE%' or dum1 like '%MACHINE IS OUT OF SERVICE%'  or narration like '%MACHINE IS OUT OF SERVICE%' " + 
			"or dum5 like '%NETWORK TIME OUT%'          or dum1 like '%NETWORK TIME OUT%'           or narration like '%NETWORK TIME OUT%' " + 
			"or dum5 like '%POWER ON%'                  or dum1 like '%POWER ON%'                   or narration like '%POWER ON%'" +
			"or dum5 like '%Retraction No%'             or dum1 like '%Retraction No%'              or narration like '%Retraction No%'" +
			"or dum5 like '%Banknote jam%'              or dum1 like '%Banknote jam%'               or narration like '%Banknote jam%'" +
			"or dum5 like '% Serial%'                   or dum1 like '% Serial%'                    or narration like '% Serial%'" +
			"or dum5 like '%1stGENAC Result : AAC%'     or dum1 like '%1stGENAC Result : AAC%'      or narration like '%1stGENAC Result : AAC%') and entityId=:entityId "+ 
			"and (substr(stan,2,6)>=:frmStan and substr(stan,2,6)<=:toStan) " + 
			"and (txndate>=:frmdate and txndate<=:todate))",
            nativeQuery=true
    )
	public void bnadepoovg2OLD1(@Param("entityId") String entityId,@Param("frmStan") String frmStan,
			                @Param("toStan") String toStan,@Param("curRecDate") String curRecDate,
			                @Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into BNADepositOverage (amount,atmid,txndate,txntime,errorcodes,narration," + 
			"txntype,originicid,desticid,stan,cardNum,debitacc,curRecDate) " + 
			"(select (amount)*0.01 as amount,entityId,makedate('2020',`txndate` % 1000),txntime,dum5 as errcodes, " + 
			"narration,txntype,respCode,desticid,substr(stan,2,6) as stan,cardNum,CDecDate,:curRecDate from KblReconTxns.EJIT " + 
			"where substr(entityId,1,3)='KBN' and " + 
			"(dum5 like '%CODE 0172%'                   or dum1 like '%CODE 0172%'                  or narration like '%CODE 0172%'" + 
			"or dum5 like '%CASH RETRACT%'              or dum1 like '%CASH RETRACT%'               or narration like '%CASH RETRACT%'  " + 
			"or dum5 like '%ISSUER TIMEOUT%'            or dum1 like '%ISSUER TIMEOUT%'             or narration like '%ISSUER TIMEOUT%' " + 
			"or dum5 like '%SWITCH NOT AVAILABLE%'      or dum1 like '%SWITCH NOT AVAILABLE%'       or narration like '%SWITCH NOT AVAILABLE%' " + 
			"or dum5 like '% JAM%'                      or dum1 like '% JAM%'                       or narration like '% JAM%' " + 
			"or dum5 like '%RETAINED%'                  or dum1 like '%RETAINED%'                   or narration like '%RETAINED%' " + 
			"or dum5 like '%SYSTEM ERROR%'              or dum1 like '%SYSTEM ERROR%'               or narration like '%SYSTEM ERROR%' " + 
			"or dum5 like '%HARDWARE ERROR%'            or dum1 like '%HARDWARE ERROR%'             or narration like '%HARDWARE ERROR%' " + 
			"or dum5 like '%JOURNALING STARTED%'        or dum1 like '%JOURNALING STARTED%'         or narration like '%JOURNALING STARTED%' " + 
			"or dum5 like '%MACHINE IS OUT OF SERVICE%' or dum1 like '%MACHINE IS OUT OF SERVICE%'  or narration like '%MACHINE IS OUT OF SERVICE%' " + 
			"or dum5 like '%NETWORK TIME OUT%'          or dum1 like '%NETWORK TIME OUT%'           or narration like '%NETWORK TIME OUT%' " + 
			"or dum5 like '%Retraction No%'             or dum1 like '%Retraction No%'              or narration like '%Retraction No%' " +
			"or dum5 like '%POWER ON%'                  or dum1 like '%POWER ON%'                   or narration like '%POWER ON%' " +
			"or dum5 like '%Banknote jam%'              or dum1 like '%Banknote jam%'               or narration like '%Banknote jam%'" +
			"or dum5 like '% Serial%'                   or dum1 like '% Serial%'                    or narration like '% Serial%'" +
			"or dum5 like '%1stGENAC Result : AAC%'     or dum1 like '%1stGENAC Result : AAC%'      or narration like '%1stGENAC Result : AAC%') and entityId=:entityId "+ 
			"and (concat(txndate,substr(stan,2,6)) between concat(:frmdate,:frmStan) and concat(:todate,:toStan)))",
            nativeQuery=true
    )
	public void bnadepoovg2(@Param("entityId") String entityId,@Param("frmStan") String frmStan,
            @Param("toStan") String toStan,@Param("curRecDate") String curRecDate,
            @Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNADepositOverage a,HostIT b set a.creditacc=b.creditAcc,a.debitacc=b.debitAcc " + 
			"where a.atmid=b.entityId and a.stan=substr(b.stan,2,6) and a.originicid=b.originicid and a.desticid=b.desticid" + 
			"and a.curRecDate=:curRecDate",
            nativeQuery=true
    )
	public void bnadepoovg3(@Param("curRecDate") String curRecDate);
	
	@Modifying
	@Transactional
	@Query(value = "update BNADepositOverage set debitAcc=substr(debitAcc,length(debitAcc)-15,length(debitAcc)) "
			+ "where curRecDate=:curRecDate and length(debitAcc)>19 ",
            nativeQuery=true
    )
	public void bnadepoovg4(@Param("curRecDate") String curRecDate);
	
	
	@Query(value="select * from BNADepositOverage where curRecDate=:curRecDate "+
		     "and txntype<>'W' and amount<>'0' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where txndate=:curRecDate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDepoOverageList1(@Param("curRecDate") String curRecDate);

	@Query(value="select * from BNADepositOverage where curRecDate=:curRecDate "+
	     "and txntype<>'W' and errorcodes like '%Banknote jam%' "+
	     "and atmid in (select bnaId from BNARecyclerReconReport " + 
	     "where txndate=:curRecDate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDepoOverageList2(@Param("curRecDate") String curRecDate);
	
	
	
	@Query(value="select * from BNADepositOverage where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate "+
		     "and txntype<>'W' and amount<>'0' and (errorcodes not like '%1stGENAC Result : AAC%' and errorcodes not like '%Banknote jam%') "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageA00(@Param("frmdate") String frmdate);
	
	@Query(value="select * from BNADepositOverage where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate and atmid=:bnaId "+
		     "and txntype<>'W' and amount<>'0' and (errorcodes not like '%1stGENAC Result : AAC%' and errorcodes not like '%Banknote jam%') "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageA01(@Param("frmdate") String frmdate,@Param("bnaId") String bnaId);
	
	@Query(value="select * from BNADepositOverage where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) "+
		     "and txntype<>'W' and amount<>'0' and (errorcodes not like '%1stGENAC Result : AAC%' and errorcodes not like '%Banknote jam%') "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageA10(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	
	@Query(value="select * from BNADepositOverage where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) and atmid=:bnaId "+
		     "and txntype<>'W' and amount<>'0' and (errorcodes not like '%1stGENAC Result : AAC%' and errorcodes not like '%Banknote jam%') "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageA11(@Param("frmdate") String frmdate,
			@Param("todate") String todate,@Param("bnaId") String bnaId);
	
	
	
	
	@Query(value="select * from BNADepositOverage where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate "+
		     "and txntype<>'W' and errorcodes like '%Banknote jam%' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageB00(@Param("frmdate") String frmdate);
	
	@Query(value="select * from BNADepositOverage where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate and atmid=:bnaId "+
		     "and txntype<>'W' and errorcodes like '%Banknote jam%' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageB01(@Param("frmdate") String frmdate,@Param("bnaId") String bnaId);
	
	@Query(value="select * from BNADepositOverage where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) "+
		     "and txntype<>'W' and errorcodes like '%Banknote jam%' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageB10(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	
	@Query(value="select * from BNADepositOverage where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) and atmid=:bnaId "+
		     "and txntype<>'W' and errorcodes like '%Banknote jam%' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageB11(@Param("frmdate") String frmdate,
			@Param("todate") String todate,@Param("bnaId") String bnaId);
	
	
	
	@Query(value="select * from BNADepositOverage where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate "+
		     "and txntype<>'W' and amount<>'0' and errorcodes like '%1stGENAC Result : AAC%' and originicid='0' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageC00(@Param("frmdate") String frmdate);
	
	@Query(value="select * from BNADepositOverage where concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2))=:frmdate and atmid=:bnaId "+
		     "and txntype<>'W' and amount<>'0' and errorcodes like '%1stGENAC Result : AAC%' and originicid='0' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2))=:frmdate and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageC01(@Param("frmdate") String frmdate,@Param("bnaId") String bnaId);
	
	@Query(value="select * from BNADepositOverage where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) "+
		     "and txntype<>'W' and amount<>'0' and errorcodes like '%1stGENAC Result : AAC%' and originicid='0' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageC10(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	
	@Query(value="select * from BNADepositOverage where (concat(substr(curRecDate,7,4),substr(curRecDate,4,2),substr(curRecDate,1,2)) between :frmdate and :todate) and atmid=:bnaId "+
		     "and txntype<>'W' and amount<>'0' and errorcodes like '%1stGENAC Result : AAC%' and originicid='0' "+
		     "and atmid in (select bnaId from BNARecyclerReconReport " + 
		     "where (concat(substr(txndate,7,4),substr(txndate,4,2),substr(txndate,1,2)) between :frmdate and :todate) and excessCash<>'0') ",nativeQuery=true)
	public List<BNADepositOverage> getDetBNADepositOverageC11(@Param("frmdate") String frmdate,
			@Param("todate") String todate,@Param("bnaId") String bnaId);

}
