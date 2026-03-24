package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.VISAIT;


public interface TMBVisaReconRepository extends CrudRepository<VISAIT, Integer> 
{

    @Modifying
	@Transactional
	@Query(value="update VISAIT a,SwitchIT b,HostIT c set a.dReconStatus='9' , b.oReconStatus='9' , c.oReconStatus='9'  where a.authCode=b.stan and b.stan=c.stan "
			+ "and a.cardNum=c.cardNum and a.cardNum=b.cardNum and a.originicid='V01' and b.originicid='V01' and c.originicid='V01' and a.reasonCode='00' and b.dum4='NA'"
			+ "and c.entityId=b.entityId and a.txndate=b.txndate and a.txndate=c.txndate and a.originalTxnType<>'CC' and a.dReconStatus<>'9' and a.dum4<>'DUP' and "
			+ "b.oReconStatus='0' and c.oReconStatus='0' and c.settlementDate='NA' and a.destinationAmount=b.destinationAmount "
			+ " and a.receiveddate=:frmdate and c.receiveddate<=:frmdate and b.receiveddate<=:frmdate", nativeQuery=true)
	    public void VisaReconIss1(@Param("frmdate") String frmdate);
    
    @Modifying
   	@Transactional
   	@Query(value="update VISAIT a,SwitchIT b,HostIT c set a.dReconStatus='9' , b.oReconStatus='9' , c.oReconStatus='9'  where a.authCode=b.stan and b.stan=c.stan "
   			+ "and a.cardNum=c.cardNum and a.cardNum=b.cardNum and a.originicid='V01' and b.originicid='V01' and c.originicid='V01' and a.reasonCode='00' and b.dum4='NA' "
   			+ "and c.entityId=b.entityId and a.txndate=b.txndate and a.txndate=c.txndate and a.originalTxnType<>'CC' and a.dReconStatus<>'9' and a.dum4<>'DUP' and "
   			+ "b.oReconStatus='0' and c.oReconStatus='0' and c.settlementDate='NA' and a.receiveddate=:frmdate and c.receiveddate<=:frmdate and b.receiveddate<=:frmdate ", nativeQuery=true)
   	    public void VisaReconIss2(@Param("frmdate") String frmdate);
 
    
}
