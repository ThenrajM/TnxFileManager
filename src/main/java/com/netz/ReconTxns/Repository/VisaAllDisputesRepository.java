package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.VisaAllDisputes;

@Repository
public interface VisaAllDisputesRepository extends CrudRepository<VisaAllDisputes,Integer> 
{
	@Query(value = "SELECT * FROM VisaAllDisputes where filedate=:frmdate",nativeQuery=true)
	public List<VisaAllDisputes> getVISACBForTTUM(@Param("frmdate") String frmdate);

	///////////////////////QUERIES TO GET REPRESENT REPORTS
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB000
	(@Param("frmdate") String frmdate,@Param("todate") String todate);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) "
	+ "and (cast(sourceAmount as char)*0.01=:toamt)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB001
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("toamt") String toamt);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) and (cast(sourceAmount as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB010
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) and (cast(sourceAmount as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB011
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("frmamt") String frmamt,@Param("toamt") String toamt);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) and accountNum=:cardnum",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB100
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) and accountNum=:cardnum and (cast(sourceAmount as char)*0.01=:toamt)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB101
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("toamt") String toamt);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) and accountNum=:cardnum and (cast(sourceAmount as char)*0.01=:frmamt)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB110
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt);
	
	@Query(value = "SELECT * FROM VisaAllDisputes where "
	+ "(filedate between :frmdate and :todate) and accountNum=:cardnum and (cast(sourceAmount as char)*0.01 between :frmamt and :toamt)",nativeQuery=true)
	public List<VisaAllDisputes> getVISAISSCB111
	(@Param("frmdate") String frmdate,@Param("todate") String todate,@Param("cardnum") String cardnum,@Param("frmamt") String frmamt,@Param("toamt") String toamt);
}
