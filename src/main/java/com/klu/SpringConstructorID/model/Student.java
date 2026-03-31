package com.klu.SpringConstructorID.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component 
public class Student {
	private int id;
	private String Name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	
	
	
	private Address address;
	@Autowired 
	public Student(Address address) {
		super();
		this.address = address;
	
	}
   public void display() {
	   System.out.println(id+" "+Name+" "+address.getCity());
   }
	

}
