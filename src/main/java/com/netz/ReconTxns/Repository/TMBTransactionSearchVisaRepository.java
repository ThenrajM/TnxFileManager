package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.netz.ReconTxns.Model.VISAIT;

public interface TMBTransactionSearchVisaRepository extends CrudRepository<VISAIT, String> 
{
	
	//Visa IT

	//date
	@Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,"
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt(@Param("rcvDate") String rcvDate);
    
    
    //date authcode
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and  authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt1(@Param("rcvDate") String rcvDate,@Param("authcode") String authcode);
    
    //date dum
    
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate  and encPan=:encPan and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt2(@Param("rcvDate") String rcvDate,@Param("encPan") String encPan);
    
    //date dum authcode
    
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,"
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and encPan=:encPan and authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt3(@Param("rcvDate") String rcvDate,@Param("encPan") String encPan,@Param("authcode") String authcode);
    
    //date cardno
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and cardNum=:cardNo and originicid='V01' and originalTxnType<>'CC' ", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt4(@Param("rcvDate") String rcvDate,@Param("cardNo") String cardNo);
    
    //date card authcode
    
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and cardNum=:cardNo and authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt5(@Param("rcvDate") String rcvDate,@Param("cardNo") String cardNo,@Param("authcode") String authcode);
    
    
    //date cardno dum
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and cardNum=:cardNo and encPan=:encPan and originicid='V01' and originalTxnType<>'CC' ", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt6(@Param("rcvDate") String rcvDate,@Param("cardNo") String cardNo,
    		@Param("encPan") String encPan);
    
    //date card dum auth
    
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and cardNum=:cardNo and encPan=:encPan and authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt7(@Param("rcvDate") String rcvDate,@Param("cardNo") String cardNo,
    		@Param("encPan") String encPan,@Param("authcode") String authcode);
    
    
    //date and arn
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt8(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo);
    

    //date arn authcode

    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt9(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,@Param("authcode") String authcode);
    
    //date arn dum
    
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and encPan=:encPan and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt10(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,@Param("encPan") String encPan);
    
    //date arn dum auth 
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and encPan=:encPan and authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt11(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,
    		@Param("encPan") String encPan,@Param("authcode") String authcode);
    

   //date arn cardno 
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and cardNum=:cardNo and originicid='V01' and originalTxnType<>'CC' ", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt12(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,@Param("cardNo") String cardNo);

    
    //date arn card auth
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and cardNum=:cardNo and authcode=:authcode and originicid='V01' and originalTxnType<>'CC' ", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt13(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,@Param("cardNo") String cardNo,
    		@Param("authcode") String authcode);
  
    //date arn cardno dum
    
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and cardNum=:cardNo and encPan=:encPan and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt14(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,
    		@Param("cardNo") String cardNo,	@Param("encPan") String encPan);

    //date arn cardno dum auth
    @Query(value="SELECT cardNum,encPan,txndate,amount,entityId,rrn,authCode,arn,mcc,reasonCode,correction,  "
			+ "sourceCurr,sourceAmount,destinationAmount,posentrymode,merchantName,merchantCity,'NA',dReconStatus,receiveddate "
			+ "FROM VisaIT where txndate=:rcvDate and arn=:arnNo and cardNum=:cardNo and encPan=:encPan and authCode=:authcode and originicid='V01' and originalTxnType<>'CC'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaIt15(@Param("rcvDate") String rcvDate,@Param("arnNo") String arnNo,
    		@Param("cardNo") String cardNo,@Param("encPan") String encPan,@Param("authcode") String authcode);
    
    
	//Host IT
	//date
	@Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
			+ "FROM HostIT where receiveddate=:rcvDate and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt(@Param("rcvDate") String rcvDate);
    
   //date & stan
  	@Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
  			+ "FROM HostIT where receiveddate=:rcvDate and stan=:stan and originicid='V01' ", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt1(@Param("rcvDate") String rcvDate,@Param("stan") String stan);
    
    //date & debitAcc
   	@Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM HostIT where receiveddate=:rcvDate and debitAcc=:debitAcc and originicid='V01' ", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt2(@Param("rcvDate") String rcvDate,@Param("debitAcc") String debitAcc);
    
    //date & debitAcc & stan
   	@Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM HostIT where receiveddate=:rcvDate and debitAcc=:debitAcc and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt3(@Param("rcvDate") String rcvDate
    		,@Param("debitAcc") String debitAcc ,@Param("stan") String stan);
    
    //date & cardNum
  	@Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
  			+ "FROM HostIT where receiveddate=:rcvDate and cardNum=:cardNum and originicid='V01' ", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt4(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum);

    //date & cardNum & stan
   	@Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM HostIT where receiveddate=:rcvDate  and cardNum=:cardNum and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt5(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum
    		,@Param("stan") String stan);
    
    //date & cardNum & debitAcc 
    @Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM HostIT where receiveddate=:rcvDate  and cardNum=:cardNum and debitAcc=:debitAcc and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt6(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum
    		,@Param("debitAcc") String debitAcc);
    
    //date & cardNum & debitAcc & stan
    @Query(value="SELECT  cardNum,debitAcc,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM HostIT where receiveddate=:rcvDate  and cardNum=:cardNum and debitAcc=:debitAcc and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchHostIt7(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum
    		,@Param("debitAcc") String debitAcc,@Param("stan") String stan);
    
	//Switch IT

	//date
	@Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
			+ "FROM SwitchIT where receiveddate=:rcvDate and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt(@Param("rcvDate") String rcvDate);
    
   //date & stan
  	@Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
  			+ "FROM SwitchIT where receiveddate=:rcvDate and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt1(@Param("rcvDate") String rcvDate,@Param("stan") String stan);
    
    //date & dum1
   	@Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM SwitchIT where receiveddate=:rcvDate and dum1=:dum1 and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt2(@Param("rcvDate") String rcvDate,@Param("dum1") String dum1);
    
    //date & dum1 & stan
   	@Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM SwitchIT where receiveddate=:rcvDate and dum1=:dum1 and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt3(@Param("rcvDate") String rcvDate
    		,@Param("dum1") String dum1,@Param("stan") String stan);
    
    //date & cardNum
  	@Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
  			+ "FROM SwitchIT where receiveddate=:rcvDate and cardNum=:cardNum and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt4(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum);

    //date & cardNum & stan
   	@Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM SwitchIT where receiveddate=:rcvDate  and cardNum=:cardNum and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt5(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum
    		,@Param("stan") String stan);
    
    //date & cardNum & dum1 
    @Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM SwitchIT where receiveddate=:rcvDate  and cardNum=:cardNum and dum1=:dum1 and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt6(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum
    		,@Param("dum1") String dum1);
    
    //date & cardNum & dum1 & stan
    @Query(value="SELECT  cardNum,dum1,txndate,txntime,amount,entityId,rrn,stan,'NA',oReconStatus "
   			+ "FROM SwitchIT where receiveddate=:rcvDate  and cardNum=:cardNum and dum1=:dum1 and stan=:stan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchSwitchIt7(@Param("rcvDate") String rcvDate,@Param("cardNum") String cardNum
    		,@Param("dum1") String dum1,@Param("stan") String stan);
 
    // Particular Txns
    
	@Query(value="SELECT cardNum,encPan,txndate,amount*0.01,entityId,rrn,authCode,arn,receiveddate,mcc,reasonCode,correction,"
			+ "sourceCurr,sourceAmount*0.01,destinationAmount*0.01,posentrymode,merchantName,merchantCity,dReconStatus,sno "
			+ "FROM VisaIT where (receiveddate between :frmDate and :toDate) and cardnum=:cardNum and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaItCard(@Param("frmDate") String frmDate,@Param("toDate") String toDate,@Param("cardNum") String cardNum);
    
  //frmdate todate accno(encpan)
	@Query(value="SELECT cardNum,encPan,txndate,amount*0.01,entityId,rrn,authCode,arn,receiveddate,mcc,reasonCode,correction,"
			+ "sourceCurr,sourceAmount*0.01,destinationAmount*0.01,posentrymode,merchantName,merchantCity,dReconStatus,sno "
			+ "FROM VisaIT where (receiveddate between :frmDate and :toDate) and encpan=:encPan and originicid='V01'", nativeQuery=true)
    public List<Object[]> getTxnSearchVisaItAcc(@Param("frmDate") String frmDate,@Param("toDate") String toDate,@Param("encPan") String encPan);

    
}



