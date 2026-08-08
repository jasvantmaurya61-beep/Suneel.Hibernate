 package com.hbn.learning;


 


import java.util.List;

import org.hibernate.Session;

import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.hbn.learning.entity.Person;



public class Main {

	

	public static void main(String[] args) {


         
		
		Person per1 = new Person("Jasvant","male",60000); 
		
		
    
		
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
      
      Query<Person> query = session.createNamedQuery("Person.findPersonById", Person.class);
		query.setParameter("id", "1");
		query.setParameter("id", "5");
		List<Person> Person = query.getResultList();
		System.out.println(Person);

		System.out.println();

		Query<Person> q = session.createNamedQuery("Person.findByGender",Person.class);
		q.setParameter("gender", "male");
		List<Person> Person2 = q.list();
		System.out.println(Person2);
		
		System.out.println(q.list());
//		tx.commit();
		session.close();
		
	}

}
