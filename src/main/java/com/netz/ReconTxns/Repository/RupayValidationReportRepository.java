package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.RupayValidation;

@Repository
public interface RupayValidationReportRepository extends CrudRepository<RupayValidation,Integer>
{
	@Query(value ="SELECT bin,txnStatus, " + 
			"cast(sum(dsrCount) as char),cast(sum(dsrAmountDR) as char),cast(sum(dsrAmountCR) as char), " + 
			"cast(sum(rawDataCount) as char),cast(sum(rawDataAmountDR) as char),cast(sum(rawDataAmountCR) as char), " + 
			"cast(sum(diffCount) as char),cast(sum(diffAmountDR) as char),cast(sum(diffAmountCR) as char) " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' " + 
			"group by txnStatus,bin order by bin,txnStatus" ,nativeQuery=true)
	public List<Object[]> getRupayBinWiseSummaryOLD(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT transactionStage,txnStatus, " + 
			"cast(sum(dsrCount) as char),cast(sum(dsrAmountDR) as char),cast(sum(dsrAmountCR) as char), " + 
			"cast(sum(rawDataCount) as char),cast(sum(rawDataAmountDR) as char),cast(sum(rawDataAmountCR) as char), " + 
			"cast(sum(diffCount) as char),cast(sum(diffAmountDR) as char),cast(sum(diffAmountCR) as char) " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' " + 
			"group by txnStatus,transactionStage order by transactionStage,txnStatus" ,nativeQuery=true)
	public List<Object[]> getTransactionStageWiseOLD(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT txnChannel,txnStatus, " + 
			"cast(sum(dsrCount) as char),cast(sum(dsrAmountDR) as char),cast(sum(dsrAmountCR) as char), " + 
			"cast(sum(rawDataCount) as char),cast(sum(rawDataAmountDR) as char),cast(sum(rawDataAmountCR) as char), " + 
			"cast(sum(diffCount) as char),cast(sum(diffAmountDR) as char),cast(sum(diffAmountCR) as char) " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' " + 
			"group by txnStatus,txnChannel order by txnChannel,txnStatus" ,nativeQuery=true)
	public List<Object[]> getTransactionChannelWiseOLD(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT bin,txnStatus, " + 
			"sum(dsrCount),replace(format(sum(dsrAmountDR),2),',',''),replace(format(sum(dsrAmountCR),2),',',''), " + 
			"sum(rawDataCount),replace(format(sum(rawDataAmountDR),2),',',''),replace(format(sum(rawDataAmountCR),2),',',''), " + 
			"sum(diffCount),replace(format(sum(diffAmountDR),2),',',''),replace(format(sum(diffAmountCR),2),',','') " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' and remarks='ISS' " + 
			"group by txnStatus,bin order by bin,txnStatus" ,nativeQuery=true)
	public List<Object[]> getRupayBinWiseSummary(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT transactionStage,txnStatus, " + 
			"sum(dsrCount),replace(format(sum(dsrAmountDR),2),',',''),replace(format(sum(dsrAmountCR),2),',',''), " + 
			"sum(rawDataCount),replace(format(sum(rawDataAmountDR),2),',',''),replace(format(sum(rawDataAmountCR),2),',',''), " + 
			"sum(diffCount),replace(format(sum(diffAmountDR),2),',',''),replace(format(sum(diffAmountCR),2),',','') " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' and remarks='ISS' " + 
			"group by txnStatus,transactionStage order by transactionStage,txnStatus" ,nativeQuery=true)
	public List<Object[]> getTransactionStageWise(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT txnChannel,txnStatus, " + 
			"sum(dsrCount),replace(format(sum(dsrAmountDR),2),',',''),replace(format(sum(dsrAmountCR),2),',',''), " + 
			"sum(rawDataCount),replace(format(sum(rawDataAmountDR),2),',',''),replace(format(sum(rawDataAmountCR),2),',',''), " + 
			"sum(diffCount),replace(format(sum(diffAmountDR),2),',',''),replace(format(sum(diffAmountCR),2),',','') " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' and remarks='ISS' " + 
			"group by txnStatus,txnChannel order by txnChannel,txnStatus" ,nativeQuery=true)
	public List<Object[]> getTransactionChannelWise(@Param("fileDate") String fileDate);
	
	
	
	
	///////////FOR ACQ
	@Query(value ="SELECT bin,txnStatus, " + 
			"sum(dsrCount),replace(format(sum(dsrAmountDR),2),',',''),replace(format(sum(dsrAmountCR),2),',',''), " + 
			"sum(rawDataCount),replace(format(sum(rawDataAmountDR),2),',',''),replace(format(sum(rawDataAmountCR),2),',',''), " + 
			"sum(diffCount),replace(format(sum(diffAmountDR),2),',',''),replace(format(sum(diffAmountCR),2),',','') " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' and remarks='ACQ' " + 
			"group by txnStatus,bin order by bin,txnStatus" ,nativeQuery=true)
	public List<Object[]> getRupayBinWiseSummaryACQ(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT transactionStage,txnStatus, " + 
			"sum(dsrCount),replace(format(sum(dsrAmountDR),2),',',''),replace(format(sum(dsrAmountCR),2),',',''), " + 
			"sum(rawDataCount),replace(format(sum(rawDataAmountDR),2),',',''),replace(format(sum(rawDataAmountCR),2),',',''), " + 
			"sum(diffCount),replace(format(sum(diffAmountDR),2),',',''),replace(format(sum(diffAmountCR),2),',','') " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' and remarks='ACQ' " + 
			"group by txnStatus,transactionStage order by transactionStage,txnStatus" ,nativeQuery=true)
	public List<Object[]> getTransactionStageWiseACQ(@Param("fileDate") String fileDate);
	
	@Query(value ="SELECT txnChannel,txnStatus, " + 
			"sum(dsrCount),replace(format(sum(dsrAmountDR),2),',',''),replace(format(sum(dsrAmountCR),2),',',''), " + 
			"sum(rawDataCount),replace(format(sum(rawDataAmountDR),2),',',''),replace(format(sum(rawDataAmountCR),2),',',''), " + 
			"sum(diffCount),replace(format(sum(diffAmountDR),2),',',''),replace(format(sum(diffAmountCR),2),',','') " + 
			"FROM KblReconTxns.rupayvalidationreport " + 
			"where filedate=:fileDate and txnStatus<>'NA' and remarks='ACQ' " + 
			"group by txnStatus,txnChannel order by txnChannel,txnStatus" ,nativeQuery=true)
	public List<Object[]> getTransactionChannelWiseACQ(@Param("fileDate") String fileDate);

}
 
