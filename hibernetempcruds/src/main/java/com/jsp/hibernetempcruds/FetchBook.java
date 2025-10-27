package com.jsp.hibernetempcruds;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.jsp.hibernetempcruds.entity.Book;

public class FetchBook {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jayshree");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		//fetch all data
		et.begin();
		Query query1=em.createQuery("from Book b where b.id=:myId");
		query1.setParameter("myId",31);
		
		
		Object obj=query1.getSingleResult();
		Book b1=(Book)obj;
		System.out.println(b1);
		et.commit();
		
//		fetch single data using position parameter
		et.begin();
		Query query2=em.createQuery("from Book b where b.id=:myId");
		query2.setParameter(1,34);
		
		Object obj1=query2.getSingleResult();
		Book b2=(Book)obj1;
		System.out.println(b2);
		et.commit();
		

	}

}
