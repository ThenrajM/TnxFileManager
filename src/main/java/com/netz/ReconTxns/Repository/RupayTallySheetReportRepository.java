package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.rupayovgstg;

@Repository
public interface RupayTallySheetReportRepository extends CrudRepository<rupayovgstg,Integer>
{
	@Query(value = "select * from rupayovgstg where (txndate2 between :curRecDate and :nextDate) order by txndate2 asc",nativeQuery=true)
	public List<rupayovgstg> getTallySheetReport(@Param("curRecDate") String curRecDate,@Param("nextDate") String nextDate);
	
	@Query(value = "select * from rupayovgstg where reportdate=:curRecDate",nativeQuery=true)
	public rupayovgstg getSMSTallySheetReport(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayovgstg set bfwdcount=replace(bfwdcount,'-',''),bfwdamount=replace(bfwdamount,'-','') where reportdate=:curRecDate",nativeQuery=true)
	public void updateBfwd(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayovgstg set c1count=:c1count,c1amount=:c1amount where reportdate=:curRecDate",nativeQuery=true)
	public void savecycle1value(@Param("c1count") String c1count,@Param("c1amount") String c1amount,@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayovgstg set c2count=:c2count,c2amount=:c2amount where reportdate=:curRecDate",nativeQuery=true)
	public void savecycle2value(@Param("c2count") String c2count,@Param("c2amount") String c2amount,@Param("curRecDate") String curRecDate);

	@Transactional
	@Modifying
	@Query(value = "update rupayovgstg set totcount=c1count+c2count,totamount=truncate(c1amount+c2amount,2) where reportdate=:curRecDate",nativeQuery=true)
	public void updaterupaysmsfinal1(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayovgstg set countdiff=glcount-totcount,amountdiff=truncate(glamount-totamount,2) where reportdate=:curRecDate",nativeQuery=true)
	public void updaterupaysmsfinal2(@Param("curRecDate") String curRecDate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayovgstg set glclosingbalance=:closingbal where reportdate=:curRecDate",nativeQuery=true)
	public void updateSMSClosingBal(@Param("closingbal") String closingbal,@Param("curRecDate") String curRecDate);
}
