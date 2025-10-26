package com.jsp.birectional_one_to_one_maping;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.bidirectional_one_to_one_mapping.entity.Employee;
import com.jsp.bidirectional_one_to_one_mapping.entity.IdCard;

public class EmpIdCardDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("yashraj");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		IdCard idcard=null;
		Employee e1=new Employee(101,"yash","Dhule",424309,idcard);
		
		
		
		Employee emp=null;
//		IdCard d1=new IdCard(101,"QA",3,2,emp);
		
		e1.setIdcard(d1);
        d1.setEmp(e1);
        
        et.begin();
        em.persist(e1);
        em.persist(d1);
        
        et.commit();

	}

}
