package com.netz.ReconTxns.Model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "glit")
public class GLIT implements Serializable {    
    private static final long serialVersionUID = 1L;   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sno;
    
    private String branch = "NA";
    private String txnDate = "NA";
    private String valueDate = "NA";
    private String txnDetail = "NA";
    private String instrument = "NA";
    private String narration = "NA";
    private String debit = "0";
    private String credit = "0";
    private String balance = "0";
    private String txntype = "NA";
    private String aOrI = "NA";
    private String settlementtype = "NA";
    private String cardnum = "NA";
    private String stan = "NA";
    private String dum1 = "NA";
    private String dum2 = "NA";
    private String dum3 = "NA";
    private String dum4 = "NA";
    private String dum5 = "NA";
    private String dum6 = "NA";
    private String dum7 = "NA";

    public int getSno() {
        return sno;
    }

    public void setSno(int sno) {
        this.sno = sno;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(String txnDate) {
        this.txnDate = txnDate;
    }

    public String getValueDate() {
        return valueDate;
    }

    public void setValueDate(String valueDate) {
        this.valueDate = valueDate;
    }

    public String getTxnDetail() {
        return txnDetail;
    }

    public void setTxnDetail(String txnDetail) {
        this.txnDetail = txnDetail;
    }

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getDebit() {
        return debit;
    }

    public void setDebit(String debit) {
        this.debit = debit;
    }

    public String getCredit() {
        return credit;
    }

    public void setCredit(String credit) {
        this.credit = credit;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getTxntype() {
        return txntype;
    }

    public void setTxntype(String txntype) {
        this.txntype = txntype;
    }

    public String getaOrI() {
        return aOrI;
    }

    public void setaOrI(String aOrI) {
        this.aOrI = aOrI;
    }

    public String getSettlementtype() {
        return settlementtype;
    }

    public void setSettlementtype(String settlementtype) {
        this.settlementtype = settlementtype;
    }

    public String getCardnum() {
        return cardnum;
    }

    public void setCardnum(String cardnum) {
        this.cardnum = cardnum;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getDum1() {
        return dum1;
    }

    public void setDum1(String dum1) {
        this.dum1 = dum1;
    }

    public String getDum2() {
        return dum2;
    }

    public void setDum2(String dum2) {
        this.dum2 = dum2;
    }

    public String getDum3() {
        return dum3;
    }

    public void setDum3(String dum3) {
        this.dum3 = dum3;
    }

    public String getDum4() {
        return dum4;
    }

    public void setDum4(String dum4) {
        this.dum4 = dum4;
    }

    public String getDum5() {
        return dum5;
    }

    public void setDum5(String dum5) {
        this.dum5 = dum5;
    }

    public String getDum6() {
        return dum6;
    }

    public void setDum6(String dum6) {
        this.dum6 = dum6;
    }

    public String getDum7() {
        return dum7;
    }

    public void setDum7(String dum7) {
        this.dum7 = dum7;
    }

    public String toString(String splitter) {
        return (Integer.toString(this.sno) + splitter +
                this.branch + splitter +
                this.txnDate + splitter +
                this.valueDate + splitter +
                this.txnDetail + splitter +
                this.instrument + splitter +
                this.narration + splitter +
                this.debit + splitter +
                this.credit + splitter +
                this.balance + splitter +
                this.txntype + splitter +
                this.aOrI + splitter +
                this.settlementtype + splitter +
                this.cardnum + splitter +
                this.stan + splitter +
                this.dum1 + splitter +
                this.dum2 + splitter +
                this.dum3 + splitter +
                this.dum4 + splitter +
                this.dum5 + splitter +
                this.dum6 + splitter +
                this.dum7
        );
    }
}