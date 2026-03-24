package com.netz.ReconTxns.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.TempStanGL;

@Repository
public interface TempStanGLRepository extends CrudRepository<TempStanGL,Integer>
{	
	@Modifying
	@Transactional
	@Query(value = "insert into TempStanGL(atmid,12th,13th,14th,15th,16th,17th) " + 
			"SELECT " + 
			"atmid,max(case when DATE1='12/03/19' then srlNo else 0 end) as 12th " + 
			",max(case when DATE1='13/03/19' then srlNo else 0 end) as 13th " + 
			",max(case when DATE1='14/03/19' then srlNo else 0 end) as 14th"
		  + ",max(case when DATE1='15/03/19' then srlNo else 0 end) as 15th"
		  + ",max(case when DATE1='16/03/19' then srlNo else 0 end) as 16th"
		  + ",max(case when DATE1='17/03/19' then srlNo else 0 end) as 17th " + 
			"from SwitchMidPointAdj group by atmid",
            nativeQuery=true
    )
    public void tempstanInsert();
	
	@Modifying
	@Transactional
	@Query(value = "insert into TempStanGL(atmid,12th,13th,14th,15th,16th,17th) " + 
			"SELECT " + 
			"atmid,max(case when DATE1='12/03/19' then srlNo else 0 end) as 12th " + 
			",max(case when DATE1='13/03/19' then srlNo else 0 end) as 13th " + 
			",max(case when DATE1='14/03/19' then srlNo else 0 end) as 14th " + 
			",max(case when DATE1='15/03/19' then srlNo else 0 end) as 15th " + 
			",max(case when DATE1='16/03/19' then srlNo else 0 end) as 16th " + 
			",max(case when DATE1='17/03/19' then srlNo else 0 end) as 17th " + 
			"from SwitchCashStatus group by atmid",
            nativeQuery=true
    )
    public void tempstanInsert2();
	
	@Modifying
	@Transactional
	@Query(value = "truncate TempStanGL",
            nativeQuery=true
    )
    public void tempstanDelete();
}
