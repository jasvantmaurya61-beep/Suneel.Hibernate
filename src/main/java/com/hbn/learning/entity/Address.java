package com.hbn.learning.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;



@Entity
public class Address { 
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
	private String city,state;
	private int pinCode;
	
	
	@ManyToMany(mappedBy = "address" )
	private List<Person> person = new ArrayList<>();
	
	
    public Address () {
		
	}
	

	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	


	public Address( String city, String state, int pinCode) {
		super();
	
		this.city = city;
		this.state = state;
		this.pinCode = pinCode;
	}





	public List<Person> getPerson() {
		return person;
	}





	public void setPerson(List<Person> person) {
		this.person = person;
	}





	public String getCity() {
		return city;
	}





	public void setCity(String city) {
		this.city = city;
	}




	public String getState() {
		return state;
	}





	public void setState(String state) {
		this.state = state;
	}





	public int getPinCode() {
		return pinCode;
	}





	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}





	@Override
	public String toString() {
		return "Address [city=" + city + ", state=" + state + ", pinCode=" + pinCode + "]";
	}





	
		
	}







