package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.TransactionStatusReport;

public interface TMBNFSTxnsSearchRepository extends CrudRepository<TransactionStatusReport, String> {

	// curRecDate
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus(@Param("curRecDate") String curRecDate);

	// curRecDate & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus1(@Param("curRecDate") String curRecDate, @Param("txnAmt") String txnAmt);

	// curRecDate & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and refNo = :refNo  ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus2(@Param("curRecDate") String curRecDate, @Param("refNo") String refNo);

	// curRecDate & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus3(@Param("curRecDate") String curRecDate, @Param("refNo") String refNo,
			@Param("txnAmt") String txnAmt);

	// curRecDate & atmid
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus4(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid);

	// curRecDate & atmid & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus5(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid,
			@Param("txnAmt") String txnAmt);

	// curRecDate & atmid & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus6(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid,
			@Param("refNo") String refNo);

	// curRecDate & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus7(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid,
			@Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & accNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus8(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo);

	// curRecDate & accNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus9(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("txnAmt") String txnAmt);

	// curRecDate & accNo & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus10(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("refNo") String refNo);

	// curRecDate & accNo & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus11(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & accNo & atmid
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus12(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("atmid") String atmid);

	// curRecDate & accNo & atmid & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus13(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("atmid") String atmid, @Param("txnAmt") String txnAmt);

	// curRecDate & accNo & atmid & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus14(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("atmid") String atmid, @Param("refNo") String refNo);

	// curRecDate & accNo & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and accNo = :accNo and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus15(@Param("curRecDate") String curRecDate, @Param("accNo") String accNo,
			@Param("atmid") String atmid, @Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus16(@Param("curRecDate") String curRecDate, @Param("pan") String pan);

	// curRecDate & pan & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus17(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("txnAmt") String txnAmt);

	// curRecDate & pan & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus18(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("refNo") String refNo);

	// curRecDate & pan & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus19(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & atmId

	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus20(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid);

	// curRecDate & pan & atmid & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus21(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & atmid & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus22(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid, @Param("refNo") String refNo);

	// curRecDate & pan & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus23(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid, @Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

