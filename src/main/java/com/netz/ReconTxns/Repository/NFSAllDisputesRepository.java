package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.NFSAllDisputes;

@Repository
public interface NFSAllDisputesRepository extends CrudRepository<NFSAllDisputes,Integer>
{
	@Transactional
	@Modifying
	@Query(value = "update NFSAllDisputes a join HostIT b on substr(b.rrn,2,12)=substr(a.rrn,2,12) "+
			"and b.cardNum=substr(a.cardNum,2,16) " + 
			"set a.debitAcc=b.debitAcc,a.creditAcc=b.creditAcc "+
			"where a.chbDateOriginal=:chbdate and a.adjType='Chargeback Raise' and a.isr='KTB' " + 
			"and a.updateType in ('Chargeback Acceptance','Chargeback Deemed Acceptance','')",nativeQuery=true)
	public void NFSCustCreditUpdate1(@Param("chbdate") String chbdate);
	
	@Query(value = "select " + 
			"concat(debitAcc,'INR',substr(debitAcc,1,3),'     C', " + 
			"lpad(concat((adjAmt),'NFS-ST/',substr(cardNum,length(cardNum)-4,LENGTH(cardNum)), " + 
			"'RR',substr(rrn,length(rrn)-4,length(rrn))),34,' ')) as Narration " + 
			"from KblReconTxns.NFSAllDisputes " + 
			"where chbDateOriginal=:chbdate and adjType='Chargeback Raise' " + 
			"AND isr='KTB' and updateType in ('Chargeback Acceptance','Chargeback Deemed Acceptance','') " + 
			"and txnuid not in (select txnuid from NFSAllDisputes where chbDateOriginal=:chbdate and adjType not like '%Chargeback%' AND isr='KTB' " + 
			"and txnuid in (select txnuid from KblReconTxns.NFSAllDisputes where chbDateOriginal=:chbdate and " + 
			"adjType='Chargeback Raise' AND isr='KTB' and updateType in ('Chargeback Acceptance','Chargeback Deemed Acceptance','')))",nativeQuery=true)
	public List<String> NFSCustCreditUpdate2(@Param("chbdate") String chbdate);
	
	@Query(value = "SELECT CONCAT('0017300300007801INR001','     D', " + 
			"lpad(concat((sum(adjAmt)),'NFS- stt ',substr(chbDateOriginal,1,8)),32,' '))as totalDebit " + 
			"FROM KblReconTxns.NFSAllDisputes " + 
			"where chbDateOriginal=:chbdate and adjType='Chargeback Raise' " + 
			"and isr='KTB' and updateType in ('Chargeback Acceptance','Chargeback Deemed Acceptance','') " + 
			"and txnuid not in (select txnuid from NFSAllDisputes where chbDateOriginal=:chbdate and adjType not like '%Chargeback%' AND isr='KTB' " + 
			"and txnuid in (select txnuid from KblReconTxns.NFSAllDisputes where chbDateOriginal=:chbdate and " + 
			"adjType='Chargeback Raise' AND isr='KTB' and updateType in ('Chargeback Acceptance','Chargeback Deemed Acceptance','')))",nativeQuery=true)
	public List<String> NFSCustCreditUpdate3(@Param("chbdate") String chbdate);
	
	
	@Transactional
	@Modifying
	@Query(value = "update NFSAllDisputes a join HostIT b on substr(b.rrn,2,12)=substr(a.rrn,2,12) "+
			"and b.cardNum=substr(a.cardNum,2,16) " + 
			"set a.debitAcc=b.debitAcc,a.creditAcc=b.creditAcc "+
			"where a.filedate=:filedate and a.isr='KTB' " + 
			"and a.adjType in ('Chargeback Acceptance','Chargeback Deemed Acceptance')",nativeQuery=true)
	public void NFSCustCreditUpdate1a(@Param("filedate") String filedate);
	
	@Query(value = "select concat(debitAcc,'INR',substr(debitAcc,1,3),'     C', " + 
			"lpad(concat((adjAmt),'NFS-ST/',substr(cardNum,length(cardNum)-4,4), " + 
			"'RR',substr(rrn,length(rrn)-4,4),'/',substr(txnDateOriginal,1,2),'-', " + 
			"substr(txnDateOriginal,4,2)),40,' ')) as Narration " + 
			"from KblReconTxns.NFSAllDisputes " + 
			"where filedate=:filedate AND isr='KTB' and adjSetlDateOriginal=:adjDate " + 
			"and adjType in ('Chargeback Acceptance','Chargeback Deemed Acceptance')",nativeQuery=true)
	public List<String> NFSCustCreditUpdate4(@Param("filedate") String filedate,@Param("adjDate") String adjDate);
	
	@Query(value = "SELECT CONCAT('0017300300007801INR001','     D', " + 
			"lpad(concat((sum(adjAmt)),'NFS- STT CB DT',substr(chbDateOriginal,1,5),'-', " + 
			"substr(chbDateOriginal,9,2)),39,' '))as totalDebit " + 
			"FROM KblReconTxns.NFSAllDisputes " + 
			"where filedate=:filedate and isr='KTB' and adjSetlDateOriginal=:adjDate " + 
			"and adjType in ('Chargeback Acceptance','Chargeback Deemed Acceptance') group by " + 
			"chbDateOriginal",nativeQuery=true)
	public List<String> NFSCustCreditUpdate5(@Param("filedate") String filedate,@Param("adjDate") String adjDate);
}
