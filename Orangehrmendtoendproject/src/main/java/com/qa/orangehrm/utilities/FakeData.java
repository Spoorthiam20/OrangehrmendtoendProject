package com.qa.orangehrm.utilities;

import com.github.javafaker.Faker;

public class FakeData {
	static Faker fake = new Faker();
	
	public static String getfn() {
		return fake.name().firstName();
		
	}
	public static String getMn() {
		return fake.name().nameWithMiddle();
		
	}
	public static String getln() {
		return fake.name().lastName();
		
	}
	
	public static String getEmail() {
		return fake.internet().emailAddress();
		
	}
	public static String getPass() {
		return fake.internet().password();
		
	}
	public static String confpas(String password) {
		return password;
		
	}
	

}
