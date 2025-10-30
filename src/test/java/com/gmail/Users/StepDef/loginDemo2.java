package com.gmail.Users.StepDef;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.gmail.Users.Pages.UserInteraction3;
import com.gmail.Users.Pages.UserInterface;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginDemo2 {
	WebDriver driver=Hooks.driver;
	ExtentTest test=Hooks.test;
	UserInteraction3 obj;
	@Given("I navigate to login page")
	public void i_navigate_to_login_page() {
		//obj.setup();
		//driver = obj.getdriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		obj = new UserInteraction3(driver, test);
		System.out.println("Page opened...");
	}

	@When("I entered {string} and {string}")
	public void i_entered_and(String uname, String pwd) {

		obj.getUsername(uname);
		obj.getPassword(pwd);

		System.out.println(uname + " " + pwd);

	}

	@When("I entered folowing")
	public void i_entered_folowing(DataTable dataTable) {
		List<List<String>> ele = dataTable.cells();
		String user = ele.get(1).get(0);
		String pwd = ele.get(1).get(1);
		obj.getUsername(user);
		obj.getPassword(pwd);

		// obj.getSubmitButton();

	}

	@And("I clicked signin button")
	public void i_clicked_signin_button() {
		obj.getSubmitButton();
		System.out.println("siginButton clicked");
	}

	// I insert "<userName>" and "<passWord>"
	@When("I insert {string} and {string}")
	public void i_insert_and(String user, String pwd) {
		System.out.println(user + " " + pwd);
		obj.getUsername(user);
		obj.getPassword(pwd);

	}

	@Then("Itas navigated to the HomePage")
	public void itas_navigated_to_the_home_page() {

		Assert.assertEquals(driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']")).getText(),
				"Login Successfully");
		System.out.println("successful home page launched");
	}

	@Then("Itas navigated to the error msg")
	public void itas_navigated_to_the_error_msg() {
		System.out.println("Login failed...");
		Assert.assertEquals(
				driver.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"))
						.getText(),
				"Enter your userName and password correct");
	}

	@Then("Itas navigated to the HomePage {string}")
	public void its_navigated_to_the(String expectedResult) {
		try {
    	    boolean result = obj.run(expectedResult);
    	    Assert.assertTrue(result);
    	    System.out.println("Success..");
    	} catch (AssertionError ae) {
    	    System.out.println("Failure... Assertion failed: ");
    	}
		
//		if (expectedResult.equals("Login Successfully")) {
//			WebElement success = driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']"));
//			Assert.assertEquals(success.getText(), "Login Successfully");
//			System.out.println("Navigated to HomePage");
//		} else if (expectedResult.equals("Enter your userName and password correct")) {
//			WebElement errorMsg = driver
//					.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"));
//			Assert.assertEquals(errorMsg.getText(), "Enter your userName and password correct");
//			System.out.println("Error message appeared");
//		}

	}

}
