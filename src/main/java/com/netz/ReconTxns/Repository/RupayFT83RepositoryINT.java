package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT83INT;

@Repository
public interface RupayFT83RepositoryINT extends CrudRepository<RupayFT83INT,Integer> 
{
	@Query(value = "select * from rupayft83INT where filedate=:filedate and substring(filename,1,3)='831'",nativeQuery=true)
	public List<RupayFT83INT> getRupayFT831Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft83INT where filedate=:filedate and substring(filename,1,3)='832'",nativeQuery=true)
	public List<RupayFT83INT> getRupayFT832Data(@Param("filedate") String filedate);
	
	@Query(value = "select count(*), " + 
			"sum(case when dum2<>'' then dum2*0.01 else 0 end)+"+
			"sum(case when dum2='' then amtSet*0.01 else 0 end), "+
			"sum(case when amtTxn is null then 0 else (amtTxn)*0.01 end) "+
			"from rupayft83INT where (dtSet=:fromdate) and funCd='200'",nativeQuery=true)
	public Object[] getSetldateWise(@Param("fromdate") String fromdate);
	
	@Query(value = "select " + 
			"count(*), " + 
			"sum(case when dum2<>'' then dum2*0.01 else 0 end)+ " + 
			"sum(case when dum2='' then amtTxn*0.01 else 0 end), " + 
			"sum(case when amtSet is null then 0 else (amtSet)*0.01 end) " + 
			"from rupayft83INT where substring(ard,11,4)=:filedate and funCd='200'",nativeQuery=true)
	public Object[] getTxndateWise(@Param("filedate") String filedate);
	
	@Query(value = "select substring(ard,11,12),amtTxn*0.01,'SMS',crdAcptTrmId,'OVERAGE','NA' " + 
			"from rupayft83INT where substring(ard,11,4)=:filedate " + 
			"and funCd='200' and dum2=''",nativeQuery=true)
	public List<Object[]> getOvgShgList(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayft83INT a join POSIT b " + 
			"on a.dum1=b.dum1 " + 
			"set a.dum2=b.amount,a.dum4=b.txndate,b.dum2=a.amtTxn " + 
			"where funCd='200'",nativeQuery=true)
	public void genACQTALLYREPORT1();
	
	@Transactional
	@Modifying
	@Query(value = "update rupayft83INT set dum3=amtTxn-dum2 ",nativeQuery=true)
	public void genACQTALLYREPORT5();
}
