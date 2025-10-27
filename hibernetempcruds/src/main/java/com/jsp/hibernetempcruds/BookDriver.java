package com.jsp.hibernetempcruds;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.hibernetempcruds.entity.Book;

public class BookDriver {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("shree");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Book b1=new Book();
		b1.setName("SQL");
		b1.setPrice(500.0);
		b1.setAuthor("ANU");
		
		Book b2=new Book();
		b1.setName("JAVA");
		b2.setPrice(400.0);
		b2.setAuthor("BABITA");
		
		Book b3=new Book();
		b3.setName("Testing");
		b3.setPrice(200.0);
		b3.setAuthor("SREYA");
		
		Book b4=new Book();
		b4.setName("Automation");
		b4.setPrice(500);
		b4.setAuthor("Tanu");
		
		Book b5=new Book();
		b5.setName("Advance java");
		b5.setPrice(600);
		b5.setAuthor("Anu");
		
		et.begin();
		em.persist(b1);
		em.persist(b2);
		em.persist(b3);
		em.persist(b4);
		em.persist(b5);
		et.commit();
		

	}

}
