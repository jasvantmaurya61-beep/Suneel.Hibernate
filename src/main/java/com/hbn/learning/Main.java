 package com.hbn.learning;


 


import org.hibernate.Session;

import org.hibernate.Transaction;
import com.hbn.learning.entity.Person;



public class Main {

	

	public static void main(String[] args) {


         
		
		Person per = new Person("Jasvant","male",60000); 
 //       Person per2 = new Person("Jasvant","male",60340,"HCL");
//		Person per3 = new Person("Amit","male",64500,"HCL");
//		Person per4 = new Person("Purn","male",67800,"HCL");
		
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
//       session.persist(per1);
       session.persist(per);
//       session.persist(per3);
//          session.persist(per);
     
         transaction.commit();
      
//      Person person = session.find(Person.class,35);
//      System.out.print(person);
//      
//      
//      session.load(per1, 35);
//      System.out.print(per1);
		
	}

}
