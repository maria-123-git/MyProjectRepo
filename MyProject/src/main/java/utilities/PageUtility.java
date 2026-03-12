package utilities;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import pages.ManageCategoryPage;

public class PageUtility {
	WebDriver driver;
	
	public void selectByIndex(WebElement element,int index)
	{
		Select select = new Select(element);
		select.selectByIndex(index);
	}
	
	public void selectByVisibleText(WebElement element,String text)
	{
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}
	
	public void dragAndDropByAction(WebElement dragelement,WebElement dropelement)
	{
		Actions action = new Actions(driver);
		action.dragAndDrop(dragelement, dropelement);
	}
	
	public void doubleClickByAction(WebElement element)
	{
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}
	
	public void moveToElementByAction(WebElement element)
	{
		Actions action = new Actions(driver);
		action.moveToElement(element).click();
	}
	
	public void selectByValue(WebElement element,String value)
	{
		Select select = new Select(element);
		select.selectByValue(value);
	}
	
	public void scrollDownActionToTable(List<WebElement> element)
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("arguments[0].scrollIntoView(true);",element.getFirst());
	}
	
	public void scrollDownAction()
	{
		JavascriptExecutor script = (JavascriptExecutor) driver;
		script.executeScript("window.scrollBy(0,5000)","");
	}

}
