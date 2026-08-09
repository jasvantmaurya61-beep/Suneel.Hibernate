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
		
		//ADRESSES
		
		Address add1 = new Address("Noida","UP",202314);
		Address add2 = new Address("Budaun","UP",243638);
		Address add3 = new Address("GZB","UP",205674);
		Address add4 = new Address("Mumbai","MH",233314);
		
		List<Address> listOfAdd = new ArrayList<>();
		listOfAdd.add(add1);
		listOfAdd.add(add2);
		listOfAdd.add(add3);
		listOfAdd.add(add4);
		
		//PERSON
		
        Person per1 = new Person("Jasvant","male", 500000);
        Person per2 = new Person("Rekha","female", 24000);
        Person per3 = new Person("Susheel","male", 600000);
        Person per4 = new Person("Shalu","female", 23000);
		
       List<Person> listOfPer = new ArrayList<>();
       listOfPer.add(per1);
       listOfPer.add(per2);
       listOfPer.add(per3);
       listOfPer.add(per4);
       
       //MAPPING
//       
       per1.getAddress().add(add1);
       per1.getAddress().add(add2);
       
       per2.getAddress().add(add2);
       per2.getAddress().add(add3);
       
       per3.getAddress().add(add3);
       per3.getAddress().add(add4);
       
       per4.getAddress().add(add1);
       per4.getAddress().add(add4);
       
       
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
     session.persist(per1); 
     session.persist(per2); 
     session.persist(per3); 
     session.persist(per4); 
     
     transaction.commit();
     
//     Person person = session.find(Person.class, 2);
//     System.out.println(person);
//     System.out.println(person.getAddress());
//     
//    
//	 Address address = session.find(Address.class, 4);
//     System.out.println(address);
//     System.out.println(address.getPerson());
//  
     

		
	}

}
