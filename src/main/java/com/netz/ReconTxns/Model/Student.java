package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENT")
public class Student {
	@Id
	private int STD_ID;
	private String STD_NAME = "";
	private String DEPT = "";
	private int CGPA = 0;

	public int getSTD_ID() {
		return STD_ID;
	}

	public void setSTD_ID(int sTD_ID) {
		STD_ID = sTD_ID;
	}

	public String getSTD_NAME() {
		return STD_NAME;
	}

	public void setSTD_NAME(String sTD_NAME) {
		STD_NAME = sTD_NAME;
	}

	public String getDEPT() {
		return DEPT;
	}

	public void setDEPT(String dEPT) {
		DEPT = dEPT;
	}

	public int getCGPA() {
		return CGPA;
	}

	public void setCGPA(int cGPA) {
		CGPA = cGPA;
	}

	@Override
	public String toString() {
		return "Student [STD_ID=" + STD_ID + ", STD_NAME=" + STD_NAME + ", DEPT=" + DEPT + ", CGPA=" + CGPA + "]";
	}

}
