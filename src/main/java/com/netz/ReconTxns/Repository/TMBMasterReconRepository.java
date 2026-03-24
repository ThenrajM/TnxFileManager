package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.MASTERIT;


public interface TMBMasterReconRepository extends CrudRepository<MASTERIT, Integer> 
{

	 @Modifying
		@Transactional
		@Query(value="update MASTERIT a,SwitchIT b,HostIT c set a.dReconStatus='9' , b.oReconStatus='9' , c.oReconStatus='9'  where a.authCode=b.stan and b.stan=c.stan "
				+ "and a.cardNum=c.cardNum and a.cardNum=b.cardNum and a.originicid='M01' and b.originicid='M01' and c.originicid='M01' and a.msgType='200' and b.dum4='NA' "
				+ "and c.entityId=b.entityId and a.entityId=b.entityId and a.txndate=b.txndate and a.txndate=c.txndate and a.originalTxnType<>'CC' and a.dReconStatus<>'9' and "
				+ "a.dum4<>'DUP' and b.oReconStatus='0' and c.oReconStatus='0' and c.settlementDate='NA' and a.destinationAmount=b.destinationAmount and a.receiveddate=:frmdate "
				+ " and c.receiveddate<=:frmdate and b.receiveddate<=:frmdate", nativeQuery=true)
		    public void MasterReconIss1(@Param("frmdate") String frmdate);
	    
	    @Modifying
	   	@Transactional
	   	@Query(value="update MASTERIT a,SwitchIT b,HostIT c set a.dReconStatus='9' , b.oReconStatus='9' , c.oReconStatus='9'  where a.authCode=b.stan and b.stan=c.stan "
	   			+ "and a.cardNum=c.cardNum and a.cardNum=b.cardNum and a.originicid='M01' and b.originicid='M01' and c.originicid='M01' and a.msgType='200' and b.dum4='NA' "
	   			+ "and c.entityId=b.entityId and a.entityId=b.entityId and a.txndate=b.txndate and a.txndate=c.txndate and a.originalTxnType<>'CC' and a.dReconStatus<>'9' and a.dum4<>'DUP' and "
	   			+ "b.oReconStatus='0' and c.oReconStatus='0' and c.settlementDate='NA' and a.receiveddate=:frmdate and c.receiveddate<=:frmdate and b.receiveddate<=:frmdate ", nativeQuery=true)
	   	    public void MasterReconIss2(@Param("frmdate") String frmdate);
 
    
}
