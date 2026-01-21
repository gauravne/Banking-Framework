package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import baseTest.BaseTest;

public class RegistrationPage extends BaseTest{
	
	private WebDriver driver;
	private By RegisterURL = By.xpath("//*[@id=\"loginPanel\"]/p[2]/a");
	private By customerFN = By.id("customer.firstName");
	private By customerLN = By.id("customer.lastName");
	private By addresstxtbox = By.id("customer.address.street");
	private By citytxtbox = By.id("customer.address.city");
	private By statetxtbox = By.id("customer.address.state");
	private By zipcodetxtbox = By.id("customer.address.zipCode");
	private By phonetxtbox = By.id("customer.phoneNumber");
	private By ssntxtbox = By.id("customer.ssn");
	private By usertxtbox = By.id("customer.username");
	private By passtxtbox = By.id("customer.password");
	private By cpasstxtbox = By.id("repeatedPassword");
	private By registerclick = By.xpath("//input[@value='Register']");
	
	public RegistrationPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	public void clickOnRegister()
	{
		driver.findElement(RegisterURL).click();
	}
	
	public void cutomerFname(String cfname)
	{
		driver.findElement(customerFN).sendKeys(cfname);
	}
	public void cutomerLname(String cLname)
	{
		driver.findElement(customerLN).sendKeys(cLname);
	}
	public void address(String adds)
	{
		driver.findElement(addresstxtbox).sendKeys(adds);
	}
	public void city(String city)
	{
		driver.findElement(citytxtbox).sendKeys(city);
	}
	public void state(String stateM)
	{
		driver.findElement(statetxtbox).sendKeys(stateM);
	}
	public void zipcode(String zipc)
	{
		driver.findElement(zipcodetxtbox).sendKeys(zipc);
	}
	public void phone(String ph)
	{
		driver.findElement(phonetxtbox).sendKeys(ph);
	}
	public void ssn(String sn)
	{
		driver.findElement(ssntxtbox).sendKeys(sn);
	}
	public void username(String un)
	{
		driver.findElement(usertxtbox).sendKeys(un);
	}
	public void password(String ps)
	{
		driver.findElement(passtxtbox).sendKeys(ps);;
		
	}
	public void cpassword(String cps)
	{
		driver.findElement(cpasstxtbox).sendKeys(cps);
	}

	public void registerbtn()
	{
		driver.findElement(registerclick).click();
	}
	

}
