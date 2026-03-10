package pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class ManageNewsPage {
	WebDriver driver;
	WaitUtility wait = new WaitUtility();

	public ManageNewsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger']")
	WebElement newbutton;

	@FindBy(xpath = "//textarea[@id='news']")
	WebElement news;

	@FindBy(xpath = "//button[@class='btn btn-danger']")
	WebElement save;

	@FindBy(xpath = "//a[@class='btn btn-rounded btn-primary']")
	WebElement search;

	@FindBy(xpath = "//input[@class='form-control']")
	WebElement searchtext;

	@FindBy(xpath = "//button[@class='btn btn-danger btn-fix']")
	WebElement searchwithvalues;

	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']/tbody/tr/td[1]")
	List<WebElement> tablefirstcolumn;

	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	WebElement alert;

	public ManageNewsPage newButton() {
		newbutton.click();
		return this;
	}

	public ManageNewsPage enterNews(String messagefield) {
		news.sendKeys(messagefield);
		return this;
	}

	public ManageNewsPage saveButton() {
		save.click();
		return this;
	}

	public ManageNewsPage searchButton() {
		search.click();
		return this;
	}

	public ManageNewsPage searchText(String newsfield) {
		searchtext.sendKeys(newsfield);
		return this;
	}

	public ManageNewsPage searchWithValuesButton() {
		searchwithvalues.click();
		return this;
	}

	public String checkTheGivenNewsPresentInTable(String newsfield) {
		for (WebElement read : tablefirstcolumn) {
			String data = read.getText();
			if (data.equals(newsfield)) {
				return data;
			}
		}
		return null;
	}
	
	public ManageNewsPage scrollDownActionToTable()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("arguments[0].scrollIntoView(true);",tablefirstcolumn.getFirst());
		return this;
	}

	public boolean isAlertDisplayed() {
		return alert.isDisplayed();
	}

}
