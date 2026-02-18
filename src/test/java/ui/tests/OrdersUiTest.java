package ui.tests;

import config.TestConfig;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import support.AllureAttachments;
import support.DriverFactory;
import ui.pages.OrdersPage;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
@Epic("Orders")
@Feature("UI")
public class OrdersUiTest {

  private WebDriver driver;

  @BeforeEach
  void setup() {
    driver = DriverFactory.newChrome();
  }

  @AfterEach
  void teardown() {
    if (driver != null) driver.quit();
  }

  @Test
  @Story("Orders screen shows an order id")
  void shouldShowOrderIdOnScreen() {
    driver.get(TestConfig.uiBaseUrl());
    OrdersPage page = new OrdersPage(driver);

    String id = page.firstOrderId();
    AllureAttachments.attachText("order-id", id);
    assertTrue(id.startsWith("ORD-"));
  }
}
