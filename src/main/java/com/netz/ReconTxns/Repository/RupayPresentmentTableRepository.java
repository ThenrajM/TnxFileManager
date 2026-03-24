package com.netz.ReconTxns.Repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayPresentmentTable;

@Repository
public interface RupayPresentmentTableRepository extends CrudRepository<RupayPresentmentTable,Integer>
{
	@Transactional
	@Modifying
	@Query(value="update RupayPresentmentTable a join HostIT b " + 
			"on a.terminalId=b.entityId and a.approvalCode=substr(b.stan,2,6) " + 
			"and substr(a.pan,1,6)=substr(b.cardNum,1,6) " + 
			"set a.glAmount= " + 
			"if( " + 
			"substr(b.amount,length(b.amount)-1,length(b.amount))='00', " + 
			"concat(substr(cast(b.amount as signed),1,length(cast(b.amount as signed))-2),'.', " + 
			"substr(b.amount,length(b.amount)-1,length(b.amount))), " + 
			"concat(substr(cast(b.amount as signed),1,length(cast(b.amount as signed))-2),'.', " + 
			"substr(b.amount,length(b.amount)-1,length(b.amount))) " + 
			") " + 
			"where a.txndateUpdate<=date_format(str_to_date(:curRecDateNC,'%d-%m-%Y'),'%Y%m%d') and (substr(b.cardNum,1,6)='652237' or "
			+ "substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') and len(a.glAmount)<=0",nativeQuery=true)
	public void updateRupayDMS2(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update RupayPresentmentTable " + 
			"set glAmountDiff=cast(replace(txnAmt,'.','') as signed)-cast(replace(glAmount,'.','') as signed) " + 
			"where txndateUpdate<=date_format(str_to_date(:curRecDateNC,'%d-%m-%Y'),'%Y%m%d') and (substr(pan,1,6)='652237' "
			+ "or substr(pan,1,6)='652329' or substr(pan,1,6)='817374') and len(glAmount)>0 and and len(glAmountDiff)<=0",nativeQuery=true)
	public void updateRupayDMS3(@Param("curRecDateNC") String curRecDateNC);
	
	@Transactional
	@Modifying
	@Query(value="update RupayPresentmentTable a join HostIT b " + 
			"on a.terminalId=b.entityId and a.approvalCode=substr(b.stan,2,6) " + 
			"and substr(b.cardNum,1,6)=substr(a.pan,1,6) " + 
			"set b.destinationAmount=a.txnAmt " + 
			"where a.txndateUpdate<=date_format(str_to_date(:curRecDateNC,'%d-%m-%Y'),'%Y%m%d') "
			+ "and (substr(b.cardNum,1,6)='652237' or substr(b.cardNum,1,6)='652329' or substr(b.cardNum,1,6)='817374') and len(a.destinationAmount)<=0",nativeQuery=true)
	public void updateRupayDMS5(@Param("curRecDateNC") String curRecDateNC);

	@Query(value="SELECT COUNT(*) FROM RupayPresentmentTable where txndateUpdate=:curRecDateNC",nativeQuery=true)
	public Integer getPresentmentCount(@Param("curRecDateNC") String curRecDateNC);
	
	@Query(value="SELECT (case when sum(txnSettleAmt) is null then 0 else sum(txnSettleAmt) end) FROM RupayPresentmentTable where txndateUpdate=:curRecDateNC",nativeQuery=true)
	public Double getPresentmentAmount(@Param("curRecDateNC") String curRecDateNC);
	
	@Query(value="select sum(txnAmt) from RupayPresentmentTable where txnDateUpdate=:curRecDateNC and txnAmt>txnSettleAmt ",nativeQuery=true)
	public Double getTxnGSetAmtVal1(@Param("curRecDateNC") String curRecDateNC);
	
	@Query(value="select sum(txnSettleAmt) from RupayPresentmentTable where txnDateUpdate=:curRecDateNC and txnAmt>txnSettleAmt ",nativeQuery=true)
	public Double getTxnGSetAmtVal2(@Param("curRecDateNC") String curRecDateNC);
	
	@Query(value="select sum(txnAmt) from RupayPresentmentTable where txnDateUpdate=:curRecDateNC and txnAmt<txnSettleAmt ",nativeQuery=true)
	public Double getSetGTxnAmtVal1(@Param("curRecDateNC") String curRecDateNC);
	
	@Query(value="select sum(txnSettleAmt) from RupayPresentmentTable where txnDateUpdate=:curRecDateNC and txnAmt<txnSettleAmt ",nativeQuery=true)
	public Double getSetGTxnAmtVal2(@Param("curRecDateNC") String curRecDateNC);
}
