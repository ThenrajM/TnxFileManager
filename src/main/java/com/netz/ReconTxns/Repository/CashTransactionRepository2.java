package com.netz.ReconTxns.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.GLVaultMap;

public interface CashTransactionRepository2 extends CrudRepository<GLVaultMap, String> 
{
 
	 @Transactional
	 @Query(value = "SELECT account_no, vault_name FROM GLVaultMap WHERE vault_name <> 'Non-Vault' ORDER BY account_no",nativeQuery = true)
	 public List<GLVaultMap> getkeyvalue();
 
}