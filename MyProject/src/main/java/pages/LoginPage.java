package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {
	WebDriver driver;
	WaitUtility wait = new WaitUtility();
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement username;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement password;
	
	@FindBy(xpath="//button[@class='btn btn-dark btn-block']")
	WebElement login;
	
	@FindBy(xpath="//p[text()='Dashboard']")
	WebElement dashboard;
	
	public LoginPage enterUsernameAndPassword(String usernamefield,String passwordfield) {
		username.sendKeys(usernamefield);
		password.sendKeys(passwordfield);
		return this;
	}
	
		
	public HomePage loginbutton()
	{
		wait.elementToBeClicked(driver, login);//wait until a click is done..it is applicable for individual elements
		login.click();
		return new HomePage(driver);
	}
	
	public boolean isHomePageDisplayed()
	{
		return dashboard.isDisplayed();
	}

}
