package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NotificationPage extends BasePage {

  private final By clickHereAnchor = By.cssSelector("a[href='/notification_message']");
  private final By actionSuccessfulAlert = By.cssSelector("div.flash.notice");

  public NotificationPage(WebDriver driver) {
    super(driver);
  }

  public void clickAnchor() {
    click(clickHereAnchor);
  }

  public boolean isActionSuccessfulAlertDisplayed() {
    return isElementDisplayed(actionSuccessfulAlert);
  }

  public String getSuccessfulAlertText() {
    return getText(actionSuccessfulAlert);
  }
}
