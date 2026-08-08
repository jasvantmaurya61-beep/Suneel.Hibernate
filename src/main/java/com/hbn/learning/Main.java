 package com.hbn.learning;


 


import java.util.ArrayList;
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
		Address add2 = new Address("Budaun","UP",243638);
		Address add3 = new Address("GZB","UP",205674);
		Address add4 = new Address("Mumbai","MH",233314);
		
		List<Address> listOfAdd = new ArrayList<>();
		listOfAdd.add(add1);
		listOfAdd.add(add2);
		listOfAdd.add(add3);
		listOfAdd.add(add4);
		
        Person per1 = new Person();
        per1.setName("Amit");
        per1.setGender("male");
        per1.setSalary(12000);
        per1.setAddress(listOfAdd);
		
        add1.setPerson(per1);
        add2.setPerson(per1);
        add3.setPerson(per1);
        add4.setPerson(per1);
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
     session.persist(per1);  
     transaction.commit();
     
     Person person = session.find(Person.class, 1);
     System.out.println(person);
     System.out.println(person.getAddress());
     
    
	 Address address = session.find(Address.class, 3);
     System.out.println(address);
     System.out.println(address.getPerson());
  
     

		
	}

}
