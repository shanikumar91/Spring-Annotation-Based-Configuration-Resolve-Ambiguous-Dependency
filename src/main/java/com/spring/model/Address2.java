package com.spring.model;

import org.springframework.stereotype.Component;

@Component(value="address2")
public class Address2 implements IAddress{
		private String city = "Shimla";
		private String state = "HC";
		
		public Address2() {
			System.out.println("Address2 default constructor");
		}
		public Address2(String city, String state) {
			this.city = city;
			this.state = state;
			System.out.println("Address2 parameter constructor");
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
			System.out.println(" address2 set city");
		}
		public String getState() {
			return state;
		}
		public void setState(String state) {
			this.state = state;
			System.out.println("address2 set state");
		}
		@Override
		public String toString() {
			return "Address2 [city=" + city + ", state=" + state + "]";
		}
		
		
}
