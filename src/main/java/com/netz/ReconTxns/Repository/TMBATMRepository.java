package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import com.netz.ReconTxns.Model.EJIT;

public interface TMBATMRepository extends CrudRepository<EJIT, Integer> 
{
	
    @Query(value="select amount,cardNum,entityId,rrn,stan,recondate,txntype from EJIT where receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> getAtmArrivalList(@Param("fromdate") String fromdate);

    @Query(value="select amount,cardNum,entityId,rrn,stan,recondate,txntype from EJIT where receiveddate=:fromdate", nativeQuery=true)
    public List<Object[]> getBnaArrivalList(@Param("fromdate") String fromdate);
       
    
    // EJ OverView Report Qry
    @Query(value="select sno,txndate,txntime,cardnum,entityId,rrn,amount*0.01,narration,(case when SUBSTR(entityId,1,3)='TMB' then dum1 else dum5 end)"
    		+ ",'SUCCESS','DUM-SNO' as Sno1 from  EJIT where respCode='00' and  entityId=:EntityId and txntype=:TxnType and receiveddate=:fromdate"
    		+ " order by narration,txndate", nativeQuery=true)
    public List<Object[]> GetEJITSuccessList(@Param("EntityId") String EntityId,@Param("TxnType") String TxnType,
    		@Param("fromdate") String fromdate);
    
    @Query(value="select sno,txndate,txntime,cardnum,entityId,rrn,amount*0.01,narration,(case when SUBSTR(entityId,1,3)='TMB' then dum1 else dum5 end)"
    		+ ",concat('FAILURE & RC:',respCode),'DUM-SNO' as Sno1 from  EJIT where respCode not in('00','NA') and entityId=:EntityId and txntype=:TxnType"
    		+ " and receiveddate=:fromdate order by narration,txndate", nativeQuery=true)
    public List<Object[]> GetEJITFailureList(@Param("EntityId") String EntityId,@Param("TxnType") String TxnType,
    		@Param("fromdate") String fromdate);
    
    @Query(value="select sno,txndate,txntime,cardnum,entityId,rrn,amount*0.01,narration,(case when SUBSTR(entityId,1,3)='TMB' then dum1 else dum5 end)"
    		+ ",'SUCCESS','DUM-SNO' as Sno1 from  EJIT where respCode='00' and entityId=:EntityId and receiveddate=:fromdate"
    		+ "  order by narration,txndate", nativeQuery=true)
    public List<Object[]> GetEJITAllTypeSuccessList(@Param("EntityId") String EntityId,@Param("fromdate") String fromdate);
    
    @Query(value="select sno,txndate,txntime,cardnum,entityId,rrn,amount*0.01,narration,(case when SUBSTR(entityId,1,3)='TMB' then dum1 else dum5 end)"
    		+ ",concat('FAILURE & RC:',respCode),'DUM-SNO' as Sno1 from  EJIT where respCode not in('00','NA') and entityId=:EntityId and receiveddate=:fromdate "
    		+ " order by narration,txndate", nativeQuery=true)
    public List<Object[]> GetEJITAllTypeFailureList(@Param("EntityId") String EntityId,@Param("fromdate") String fromdate);
    
    @Query(value="select sno,txndate,txntime,cardnum,entityId,rrn,amount*0.01,narration,dum1,'SUSPECT','DUM-SNO' as Sno1 from EJIT where respCode='NA' and"
    		+ " entityId=:EntityId and dum1<>'NA' and receiveddate=:fromdate order by dum1,txndate", nativeQuery=true)
    public List<Object[]> GetEJITSuspectATMList(@Param("EntityId") String EntityId,@Param("fromdate") String fromdate);
    
    @Query(value="select sno,txndate,txntime,cardnum,entityId,rrn,amount*0.01,narration,dum5,'SUSPECT','DUM-SNO' as Sno1 from EJIT where respCode='NA' and"
    		+ " entityId=:EntityId and dum5<>'NA' and receiveddate=:fromdate order by dum5,txndate", nativeQuery=true)
    public List<Object[]> GetEJITSuspectBNAList(@Param("EntityId") String EntityId,@Param("fromdate") String fromdate);
    
    
    //********************* ATM Overage and Shortage Reports ***************************
    
	//In ATMHostIT not in SwitchIT Acq

	@Query(value="select sno,receiveddate,amount,cardNum,rrn,originicid,entityId,txntype from ATMHostIT "
			+ "where (originicid = 'A01' OR originicid = 'A02') AND dReconStatus='0' and desticid='H01' and i_a='A' and "
			+ " receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getHostITAcq1(@Param("recvDate") String recvDate);
	
	//In ATMHostIT not in SwitchIT Issue
	
	@Query(value="select sno,receiveddate,amount,cardNum,rrn,'NFS' as orgid,entityId,txntype from ATMHostIT "
				+ "where originicid = 'NF1' AND dReconStatus='0' and desticid='H01' and i_a='A' and "
				+ " receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getHostITIssue1(@Param("recvDate") String recvDate);	

	//In sitchIT not in EJIT Acq
	@Query(value="select sno,receiveddate,amount,cardNum,rrn,originicid,entityId,txntype from ATMSwitchIT "
			+ "where (originicid ='A01' or originicid ='A02') and dReconStatus='0'  and i_a='A' and receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getSwitchAcq1(@Param("recvDate") String recvDate);
	
	
	//In SwitchIT not in NFSIT Acq
	@Query(value="select sno,receiveddate,amount,cardNum,rrn,originicid,entityId,txntype from ATMSwitchIT "
			+ "where (originicid ='A01' or originicid ='A02') and oReconStatus='0' and desticid='NF1' and i_a='A' "
			+ " and receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getSwitchAcq2(@Param("recvDate") String recvDate);
	
	//In SwitchIT not in NFSIT Issuer
		@Query(value="select sno,receiveddate,amount,cardNum,rrn,'NFS' as orgid,entityId,txntype from ATMSwitchIT "
				+ "where originicid ='NF1' and dReconStatus='0' and desticid='H01' and i_a='I' and receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getSwitchIssue1(@Param("recvDate") String recvDate);
	
	//In SwitchIT not in GL Acq
	@Query(value="select sno,receiveddate,amount,cardNum,rrn,originicid,entityId,txntype from ATMSwitchIT "
			+ "where (originicid ='A01' or originicid ='A02') and oReconStatus='0' and desticid='H01' and i_a='A' and receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getSwitchAcq3(@Param("recvDate") String recvDate);
	
	//In SwitchIT not in GL Issuer
		@Query(value="select sno,receiveddate,amount,cardNum,rrn,'NFS' as orgid,entityId,txntype from ATMSwitchIT "
				+ "where originicid ='NF1' and oReconStatus='0' and desticid='H01' and i_a='I' and receiveddate =:recvDate",nativeQuery=true)
	public List<Object[]> getSwitchIssue2(@Param("recvDate") String recvDate);
	
	//In EJIT not in SWICHIT Acq
	
	@Query(value="SELECT sno,receiveddate,amount,cardNum,SUBSTR(rrn, 2,12) as stan,originicid,entityId,txntype from EJIT "
			+ "WHERE (originicid='A01'OR originicid ='A02') AND oReconStatus='0' AND receiveddate=:recvDate AND respCode='00' and revcode='00' and "
			+ "  (txntype ='W' OR txntype ='D')",nativeQuery=true)
	public List<Object[]> getEJITAcq1(@Param("recvDate") String recvDate);
	
	//In NFSIT not in SwitchIT Acq
		@Query(value="select sno,receiveddate,amount,cardNum,SUBSTR(rrn, 2,12) as stan,originicid,entityId,txntype from NFSIT "
				+ "where (originicid ='A01' OR originicid ='A02') AND dReconStatus='0' and desticid='NF1' and i_a='A' "
				+ " and receiveddate =:recvDate AND respCode='00'",nativeQuery=true)
		public List<Object[]> getNFSITAcq1(@Param("recvDate") String recvDate);
		
	//In NFSIT not in SwitchIT Issuer
		@Query(value="select sno,receiveddate,amount,cardNum,SUBSTR(rrn, 2,12) as stan,'NFS' as orgid,entityId,txntype from NFSIT "
					+ "where originicid = 'NF1' AND oReconStatus='0' and desticid='H01' and respCode='00' and i_a='I' and receiveddate =:recvDate",nativeQuery=true)
		public List<Object[]> getNFSITIssue1(@Param("recvDate") String recvDate);	

		
		
		/*__________________________________________________________________________
		                    NEW OVG & SHG REPORT QUERY
		________________________________________________________________________
		*/
		
		
		//**************************** Get All Status For NFS ACQ Overage and shotage Report *******************
		
		
		//In ATMHostIT not in SwitchIT Acq

		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and glstatus='00' and switchstatus='NA' and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqHostNotInSwitch(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In SwitchIT not in GL Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA' as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='00' and glstatus='NA' and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqSwitchNotInHost(@Param("recvDate") String recvDate,@Param("txntype") String txntype);

		
		//In sitchIT not in EJIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and desticid='NF1' and switchstatus='00' and ejstatus<>'00' and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqSwitchNotInEJ(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In SwitchIT not in NFSIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='00' and icstatus='NA' and txntype=:txntype  "
				+ " and dispdate='NA' and reventries<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqSwitchNotInNfs(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In EJIT not in SWICHIT Acq
		
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='NA' and ejstatus='00' and dispdate='NA' and txntype=:txntype and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqEJNotInSwitch(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In NFSIT not in SwitchIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='NA' and icstatus='00' and dispdate='NA' and txntype=:txntype and reventries<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqNfsNotInSwitch(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
	
		//In Marked Transaction Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,(txntype||'-'||dispstatus||'-'||dispdate||'-'||desc1),accno,errdesc1,dum2,'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and dispdate<>'NA' and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqMarkedTxns(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
	
		
		// --------------- Get All Transaction Types
		
		//In ATMHostIT not in SwitchIT Acq

		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and glstatus='00' and switchstatus='NA' and dispdate='NA' and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqHostNotInSwitch(@Param("recvDate") String recvDate);
		
		//In SwitchIT not in GL Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA' as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='00' and glstatus='NA' and dispdate='NA' and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqSwitchNotInHost(@Param("recvDate") String recvDate);

		
		//In sitchIT not in EJIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and desticid='NF1' and switchstatus='00' and ejstatus<>'00' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqSwitchNotInEJ(@Param("recvDate") String recvDate);
		
		//In SwitchIT not in NFSIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='00' and icstatus='NA' and dispdate='NA' and reventries<>'99' and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqSwitchNotInNfs(@Param("recvDate") String recvDate);
		
		//In EJIT not in SWICHIT Acq
		
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='NA' and ejstatus='00' and dispdate='NA' and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqEJNotInSwitch(@Param("recvDate") String recvDate);
		
		//In NFSIT not in SwitchIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and desticid='NF1' and switchstatus='NA' and icstatus='00'  and dispdate='NA' and reventries<>'99' and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSAcqNfsNotInSwitch(@Param("recvDate") String recvDate);
			
		//In Marked Transaction Acq
				@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,(txntype||'-'||dispstatus||'-'||dispdate||'-'||desc1),accno,errdesc1,dum2,'NA'  as dumsno from transactionstatusreport where "
						+ " currecdate=:recvDate and desticid='NF1' and dispdate<>'NA' order by atmid",nativeQuery=true)
				public List<Object[]> getNFSAcqMarkedTxns(@Param("recvDate") String recvDate);
				
				
				
				
				
		
		//****************************   Get All Status For ATM ISS Overage and shotage Report   *******************
		
		//In ATMHostIT not in SwitchIT ISS
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,dreconstatus2,'NA' as dumsno from nfstransactionstatusreport where "
				+ " currecdate=:recvDate and glstatus='00' and switchstatus='NA' and dispdate='NA' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssHostNotInSwitch(@Param("recvDate") String recvDate);
		
		//In SwitchIT not in GL ISS
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,dreconstatus2,'NA' as dumsno from nfstransactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='00' and glstatus='NA' and dispdate='NA' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssSwitchNotInHost(@Param("recvDate") String recvDate);

		//In EJIT not in SWICHIT ISS
		
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,dreconstatus2,'NA'  as dumsno from nfstransactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='NA' and ejstatus='00' and dispdate='NA' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssEJNotInSwitch(@Param("recvDate") String recvDate);
		
		//In sitchIT not in EJIT ISS
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,dreconstatus2,'NA'  as dumsno from nfstransactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus='NA' and dispdate='NA' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssSwitchNotInEJ(@Param("recvDate") String recvDate);
		
		//In SwitchIT not in NFSIT ISS
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,dreconstatus2,'NA'  as dumsno from nfstransactionstatusreport where "
				+ " currecdate=:recvDate  and switchstatus='00' and nfsstatus='NA'  and dispdate='NA' and revstatus<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssSwitchNotInNfs(@Param("recvDate") String recvDate);
	
		
		//In NFSIT not in SwitchIT ISS
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,dreconstatus2,'NA'  as dumsno from nfstransactionstatusreport where "
				+ " currecdate=:recvDate  and switchstatus='NA' and nfsstatus='00'  and dispdate='NA' and revstatus<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssNfsNotInSwitch(@Param("recvDate") String recvDate);
		
		//In Marked Transaction
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,(txntype||'-'||dispstatus||'-'||dispdate||'-'||desc1),dreconstatus2,'NA'  as dumsno from nfstransactionstatusreport where "
				+ " currecdate=:recvDate  and dispdate<>'NA' order by atmid",nativeQuery=true)
		public List<Object[]> getNFSIssMarkedTxns(@Param("recvDate") String recvDate);
		
		//In Marked Transaction
		@Query(value="select sno,txndate,txntime,amount,cardnum,substr(rrn,2,12),originicid,entityid,(txntype||'/'||respcode),destinationamount,'NA'  as dumsno from nfsit where "
				+ " receiveddate=:recvDate  and respcode in('00','26') and amount<>destinationamount  order by txndate",nativeQuery=true)
		public List<Object[]> getNFSIssPartialTxns(@Param("recvDate") String recvDate);
		
		
		
		//**************************** Get All Status For ATM ACQ Overage and shotage Report *******************
		
		//In ATMHostIT not in SwitchIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and glstatus='00' and switchstatus='NA'  and dispdate='NA' and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqHostNotInSwitch(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In SwitchIT not in GL Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA' as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='00' and glstatus='NA' and dispdate='NA' and desticid<>'NF1' and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInHost(@Param("recvDate") String recvDate,@Param("txntype") String txntype);

		//In sitchIT not in EJIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus<>'00'  and dispdate='NA' and txntype=:txntype "
				+ " and reventries<>'99' and dum2 not like '%N-N%' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInEJ(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In sitchIT not in EJIT Acq O1
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus||'-'||dum3),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus='00' and dum3<>'NA'  and dispdate='NA' and txntype=:txntype "
				+ " and dum2 not like '%N-N-00%' and reventries<>'99'  order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInEJ01(@Param("recvDate") String recvDate,@Param("txntype") String txntype);

				
		//In SwitchIT not in NFSIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='00' and desticid='NF1' and icstatus='NA' and dispdate='NA' and txntype=:txntype and reventries<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInNfs(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In EJIT not in SWICHIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='NA' and ejstatus='00' and dispdate='NA' and txntype=:txntype and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqEJNotInSwitch(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In NFSIT not in SwitchIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='NA' and desticid='NF1' and icstatus='00' and dispdate='NA' and txntype=:txntype  and reventries<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqNfsNotInSwitch(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
		
		//In sitchIT not in EJIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus<>'00'  and dispdate='NA' and txntype=:txntype "
				+ " and reventries<>'99' and dum2 like '%N-N%' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchSuspect(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
				
		//In Marked Transaction Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,(txntype||'-'||dispstatus||'-'||dispdate||'-'||desc1),accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " dispdate=:recvDate  and txntype=:txntype order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqMarkedTxns(@Param("recvDate") String recvDate,@Param("txntype") String txntype);
			
		
		// ----------------- get All Transaction Type  ------------------
		
		//In ATMHostIT not in SwitchIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and glstatus='00' and switchstatus='NA' and dispdate='NA' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqHostNotInSwitch(@Param("recvDate") String recvDate);
		
		//In SwitchIT not in GL Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA' as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='00' and glstatus='NA' and desticid<>'NF1' and dispdate='NA' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInHost(@Param("recvDate") String recvDate);

		
		//In sitchIT not in EJIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus<>'00'  and dispdate='NA' and reventries<>'99' and  "
				+ " dum2 not like '%N-N%' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInEJ(@Param("recvDate") String recvDate);
		
		//In sitchIT not in EJIT Acq 01
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus||'-'||dum3),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus='00' and dum3<>'NA' and dispdate='NA' "
				+ "and reventries<>'99' and dum2 not like '%N-N-00%' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInEJ01(@Param("recvDate") String recvDate);
				
		
		//In SwitchIT not in NFSIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='00' and desticid='NF1' and icstatus='NA' and dispdate='NA'  and reventries<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchNotInNfs(@Param("recvDate") String recvDate);
		
		//In EJIT not in SWICHIT Acq
		
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='NA' and ejstatus='00' and dispdate='NA' and ejreceivedstatus<>'EJNR' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqEJNotInSwitch(@Param("recvDate") String recvDate);
		
		//In NFSIT not in SwitchIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " currecdate=:recvDate and switchstatus='NA' and desticid='NF1' and icstatus='00'  and dispdate='NA' and reventries<>'99' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqNfsNotInSwitch(@Param("recvDate") String recvDate);
		
		//In sitchIT not in EJIT Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport "
				+ " where currecdate=:recvDate and switchstatus='00' and ejstatus<>'00'  and dispdate='NA' and reventries<>'99' and  "
				+ " dum2 like '%N-N%' order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqSwitchSuspect(@Param("recvDate") String recvDate);
	
		//In Marked Transaction Acq
		@Query(value="select sno,txndate,txntime,txnamt,pan,refno,dispstatus,atmid,(txntype||'-'||dispstatus||'-'||dispdate||'-'||desc1),accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno from transactionstatusreport where "
				+ " dispdate=:recvDate order by atmid",nativeQuery=true)
		public List<Object[]> getATMAcqMarkedTxns(@Param("recvDate") String recvDate);
	
		
		// ************************** TTUM ATM SWITCH NOT IN GL *********************
		
		//ATM LIST
		
		@Query(value="select count(*),sum(txnamt*0.01),'ATM' as reptype from transactionstatusreport where glstatus='NA' and switchstatus='00'"
				+ " and currecdate=:frmdate and substr(atmid,1,3)='TMB'",nativeQuery=true)
		public Object[] getATMList(@Param("frmdate") String frmdate);
		
		//BNA LIST
		
		@Query(value="select count(*),sum(txnamt*0.01),'BNA' as reptype from transactionstatusreport where glstatus='NA' and switchstatus='00'"
				+ " and currecdate=:frmdate and substr(atmid,1,3)='BNA'",nativeQuery=true)
		public Object[] getBNAList(@Param("frmdate") String frmdate);
		
		//Credit Card List
		
		@Query(value="select count(*),sum(txnamt*0.01),'CC' as reptype from transactionstatusreport where glstatus='NA' and switchstatus='00'"
				+ " and currecdate=:frmdate and substr(pan,1,6) in('554971','559001','407146')",nativeQuery=true)
		public Object[] getCCList(@Param("frmdate") String frmdate);
		
		//PrePaid Card List
		
		@Query(value="select count(*),sum(txnamt*0.01),'PP' as reptype from transactionstatusreport where glstatus='NA' and switchstatus='00'"
				+ " and currecdate=:frmdate and substr(pan,1,6) in('607950')",nativeQuery=true)
		public Object[] getPPList(@Param("frmdate") String frmdate);
		
	
		// ********************* UsOnUs  TTUM ********************
		
		//ATM LIST 

		@Query(value="select count(*),sum(amount)*0.01,'ATM' from AtmSwitchIT where receiveddate=:frmdate and i_a='A' and originicid='A01'"
				+ " and txntype='W' and dreconday2<>:frmdate",nativeQuery=true)
		public Object[] getATMListUsOnUs(@Param("frmdate") String frmdate);
		
		//BNA LIST
		
		@Query(value="select count(*),sum(amount)*0.01,'BNA' from AtmSwitchIT where receiveddate=:frmdate and i_a='A' and originicid='A02'"
				+ " and txntype='W' and dreconday2<>:frmdate",nativeQuery=true)
		public Object[] getBNAListUsOnUs(@Param("frmdate") String frmdate);
		
		//Credit Card List
		
		@Query(value="select count(*),sum(amount)*0.01,'CC' from AtmSwitchIT where receiveddate=:frmdate and i_a='A' and dreconday2<>:frmdate "
				+ " and substr(cardnum,1,8) in('55497150','55497151','55900100','55900150','40714600','40714650')",nativeQuery=true)
		public Object[] getCCListUsOnUs(@Param("frmdate") String frmdate);
		
		//PrePaid Card List
		
		@Query(value="select count(*),sum(amount)*0.01,'PP' from AtmSwitchIT where receiveddate=:frmdate and i_a='A' and dreconday2<>:frmdate "
				+ " and substr(cardnum,1,7) in('6079500','6079501','6079502','6079503') ",nativeQuery=true)
		public Object[] getPPListUsOnUs(@Param("frmdate") String frmdate);
		
		@Query(value="select count(*),sum(amount)*0.01,'ATMGL' from AtmHostIT where receiveddate=:frmdate and i_a='A' and originicid='A01' "
				+ " and txntype='W' and desticid<>'NF1' and dreconday<>:frmdate",nativeQuery=true)
		public Object[] getATMListGLUsOnUs(@Param("frmdate") String frmdate);
		
		@Query(value="select count(*),sum(amount)*0.01,'BNAGL' from AtmHostIT where receiveddate=:frmdate and i_a='A' and originicid='A02' "
				+ " and txntype='W' and desticid<>'NF1' and dreconday<>:frmdate",nativeQuery=true)
		public Object[] getBNAListGLUsOnUs(@Param("frmdate") String frmdate);
		
		// ********************** end ***************
		
	
		// Credit Adjustments
		
		@Query(value="select sno,txndate,txntime,pan,accno,refno,atmid,txnamt*0.01,errdesc1,desc1,dum2 from transactionstatusreport "
				+ " where dispstatus=:disptype and dispdate=:frmdate ",nativeQuery=true)
		public List<Object[]> getCreditAdjustmentsReport(@Param("frmdate") String frmdate,@Param("disptype") String disptype);
		
		@Query(value="select 'TMBCA' as bankid,'C' as type1,txndate,txnamt*0.01,refno,pan,'NA'as Fname,'1' flag from transactionstatusreport "
				+ " where dispstatus='CREDIT' and dispdate=:frmdate ",nativeQuery=true)
		public List<Object[]> getCreditAdjustmentsListBulkUpload(@Param("frmdate") String frmdate);
	
		
		// NFS TTUM DETAILS Transaction
		
		@Query(value="SELECT sno,cardnum,txndate,txntime,reqamt,atmid,rrn,substr(stan,3,6) FROM nfsverifreversals_2 where settleDate=:frmdate and acq='TMB' ",nativeQuery=true)
		public List<Object[]> getOffusLateReversal(@Param("frmdate") String frmdate);
		
		@Query(value="SELECT sno,cardnum,txndate,txntime,reqamt,atmid,rrn,substr(stan,3,6) FROM nfsverifreversals_2 where settleDate=:frmdate and acq<>'TMB' ",nativeQuery=true)
		public List<Object[]> getOnusLateReversal(@Param("frmdate") String frmdate);
		
		@Query(value="select sno,pan,txndate,txntime,txnamt*0.01,atmid,refno,substr(refno,7,6) from transactionstatusreport where switchstatus='NA' and desticid='NF1' and "
				+ "  icstatus='00' and reventries<>'99'and currecdate=:frmdate",nativeQuery=true)
		public List<Object[]> getOmmittedInMis(@Param("frmdate") String frmdate);
		
		@Query(value="select sno,cardnum,txndate,txntime,amount*0.01,entityid,substr(rrn,2,12),substr(rrn,8,6) from NFSIT where receiveddate=:frmdate and i_a='I' and originalRespCode='00' "
				+ "	and originicid='NF1' and substr(cardNum,1,6)='607950' and substr(entityid,1,3) not in ('TMB','BNA')",nativeQuery=true)
		public List<Object[]> getPrepaidCardTxn(@Param("frmdate") String frmdate);
		
		@Query(value="select sno,cardnum,txndate,txntime,amount*0.01,entityid,substr(rrn,2,12),substr(rrn,8,6) from nfsjcbtxns where receiveddate=:frmdate and respcode='00'",nativeQuery=true)
		public List<Object[]> getJcbTxns(@Param("frmdate") String frmdate);
		
		@Query(value="select sno,pan,txndate,txntime,txnamt*0.01,atmid,refno,substr(refno,7,6) from nfstransactionstatusreport "
				+ " where currecdate=:frmdate and glstatus='00' and nfsstatus='NA' and txntime<'225930'",nativeQuery=true)
		public List<Object[]> getIssFailureTxns(@Param("frmdate") String frmdate);

		@Query(value="select sno,cardNum,txndate,txntime,amount*0.01,entityId,rrn,stan from ATMswitchit where i_a='I' and dreconstatus='0' and receiveddate=:todate "
				+ " and concat(cardNum,rrn) in (select concat(cardNum,substr(rrn,2,12)) from NFSIT where i_a='I' "
				+ " and receiveddate=:frmdate and originalRespCode<>'00')",nativeQuery=true)
		public List<Object[]> getIssFailureTxns01(@Param("frmdate") String frmdate,@Param("todate") String todate);

		
		@Query(value="select sno,cardnum,txndate,txntime,amount*0.01,entityid,substr(rrn,2,12),substr(rrn,8,6) from NFSIT where receiveddate=:frmdate and i_a='I' "
				+ " and originalRespCode<>'00' and originicid='NF1' and concat(cardNum,substr(rrn,2,12)) in (select concat(cardNum,rrn) from ATMSwitchIT where i_a='I' "
				+ " and receiveddate=:todate and dreconstatus='0')",nativeQuery=true)
		public List<Object[]> getIssFailureTxnsOld(@Param("frmdate") String frmdate,@Param("todate") String todate);
		
		
		// *************** UsOnUs Ovg&Shg Report ************
		// ATM Wdl & BNA Wdl & BNA Deposit- in Switch not in Core
			@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA' as dumsno from transactionstatusreport where "
					+ "currecdate=:recvDate and originicid=:originicid and switchstatus='00' and glstatus='NA' and txntype=:txntype order by atmid",nativeQuery=true)
			public List<Object[]> getAtmUsOnUsSwitchNotInHost(@Param("recvDate") String recvDate,@Param("originicid") String originicid,@Param("txntype") String txntype);

		//  ATM Wdl & BNA Wdl & BNA Deposit - in Core not in Switch
			@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA' as dumsno from transactionstatusreport where "
					+ "currecdate=:recvDate and originicid=:originicid and glstatus='00' and switchstatus='NA' and txntype=:txntype order by atmid",nativeQuery=true)
			public List<Object[]> getAtmUsOnUsHostNotInSwitch(@Param("recvDate") String recvDate,@Param("originicid") String originicid,@Param("txntype") String txntype);

		//  Prepaid Card - in Switch not in Core      
			@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno,'PP' as reptype from transactionstatusreport "
					+ "where  switchstatus='00' and glstatus='NA' and currecdate=:recvDate and substr(pan,1,7) in('6079500','6079501','6079502','6079503')",nativeQuery=true)
			public List<Object[]> getAtmUsOnUsPPSwitchNotInHost(@Param("recvDate") String recvDate);
			
		//  Rupay CreditCard - in Switch not in Core
			@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno,'RUPAY CC' as reptype from transactionstatusreport "
					+ "where glstatus='NA' and switchstatus='00' and currecdate=:recvDate and substr(pan,1,6) in('653026','652938')",nativeQuery=true)
			public List<Object[]> getAtmUsOnUsRPCCSwitchNotInHost(@Param("recvDate") String recvDate);
			
		//  CreditCard - in Switch not in Core
			@Query(value="select sno,txndate,txntime,txnamt,pan,refno,originicid,atmid,txntype,accno,errdesc1,(dum2||'-'||ejreceivedstatus),'NA'  as dumsno,'CC' as reptype from transactionstatusreport "
					+ "where glstatus='NA' and switchstatus='00' and currecdate=:recvDate and substr(pan,1,8) in('55497150','55497151','55900100','55900150','40714600','40714650')",nativeQuery=true)
			public List<Object[]> getAtmUsOnUsCCSwitchNotInHost(@Param("recvDate") String recvDate);

}