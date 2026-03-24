package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.VISAITStatus;

@Repository
public interface VISAITSTATUSRepository extends CrudRepository<VISAITStatus,Integer>
{
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO VISAITStatusHist(`VISAITStatusHist`.`sno`,`VISAITStatusHist`.`Channel`,`VISAITStatusHist`.`amount`,`VISAITStatusHist`.`byWhom`,`VISAITStatusHist`.`entityId`,`VISAITStatusHist`.`keyId`,`VISAITStatusHist`.`o_d`,`VISAITStatusHist`.`paramMatch`,`VISAITStatusHist`.`receivedDate`,`VISAITStatusHist`.`reconDate`,`VISAITStatusHist`.`reconStage`,`VISAITStatusHist`.`reconStatus`,`VISAITStatusHist`.`remarks`,`VISAITStatusHist`.`txnId`,`VISAITStatusHist`.`updCount`,`VISAITStatusHist`.`txnDate`,`VISAITStatusHist`.`txnTime`,`VISAITStatusHist`.`reconDay`,`VISAITStatusHist`.`revisedDate`,`VISAITStatusHist`.`txnType`)" + 
			"SELECT `VISAITStatus`.`sno`,`VISAITStatus`.`Channel`,`VISAITStatus`.`amount`,`VISAITStatus`.`byWhom`,`VISAITStatus`.`entityId`,`VISAITStatus`.`keyId`,`VISAITStatus`.`o_d`,`VISAITStatus`.`paramMatch`,`VISAITStatus`.`receivedDate`,`VISAITStatus`.`reconDate`,`VISAITStatus`.`reconStage`,`VISAITStatus`.`reconStatus`,`VISAITStatus`.`remarks`,`VISAITStatus`.`txnId`,`VISAITStatus`.`updCount`,`VISAITStatus`.`txnDate`,`VISAITStatus`.`txnTime`,`VISAITStatus`.`reconDay`,`VISAITStatus`.`revisedDate`, `VISAITStatus`.`txnType`" + 
			"FROM VISAITStatus",
            nativeQuery=true
    )
	public void moveToHist();
	
	@Modifying
	@Transactional
	@Query(value = "truncate VISAITStatus",
            nativeQuery=true
    )
	public void deleteDayEnd();

}
