package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.ATMITStatus;

@Repository
public interface ATMITSTATUSRepository extends CrudRepository<ATMITStatus, Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO ATMITStatusHist(`ATMITStatusHist`.`sno`,`ATMITStatusHist`.`Channel`,`ATMITStatusHist`.`amount`,`ATMITStatusHist`.`byWhom`,`ATMITStatusHist`.`entityId`,`ATMITStatusHist`.`keyId`,`ATMITStatusHist`.`o_d`,`ATMITStatusHist`.`paramMatch`,`ATMITStatusHist`.`receivedDate`,`ATMITStatusHist`.`reconDate`,`ATMITStatusHist`.`reconStage`,`ATMITStatusHist`.`reconStatus`,`ATMITStatusHist`.`remarks`,`ATMITStatusHist`.`txnId`,`ATMITStatusHist`.`updCount`,`ATMITStatusHist`.`txnDate`,`ATMITStatusHist`.`txnTime`,`ATMITStatusHist`.`reconDay`,`ATMITStatusHist`.`revisedDate`,`ATMITStatusHist`.`txnType`)" + 
			"SELECT `ATMITStatus`.`sno`,`ATMITStatus`.`Channel`,`ATMITStatus`.`amount`,`ATMITStatus`.`byWhom`,`ATMITStatus`.`entityId`,`ATMITStatus`.`keyId`,`ATMITStatus`.`o_d`,`ATMITStatus`.`paramMatch`,`ATMITStatus`.`receivedDate`,`ATMITStatus`.`reconDate`,`ATMITStatus`.`reconStage`,`ATMITStatus`.`reconStatus`,`ATMITStatus`.`remarks`,`ATMITStatus`.`txnId`,`ATMITStatus`.`updCount`,`ATMITStatus`.`txnDate`,`ATMITStatus`.`txnTime`,`ATMITStatus`.`reconDay`,`ATMITStatus`.`revisedDate`, `ATMITStatus`.`txnType`" + 
			"FROM ATMITStatus",
            nativeQuery=true
    )
	public void moveToHist();
	
	@Modifying
	@Transactional
	@Query(value = "truncate ATMITStatus",
            nativeQuery=true
    )
	public void deleteDayEnd();
}
