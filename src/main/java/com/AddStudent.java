package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AddStudent {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Student s=new Student();
		s.setId(2);
		s.setName("ram");
		s.setEmail("ram@123");
		s.setAge(24);
		s.setCourse("Myth");
		
		et.begin();
		em.persist(s);
		et.commit();
		System.out.println("Data Added into database....!");
	}
}
