package com.hbn.learning.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Transient;



@NamedQuery(
		name = "Person.findPersonById",
		query = "FROM emppp E WHERE E.id>:id"
		)

@NamedQuery(
		name = "Person.findByGender",
		query = " SELECT e FROM emppp e WHERE e.gender = : gender"
		)





@Entity(name = "emppp")
public class Person { 
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name,gender;
	private int salary;
	
	public Person () {
		
	}
	
	
	public Person( String name, String gender, int salary ) {
		
		//.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
		
	}


	public int getId() {
		return id;
	}


	public void setId(int id) { 	
		this.id = id;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	public String getGender() {
		return gender;	
		}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}


	//@Override
	public String toString() {
	 return "Person [id=" + id + ", name=" + name + ", gender=" + gender + ", salary=" + salary + "]";
	
	}



	
	}

//package com.hbn.learning.entity;
//
//
//
//
//
//import jakarta.persistence.Entity;
//
//import jakarta.persistence.Id;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//
//
//
//
//@Data
//@Entity(name = "empp")
//@AllArgsConstructor
//
//
//public class Person { 
//	
//	@Id
//	
//	
//	
//	private int id;
//	private String name,gender;
//	private int salary;
//	
//	
//	
//	
//	
//	
//	
//	
//	
//
//}
//
//
