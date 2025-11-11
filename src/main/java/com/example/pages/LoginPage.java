package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

  private final By usernameField = By.id("username");
  private final By passwordField = By.id("password");
  private final By loginButton = By.cssSelector("button.radius");
  private final By loginSuccessAlert = By.cssSelector("div.flash.success");
  private final By loginErrorAlert = By.cssSelector("div.flash.error");

  public LoginPage(WebDriver driver) {
    super(driver);
  }

  public void enterUsername(String username) {
    type(usernameField, username);
  }

  public String getUsernameValue() {
    return getAttribute(usernameField, "value");
  }

  public void enterPassword(String password) {
    type(passwordField, password);
  }

  public void clickLogin() {
    click(loginButton);
  }

  public boolean isLoginSuccessAlertDisplayed() {
    return isElementDisplayed(loginSuccessAlert);
  }

  public boolean isLoginErrorAlertDisplayed() {
    return isElementDisplayed(loginErrorAlert);
  }
}
