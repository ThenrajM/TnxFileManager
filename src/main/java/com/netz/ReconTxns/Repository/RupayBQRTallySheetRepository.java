package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayBQRTallySheet;

@Repository
public interface RupayBQRTallySheetRepository extends CrudRepository<RupayBQRTallySheet,Integer> 
{
	@Query(value = "select * from rupaybqrtallysheet where (txndate2 between :curRecDate and :nextDate) order by sno",nativeQuery=true)
	public List<RupayBQRTallySheet> getTallySheetReport(@Param("curRecDate") String curRecDate,@Param("nextDate") String nextDate);

	@Transactional
	@Modifying
	@Query(value = "update BQRHOSTIT a,BQRMPLUSIT b " + 
			"set b.dum1=a.cardNum,a.npciRefNo=b.npciRefNo " + 
			"where a.key1=b.key1 and b.dum1='NA' and a.npciRefNo='NA'",nativeQuery=true)
	public void BQRRecon1();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRHOSTIT  set key2=concat(merchantId,cardNum,npciRefNo) ",nativeQuery=true)
	public void BQRRecon2();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRMPLUSIT set key2=concat(merchantId,dum1,npciRefNo) ",nativeQuery=true)
	public void BQRRecon3();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRSWITCHIT a,BQRMPLUSIT b " + 
			"set a.cbsRefNo=b.cbsRefNo " + 
			"where a.key2=b.key2 and a.cbsRefNo='NA' ",nativeQuery=true)
	public void BQRRecon4();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRSWITCHIT set key1=concat(externalTranId,merchantId,cbsRefNo) ",nativeQuery=true)
	public void BQRRecon5();
	
	@Transactional
	@Modifying
	@Query(value = "update BQROCTIT a,BQRMPLUSIT b " + 
			"set a.dum1=b.externalTranId,a.cbsRefNo=b.cbsRefNo " + 
			"where a.key2=b.key2 and a.dum1='NA' and a.cbsRefNo='NA' ",nativeQuery=true)
	public void BQRRecon6();
	
	@Transactional
	@Modifying
	@Query(value = "update BQROCTIT set key1=concat(dum1,cardNum,cbsRefNo) ",nativeQuery=true)
	public void BQRRecon7();

	@Transactional
	@Modifying
	@Query(value = "update BQRHOSTIT a,BQRMPLUSIT b " + 
			"set a.mplusstatus=b.amount,b.glstatus=a.amount " + 
			"where a.key1=b.key1 and a.key2=b.key2 ",nativeQuery=true)
	public void BQRRecon8();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRHOSTIT a,BQROCTIT b " + 
			"set a.octstatus=b.amount,b.glstatus=a.amount " + 
			"where a.key1=b.key1 and a.key2=b.key2 ",nativeQuery=true)
	public void BQRRecon9();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRHOSTIT a,BQRSWITCHIT b " + 
			"set a.switchstatus=b.amount,b.glstatus=a.amount " + 
			"where a.key1=b.key1 and a.key2=b.key2 ",nativeQuery=true)
	public void BQRRecon10();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRMPLUSIT a,BQROCTIT b " + 
			"set a.octstatus=b.amount,b.mplusstatus=a.amount " + 
			"where a.key1=b.key1 and a.key2=b.key2 ",nativeQuery=true)
	public void BQRRecon11();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRMPLUSIT a,BQRSWITCHIT b " + 
			"set a.switchstatus=b.amount,b.mplusstatus=a.amount " + 
			"where a.key1=b.key1 and a.key2=b.key2 ",nativeQuery=true)
	public void BQRRecon12();
	
	@Transactional
	@Modifying
	@Query(value = "update BQRSWITCHIT a,BQROCTIT b " + 
			"set a.octstatus=b.amount,b.switchstatus=a.amount " + 
			"where a.key1=b.key1 and a.key2=b.key2 ",nativeQuery=true)
	public void BQRRecon13();
	
	
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='S' and substr(narration,1,4)='RQCR' ",nativeQuery=true)
	public String[] getHOSTCRTOTAL(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='S' and substr(narration,1,4)='RQRR' ",nativeQuery=true)
	public String[] getHOSTRRTOTAL(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRMPLUSIT where recondate=:reconDate and " + 
			"txnStatus='success' ",nativeQuery=true)
	public String[] getMPLUSSUCCESS(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRMPLUSIT where recondate=:reconDate and " + 
			"txnStatus<>'success' ",nativeQuery=true)
	public String[] getMPLUSFAILED(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRSWITCHIT where recondate=:reconDate",nativeQuery=true)
	public String[] getSWITCHSUCESS(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQROCTIT where recondate=:reconDate " + 
			"and dum2='C2' and actionCode='A' ",nativeQuery=true)
	public String[] getOCTCYCLE2(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQROCTIT where recondate=:reconDate " + 
			"and dum2='C1' and actionCode='A' ",nativeQuery=true)
	public String[] getOCTCYCLE1(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT netdiffcount,netdiffamount " + 
			       "FROM KblReconTxns.rupaybqrtallysheet where reportdate=:prevDate ",nativeQuery=true)
	public String[] getBFWDVALUES(@Param("prevDate") String prevDate);
	
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='M' and substr(narration,1,6)='RBQRUC'",nativeQuery=true)
	public String[] getCUSTPAID(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and " + 
			"entryType='M' and substr(narration,1,6)='RBQRRC'",nativeQuery=true)
	public String[] getCUSTRECV(@Param("reconDate") String reconDate);
	
	@Query(value = "SELECT count(*), " + 
			"(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQRHOSTIT where recondate=:reconDate and octstatus='NA' " + 
			"and mplusstatus<>'NA' and switchstatus<>'NA'",nativeQuery=true)
	public String[] getNOTINNPCI(@Param("reconDate") String reconDate);
	
	@Transactional
	@Modifying
	@Query(value = "delete from KblReconTxns.rupaybqrtallysheet where reportdate=:reconDate",nativeQuery=true)
	public void deleteBQRTally(@Param("reconDate") String reconDate);	
	

	@Query(value = "select * from KblReconTxns.rupaybqrtallysheet where reportdate=:reconDate",nativeQuery=true)
	public RupayBQRTallySheet getBQRTALLYREPORT(@Param("reconDate") String reconDate);
	
	
	@Query(value = "SELECT dum2,filedate,(case when sum(amount)*0.01 is null then 0 else sum(amount)*0.01 end) " + 
			"FROM KblReconTxns.BQROCTIT where recondate=:reconDate and actionCode='A' group by dum2,filedate ",nativeQuery=true)
	public List<Object[]> getCYCLETOTALS(@Param("reconDate") String reconDate);
	
}
