package com.gmail.Users.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.gmail.Users.Config.Report;

public class UserInteraction3 {
	private WebDriver driver;
	private WebDriverWait wait;
	ExtentTest test;

//	Base base;
	public UserInteraction3(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		this.test = test;
		PageFactory.initElements(driver, this);
	}

//	public void setup() {
//		driver = new ChromeDriver();
//		driver.get("https://demo.guru99.com/test/newtours/");
//	}
//	public WebDriver getdriver() {
//		
//		return driver;
//	}
	@FindBy(name = "userName")
	private WebElement unm;
	@FindBy(name = "password")
	private WebElement paswd;
	@FindBy(name = "submit")
	private WebElement submit;
	@FindBy(xpath="//h3[normalize-space()='Login Successfully']")
	private WebElement success;
	@FindBy(xpath="//span[normalize-space()='Enter your userName and password correct']")
	private WebElement unsuccess;
	
	public boolean getUsername(String u) {
		boolean actResult = true;
		try {
			wait.until(ExpectedConditions.visibilityOf(unm));
			Report.generateReport(driver, test, Status.PASS, "Username found");
			unm.sendKeys(u);
		} catch (TimeoutException te) {
			actResult = false;
			Report.generateReport(driver, test, Status.FAIL, "Username is not interacting...");
		}
		return actResult;
	}

	public boolean getPassword(String pwd) {
		boolean actResult = true;
		try {
			wait.until(ExpectedConditions.visibilityOf(paswd));
			Report.generateReport(driver, test, Status.PASS, "Password found");
			paswd.sendKeys(pwd);

		} catch (TimeoutException te) {
			actResult = false;
			Report.generateReport(driver, test, Status.FAIL, "Password is not interacting...");
		}
		return actResult;
	}

	public void getSubmitButton() {

		submit.click();
	}

	public boolean run(String expectedResult) {
		boolean actResult = true;
		WebElement success;
		if (expectedResult.equals("Login Successfully")) {
			success = driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']"));
		} else {
			success = driver
					.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"));
		}
		try {
			wait.until(ExpectedConditions.visibilityOf(success));
			if (success.getText().matches("Login Successfully")) {
				Report.generateReport(driver, test, Status.PASS, "Valid User");
			} else {
				actResult = false;
				Report.generateReport(driver, test, Status.FAIL, "Invalid User");
			}

		} catch (TimeoutException te) {
			actResult = false;
			Report.generateReport(driver, test, Status.FAIL, "password not interacting...");
		}
		return actResult;
	}
}
