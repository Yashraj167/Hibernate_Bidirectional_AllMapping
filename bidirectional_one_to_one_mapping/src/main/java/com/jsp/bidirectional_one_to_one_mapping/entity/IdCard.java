package com.jsp.bidirectional_one_to_one_mapping.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
@Entity
public class IdCard {
	@Id
	private String number;
	private String dept;
	private int YOE;
	private int Bond;
	
	@OneToOne
	Employee emp;
	
	IdCard()
	{
		
	}

	public IdCard(String number, String dept, int yOE, int bond, Employee emp) {
		super();
		this.number = number;
		this.dept = dept;
		YOE = yOE;
		Bond = bond;
		this.emp = emp;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public int getYOE() {
		return YOE;
	}

	public void setYOE(int yOE) {
		YOE = yOE;
	}

	public int getBond() {
		return Bond;
	}

	public void setBond(int bond) {
		Bond = bond;
	}

	public Employee getEmp() {
		return emp;
	}

	public void setEmp(Employee emp) {
		this.emp = emp;
	}

	
	

	
	

}
