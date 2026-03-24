package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.EJIT;
import com.netz.ReconTxns.Model.MonthlyStatistics;

public interface TMBMonthlyStatisticsRepo extends CrudRepository<MonthlyStatistics, Integer> 
{
    @Query(value="select originaldate,txncount,txnamount from MONTHLY_STATS "
    		+ "where receiveddate=:frmDate and txnchannel=:txnchannel ", nativeQuery=true)
    public List<Object[]> getmonthstatsfrm(@Param("frmDate") String frmDate , @Param("txnchannel") String txnchannel);
    
    @Query(value="select originaldate,txncount,txnamount from MONTHLY_STATS "
    		+ "where receiveddate between :frmDate and :toDate and txnchannel=:txnchannel ", nativeQuery=true)
    public List<Object[]> getmonthstatsfrmTo(@Param("frmDate") String frmDate , @Param("toDate") String toDate
    		, @Param("txnchannel") String txnchannel);
}
