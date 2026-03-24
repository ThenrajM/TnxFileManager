package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.HostITStatus;

@Repository
public interface HOSTITSTATUSRepository extends CrudRepository<HostITStatus, Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO HostITStatusHist(`HostITStatusHist`.`sno`,`HostITStatusHist`.`Channel`,`HostITStatusHist`.`amount`,`HostITStatusHist`.`byWhom`,`HostITStatusHist`.`entityId`,`HostITStatusHist`.`keyId`,`HostITStatusHist`.`o_d`,`HostITStatusHist`.`paramMatch`,`HostITStatusHist`.`receivedDate`,`HostITStatusHist`.`reconDate`,`HostITStatusHist`.`reconStage`,`HostITStatusHist`.`reconStatus`,`HostITStatusHist`.`remarks`,`HostITStatusHist`.`txnId`,`HostITStatusHist`.`updCount`,`HostITStatusHist`.`txnDate`,`HostITStatusHist`.`txnTime`,`HostITStatusHist`.`reconDay`,`HostITStatusHist`.`revisedDate`,`HostITStatusHist`.`txnType`)" + 
			"SELECT `HostITStatus`.`sno`,`HostITStatus`.`Channel`,`HostITStatus`.`amount`,`HostITStatus`.`byWhom`,`HostITStatus`.`entityId`,`HostITStatus`.`keyId`,`HostITStatus`.`o_d`,`HostITStatus`.`paramMatch`,`HostITStatus`.`receivedDate`,`HostITStatus`.`reconDate`,`HostITStatus`.`reconStage`,`HostITStatus`.`reconStatus`,`HostITStatus`.`remarks`,`HostITStatus`.`txnId`,`HostITStatus`.`updCount`,`HostITStatus`.`txnDate`,`HostITStatus`.`txnTime`,`HostITStatus`.`reconDay`,`HostITStatus`.`revisedDate`, `HostITStatus`.`txnType`" + 
			"FROM HostITStatus",
            nativeQuery=true
    )
	public void moveToHist();
	
	@Modifying
	@Transactional
	@Query(value = "truncate HostITStatus",
            nativeQuery=true
    )
	public void deleteDayEnd();
}