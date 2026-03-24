package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.GLVaultMap;
import com.netz.ReconTxns.Repository.CashTransactionRepository1;
import com.netz.ReconTxns.Repository.CashTransactionRepository2;

@RestController
@RequestMapping("/trans") 
public class CashTransactionController {

   
    @Autowired
    private CashTransactionRepository1 cashTransRepo1;
    
    @Autowired
    private CashTransactionRepository2 cashTransRepo2;
    
  
    @RequestMapping(value={"keyvalue"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<GLVaultMap>getKeyValue() {
        return cashTransRepo2.getkeyvalue();
    }
  
    @RequestMapping(value={"/total/{date}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]>getCashTransTotal(@PathVariable String date) {
        return cashTransRepo1.getcashtranstotal(date);
    }
    
    @RequestMapping(value={"/vault-total/{date}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]>getCashTransVaultTotal(@PathVariable String date) {
        return cashTransRepo1.getcashtransvaulttotal(date);
    }

    @RequestMapping(value={"/non-vault-total/{date}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]>getCashTransNonVaultTotal(@PathVariable String date) {
        return cashTransRepo1.getcashtransnonvaulttotal(date);
    }
}