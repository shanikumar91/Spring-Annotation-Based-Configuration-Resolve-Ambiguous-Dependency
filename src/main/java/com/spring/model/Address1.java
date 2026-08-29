package com.spring.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value="address1")
//@Primary
public class Address1 implements IAddress {
	private String city = "Rishikesh";
	private String state = "UK";
	
	public Address1() {
		System.out.println("address1 default constructor");
	}
	public Address1(String city, String state) {
		this.city = city;
		this.state = state;
		System.out.println("address1 parameter constructor");
	}
	public void setCity(String city) {
		this.city = city;
		System.out.println("address1 set city");
	}
	public String getCity() {
		return city;
	}
	public void setState(String state) {
		this.state = state;
		System.out.println("address1 set state");
	}
	public String getState() {
		return state;
	}
	public String toString() {
		return "Address1 [ city = "+city+" , state ="+state+" ]";
	}
	
}
