package pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constants.Constant;
import utilities.FileUploadUtility;
import utilities.WaitUtility;

public class ManageCategoryPage {
	WebDriver driver;
	FileUploadUtility file = new FileUploadUtility();
	WaitUtility wait = new WaitUtility();
	
	public ManageCategoryPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")
	WebElement newbutton;
	
	@FindBy(xpath="//input[@id='category']")
	WebElement category;
	
	@FindBy(id="134-selectable")
	WebElement discount;
	
	@FindBy(id="main_img")
	WebElement choosefile;
	
	@FindBy(xpath="(//input[@value='no'])[1]")
	WebElement topmenu_no;
	
	@FindBy(xpath="//button[@class='btn btn-danger']")
	WebElement save;
	
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")
	WebElement search;
	
	@FindBy(xpath="//input[@class='form-control']")
    WebElement searchcategory;
	
	@FindBy(xpath="//button[@class='btn btn-danger btn-fix']")
	WebElement searchwithvalues;
	
	@FindBy(xpath="(//table[@class='table table-bordered table-hover table-sm']/tbody/tr/td[1])[1]")
	List<WebElement> tablefirstcolumn;
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	WebElement alert;
	
	public ManageCategoryPage newButton()
	{
		newbutton.click();
		return this;
	}
	
	public ManageCategoryPage categoryBox(String field)
	{
		category.sendKeys(field);
		return this;
	}
	
	public ManageCategoryPage discountButton()
	{
		discount.click();
		return this;
	}
	
	public ManageCategoryPage chooseFileButton()
	{
		file.sendKeysForFileUpload(choosefile, Constant.TESTIMAGE);
		//choosefile.sendKeys(Constant.TESTIMAGE);
		return this;
	}
	
	public ManageCategoryPage topMenuNoButton()
	{
		wait.visibilityOfElement(driver, topmenu_no);
		topmenu_no.click();
		return this;
	}
	
	public ManageCategoryPage saveButton()
	{
		save.click();
		return this;
	}
	
	public ManageCategoryPage scrollDownAction()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("window.scrollBy(0,5000)","");
		return this;
	}
	
	public ManageCategoryPage scrollDownActionToTopMenuButton()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("arguments[0].scrollIntoView(true);",topmenu_no);
		wait.elementToBeClicked(driver, topmenu_no);
		return this;
	}
	
	public ManageCategoryPage searchButton()
	{
		search.click();
		return this;
	}
	
	public ManageCategoryPage categorySearchfield(String categoryname)
	{
		searchcategory.sendKeys(categoryname);
		return this;
	}
	
	public ManageCategoryPage searchwithvaluesButton()
	{
		searchwithvalues.click();
		return this;
	}
	
	public String checkTheGivenNameInFirstColumn(String categoryname)
	{
		for(WebElement read:tablefirstcolumn)
		{
			String data = read.getText();
			if(data.equals(categoryname))
			{
				return data;
			}
		}
		return null;
	}
	
	public ManageCategoryPage scrollDownActionToTable()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("arguments[0].scrollIntoView(true);",tablefirstcolumn.getFirst());
		return this;
	}
	
	
	public boolean isAlertDisplayed()
	{
		return alert.isDisplayed();
	}
}
