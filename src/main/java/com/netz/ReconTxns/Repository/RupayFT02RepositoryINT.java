package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayFT02INT;

@Repository
public interface RupayFT02RepositoryINT extends CrudRepository<RupayFT02INT,Integer> 
{
	@Query(value = "select * from rupayft02INT where filedate=:filedate and substring(filename,1,3)='021' and iOrA='I'",nativeQuery=true)
	public List<RupayFT02INT> getRupayFTI021Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft02INT where filedate=:filedate and substring(filename,1,3)='022' and iOrA='I'",nativeQuery=true)
	public List<RupayFT02INT> getRupayFTI022Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft02INT where filedate=:filedate and substring(filename,1,3)='021' and iOrA='A'",nativeQuery=true)
	public List<RupayFT02INT> getRupayFTA021Data(@Param("filedate") String filedate);
	
	@Query(value = "select * from rupayft02INT where filedate=:filedate and substring(filename,1,3)='022' and iOrA='A'",nativeQuery=true)
	public List<RupayFT02INT> getRupayFTA022Data(@Param("filedate") String filedate);
	
	@Query(value = "select count(*), " + 
			"sum(case when dum2<>'' then dum2*0.01 else 0 end)+ "+
			"sum(case when dum2='' then dum3*0.01 else 0 end), "+
			"sum(case when amtTxn is null then 0 else (amtTxn)*0.01 end) "+
			"from rupayft02INT where (dtSet=:fromdate) and funCd='200' and procSts<>'H' " + 
			"and substring(filename,20,2)<>'33'",nativeQuery=true)
	public Object[] getSetldateWiseDOM(@Param("fromdate") String fromdate);
	
	@Query(value = "select " + 
			"count(*), " + 
			"sum(case when dum2<>'' then dum2*0.01 else 0 end)+ " + 
			"sum(case when dum2='' then dum3*0.01 else 0 end), " + 
			"sum(case when amtTxn is null then 0 else (amtTxn)*0.01 end) " + 
			"from rupayft02INT where substring(ard,11,4)=:filedate and funCd='200' and procSts<>'H' " + 
			"and substring(filename,20,2)<>'33'",nativeQuery=true)
	public Object[] getTxndateWiseDOM(@Param("filedate") String filedate);
	
	@Query(value = "select substring(ard,11,12),amtTxn*0.01,'DMS',crdAcptTrmId,'OVERAGE','NA' " + 
			"from rupayft02INT where substring(ard,11,4)=:filedate and funCd='200' and procSts<>'H' " + 
			"and substring(filename,20,2)<>'33' and dum2=''",nativeQuery=true)
	public List<Object[]> getOvgShgListDOM(@Param("filedate") String filedate);
	
	@Query(value = "select count(*), " + 
			"sum(case when dum2<>'' then dum2*0.01 else 0 end)+ "+
			"sum(case when dum2='' then dum3*0.01 else 0 end), "+
			"sum(case when amtTxn is null then 0 else (amtTxn)*0.01 end) "+
			"from rupayft02INT where (dtSet=:fromdate) and funCd='200' and procSts<>'H' " + 
			"and substring(filename,20,2)='33'",nativeQuery=true)
	public Object[] getSetldateWiseINT(@Param("fromdate") String fromdate);
	
	@Query(value = "select count(*), " + 
			"sum(case when dum2<>'' then dum2*0.01 else 0 end)+ " + 
			"sum(case when dum2='' then dum3*0.01 else 0 end), " + 
			"sum(case when amtTxn is null then 0 else (amtTxn)*0.01 end) " + 
			"from rupayft02INT where substring(ard,11,4)=:filedate and funCd='200' and procSts<>'H' " + 
			"and substring(filename,20,2)='33'",nativeQuery=true)
	public Object[] getTxndateWiseINT(@Param("filedate") String filedate);
	
	
	@Query(value = "select substring(ard,11,12),amtTxn*0.01,'IDMS',crdAcptTrmId,'OVERAGE','NA' and procSts<>'H' " + 
			"from rupayft02INT where substring(ard,11,4)=:filedate and funCd='200' " + 
			"and substring(filename,20,2)='33' and dum2=''",nativeQuery=true)
	public List<Object[]> getOvgShgListINT(@Param("filedate") String filedate);
	
	@Transactional
	@Modifying
	@Query(value = "update rupayft02INT a join POSIT b " + 
			"on a.dum1=b.dum1 " + 
			"set a.dum2=b.amount,a.dum4=b.txndate,b.dum3=a.amtTxn " + 
			"where a.funCd='200' and substring(a.filename,20,2)<>'33' and b.association='RUPAY'",nativeQuery=true)
	public void genACQTALLYREPORT2();
	
	@Transactional
	@Modifying
	@Query(value = "update rupayft02INT a join POSIT b " + 
			"on a.dum1=b.dum1 " + 
			"set a.dum2=b.amount,a.dum4=b.txndate,b.dum4=a.amtTxn " + 
			"where a.funCd='200' and substring(a.filename,20,2)='33'  and b.association='RUPAY'",nativeQuery=true)
	public void genACQTALLYREPORT3();
	
	@Transactional
	@Modifying
	@Query(value = "update rupayft02INT set dum3=amtTxn-dum2 ",nativeQuery=true)
	public void genACQTALLYREPORT4();
}
