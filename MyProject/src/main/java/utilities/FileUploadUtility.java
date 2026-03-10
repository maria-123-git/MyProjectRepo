package utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;

public class FileUploadUtility {
	
	public void sendKeysForFileUpload(WebElement element,String path)
	{
		element.sendKeys(path);
	}
	
	public void robotClassForFileUpload(WebElement element,String path) throws AWTException
	{
		element.click();
		StringSelection selection = new StringSelection(path);//To provide the path
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);
		Robot robot=new Robot();// used when keyboard actions are performed
		robot.delay(2000);//to wait for 2000 milliseconds
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

}
