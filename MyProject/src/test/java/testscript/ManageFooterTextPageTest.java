package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageFooterTextPage;
import utilities.ExcelUtilities;
import utilities.FakerUtility;

public class ManageFooterTextPageTest extends Base{
	HomePage homepage;
	ManageFooterTextPage footerpage;
	FakerUtility faker = new FakerUtility();
	
  @Test(description = "Verify the new email got updated in available footer text")
  public void verifyTheNewEmailIsUpdatedInAvaiableFooterText() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(2, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(2, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  footerpage = homepage.moreInfoButtonFooter();
	  String email = faker.getMailId();
	  footerpage.editButton().entermail(email).updateButton();
	  boolean isalertdisplayed = footerpage.isAlertDisplayed();
	  Assert.assertTrue(isalertdisplayed, Constant.ERRORMESSAGEFORALERT);  
  }
  
  @Test(description = "Verify the new phone number got updated in available footer text")
  public void verifyTheNewPhoneNumberIsUpdatedInAvaiableFooterText() throws IOException {
	  LoginPage login = new LoginPage(driver);
	  String username = ExcelUtilities.getStringData(2, 0, "LoginPageTest");
	  String password = ExcelUtilities.getStringData(2, 1, "LoginPageTest");
	  login.enterUsernameAndPassword(username, password);
	  homepage = login.loginbutton();
	  footerpage = homepage.moreInfoButtonFooter();
	  String phoneno = faker.getFakePhoneNumber();
	  footerpage.editSecondButton().enterphoneno(phoneno).updateButton();
	  boolean isalertdisplayed = footerpage.isAlertDisplayed();
	  Assert.assertTrue(isalertdisplayed, Constant.ERRORMESSAGEFORALERT);  
  }
}
