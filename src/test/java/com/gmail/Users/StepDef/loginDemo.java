package com.gmail.Users.StepDef;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class loginDemo {
	
	@And("I entered username and password")
	public void i_entered_username_and_password() {
	    System.out.println("correct credentials...");
	}
	
	
	@But("I entered correct username")
	public void  i_entered_a_correct_username() {
		System.out.println("correct uname Entered");
	}
	
	@But("Invalid pwd")
	public void  Invalid_pwd() {
		System.out.println("Wrong pwd Entered");
	}
	
	



}
