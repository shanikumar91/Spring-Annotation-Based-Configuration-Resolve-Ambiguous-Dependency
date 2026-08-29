package com.spring.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value="prototype")
public  class Employee  {
	private int id = 101;
	private String name = "Guest";
	private String gender = "Male";
	private IAddress address;
	
	public Employee() {
		System.out.println("Employee default constructor");
	}
	public Employee(int id, String name, String gender, IAddress address) {
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.address = address;
		System.out.println("Employee parameter constructor");
	}
	public void setId(int id) {
		this.id = id;
		System.out.println("set id");
	}
	public int getId() {
		return id;
	}
	public void setName(String name) {
		this.name = name;
		System.out.println("set name");
	}
	public String getName() {
		return name;
	}
	public void setGender(String gender) {
		this.gender = gender;
		System.out.println("set gender");
	}
	public String getGender() {
		return gender;
	}
	@Autowired
	@Qualifier(value="address2")
	public void setAddress(IAddress address) {
		this.address = address;
		System.out.println("set address");
	}
	public IAddress getAddress() {
		return address;
	}
	
	@Override
	public String toString() {
		return "Employee [ id = "+id+" , name = "+name+" , gender = "+gender+" , address = "+address+" ]";
	}
}
