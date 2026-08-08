 package com.hbn.learning;


 


import java.util.List;

import org.hibernate.Session;

import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.hbn.learning.entity.Person;



public class Main {

	

	public static void main(String[] args) {


         
		
		Person per = new Person("Jasvant","male",60000); 
    
		
       
      
      Session session =HibernateConfig.getSessionFactory().openSession();
      
      Transaction transaction = session.beginTransaction();
      
      
      
//      Query query = session.createQuery("from empp");
//      
//      List list = query.list();
//      System.out.print(list);
//      
             //  all get records
//        Query query = session.createQuery("from empp"); 
//        query.setFirstResult(1);
//       query.setMaxResults(3);
//        List list = query.list();
//        System.out.print(list);
      
      
              //update query 
//      MutationQuery query = session.createMutationQuery("update empp set name = :n, salary = :s where id = :i"); 
//     
//      query.setParameter("n","Vinod");
//      query.setParameter("s", 34290);
//      query.setParameter("i", 4);
//      query.executeUpdate();
//      transaction.commit();
//      Query query1 = session.createQuery("from empp",Person.class);
//      List list = query1.list();
//      System.out.print(list);
          
                   //Delete Query
//      MutationQuery query = session.createMutationQuery("delete empp  where id = :i"); 
//      
//      query.setParameter("i", 1);
//      query.executeUpdate();
//      transaction.commit();
//      Query query1 = session.createQuery("from empp",Person.class);
//      List list = query1.list();
//      System.out.print(list);
		
                  // select sum
//      Query query1 = session.createQuery(" SELECT SUM(salary)from empp");
//      System.out.print(query1.list());
                 
                 // selsct max name
//      Query query1 = session.createQuery(" SELECT max(name)from empp");
//      System.out.print(query1.list());
      
                      // max salary
      Query query1 = session.createQuery(" SELECT max(salary)from empp");
      System.out.print(query1.list());
	}

}
