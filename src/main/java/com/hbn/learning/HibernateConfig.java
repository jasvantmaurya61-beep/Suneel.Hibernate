package com.hbn.learning;


import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;



public class HibernateConfig {

	
	

	public static SessionFactory getSessionFactory()
	{
		Properties properties = new Properties();
		
		properties.put(Environment.DIALECT,"org.hibernate.dialect.MySQLDialect");
		properties.put(Environment.JAKARTA_JDBC_URL,"jdbc:mysql://localhost:3306/java11" );
		properties.put(Environment.JAKARTA_JDBC_USER, "root");
		properties.put(Environment.JAKARTA_JDBC_PASSWORD, "Root@123");
		properties.put(Environment.HBM2DDL_AUTO, "create");
		properties.put(Environment.SHOW_SQL, "true");
		properties.put(Environment.FORMAT_SQL, "true");
		
		
		 
//	ye line hibernet.cfg.xml ki ha	
//		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build(); 
		
		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().applySettings(properties).build();
		
	   Metadata mata = new MetadataSources(ssr).addAnnotatedClasses(com.hbn.learning.entity.Person.class,com.hbn.learning.entity.Address.class).getMetadataBuilder().build();
			   
	   
	   
	     return mata.buildSessionFactory();
	    		
	}
}
