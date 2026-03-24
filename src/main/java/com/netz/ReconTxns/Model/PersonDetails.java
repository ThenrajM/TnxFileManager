package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="PERSONDETAILS")
public class PersonDetails {

    @Id
    @Column(name="ACCNO")
    private String accno;

    @Column(name="S_NO")
    private Integer sno;

    @Column(name="NAME")
    private String name;

    @Column(name="AGE")
    private Integer age;

    @Column(name="ID")
    private Integer id;

    @Column(name="SALARY")
    private Integer salary;

    @Column(name="BANKNAME")
    private String bankname;

    @Column(name="BBRANCH")
    private String bbranch;

    @Column(name="CARDNUM")
    private Integer cardnum;

    @Column(name="CARDTYPE")
    private String cardType;

	public String getAccno() {
		return accno;
	}

	public void setAccno(String accno) {
		this.accno = accno;
	}

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getSalary() {
		return salary;
	}

	public void setSalary(Integer salary) {
		this.salary = salary;
	}

	public String getBankname() {
		return bankname;
	}

	public void setBankname(String bankname) {
		this.bankname = bankname;
	}

	public String getBbranch() {
		return bbranch;
	}

	public void setBbranch(String bbranch) {
		this.bbranch = bbranch;
	}

	public Integer getCardnum() {
		return cardnum;
	}

	public void setCardnum(Integer cardnum) {
		this.cardnum = cardnum;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
    
    



		
	}

