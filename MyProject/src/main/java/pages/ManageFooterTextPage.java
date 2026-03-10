package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageFooterTextPage {
	WebDriver driver;
	
	public ManageFooterTextPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="(//i[@class='fas fa-edit'])[1]")
	WebElement firstedit;
	
	@FindBy(xpath="(//i[@class='fas fa-edit'])[2]")
	WebElement secondedit;
	
	@FindBy(xpath="//input[@id='email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='phone']")
	WebElement phoneno;
	
	@FindBy(xpath="//button[@class='btn btn-block-sm btn-info']")
	WebElement update;
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	WebElement alert;
	
	public ManageFooterTextPage editButton()
	{
		firstedit.click();
		return this;
	}
	
	public ManageFooterTextPage editSecondButton()
	{
		secondedit.click();
		return this;
	}
	
	public ManageFooterTextPage entermail(String mail)
	{
		email.clear();
		email.sendKeys(mail);
		return this;
	}
	
	public ManageFooterTextPage enterphoneno(String number)
	{
		phoneno.clear();
		phoneno.sendKeys(number);
		return this;
	}
	
	public ManageFooterTextPage updateButton()
	{
		update.click();
		return this;
	}
	
	public boolean isAlertDisplayed()
	{
		return alert.isDisplayed();
	}

}
