package com.jsp.hibernetempcruds;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdateBook {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jayshree");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		

		//Update single data using named parameter
		et.begin();
		Query query = em.createQuery("update Book b set b.price=:myPrice where b.id=:myId");
		query.setParameter("myPrice", 1000.0);
		query.setParameter("myId", 32);
		
		int i = query.executeUpdate();
		System.out.println("i: "+i);
		et.commit();
		
		et.begin();
		Query query1=em.createQuery("update Book b set b.price=:myPrice where b.id=myId");
		query1.setParameter("myPrice",2000.0);
		query1.setParameter("myId",22);
		
		int i1=query.executeUpdate();
		System.out.println("i1:"+i1);
		et.commit();

		
	}

}
