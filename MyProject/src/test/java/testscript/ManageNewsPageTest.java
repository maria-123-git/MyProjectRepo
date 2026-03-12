package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtilities;
import utilities.FakerUtility;

public class ManageNewsPageTest extends Base{
	HomePage homepage;
	ManageNewsPage newspage;
	FakerUtility faker = new FakerUtility();
	
  @Test(description = "Verify a new newsmessage got added")
  public void verifyANewsMessageGotAdded() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(2, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(2, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  newspage = homepage.moreInfoButtonNews();
	  String newsfield = faker.getFakeSentence();
	  newspage.newButton().enterNews(newsfield).saveButton();
	  boolean isalertdisplayed = newspage.isAlertDisplayed();
	  Assert.assertTrue(isalertdisplayed, Constant.ERRORMESSAGEFORALERT);
  }
  
  @Test(description = "Verify the given news is available in news list")
  public void verifyTheGivenNewsIsAvaiableInNewsList() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(2, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(2, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  newspage = homepage.moreInfoButtonNews();
	  String newsfield = "Breaking";
	  newspage.searchButton().searchText(newsfield).searchWithValuesButton().scrollDownActionToTable();
	  String expected = "Breaking";
	  String actual = newspage.checkTheGivenNewsPresentInTable("Breaking");
	  Assert.assertEquals(actual, expected, Constant.ERRORMESSAGEFORSEARCH);
  }
}
