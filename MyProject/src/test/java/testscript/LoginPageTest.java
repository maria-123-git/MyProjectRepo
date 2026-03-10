package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtilities;

public class LoginPageTest extends Base{
	HomePage homepage;
	
  @Test(dataProvider = "credentials")
  public void verifyTheUsernameAndPasswordIsCorrect(String username,String password) {
	  LoginPage login = new LoginPage(driver);
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  boolean homepageisdisplayed = login.isHomePageDisplayed();
	  Assert.assertTrue(homepageisdisplayed,Constant.ERRORMESSAGEFORLOGIN);
  }
  
  @DataProvider(name="credentials")
  public Object testdata()
  {
	  Object data[][]= {{"admin","admin"},{"adamin","admin"},{"user","pass"},{"admin","pass"}};
	  return data;
  }
  
  @Test
  @Parameters({"username","password"})
  public void verifyTheUsernameIsIncorrectAndPasswordIsCorrect(String username,String password)
  {
	  LoginPage login = new LoginPage(driver);
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  boolean homepageisdisplayed = login.isHomePageDisplayed();
	  Assert.assertTrue(homepageisdisplayed,Constant.ERRORMESSAGEFORLOGIN);
  }
  
  @Test(groups = "smoke")
  public void verifyTheUsernameIsCorrectAndPasswordIsIncorrect() throws IOException
  {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(1, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(1, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  boolean homepageisdisplayed = login.isHomePageDisplayed();
	  Assert.assertTrue(homepageisdisplayed,Constant.ERRORMESSAGEFORLOGIN);
  }
  
  @Test(groups = "smoke")
  public void verifyTheUsernameIsInorrectAndPasswordIsIncorrect() throws IOException
  {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(3, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(3, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  boolean homepageisdisplayed = login.isHomePageDisplayed();
	  Assert.assertTrue(homepageisdisplayed,Constant.ERRORMESSAGEFORLOGIN);
  }
}
