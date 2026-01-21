package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class OpenNewAccountPage {
	
	private WebDriver driver;
	private By openNewaccountlink = By.xpath("//a[normalize-space()='Open New Account']");
	private By clickOpenAccountbtn = By.xpath("//input[@value='Open New Account']");
	private By accountype = By.xpath("//select[@id='type']");
	private By minDeposit = By.xpath("//select[@id='fromAccountId']");
	
	public OpenNewAccountPage(WebDriver driver)
	{
		this.driver=driver;
		
	}

	public void openNewAccount()
	{
		driver.findElement(openNewaccountlink).click();
		WebElement dropdown = driver.findElement(accountype);
		Select select = new Select(dropdown);
		select.selectByIndex(1);
	
		WebElement dropdown1 = driver.findElement(minDeposit);
		Select select1 = new Select(dropdown1);
		select1.selectByIndex(2);
		driver.findElement(clickOpenAccountbtn).click();
	}
}
