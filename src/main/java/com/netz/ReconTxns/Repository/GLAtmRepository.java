package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.GLAtmReport;

@Repository
public interface GLAtmRepository extends CrudRepository<GLAtmReport,Integer>
{
	@Transactional
	@Query(value = "SELECT * FROM GLAtmReport where DATE1=:fromdate",
            nativeQuery=true
    )
    public List<GLAtmReport> getGLAtmReport(@Param("fromdate") String fromdate);
	
	@Transactional
	@Query(value = "SELECT sum(cashLoading),sum(cashEvacuation),vaultName " + 
			"FROM GLAtmReport where DATE1=:fromdate " + 
			"and (vaultName not like '%NON-VAULT%' and vaultName not like '%Non vault%') group by vaultName",
            nativeQuery=true
    )
    public List<Object[]> getVaultGLATMTOTALS(@Param("fromdate") String fromdate);

	@Transactional
	@Query(value = "SELECT sum(cashLoading),sum(cashEvacuation),'NON-VAULT' " + 
			"FROM GLAtmReport where DATE1=:fromdate " + 
			"and (vaultName like '%NON-VAULT%' or vaultName like '%Non vault%') ",
            nativeQuery=true
    )
    public List<Object[]> getNonVaultGLATMTOTALS(@Param("fromdate") String fromdate);
	
	
	@Transactional
	@Query(value = "SELECT * FROM GLAtmReport where " + 
			"(concat(substr(DATE1,7,4)," + 
			"substr(DATE1,4,2),substr(DATE1,1,2)) between :fromdate and :todate)",
            nativeQuery=true
    )
    public List<GLAtmReport> getGLATMWithoutATMID(@Param("fromdate") String fromdate,@Param("todate") String todate);
	
	@Transactional
	@Query(value = "SELECT * FROM KblReconTxns.GLAtmReport where " + 
			"(concat(substr(DATE1,7,4)," + 
			"substr(DATE1,4,2),substr(DATE1,1,2)) between :fromdate and :todate) and atmId=:entityId",
            nativeQuery=true
    )
    public List<GLAtmReport> getGLATMWithATMID(@Param("entityId") String entityId,@Param("fromdate") String fromdate,@Param("todate") String todate);
	
	
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set glDisp=:amount where atmId=:entityId and DATE1=:txndate",
            nativeQuery=true
    )
    public void saveGLATM(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set glLoro=:amount where atmId=:entityId and DATE1=:txndate",
            nativeQuery=true
    )
    public void saveGLATMLoro(@Param("entityId") String entityId,@Param("amount") String amount,@Param("txndate") String txndate);
	
	@Query(value = "select * from GLAtmReport where glOvg<>'0' and DATE1=:txdate",
            nativeQuery=true
    )
    public List<GLAtmReport> getAllOvg(@Param("txdate") String txdate);
	
	@Query(value = "select * from GLAtmReport where glOvg<>'0' and DATE1=:txdate",
            nativeQuery=true
    )
    public List<GLAtmReport> getAllShg(@Param("txdate") String txdate);
	
	@Query(value = "select * from GLAtmReport where glOvg<>'0' and DATE1=:txdate and glOvg like '%-%' ",
            nativeQuery=true
    )
    public List<GLAtmReport> getAllShgold(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "insert into GLAtmReport(DATE1,vaultName,location,atmId,eod,acNo,opgBal,cbrCashDispensed,cbrClsBefrRep,overage,shortage,cashLoading,atmClosingBal,cashEvacuation) " + 
			"select a.DATE1,a.zone,a.location,a.atmid,a.typeOfVisit,concat('001610020',substr(a.atmid,4,5),'01'),a.opngAmt,a.dispAmt,a.bclsAmt,a.ovrgAmt,a.shtgAmt,a.loadAmt,a.clsAmt,a.evacAmt " + 
			"from CRACLStatus a where a.denomination='Total' and a.DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmInsert(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update CRACLStatus a,GLAtmReport b set b.cbrClsBefrRep=a.evacAmt " + 
			       "where a.denomination='Total' and a.DATE1=:txdate and a.craSno='CE' and a.atmid=b.atmId "+
			       "and b.DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmInsert2(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "delete FROM GLAtmReport where DATE1=:txdate ",
            nativeQuery=true
    )
    public void glatmDelete(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set clsBefrRep=0,cashRemoval=0," + 
			"glOvgShg=0,overageSettled=0,shortageSettled=0,pendingAtmSusp=0,lastEodDetails=0,glOvg=0,glShg=0,glLoro=0,totalOvg=0 where DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate1(@Param("txdate") String txdate);
	
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set shortage=0 where DATE1=:txdate and (shortage is null)",
            nativeQuery=true
    )
    public void glatmUpdate1Short(@Param("txdate") String txdate);
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set shortage=0 where DATE1=:txdate and (shortage='null')",
            nativeQuery=true
    )
    public void glatmUpdate11Short(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set overage=0 where DATE1=:txdate and (overage is null)",
            nativeQuery=true
    )
    public void glatmUpdate1Over(@Param("txdate") String txdate);
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set overage=0 where DATE1=:txdate and (overage='null')",
            nativeQuery=true
    )
    public void glatmUpdate11Over(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set cbrCashDispensed=0 where DATE1=:txdate and (cbrCashDispensed is null)",
            nativeQuery=true
    )
    public void glatmUpdate1Disp(@Param("txdate") String txdate);
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set cbrCashDispensed=0 where DATE1=:txdate and (cbrCashDispensed='null')",
            nativeQuery=true
    )
    public void glatmUpdate11Disp(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set glDisp=0 where glDisp is null and DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate2(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set glDisp=0 where glDisp='null' and DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate3(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set " + 
			"opgBal=cast(replace(opgBal,',','') as signed)," +
			"shortage=cast(replace(shortage,',','') as signed)," +
			"overage=cast(replace(overage,',','') as signed)," +
			"cbrCashDispensed=cast(replace(cbrCashDispensed,',','') as signed)," + 
			"cbrClsBefrRep=cast(replace(cbrClsBefrRep,',','') as signed)," + 
			"cashLoading=cast(replace(cashLoading,',','') as signed)," + 
			"atmClosingBal=cast(replace(atmClosingBal,',','') as signed) " + 
			"where DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate4(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set cbrClsBefrRep=atmClosingBal " + 
			"where eod='No Loading / No EOD' and glDisp='0' " + 
			"and cbrClsBefrRep='0'and DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate41(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set clsBefrRep=(opgBal-glDisp)," + 
			"glOvgShg=(cbrClsBefrRep-clsBefrRep-shortage),dispDiff=(cbrCashDispensed-glDisp) where DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate5Old(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set clsBefrRep=(opgBal-glDisp)," + 
			"glOvg=(cbrClsBefrRep-clsBefrRep-shortage),dispDiff=(cbrCashDispensed-glDisp) where DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate5(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set glDisp='0' " + 
			       "where eod='No Loading / No EOD' and DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate6(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set totalOvg=(glOvg+glLoro) " + 
			       "where eod<>'No Loading / No EOD' and DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate7(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update GLAtmReport set totalOvg='0' " + 
			       "where eod='No Loading / No EOD' and DATE1=:txdate",
            nativeQuery=true
    )
    public void glatmUpdate8(@Param("txdate") String txdate);
	
	@Query(value = "select * from GLAtmReport",nativeQuery = true)
	public List<GLAtmReport> getGLATMReport();
}
