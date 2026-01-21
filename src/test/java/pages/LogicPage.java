package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LogicPage{

	private WebDriver driver;
	private By usernametext = By.name("username");
	private By passwordtext = By.name("password");
	private By loginbtn = By.xpath("//input[@value='Log In']");
	
	public LogicPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void enterUsername(String user)
	
	{
		driver.findElement(usernametext).sendKeys(user);
		
	}
	
	public void enterPassword(String pass)
	{
		driver.findElement(passwordtext).sendKeys(pass);
	}
	
	public void clickLogin()
	{
		
		driver.findElement(loginbtn).click();
	}
	
}
