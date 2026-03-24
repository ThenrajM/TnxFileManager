package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.SwitchITStatus;

@Repository
public interface SWITCHITSTATUSRepository extends CrudRepository<SwitchITStatus, Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO SwitchITStatusHist(`SwitchITStatusHist`.`sno`,`SwitchITStatusHist`.`Channel`,`SwitchITStatusHist`.`amount`,`SwitchITStatusHist`.`byWhom`,`SwitchITStatusHist`.`entityId`,`SwitchITStatusHist`.`keyId`,`SwitchITStatusHist`.`o_d`,`SwitchITStatusHist`.`paramMatch`,`SwitchITStatusHist`.`receivedDate`,`SwitchITStatusHist`.`reconDate`,`SwitchITStatusHist`.`reconStage`,`SwitchITStatusHist`.`reconStatus`,`SwitchITStatusHist`.`remarks`,`SwitchITStatusHist`.`txnId`,`SwitchITStatusHist`.`updCount`,`SwitchITStatusHist`.`txnDate`,`SwitchITStatusHist`.`txnTime`,`SwitchITStatusHist`.`reconDay`,`SwitchITStatusHist`.`revisedDate`,`SwitchITStatusHist`.`txnType`)" + 
			"SELECT `SwitchITStatus`.`sno`,`SwitchITStatus`.`Channel`,`SwitchITStatus`.`amount`,`SwitchITStatus`.`byWhom`,`SwitchITStatus`.`entityId`,`SwitchITStatus`.`keyId`,`SwitchITStatus`.`o_d`,`SwitchITStatus`.`paramMatch`,`SwitchITStatus`.`receivedDate`,`SwitchITStatus`.`reconDate`,`SwitchITStatus`.`reconStage`,`SwitchITStatus`.`reconStatus`,`SwitchITStatus`.`remarks`,`SwitchITStatus`.`txnId`,`SwitchITStatus`.`updCount`,`SwitchITStatus`.`txnDate`,`SwitchITStatus`.`txnTime`,`SwitchITStatus`.`reconDay`,`SwitchITStatus`.`revisedDate`, `SwitchITStatus`.`txnType`" + 
			"FROM SwitchITStatus",
            nativeQuery=true
    )
	public void moveToHist();
	
	@Modifying
	@Transactional
	@Query(value = "truncate SwitchITStatus",
            nativeQuery=true
    )
	public void deleteDayEnd();

}