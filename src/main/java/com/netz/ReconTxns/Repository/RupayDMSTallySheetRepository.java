package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayDMSTallySheet;

@Repository
public interface RupayDMSTallySheetRepository extends CrudRepository<RupayDMSTallySheet,Integer>
{
	@Query(value = "select * from rupaydmstallysheet where (txndate2 between :curRecDate and :nextDate) order by sno",nativeQuery=true)
	public List<RupayDMSTallySheet> getTallySheetReport(@Param("curRecDate") String curRecDate,@Param("nextDate") String nextDate);
	
	@Transactional
	@Query(value = "select * from rupaydmstallysheet where netdiffamount<>'0'",nativeQuery=true)
	public List<RupayDMSTallySheet> getDMSUNRECONDATES();
	
	@Transactional
	@Modifying
	@Query(value = "update HostIT a join HostIT b on a.dum10=b.dum10 set a.dum8='R' "
			+ "where a.dum1='PRCR' AND b.dum1='PRRR' and a.originicid='RP1' and b.originicid='RP1'",
					nativeQuery=true)
	public void HOSTTOHOSTupdateDMS();
	
	@Transactional
	@Modifying
	@Query(value = "update RupayPresentmentTable a,HostIT b set a.glamount=b.amount "
			+ "where a.dum6=b.dum10 and a.txndateUpdate=:curRecDate",nativeQuery=true)
	public void SETOFDMSQ1(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "update HostIT b,RupayPresentmentTable a set b.dum7=a.txnAmt where "
			+ "a.dum6=b.dum10 and a.txndateUpdate=:curRecDate",nativeQuery=true)
	public void SETOFDMSQ2(@Param("curRecDate") String curRecDate);
	
	
	@Transactional
	@Query(value = "select * from rupaydmstallysheet where reportdate=:curRecDate",nativeQuery=true)
	public RupayDMSTallySheet getRUPAYDMSTALLYREPORT(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "delete from rupaydmstallysheet where reportdate=:curRecDate",nativeQuery=true)
	public void deleteDMSTally0(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsapptotcount=(select count(*) from RUPAYIT where originalTxnType='21' "
			+ " and originalRespCode='00' and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally1(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsapptotamount=(select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from RUPAYIT where originalTxnType='21' "
			+ " and originalRespCode='00' and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally2(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmstotcount=(select count(*) from RUPAYIT where originalTxnType='21' "
			+ " and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally3(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmstotamount=(select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) from RUPAYIT where originalTxnType='21' "
			+ " and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally4(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	

	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsc1count=(select count(*) from RUPAYIT where originalTxnType='21' and substr(extractedFrom,1,3)='861' "
			+ " and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally5(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsc1amount=(select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) "
			+ " from RUPAYIT where originalTxnType='21' and substr(extractedFrom,1,3)='861' "
			+ " and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally6(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsc2count=(select count(*) from RUPAYIT where originalTxnType='21' and substr(extractedFrom,1,3)='862' "
			+ " and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally7(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsc2amount=(select (case when sum(amount) is null then 0 else sum(amount)*0.01 end) "
			+ " from RUPAYIT where originalTxnType='21' and substr(extractedFrom,1,3)='862' "
			+ " and receiveddate=:txndate) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally8(@Param("curRecDateNC") String curRecDateNC,@Param("txndate") String txndate);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsprsc1count=(select count(*) from RupayPresentmentTable where filedate=:curRecDateNC and substr(filename,27,1)='1') where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally9(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsprsc1amount=(select (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) from RupayPresentmentTable where filedate=:curRecDateNC and substr(filename,27,1)='1') where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally10(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsprsc2count=(select count(*) from RupayPresentmentTable where filedate=:curRecDateNC and substr(filename,27,1)='2') where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally11(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsprsc2amount=(select (case when sum(txnAmt) is null then 0 else sum(txnAmt) end) from RupayPresentmentTable where filedate=:curRecDateNC and substr(filename,27,1)='2') where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally12(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set txngreaterthanpresentcount='0',txngreaterthanpresentamount='0'," + 
			"apprnotpresentaftertatcount='0',apprnotpresentaftertatamount='0'," + 
			"decnotpresentaftertatcount='0',decnotpresentaftertatamount='0'," + 
			"dmsinsmscount='0',dmsinsmsamount='0',presentgreaterthantxncount='0',doublepresentcount='0',"+
			"doublepresentamount='0',presentgreaterthantxnamount='0'," + 
			"apprpresentaftertatcount='0',apprpresentaftertatamount='0'," + 
			"decpresentaftertatcount='0',decpresentaftertatamount='0'," + 
			"smsindmscount='0',smsindmsamount='0' where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally13(@Param("curRecDateNC") String curRecDateNC);
	
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet a join rupayovgstg b on a.reportdate=b.reportdate " + 
			"set a.smsindmscount=replace(b.smsindmscount,'-',''),a.smsindmsamount=replace(b.smsindmsamount,'-','') "+
		    "where a.reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally14(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet a join rupayovgstg b on a.reportdate=b.reportdate " + 
			"set a.dmsinsmscount=replace(b.dmsinsmscount,'-',''),a.dmsinsmsamount=replace(b.dmsinsmsamount,'-','') "+
		    "where a.reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally15(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set " + 
			"dmsprsc2count=(select count(*) from RupayPresentmentTable where filename='Presentment_Report_ISS_INC-2.csv' and filedate=:curRecDateNC)," + 
			"dmsprsc2amount=(select sum(txnAmt) from RupayPresentmentTable where filename='Presentment_Report_ISS_INC-2.csv' and filedate=:curRecDateNC)," + 
			"dmsprsc1count=(select count(*) from RupayPresentmentTable where filename='Presentment_Report_ISS_INC-1.csv' and filedate=:curRecDateNC)," + 
			"dmsprsc1amount=(select sum(txnAmt) from RupayPresentmentTable where filename='Presentment_Report_ISS_INC-1.csv' and filedate=:curRecDateNC) " + 
			"where reportdate=:curRecDateNC ",nativeQuery=true)
	public void updateDMSTally16(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet set dmsc2amount=truncate(dmsc2amount,2),dmsc1amount=truncate(dmsc1amount,2)," + 
			"dmstotamount=truncate(dmstotamount,2),dmsapptotamount=truncate(dmsapptotamount,2),dmsprsc2amount=truncate(dmsprsc2amount,2)," + 
			"dmsprsc1amount=truncate(dmsprsc1amount,2) where reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally17(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet a join rupayovgstg b on a.reportdate=b.reportdate " + 
			"set a.smsindmscount=:smscount,a.smsindmsamount=:smsamount " + 
			"where a.reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally18Old(@Param("curRecDateNC") String curRecDateNC,@Param("smscount") String smscount,@Param("smsamount") String smsamount);
	
	@Transactional
	@Modifying
	@Query(value="update rupaydmstallysheet a " + 
			"set a.smsindmscount=:smscount,a.smsindmsamount=:smsamount " + 
			"where a.reportdate=:curRecDateNC",nativeQuery=true)
	public void updateDMSTally18(@Param("curRecDateNC") String curRecDateNC,@Param("smscount") String smscount,@Param("smsamount") String smsamount);
	
}
