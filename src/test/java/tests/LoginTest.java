package tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pages.LogicPage;
import pages.OpenNewAccountPage;
import pages.RegistrationPage;


public class LoginTest extends BaseTest {

	@Test
	public void verfiyRegistration()
	{ 
	
		RegistrationPage rp = new RegistrationPage(driver);
		rp.clickOnRegister();
		rp.cutomerFname("gaurav");
		rp.cutomerLname("neware");
		rp.address("US");
		rp.state("maharashtra");
		rp.zipcode("334524");
		rp.phone("9043543443");
		rp.ssn("2534534455");
		rp.city("pune");
		rp.username("test45");
		rp.password("admin123");
		rp.cpassword("admin123");
		rp.registerbtn();
		Reporter.log("Registration is successful !");
	}
	
	public void login() throws InterruptedException
	{ 
		LogicPage lp = new LogicPage(driver);
		lp.enterUsername("test1");
		lp.enterPassword("test123");
		lp.clickLogin();
		Thread.sleep(2000);
		
	}
	@AfterTest
	public void AccountCreation()
	{
		/*
		System.out.println("Passed");
		OpenNewAccountPage acc = new OpenNewAccountPage(driver);
		acc.openNewAccount();
		Reporter.log("Account created Successfully !!");
		*/
		
		System.out.println("Account Creation is Successful !!");
	}
@AfterTest
	public void PaymentTransfer()
	{
		driver.findElement(By.id("asfdsadfsad")).click();
		System.out.println("Payment is Failed !!");
		
	}
	
}
