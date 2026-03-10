package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.UserAdminPage;
import utilities.ExcelUtilities;
import utilities.FakerUtility;

public class UserAdminPageTest extends Base{
	HomePage homepage;
	UserAdminPage adminpage;
	FakerUtility faker = new FakerUtility();
	
  @Test(description = "Verify a new user successfully added to admin page")
  public void verifyNewUsersGotAdded() throws IOException{
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(1, 0, "AdminUserPageTest");
	  String password = ExcelUtilities.getStringData(1, 1, "AdminUserPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  adminpage = homepage.moreInfoButtonAdmin();
	  String newusername = faker.getFakeFirstName();
	  String newuserpassword = faker.getPassword();
	  adminpage.newButton().enterUsernameAndPasswordForNewUser(newusername, newuserpassword).userTypeDropdownForNew().saveButton();
	  adminpage.searchButton().enterUsername(newusername).searchWithValues().scrollDownActionToTable();
	  boolean isGivenUsernameIsPresent = adminpage.isTableWithGivenUsernameIsDisplayed(newusername);
	  if(isGivenUsernameIsPresent == true)
	  {
		  boolean IsAlertForUsernameAlreadyExist = adminpage.alertDanger();
		  Assert.assertTrue(IsAlertForUsernameAlreadyExist, Constant.ERRORMESSAGEFORALERT);
	  }
	  else
	  {
	  boolean IsAlertDisplayed = adminpage.alert();
	  Assert.assertTrue(IsAlertDisplayed, Constant.ERRORMESSAGEFORALERT);
	  }
  }
  
  @Test(description = "Verify the given username as admin is available in admin list")
  public void verifyTheGivenUsernameAsAdminIsAvaiableInUserAdminList() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(1, 0, "AdminUserPageTest");
	  String password = ExcelUtilities.getStringData(1, 1, "AdminUserPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  adminpage = homepage.moreInfoButtonAdmin();
	  adminpage.searchButton().enterUsername("Maria").userTypeDropDownForSearch("Admin").searchWithValues().scrollDownActionToTable();
	  String expected = "Maria";
	  String actual = adminpage.checkTheGivenNameInFirstColumn("Maria");
	  Assert.assertEquals(actual, expected, Constant.ERRORMESSAGEFORSEARCH);
  }
  
  @Test(description = "Verify the given username as staff is not available in admin list")
  public void verifyTheGivenUsernameAsStaffIsNotAvaiableInUserAdminList() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(1, 0, "AdminUserPageTest");
	  String password = ExcelUtilities.getStringData(1, 1, "AdminUserPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  adminpage = homepage.moreInfoButtonAdmin();
	  adminpage.searchButton().enterUsername("Maria").userTypeDropDownForSearch("Staff").searchWithValues().scrollDownActionToTable();
	  String expected = ".........RESULT NOT FOUND.......";
	  String actual = adminpage.checkTheGivenNameInFirstColumn(".........RESULT NOT FOUND.......");
	  Assert.assertEquals(actual, expected, Constant.ERRORMESSAGEFORSEARCH);
  }
  
  @Test(description = "Verify the given username if present as staff is able to delete from user admin list",retryAnalyzer = retry.Retry.class)
  public void verifyTheGivenUsernameIfPresentAsStaffIsAbleToDeleteFromUserAdminList() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(1, 0, "AdminUserPageTest");
	  String password = ExcelUtilities.getStringData(1, 1, "AdminUserPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  adminpage = homepage.moreInfoButtonAdmin();
	  String usernametobesearched = faker.getFakeFirstName();
	  adminpage.searchButton().enterUsername(usernametobesearched).searchWithValues().scrollDownActionToTable();
	  boolean isGivenUsernameIsDisplayed = adminpage.isTableWithGivenUsernameIsDisplayed(usernametobesearched);
	  if(isGivenUsernameIsDisplayed==(true))
	  {
		  adminpage.scrollDownActionToDeleteButton().deleteButton();
		  driver.switchTo().alert().accept();
		  boolean IsAlertDisplayed = adminpage.alert();
		  Assert.assertTrue(IsAlertDisplayed, Constant.ERRORMESSAGEFORALERT);
	  }
	  else
	  {
		  String expected = ".........RESULT NOT FOUND.......";
		  String actual = adminpage.checkTheGivenNameInFirstColumn(".........RESULT NOT FOUND.......");
		  Assert.assertEquals(actual, expected, Constant.ERRORMESSAGEFORSEARCH);
	  }
  }
  
}
