package com.gmail.Users.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

public class UserInteraction {
	private WebDriver driver;
	private ExtentTest test;
	public UserInteraction(WebDriver driver,ExtentTest test) {
		this.test=test;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//a[normalize-space()='REGISTER']")private WebElement reglink;
	@FindBy(name="firstName")private WebElement firstNm;
	@FindBy(name="lastName") private WebElement lastNm;
	@FindBy(name="phone")private WebElement phn;
	@FindBy(xpath="//input[@id='userName']")private WebElement mail;
	@FindBy(xpath="//input[@id='email']")private WebElement uname;
	@FindBy(xpath="//input[@name='password']")private WebElement password;
	@FindBy(xpath="//input[@name='confirmPassword']")private WebElement confirmpassword;
	@FindBy(xpath="//input[@name='submit']")private WebElement submit;
	
	public void RegistrationLink() {
		reglink.click();
	}
	
	public void enterFirstname(String fname) {
		firstNm.sendKeys(fname);	
	}
	
	public void enterLastname(String lname) {
		lastNm.sendKeys(lname);	
	}
	
	public void enterPhone(String phne) {
		phn.sendKeys(phne);	
	}
	
	public void enterEmail(String emil) {
		mail.sendKeys(emil);	
	}
	
	public void enterUsername(String user) {
		uname.sendKeys(user);	
	}
	
	public void enterPassword(String pass) {
		password.sendKeys(pass);	
	}
	
	public void enterConfirmPass(String cpass) {
		confirmpassword.sendKeys(cpass);	
	}
	
	public void clickSubmit() {
		submit.click();
	}
}
