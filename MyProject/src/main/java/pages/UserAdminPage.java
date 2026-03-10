package pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;
import utilities.WaitUtility;

public class UserAdminPage {
	WebDriver driver;
	PageUtility utility = new PageUtility();
	WaitUtility wait = new WaitUtility();
	
	public UserAdminPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")
	WebElement newbutton;
	
	@FindBy(id="username")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(xpath="//select[@id='user_type']")
	WebElement usertype;
	
	@FindBy(xpath="(//button[@class='btn btn-block-sm btn-danger'])[2]")
	WebElement save;
	
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")
	WebElement search;
	
	@FindBy(xpath="//input[@id='un']")
	WebElement username_search;
	
	@FindBy(xpath="//select[@id='ut']")
	WebElement usertype_search;
	
	@FindBy(xpath="(//button[@class='btn btn-block-sm btn-danger'])[1]")
	WebElement searchwithvalues;
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr/td[1]")
	List<WebElement> tablefirstcolumn;
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	WebElement alert;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	WebElement alert_danger;
	
	@FindBy(xpath="//i[@class='fas fa-trash-alt']")
	WebElement delete;
	
	public UserAdminPage newButton()
	{
		newbutton.click();
		return this;
	}
	
	public UserAdminPage enterUsernameAndPasswordForNewUser(String usernamefield,String passwordfield)
	
	{
		username.sendKeys(usernamefield);
		password.sendKeys(passwordfield);
		return this;
	}
	
	public UserAdminPage userTypeDropdownForNew()
	{
		utility.selectByIndex(usertype, 2);
		return this;
	}
	
	public UserAdminPage saveButton()
	{
		save.click();
		return this;
	}
	
	public UserAdminPage searchButton()
	{
		wait.elementToBeClicked(driver, search);
		search.click();
		return this;
	}
	
	public UserAdminPage enterUsername(String name)
	{
		username_search.sendKeys(name);
		return this;
	}
	
	public UserAdminPage userTypeDropDownForSearch(String usertype)
	{
		if(usertype == "Admin")
		{
		   utility.selectByIndex(usertype_search, 2);
		}
		else if(usertype == "Select")
		{
			utility.selectByIndex(usertype_search, 0);
		}
		else
		{
			utility.selectByIndex(usertype_search, 1);
		}
		return this;
	}
	
	public UserAdminPage searchWithValues()
	{
		searchwithvalues.click();
		return this;
	}
	
	public String checkTheGivenNameInFirstColumn(String name)
	{
		for(WebElement read:tablefirstcolumn)
		{
			String data = read.getText();
			if(data.equals(name))
			{
				return data;
			}
		}
		return null;
	}
	
	public UserAdminPage deleteButton()
	{
		wait.visibilityOfElement(driver, delete);
		delete.click();
		return this;
	}
	
	public boolean isTableWithGivenUsernameIsDisplayed(String name)
	{
		for(WebElement read:tablefirstcolumn)
		{
			String data = read.getText();
			if(data.equals(name))
			{
				return true;
			}
		}
		return false;
	}
	
	public UserAdminPage scrollDownActionToTable()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("arguments[0].scrollIntoView(true);",tablefirstcolumn.getFirst());
		return this;
	}
	
	public UserAdminPage scrollDownActionToDeleteButton()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("arguments[0].scrollIntoView(true);",delete);
		wait.elementToBeClicked(driver, delete);
		return this;
	}
	
	public boolean alert()
	{
		return alert.isDisplayed();
	}
	
	public boolean alertDanger()
	{
		return alert_danger.isDisplayed();
	}
	
}
