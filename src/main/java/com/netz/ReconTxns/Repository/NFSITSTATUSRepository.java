package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.NFSITStatus;

@Repository
public interface NFSITSTATUSRepository extends CrudRepository<NFSITStatus, Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO NFSITStatusHist(`NFSITStatusHist`.`sno`,`NFSITStatusHist`.`Channel`,`NFSITStatusHist`.`amount`,`NFSITStatusHist`.`byWhom`,`NFSITStatusHist`.`entityId`,`NFSITStatusHist`.`keyId`,`NFSITStatusHist`.`o_d`,`NFSITStatusHist`.`paramMatch`,`NFSITStatusHist`.`receivedDate`,`NFSITStatusHist`.`reconDate`,`NFSITStatusHist`.`reconStage`,`NFSITStatusHist`.`reconStatus`,`NFSITStatusHist`.`remarks`,`NFSITStatusHist`.`txnId`,`NFSITStatusHist`.`updCount`,`NFSITStatusHist`.`txnDate`,`NFSITStatusHist`.`txnTime`,`NFSITStatusHist`.`reconDay`,`NFSITStatusHist`.`revisedDate`,`NFSITStatusHist`.`txnType`)" + 
			"SELECT `NFSITStatus`.`sno`,`NFSITStatus`.`Channel`,`NFSITStatus`.`amount`,`NFSITStatus`.`byWhom`,`NFSITStatus`.`entityId`,`NFSITStatus`.`keyId`,`NFSITStatus`.`o_d`,`NFSITStatus`.`paramMatch`,`NFSITStatus`.`receivedDate`,`NFSITStatus`.`reconDate`,`NFSITStatus`.`reconStage`,`NFSITStatus`.`reconStatus`,`NFSITStatus`.`remarks`,`NFSITStatus`.`txnId`,`NFSITStatus`.`updCount`,`NFSITStatus`.`txnDate`,`NFSITStatus`.`txnTime`,`NFSITStatus`.`reconDay`,`NFSITStatus`.`revisedDate`, `NFSITStatus`.`txnType`" + 
			"FROM NFSITStatus",
            nativeQuery=true
    )
	public void moveToHist();
	
	@Modifying
	@Transactional
	@Query(value = "truncate NFSITStatus",
            nativeQuery=true
    )
	public void deleteDayEnd();
}
