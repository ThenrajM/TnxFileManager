package com.netz.ReconTxns.Repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RUPAYITINT;

@Repository
public interface RUPAYITRepositoryINT extends CrudRepository<RUPAYITINT,String>
{	
	@Transactional
	@Modifying
	@Query(value="update RUPAYITINT a join HostIT b " + 
			"on a.entityId=b.entityId and a.stan=b.stan " + 
			"set a.fee=b.cbsTranId " + 
			"where (substring(a.cardNum,1,9)='000652237' or substring(a.cardNum,1,9)='000652329') " + 
			"and a.txndate<=:curRecDate and (substring(b.cardNum,1,6)='652237' or substring(b.cardNum,1,6)='652329' or substring(b.cardNum,1,6)='817374') " + 
			"and b.txndate<=:curRecDate and a.fee is null",nativeQuery=true)
	public void updateRupayDMS1(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select count(*) from RUPAYITINT where originalTxnType in (21,70) and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and receiveddate=:curRecDate and substring(extractedFrom,1,2)='86'",nativeQuery=true)
	public Integer smsindmscount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select cast(truncate(sum(amount)*0.01,2) as char) from RUPAYITINT where originalTxnType in (21,70) and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and receiveddate=:curRecDate and substring(extractedFrom,1,2)='86'",nativeQuery=true)
	public String smsindmsamount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select count(*) from RUPAYITINT where originalTxnType in (25,04) and (substring(cardNum,4,6)='652237' or substring(cardNum,4,6)='652329' or substring(b.cardNum,1,6)='817374') and originalRespCode='00' and receiveddate=:curRecDate and substring(extractedFrom,1,2)='86'",nativeQuery=true)
	public Integer dmsinsmscount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from RUPAYITINT where originalTxnType in (25,04) and (substring(cardNum,4,6)='652237' or substring(cardNum,4,6)='652329' or substring(b.cardNum,1,6)='817374') and originalRespCode='00' and receiveddate=:curRecDate and substring(extractedFrom,1,2)='86'",nativeQuery=true)
	public Integer dmsinsmsamount(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select count(*) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='861' ",nativeQuery=true)
	public String getrpcycle1count(@Param("recondate") String recondate);
	
	@Query(value = "select cast(truncate(sum(amount)*0.01,2) as char) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='861' ",nativeQuery=true)
	public String getrpcycle1amount(@Param("recondate") String recondate);
	
	@Query(value = "select count(*) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='862' ",nativeQuery=true)
	public String getrpcycle2count(@Param("recondate") String recondate);
	
	@Query(value = "select cast(truncate(sum(amount)*0.01,2) as char) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='862' ",nativeQuery=true)
	public String getrpcycle2amount(@Param("recondate") String recondate);
	
	@Query(value = "select count(*) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='863' ",nativeQuery=true)
	public String getrpcycle3count(@Param("recondate") String recondate);
	
	@Query(value = "select cast(truncate(sum(amount)*0.01,2) as char) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='863' ",nativeQuery=true)
	public String getrpcycle3amount(@Param("recondate") String recondate);
	
	@Query(value = "select count(*) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='864' ",nativeQuery=true)
	public String getrpcycle4count(@Param("recondate") String recondate);
	
	@Query(value = "select cast(truncate(sum(amount)*0.01,2) as char) from RUPAYITINT where receiveddate=:recondate " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and originicid='RP1' " + 
			"and originalTxnType in ('25','04') and substring(extractedFrom,1,3)='864' ",nativeQuery=true)
	public String getrpcycle4amount(@Param("recondate") String recondate);
	
	/////////////////////////////////////
	
	@Query(value = "select count(*) from RUPAYITINT where originalTxnType in (21,70) " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and " + 
			"txndate=:curRecDate and substring(extractedFrom,1,2)='86' " + 
			"and substring(rrn,2,12) in (select rrn from RupayPresentmentTable) ",nativeQuery=true)
	public Integer smsindmscountDMSTALLY(@Param("curRecDate") String curRecDate);
	
	@Query(value = "select (case when sum(amount) is null then 0 else cast(truncate(sum(amount)*0.01,2) as char) end) "+
			"from RUPAYITINT where originalTxnType in (21,70) " + 
			"and substring(cardNum,4,6) not in ('652237','652329','817374') and originalRespCode='00' and " + 
			"txndate=:curRecDate and substring(extractedFrom,1,2)='86' " + 
			"and substring(rrn,2,12) in (select rrn from RupayPresentmentTable) ",nativeQuery=true)
	public String smsindmsamountDMSTALLY(@Param("curRecDate") String curRecDate);

}
