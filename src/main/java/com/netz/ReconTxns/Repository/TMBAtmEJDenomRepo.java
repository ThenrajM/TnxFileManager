package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.ATMCashBalance;

public interface TMBAtmEJDenomRepo extends CrudRepository<ATMCashBalance, Integer> 
{
    //------------------------------------DETAIL-----------------------------------------------------
	
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D') ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
     
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    //1------------------------------------SUMMARY-----------------------------------------------------
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') and cas2*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll500(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') and cas2*1 >=:cas2 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll500G(@Param("rcvDate")  String rcvDate,@Param("cas2")  String cas2);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') and cas3*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll200(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') and cas3*1 >=:cas3 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll200G(@Param("rcvDate")  String rcvDate,@Param("cas3")  String cas3);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') and cas4*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll100(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('W','D') and cas4*1 >=:cas4 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAll100G(@Param("rcvDate")  String rcvDate,@Param("cas4")  String cas4);
    
    //2----------
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') and cas2*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW500(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') and cas2*1 >=:cas2 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW500G(@Param("rcvDate") String rcvDate,@Param("cas2")  String cas2);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') and cas3*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW200(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') and cas3*1 >=:cas3 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW200G(@Param("rcvDate") String rcvDate,@Param("cas3")  String cas3);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') and cas4*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW100(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ "  cas4rej,dum2 ,dum4 from atmcashbalance where receiveddate=:rcvDate and txntype IN ('W') and cas4*1 >=:cas4 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmW100G(@Param("rcvDate") String rcvDate,@Param("cas4")  String cas4);
    
    //3----------
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') and cas2*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD500(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') and cas2*1 >=:cas2 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD500G(@Param("rcvDate") String rcvDate,@Param("cas2")  String cas2);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') and cas3*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD200(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,ddrop table MONTHLY_STATISTICS;\n"
    		+ "commit;\n"
    		+ "um4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') and cas3*1 >=:cas3 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD200G(@Param("rcvDate") String rcvDate,@Param("cas3")  String cas3);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') and cas4*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD100(@Param("rcvDate") String rcvDate);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and txntype IN ('D') and cas4*1 >=:cas4 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAllAtmD100G(@Param("rcvDate") String rcvDate,@Param("cas4")  String cas4);
    
    //4----------
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') and cas2*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW500(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') and cas2*1>=:cas2 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW500G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas2")  String cas2);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') and cas3*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW200(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') and cas3*1 >=:cas3 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW200G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas3")  String cas3);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') and cas4*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW100(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej, "
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W') and cas4*1 >=:cas4 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListW100G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas4")  String cas4);
    
    //5----------
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D')and cas2*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD500(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D')and cas2*1 >=:cas2 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD500G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas2") String cas2);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D')and cas3*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD200(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D')and cas3*1 >=:cas3 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD200G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas3") String cas3);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D') and cas4*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD100(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('D') and cas4*1 >=:cas4 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailListD100G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas4") String cas4);
    
    //6----------
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') and cas2*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn500(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') and cas2*1 >=:cas2 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn500G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas2") String cas2);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') and cas3*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn200(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') and cas3*1 >=:cas3 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn200G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas3") String cas3);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') and cas4*1 <>'0' ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn100(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid);
    
    @Query(value="select sno,atmid,receiveddate,txnamount,txndate, txntime, cardnum, stan,narration, cas1, cas2, cas3, cas4,cas1rej, cas2rej, cas3rej,"
    		+ " cas4rej,dum2 ,dum4 from atmcashbalance "
    		+ "where receiveddate=:rcvDate and atmid=:atmid and txntype IN ('W','D') and cas4*1 >=:cas4 ORDER BY atmid,txntime", nativeQuery=true)
    public List<Object[]> getATMCashdetailAlltxn100G(@Param("rcvDate") String rcvDate,@Param("atmid") String atmid,@Param("cas4") String cas4);

}
