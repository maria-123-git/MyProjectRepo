package testscript;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageCategoryPage;
import utilities.ExcelUtilities;
import utilities.FakerUtility;

public class ManageCategoryPageTest extends Base{
	HomePage homepage;
	ManageCategoryPage managecategorypage;
	FakerUtility faker = new FakerUtility();
	
  @Test(description = "Verify a new category got added")
  public void verifyANewCategoryGotAdded() throws IOException, AWTException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(2, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(2, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  homepage.scrollDownActionToMoreInfoCategoryButton();
	  managecategorypage = homepage.moreInfoButtonCategory();
	  String categoryname = faker.getFakeFirstName();
	  managecategorypage.newButton().categoryBox(categoryname).discountButton()
	  .chooseFileButton().scrollDownAction().scrollDownActionToTopMenuButton().topMenuNoButton().saveButton();
	  boolean IsAlertDisplayed = managecategorypage.isAlertDisplayed();
	  Assert.assertTrue(IsAlertDisplayed, Constant.ERRORMESSAGEFORALERT);
  }
  
  @Test(description = "Verify the given category is available in category list")
  public void verifyTheGivenCategoryIsAvaiableInCategoryList() throws IOException, AWTException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(2, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(2, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  homepage.scrollDownActionToMoreInfoCategoryButton();
	  managecategorypage = homepage.moreInfoButtonCategory();
	  String categoryname = "Rose";
	  managecategorypage.searchButton().categorySearchfield(categoryname).searchwithvaluesButton().scrollDownActionToTable();
      String expected = "Rose";
      String actual = managecategorypage.checkTheGivenNameInFirstColumn("Rose");
      Assert.assertEquals(actual, expected, Constant.ERRORMESSAGEFORSEARCH);
  }
}