//curRecDate & pan & accNo 

	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus24(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo);

	// curRecDate & pan & accNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus25(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & accNo & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus26(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("refNo") String refNo);

	// curRecDate & pan & accNo & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus27(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & accNo & atmid
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus28(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("atmid") String atmid);

	// curRecDate & pan & accNo & atmid & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus29(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("atmid") String atmid, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & accNo & atmid & refNo
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus30(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("atmid") String atmid, @Param("refNo") String refNo);

	// curRecDate & pan & accNo & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,accNo,txndate,txntime,txnAmt,atmid,refNo, glStatus,switchStatus,ejStatus,'NA' "
			+ "FROM TransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and accNo = :accNo and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt", nativeQuery = true)
	public List<Object[]> getTxnAcqStatus31(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("accNo") String accNo, @Param("atmid") String atmid, @Param("refNo") String refNo,
			@Param("txnAmt") String txnAmt);

	// Issuer

	// sno,cardnum,accno,txndate,time,amount,swfee,atmid,rrn,stan,glsts,swsts,nfsts

	// Query for curRecDate
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate", nativeQuery = true)
	public List<Object[]> getTxnIssStatus(@Param("curRecDate") String curRecDate);

	// curRecDate & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus1(@Param("curRecDate") String curRecDate, @Param("txnAmt") String txnAmt);

	// curRecDate & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and refNo = :refNo  ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus2(@Param("curRecDate") String curRecDate, @Param("refNo") String refNo);

	// curRecDate & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus3(@Param("curRecDate") String curRecDate, @Param("refNo") String refNo,
			@Param("txnAmt") String txnAmt);

	// curRecDate & atmid
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus4(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid);

	// curRecDate & atmid & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus5(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid,
			@Param("txnAmt") String txnAmt);

	// curRecDate & atmid & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus6(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid,
			@Param("refNo") String refNo);

	// curRecDate & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus7(@Param("curRecDate") String curRecDate, @Param("atmid") String atmid,
			@Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & dreconstatus2
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus8(@Param("curRecDate") String curRecDate,
			@Param("dreconstatus2") String dreconstatus2);

	// curRecDate & dreconstatus2 & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus9(@Param("curRecDate") String curRecDate,
			@Param("dreconstatus2") String dreconstatus2, @Param("txnAmt") String txnAmt);

	// curRecDate & dreconstatus2 & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus10(@Param("curRecDate") String curRecDate,
			@Param("dreconstatus2") String dreconstatus2, @Param("refNo") String refNo);

	// curRecDate & dreconstatus2 & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus11(@Param("curRecDate") String curRecDate, @Param("dreconstatus2") String dreconstatus2,
			@Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & dreconstatus2 & atmid
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus12(@Param("curRecDate") String curRecDate, @Param("dreconstatus2") String dreconstatus2,
			@Param("atmid") String atmid);

	// curRecDate & dreconstatus2 & atmid & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus13(@Param("curRecDate") String curRecDate, @Param("dreconstatus2") String dreconstatus2,
			@Param("atmid") String atmid, @Param("txnAmt") String txnAmt);

	// curRecDate & dreconstatus2 & atmid & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus14(@Param("curRecDate") String curRecDate, @Param("dreconstatus2") String dreconstatus2,
			@Param("atmid") String atmid, @Param("refNo") String refNo);

	// curRecDate & dreconstatus2 & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and dreconstatus2 = :dreconstatus2 and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus15(@Param("curRecDate") String curRecDate, @Param("dreconstatus2") String dreconstatus2,
			@Param("atmid") String atmid, @Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus16(@Param("curRecDate") String curRecDate, @Param("pan") String pan);

	// curRecDate & pan & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus17(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("txnAmt") String txnAmt);

	// curRecDate & pan & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus18(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("refNo") String refNo);

	// curRecDate & pan & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus19(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & atmId

	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus20(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid);

	// curRecDate & pan & atmid & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus21(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & atmid & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus22(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid, @Param("refNo") String refNo);

	// curRecDate & pan & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus23(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("atmid") String atmid, @Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & dreconstatus2

	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus24(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2);

	// curRecDate & pan & dreconstatus2 & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus25(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & dreconstatus2 & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus26(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("refNo") String refNo);

	// curRecDate & pan & dreconstatus2 & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and refNo = :refNo and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus27(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("refNo") String refNo, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & dreconstatus2 & atmid
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and atmid = :atmid ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus28(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("atmid") String atmid);

	// curRecDate & pan & dreconstatus2 & atmid & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and atmid = :atmid and txnAmt = :txnAmt ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus29(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("atmid") String atmid, @Param("txnAmt") String txnAmt);

	// curRecDate & pan & dreconstatus2 & atmid & refNo
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and atmid = :atmid and refNo = :refNo ", nativeQuery = true)
	public List<Object[]> getTxnIssStatus30(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("atmid") String atmid, @Param("refNo") String refNo);

	// curRecDate & pan & dreconstatus2 & atmid & refNo & txnAmt
	@Query(value = "SELECT pan,dreconstatus2,txndate,txntime,txnAmt,swfee,atmid,refNo, glStatus,switchStatus,nfsstatus,'NA' "
			+ "FROM NFSTransactionStatusReport WHERE curRecDate = :curRecDate and pan = :pan and dreconstatus2 = :dreconstatus2 and atmid = :atmid and refNo = :refNo and txnAmt = :txnAmt", nativeQuery = true)
	public List<Object[]> getTxnIssStatus31(@Param("curRecDate") String curRecDate, @Param("pan") String pan,
			@Param("dreconstatus2") String dreconstatus2, @Param("atmid") String atmid, @Param("refNo") String refNo,
			@Param("txnAmt") String txnAmt);

}
