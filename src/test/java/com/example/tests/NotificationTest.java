package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.NotificationPage;
import com.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test(groups = {"notification"})
public class NotificationTest extends BaseTest {

  private NotificationPage notificationPage;
  private final String notificationUrl =
      ConfigReader.get("baseUrl") + "notification_message_rendered";

  @BeforeMethod(alwaysRun = true)
  public void setUpLoginPage() {
    driver.get(notificationUrl);
    notificationPage = new NotificationPage(driver);
  }

  @Test
  public void verifyActionAlert() {
    notificationPage.clickAnchor();
    Assert.assertTrue(notificationPage.isActionSuccessfulAlertDisplayed());
    Assert.assertTrue(
        notificationPage.getSuccessfulAlertText().contains("Action successful")
            || notificationPage
                .getSuccessfulAlertText()
                .contains("Action unsuccesful, please try again"),
        "Alert text is incorrect!");
  }
}
