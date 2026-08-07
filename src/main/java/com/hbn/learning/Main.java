 package com.hbn.learning;


 


import org.hibernate.Session;

import org.hibernate.Transaction;
import com.hbn.learning.entity.Person;



public class Main {

	

	public static void main(String[] args) {
//
//         Person per = new Person( 2,"Susheel","Male", 60000);
         
         
         
 //        first method
         
//       Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
//        
//       SessionFactory sessionfactory =   cfg.buildSessionFactory();
//       Session session = sessionfactory.openSession();
//       
//       Transaction transaction = session.beginTransaction();
//       
//       session.persist(per);
//       
//      
//	   transaction.commit();
		
//		
         
         
         //SECOND METHOD
         
//		Session session = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory().openSession();
//		session.persist(per);
//		session.beginTransaction().commit();
//		
//		//System.out.println(per);
         
         
         
         //THIRD METHOD COMLEXCITY KAM KARNE KE LIYE
         
		
		Person per1 = new Person("Susheel","male",60000); 
		
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
       session.persist(per1);
     
	   transaction.commit();
      
//       Person person = session.find(Person.class, 3);
      
      //System.out.println(per1);
//		
	}

}
