package com.netz.ReconTxns.Model;

import javax.persistence.Column; // <-- IMPORTANT: Import this
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GLVaultMap")
public class GLVaultMap {
    @Id
    @Column(name = "account_no")
    private String accountNo;

    @Column(name = "vault_name") 
    private String vaultName;

    // Getters and setters remain the same...
    public String getAccountNo() {
        return accountNo;
    }
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }
    public String getVaultName() {
        return vaultName;
    }
    public void setVaultName(String vaultName) {
        this.vaultName = vaultName;
    }
}