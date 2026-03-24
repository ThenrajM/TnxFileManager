// NFSSettlementFileRepository.java
package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.nfssettlement;

public interface TMBNFSsettlementRepository extends CrudRepository<nfssettlement, Integer> {
	
	@Query(value = "select 'NA',filedate,sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement  "
			+ "where issacq =:issacq and filedate=:filedate AND amttype=:amttype and txnstats =:txnstats "
			+ " group by filedate", nativeQuery = true)

	public List<Object[]> getDate(@Param("issacq") String issacq, @Param("filedate") String filedate,
			@Param("amttype") String amttype, @Param("txnstats") String txnstats);
	
	@Query(value = "select 'NA',('Month :'||SUBSTR(filedate,3,2)),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement  "
			+ "where issacq =:issacq and SUBSTR(filedate,3,2) =:monthly AND amttype=:amttype and txnstats =:txnstats"
			+ " group by SUBSTR(filedate,3,2) ", nativeQuery = true)

	public List<Object[]> getmonth(@Param("issacq") String issacq, @Param("monthly") String monthly,
			@Param("amttype") String amttype, @Param("txnstats") String txnstats);
	
	@Query(value = "select 'NA',('Year :'||20||SUBSTR(filedate,5,4)),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and SUBSTR(filedate,5,4) =:yearly AND amttype=:amttype and txnstats =:txnstats"
			+ " group by SUBSTR(filedate,5,4)", nativeQuery = true)

	public List<Object[]> getyear(@Param("issacq") String issacq, @Param("yearly") String yearly,
			@Param("amttype") String amttype, @Param("txnstats") String txnstats);

	@Query(value = "select 'NA',('Week-No:'||weekno),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and weekno=:weekno and amttype=:amttype and txnstats =:txnstats "
			+ " group by weekno", nativeQuery = true)

	public List<Object[]> getweekly(@Param("issacq") String issacq, @Param("weekno") String weekno,
			@Param("amttype") String amttype, @Param("txnstats") String txnstats);

	@Query(value = "select 'NA',('Quarterly No:'||qtrno),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and qtrno=:qtrno AND amttype=:amttype and txnstats =:txnstats "
			+ "group by qtrno", nativeQuery = true)

	public List<Object[]> getqtr(@Param("issacq") String issacq, @Param("qtrno") String qtrno,
			@Param("amttype") String amttype, @Param("txnstats") String txnstats);
	
	@Query(value = "select 'NA' ,filedate,sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and filedate=:filedate and txnstats in ('SUC','DEC') AND amttype=:amttype "
			+ " group by filedate", nativeQuery = true)

	public List<Object[]> getDateAll(@Param("issacq") String issacq, @Param("filedate") String filedate,
			@Param("amttype") String amttype);
	
	@Query(value = "select 'NA',('Month :'||SUBSTR(filedate,3,2)),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and SUBSTR(filedate,3,2) =:monthly and txnstats in ('SUC','DEC') AND amttype=:amttype "
			+ " group by SUBSTR(filedate,3,2) ", nativeQuery = true)

	public List<Object[]> getmonthAll(@Param("issacq") String issacq, @Param("monthly") String monthly,
			@Param("amttype") String amttype);
	
	@Query(value = "select 'NA',('Year :'||20||SUBSTR(filedate,5,4)),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and SUBSTR(filedate,5,4) =:yearly and txnstats in ('SUC','DEC') AND amttype=:amttype "
			+ " group by SUBSTR(filedate,5,4)", nativeQuery = true)

	public List<Object[]> getyearAll(@Param("issacq") String issacq, @Param("yearly") String yearly,
			@Param("amttype") String amttype);

	@Query(value = "select 'NA',('Week-No:'||weekno),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and weekno=:weekno and txnstats in ('SUC','DEC') and amttype=:amttype "
			+ " group by weekno", nativeQuery = true)

	public List<Object[]> getweeklyAll(@Param("issacq") String issacq, @Param("weekno") String weekno,
			@Param("amttype") String amttype);

	@Query(value = "select 'NA',('Quarterly No:'||qtrno),sum(txncount),sum(amtdebit),sum(amtcredit) from nfssettlement "
			+ "where issacq =:issacq and qtrno=:qtrno and txnstats in ('SUC','DEC') AND amttype=:amttype "
			+ "group by qtrno", nativeQuery = true)

	public List<Object[]> getqtrAll(@Param("issacq") String issacq, @Param("qtrno") String qtrno,
			@Param("amttype") String amttype);
}
