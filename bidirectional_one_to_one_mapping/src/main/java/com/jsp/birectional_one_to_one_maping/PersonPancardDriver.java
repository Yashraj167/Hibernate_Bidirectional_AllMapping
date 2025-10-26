package com.jsp.birectional_one_to_one_maping;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.bidirectional_one_to_one_mapping.entity.Pancard;
import com.jsp.bidirectional_one_to_one_mapping.entity.Person;

public class PersonPancardDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         EntityManagerFactory emf = Persistence.createEntityManagerFactory("yashraj");
         EntityManager em = emf.createEntityManager();
         EntityTransaction et = em.getTransaction();
         
         Person p1 = new Person();
         p1.setId(101);
         p1.setName("shyam");
         p1.setAge(22);
         
         Pancard pa1=new Pancard();
         pa1.setNumber("Dy122");
         pa1.setAddress("Deccan");
         pa1.setPincode(145683);
         
         p1.setPancard(pa1);
         pa1.setPerson(p1);
         
         et.begin();
         em.persist(p1);
         em.persist(pa1);
         
         et.commit();
         
	}

}
