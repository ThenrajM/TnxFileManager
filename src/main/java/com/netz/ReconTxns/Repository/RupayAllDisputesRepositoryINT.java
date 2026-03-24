package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayAllDisputesINT;

@Repository
public interface RupayAllDisputesRepositoryINT extends CrudRepository<RupayAllDisputesINT,Integer>
{
	@Query(value = "select * from RupayAllDisputesINT where filedate=:filedate and iOrA=:iOrA",nativeQuery=true)
	public List<RupayAllDisputesINT> getRupayAllDisputes(@Param("filedate") String filedate,
			@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT * FROM RupayAllDisputesINT where functionCode='262' " + 
			"and filedate=:filedate and cycle=:cycle and iOrA=:iOrA",nativeQuery=true)
	public List<RupayAllDisputesINT> getRefundValues(
			@Param("filedate") String filedate,
			@Param("cycle") String cycle,
			@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT * FROM RupayAllDisputesINT where functionCode='265' " + 
			"and iOrA='ISS' and actiontaken='PENDING' ",nativeQuery=true)
	public List<RupayAllDisputesINT> getRUPAYISSTIPSPENDING();
	
	@Query(value = "SELECT * FROM RupayAllDisputesINT where functionCode='265' " + 
			"and filedate=:filedate and cycle=:cycle and iOrA=:iOrA and actiontaken='PENDING' ",nativeQuery=true)
	public List<RupayAllDisputesINT> getTSPENDING(
			@Param("filedate") String filedate,
			@Param("cycle") String cycle,
			@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT (case when sum(disputeAmount) is null then 0 else cast(sum(disputeAmount) as char) end) FROM RupayAllDisputesINT where functionCode='265' " + 
			"and filedate=:filedate and cycle=:cycle and iOrA=:iOrA and actiontaken='PENDING' ",nativeQuery=true)
	public String getRUPAYISSTIPSPENDINGAMT(@Param("filedate") String filedate,
			@Param("cycle") String cycle,@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT (case when sum(disputeAmount) is null then 0 else cast(sum(disputeAmount) as char) end) FROM RupayAllDisputesINT where functionCode='265' " + 
			"and filedate=:filedate and cycle=:cycle and iOrA=:iOrA and actiontaken='CREDITED' ",nativeQuery=true)
	public String getRUPAYISSTIPSCREDITEDAMT(@Param("filedate") String filedate,
			@Param("cycle") String cycle,@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT * FROM RupayAllDisputesINT where functionCode='265' " + 
			"and (dum1 between :frmrange and :torange) and iOrA=:iOrA and actiontaken='PENDING' ",nativeQuery=true)
	public List<RupayAllDisputesINT> getTSPENDINGRANGED(
			@Param("frmrange") String frmrange,@Param("torange") String torange,@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT * FROM RupayAllDisputesINT where functionCode='265' " + 
			"and filedate=:filedate and cycle=:cycle and iOrA=:iOrA and actiontaken='CREDITED' ",nativeQuery=true)
	public List<RupayAllDisputesINT> getTSCREDITED(
			@Param("filedate") String filedate,
			@Param("cycle") String cycle,
			@Param("iOrA") String iOrA);
	
	@Query(value = "SELECT * FROM RupayAllDisputesINT where functionCode='265' " + 
			"and  (dum1 between :frmrange and :torange) and iOrA=:iOrA and actiontaken='CREDITED' ",nativeQuery=true)
	public List<RupayAllDisputesINT> getTSCREDITEDRANGED(
			@Param("frmrange") String frmrange,@Param("torange") String torange,@Param("iOrA") String iOrA);
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT a join HostIT b on a.rrn=b.rrn and a.cardAcceptorTerminalId=b.entityId"
			+ " and a.txndate2=b.txndate and a.cardCheck=concat(substring(b.cardNum,1,6),substring(b.cardNum,13,4)) set a.fullCardNum=b.cardNum"
			+ ",a.creditAcc=b.creditAcc,a.debitAcc=b.debitAcc,a.glStatus=b.dum1,a.dum2=b.txntime where b.originicid='RP1' and a.filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp1(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT a join HostITHistRecent b on a.rrn=b.rrn and a.cardAcceptorTerminalId=b.entityId"
			+ " and a.txndate2=b.txndate and a.cardCheck=concat(substring(b.cardNum,1,6),substring(b.cardNum,13,4)) set a.fullCardNum=b.cardNum"
			+ ",a.creditAcc=b.creditAcc,a.debitAcc=b.debitAcc,a.glStatus=b.dum1 where b.originicid='RP1' and a.filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp3(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT a join HostITRecentNew b on a.rrn=substring(b.rrn,2,12) and a.cardAcceptorTerminalId=b.entityId"
			+ " and a.txndate2=b.txndate and a.cardCheck=concat(substring(b.cardNum,1,6),substring(b.cardNum,13,4)) set a.fullCardNum=b.cardNum"
			+ ",a.creditAcc=b.creditAcc,a.debitAcc=b.debitAcc,a.glStatus=b.dum1 where b.originicid='RP1' and b.dum1='PRCR' and a.filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp3a(@Param("filedate") String filedate);
	
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT a join HostIT b on a.rrn=substring(b.rrn,2,12) and a.cardAcceptorTerminalId=b.entityId"
			+ " and a.txndate2=b.txndate and a.cardCheck=concat(substring(b.cardNum,1,6),substring(b.cardNum,13,4)) set "
			+ "a.glStatusRev=b.dum1 where b.originicid='RP1' and a.filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp4(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT a join HostITHistRecent b on a.rrn=substring(b.rrn,2,12) and a.cardAcceptorTerminalId=b.entityId"
			+ " and a.txndate2=b.txndate and a.cardCheck=concat(substring(b.cardNum,1,6),substring(b.cardNum,13,4)) set "
			+ "a.glStatusRev=b.dum1 where b.originicid='RP1' and a.filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp5(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT a join HostITRecentNew b on a.rrn=substring(b.rrn,2,12) and a.cardAcceptorTerminalId=b.entityId"
			+ " and a.txndate2=b.txndate and a.cardCheck=concat(substring(b.cardNum,1,6),substring(b.cardNum,13,4)) set "
			+ "a.glStatusRev=b.dum1 where b.originicid='RP1' and a.filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp6(@Param("filedate") String filedate);
	
	
	@Transactional
	@Modifying
	@Query(value = "update RupayAllDisputesINT set binDiff=(concat(substring(pan,1,6),substring(pan,16,4))-"
			+ "concat(substring(fullCardNum,1,6),substring(fullCardNum,13,4))) where filedate=:filedate",nativeQuery=true)
	public void updateRPAccNumAllDisp2(@Param("filedate") String filedate);
}
