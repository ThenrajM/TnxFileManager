package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayIssPassSlip;

@Repository
public interface RupayIssPassSlipRepository extends CrudRepository<RupayIssPassSlip,Integer> 
{
	@Transactional
	@Modifying
	@Query(value = "delete from rupayisspassslip where (txntype='SMS' or txntype='SMSINDMS') and curRecDate=:recondate ",
            nativeQuery=true
    )
    public void deletecurr(@Param("recondate") String recondate);
	
	@Query(value = "select * from rupayisspassslip where txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssPassSlip> getpassslippending();
	
	@Query(value = "select * from rupayisspassslip where txntype='DMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssPassSlip> getpassslippendingdms();
	
	@Query(value = "select * from rupayisspassslip where txntype='SMSINDMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssPassSlip> getsmsindmspending();
	
	@Query(value = "select cast(sum(cycleamount)as char) from rupayisspassslip where txntype='SMSINDMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getsmsindmspendingamount();
	
	@Query(value = "SELECT recondate FROM KblReconTxns.rupayisspassslip where txntype='SMS' and actiontaken='PENDING' " + 
			"group by recondate",
            nativeQuery=true
    )
    public List<String> getPassSlipDates();
	
	@Query(value = "select * from rupayisspassslip where txntype='BQR' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssPassSlip> getBQRPASSSLIPPENDING();
	
	@Query(value = "select recondate,cyclenumber,cycleamount from rupayisspassslip " + 
			       "where txntype='BQR' and actiontaken='PENDING' order by recondate2,cyclenumber ",
            nativeQuery=true
    )
    public List<Object[]> getBQRPASSSLIPPENDINGACTALLY();
}
