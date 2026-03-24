package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.SwitchGLReport;

@Repository
public interface SwitchGLReportRepository extends CrudRepository<SwitchGLReport,Integer> 
{
	@Modifying
	@Transactional
	@Query(value = "delete FROM SwitchGLReport where DATE1=:txdate ",
            nativeQuery=true
    )
    public void switchglDelete(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "Insert into SwitchGLReport(atmid,DATE1,location,openingBalance,cashLoaded,availableBalance, " + 
			"total1,ourCard,uncertainDispense,suspect,nfs,visa,df,jcb,total3,CashDecrease,arrivedBalance,overageShortage,glday,diff,remarks,glCBR) " + 
			"(SELECT atmid,fileDate,location,opgTot,loadTot,closeTot, " + 
			"0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0 " + 
			"FROM SwitchCashBalance where fileDate=:txdate)",
            nativeQuery=true
    )
    public void switchGLSwitchInsertion(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport a set ourCard= " + 
			"(SELECT " + 
			"sum(case when b.txntype='W' and b.originicid='A01' and b.desticid='H01' and b.txndate=:txdate and a.DATE1=:txdate and b.originalRespCode in (0,112) and b.originalRevCode in (0,112,93) and b.msgType='210' "+ 
			"and a.atmid=b.entityId then b.amount*0.01 else 0 end) as OurCard " + 
			"FROM SwitchIT b where a.atmid=b.entityId and b.txndate=:txdate and a.DATE1=:txdate " + 
			"group by b.entityId) where a.DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate1(@Param("txdate") String txdate);

	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport set ourCard=0 where ourCard is null and DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate2(@Param("txdate") String txdate);

	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport a set nfs= " + 
			"(SELECT " + 
			"sum(case when b.txntype='W' and b.originicid='A01' and b.desticid='NF1' and b.txndate=:txdate and a.DATE1=:txdate and b.originalRespCode in (0,112) and b.originalRevCode in (0,112,93) and b.msgType='210' "+
			"and a.atmid=b.entityId then b.amount*0.01 else 0 end) as NFS " + 
			"FROM SwitchIT b where a.atmid=b.entityId and b.txndate=:txdate and a.DATE1=:txdate " + 
			"group by b.entityId) where a.DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate3(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport set nfs=0 where nfs is null and DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate4(@Param("txdate") String txdate);

	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport a set visa= " + 
			"(SELECT " + 
			"sum(case when b.txntype='W' and b.originicid='A01' and b.desticid='V01' and b.txndate=:txdate and a.DATE1=:txdate and b.originalRespCode in (0,112) and b.originalRevCode in (0,112,93) and b.msgType='210' "+
			"and a.atmid=b.entityId then b.amount*0.01 else 0 end) as VISA " + 
			"FROM SwitchIT b where a.atmid=b.entityId and b.txndate=:txdate and a.DATE1=:txdate " + 
			"group by b.entityId) where a.DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate5(@Param("txdate") String txdate);

	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport set visa=0 where visa is null and DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate6(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport a,HostIT b set a.glDay=(select sum(b.amount)*0.01 from HostIT b where b.txndate=:txdate " + 
			"and b.txntype='W' and b.originicid='A01' and a.atmid=b.entityId and " + 
			"b.originalTxnType like '%CWDR%' and b.fee<>'R' group by b.entityId) where a.atmid=b.entityId and a.DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate7(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport set glDay=0 where glDay is null and DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate8(@Param("txdate") String txdate);
	
	@Modifying
	@Transactional
	@Query(value = "update SwitchGLReport set total1=cast(openingBalance as signed)+cast(cashLoaded as signed)," + 
			"total3=cast(ourCard as signed)+cast(nfs as signed)+cast(visa as signed)," + 
			"arrivedBalance=cast(total1 as signed)-cast(total3 as signed)," + 
			"overageShortage=cast(availableBalance as signed)-cast(arrivedBalance as signed)," + 
			"diff=cast(glDay as signed)-cast(total3 as signed) where DATE1=:txdate",
            nativeQuery=true
    )
    public void switchGLSwitchUpdate9(@Param("txdate") String txdate);	
	
	@Query(value = "select * from SwitchGLReport",nativeQuery = true)
	public List<SwitchGLReport> getSwitchGLR();
	
	
	@Modifying
	@Transactional
	@Query(value = "SELECT cast(sum(openingBalance) as char),cast(sum(cashLoaded)as char),cast(sum(total1)as char), " + 
			"cast(sum(ourCard)as char),cast(sum(uncertainDispense)as char),cast(sum(suspect)as char), " + 
			"cast(sum(nfs)as char),cast(sum(visa)as char),cast(sum(df)as char), " + 
			"cast(sum(jcb)as char),cast(sum(total3)as char),cast(sum(cashDecrease)as char), " + 
			"cast(sum(arrivedBalance)as char),cast(sum(availableBalance)as char), " + 
			"cast(sum(overageShortage)as char),cast(sum(glDay)as char),cast(sum(diff) as char) " + 
			"FROM KblReconTxns.SwitchGLReport " + 
			"where DATE1=:txdate",
            nativeQuery=true
    )
    public Object[] getSwitchGLTotal(@Param("txdate") String txdate);
}
