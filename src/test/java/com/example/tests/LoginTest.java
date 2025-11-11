package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.LoginPage;
import com.example.providers.LoginDataProvider;
import com.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test(groups = {"login"})
public class LoginTest extends BaseTest {

  private LoginPage loginPage;
  private final String loginUrl = ConfigReader.get("baseUrl") + "login";

  @BeforeMethod(alwaysRun = true)
  public void setUpLoginPage() {
    driver.get(loginUrl);
    loginPage = new LoginPage(driver);
  }

  @Test
  public void verifyLoginPageTitle() throws InterruptedException {
    Thread.sleep(1000);
    Assert.assertEquals(loginPage.getPageTitle(), "The Internet");
  }

  @Test
  public void verifyLoginSuccess() {
    loginPage.enterUsername(ConfigReader.get("username"));
    Assert.assertEquals(
        loginPage.getUsernameValue(), "tomsmith", "Username input value is incorrect!");

    loginPage.enterPassword(ConfigReader.get("password"));
    loginPage.clickLogin();

    Assert.assertTrue(loginPage.isLoginSuccessAlertDisplayed());
  }

  @Test(dataProvider = "loginFromJson", dataProviderClass = LoginDataProvider.class)
  public void verifyLoginError(String username, String password) {
    loginPage.enterUsername(username);
    loginPage.enterPassword(password);
    loginPage.clickLogin();

    Assert.assertTrue(loginPage.isLoginErrorAlertDisplayed());
  }
}
