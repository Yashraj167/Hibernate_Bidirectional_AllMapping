package com.jsp.bidirectional_many_to_many;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.bidirectional_many_to_many.entity.Doctor;
import com.jsp.bidirectional_many_to_many.entity.Patient;

public class DoctorPatientDriver {

	public static void main(String[] args) {
		
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("yashraj");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Doctor d1=new Doctor();
		d1.setId(101);
		d1.setName("Dr.vijay");
		d1.setExp(2);
		d1.setSpecialization("Neurologiest");
		
		Doctor d2=new Doctor();
		d2.setId(102);
		d2.setName("Dr.Rajesh");
		d2.setExp(10);
		d2.setSpecialization("Cardiologiest");
		
		Doctor d3=new Doctor();
		d3.setId(103);
		d3.setName("Dr.Mahesh");
		d3.setExp(10);
		d3.setSpecialization("Cardiologiest");
		
		ArrayList<Doctor> docList = new ArrayList<Doctor>();
		docList.add(d3);
		docList.add(d2);
		
		ArrayList<Doctor> docList2 = new ArrayList<Doctor>();
		docList2.add(d1);
		docList2.add(d3);
		
		Patient p1 = new Patient();
		p1.setId(201);
		p1.setName("Nagu");
		p1.setDisease("Heart pain");
		
		Patient p2 = new Patient();
		p2.setId(202);
		p2.setName("Ragu");
		p2.setDisease("Loveria");
		
		ArrayList<Patient> patiList = new ArrayList<Patient>();
		patiList.add(p1);
		
		List<Patient> pl = Arrays.asList(p1,p2);
		
		p1.setDoctor(docList);
		p2.setDoctor(docList2);
		
		d1.setPatient(pl);
		d3.setPatient(patiList);
		d2.setPatient(pl);
		
		et.begin();
		
		em.persist(d1);
		em.persist(d2);
		em.persist(d3);
		em.persist(p1);
		em.persist(p2);
		
		et.commit();





	}

}
