package com.netz.ReconTxns.Repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayIssOvgShg;

@Repository
public interface RupayIssOvgShgRepository extends CrudRepository<RupayIssOvgShg,Integer> 
{
	@Query(value = "select * from rupayissovgshg where recondate=:recondate and ovgshg='OVERAGE' and txntype='DMS' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListDMS(@Param("recondate") String recondate);
	
	@Query(value = "select * from rupayissovgshg where recondate=:recondate and ovgshg='SHORTAGE' and txntype='DMS' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListDMS(@Param("recondate") String recondate);
	
	@Query(value = "select * from rupayissovgshg where recondate=:recondate and ovgshg='OVERAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListSMS(@Param("recondate") String recondate);
	
	@Query(value = "select * from rupayissovgshg where ovgshg='OVERAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListSMSFULL();
	
	@Query(value = "select cast(sum(txnAmt) as char) from rupayissovgshg where ovgshg='OVERAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getOvgListSMSFULLAMT();
	
	@Query(value = "select cast(sum(txnAmt) as char) from rupayissovgshg where ovgshg='OVERAGE' and txntype='DMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getOvgListDMSFULLAMT();
	
	@Query(value = "select * from rupayissovgshg where recondate=:recondate and ovgshg='SHORTAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListSMS(@Param("recondate") String recondate);
	
	@Query(value = "select * from rupayissovgshg where ovgshg='SHORTAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListSMSFULL();
	
	@Query(value = "select cast(sum(txnAmt)as char) from rupayissovgshg where ovgshg='SHORTAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getShgListSMSFULLAMT();
	
	@Query(value = "select cast(sum(txnAmt)as char) from rupayissovgshg where ovgshg='SHORTAGE' and txntype='DMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getShgListDMSFULLAMT();
	
	@Query(value = "select cast(sum(txnAmt)as char) from rupayissovgshg where ovgshg='SHORTAGE' and txntype='DMS' and actiontaken='PENDING' and remarks='SMSINDMS' ",
            nativeQuery=true
    )
    public String getSIDListDMSFULLAMT();
	
	@Transactional
	@Modifying
	@Query(value = "delete from rupayissovgshg where txntype='SMS' and recondate=:recondate  ",
            nativeQuery=true
    )
    public void deleteList(@Param("recondate") String recondate);
	
	
	@Query(value = "select * from rupayissovgshg where (recondate2 between :recondate and :recondate2) and ovgshg='OVERAGE' and txntype='DMS' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListDMSRANGED(@Param("recondate") String recondate,@Param("recondate2") String recondate2);
	
	@Query(value = "select * from rupayissovgshg where (recondate2 between :recondate and :recondate2) and ovgshg='SHORTAGE' and txntype='DMS' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListDMSRANGED(@Param("recondate") String recondate,@Param("recondate2") String recondate2);
	
	@Query(value = "select * from rupayissovgshg where (recondate2 between :recondate and :recondate2) and ovgshg='OVERAGE' and txntype='SMS'  and actiontaken='PENDING' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListSMSRANGED(@Param("recondate") String recondate,@Param("recondate2") String recondate2);
	
	@Query(value = "select * from rupayissovgshg where (recondate2 between :recondate and :recondate2) and ovgshg='SHORTAGE' and txntype='SMS' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListSMSRANGED(@Param("recondate") String recondate,@Param("recondate2") String recondate2);

	@Query(value = "select * from rupayissovgshg where (recondate2 between :recondate and :recondate2) and ovgshg='OVERAGE' and txntype='BQR'  and actiontaken='PENDING' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListBQRRANGED(@Param("recondate") String recondate,@Param("recondate2") String recondate2);
	
	@Query(value = "select * from rupayissovgshg where (recondate2 between :recondate and :recondate2) and ovgshg='SHORTAGE' and txntype='BQR' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListBQRRANGED(@Param("recondate") String recondate,@Param("recondate2") String recondate2);
	
	@Query(value = "select * from rupayissovgshg where ovgshg='OVERAGE' and txntype='BQR'  and actiontaken='PENDING' ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getOvgListBQRPENDING();
	
	@Query(value = "select * from rupayissovgshg where ovgshg='SHORTAGE' and txntype='BQR' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public List<RupayIssOvgShg> getShgListBQRPENDING();
	
	@Query(value = "select (case when sum(txnAmt) is null then 0 else cast(sum(txnAmt) as char) end) from rupayissovgshg where ovgshg='OVERAGE' and txntype='BQR' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getOvgListBQRFULLAMT();
	
	@Query(value = "select (case when sum(txnAmt) is null then 0 else cast(sum(txnAmt) as char) end) from rupayissovgshg where ovgshg='SHORTAGE' and txntype='BQR' and actiontaken='PENDING'  ",
            nativeQuery=true
    )
    public String getShgListBQRFULLAMT();

}
