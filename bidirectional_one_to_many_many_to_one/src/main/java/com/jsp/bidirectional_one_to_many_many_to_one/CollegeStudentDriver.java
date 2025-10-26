package com.jsp.bidirectional_one_to_many_many_to_one;

import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.bidirectional_one_to_many_many_to_one.entity.College;
import com.jsp.bidirectional_one_to_many_many_to_one.entity.Student;

public class CollegeStudentDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("yashraj");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		College c1=new College();
		c1.setId(101);
		c1.setName("Reva");
		c1.setLoc("deccan");
		
		Student s1=new Student();
		s1.setId(201);
		s1.setName("sandeep");
		s1.setAge(23);
		s1.setGender("male");
		s1.setCollege(c1);
		
		Student s2=new Student();
		s2.setId(202);
		s2.setName("Ajay");
		s2.setAge(24);
		s2.setGender("male");
		s2.setCollege(c1);
		
		Student s3=new Student();
		s3.setId(203);
		s3.setName("prachi");
		s3.setAge(22);
		s3.setGender("female");
		s3.setCollege(c1);
		
		ArrayList<Student>a1=new ArrayList<>();
		
		a1.add(s1);
		a1.add(s2);
		a1.add(s3);
		
		c1.setStudent(a1);
		
		et.begin();
		
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		em.persist(c1);
		
		et.commit();
		
		

	}

}
