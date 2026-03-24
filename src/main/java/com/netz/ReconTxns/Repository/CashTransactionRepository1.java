package com.netz.ReconTxns.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.GLAtmReport;

public interface CashTransactionRepository1 extends CrudRepository<GLAtmReport, Integer> 
{
    
	    @Transactional   
	   	@Query(value = "SELECT SUM(cashLoading) AS Replenishment, SUM(cashEvacuation) AS Evacuation FROM GLAtmReport where date= :date",nativeQuery=true)
	    public List<Object[]> getcashtranstotal(@Param("date") String date);
	    
	    @Transactional   
		@Query(value = " SELECT account_no,vault_name,SUM(cashLoading) AS Replenishment,SUM(cashEvacuation) AS Evacuation "
				+ "FROM GLAtmReport r "
				+ "JOIN GLVaultMap m ON r.vaultName = m.vault_name "
				+ "WHERE LOWER(m.vault_name) <> 'non-vault' GROUP BY account_no, vault_name and date = :date",nativeQuery=true)
	    public List<Object[]> getcashtransvaulttotal(@Param("date") String date);
	    
	    @Transactional   
	   	@Query(value = "SELECT '0016100100012001' AS account_no, 'Non-Vault' AS vault_name,SUM(cashLoading) AS Replenishment, SUM(cashEvacuation) AS Evacuation "
	   			+ "FROM GLAtmReport "
	   			+ "WHERE  date = :date and vaultName  IS NULL OR vaultName NOT IN ( SELECT vault_name FROM GLVaultMap WHERE LOWER(vault_name) <> 'non-vault')",nativeQuery=true)
	    public List<Object[]> getcashtransnonvaulttotal(@Param("date") String date);
	    	      
}
