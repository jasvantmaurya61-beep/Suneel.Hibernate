 package com.hbn.learning;


 


import java.util.List;

import org.hibernate.Session;

import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.hbn.learning.entity.Address;
import com.hbn.learning.entity.Person;



public class Main {

	

	public static void main(String[] args) {
		Address add1 = new Address("Noida","UP",202314);
		
        Person per1 = new Person();
        per1.setName("Amit");
        per1.setGender("male");
        per1.setSalary(12000);
        per1.setAddress(add1);
		
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
     session.persist(per1);  
     session.persist(add1);
     transaction.commit();
     
     Person person = session.find(Person.class, 1);
     System.out.print(person);
     
     Address address = session.find(Address.class, 1);
     System.out.print(address.getPerson());
     

		
	}

}
