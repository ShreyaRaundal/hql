package com.jsp.hibernetempcruds;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeletedBook {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("shree");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		//Delete data using named parameter
		et.begin();
		Query query=em.createQuery("delete from book b where b.id=:myId");
		query.setParameter("myId",33);
		
		int i=query.executeUpdate();
		System.out.println("i"+i);
		et.commit();
		
		//Delete data using position parameter
		et.begin();
		Query query1=em.createQuery("delete from Book b where b.id=?1");
		query1.setParameter(1,32);
		
		int i1=query.executeUpdate();
		System.out.println("i1:"+i1);
		et.commit();
		
		
	}

}
