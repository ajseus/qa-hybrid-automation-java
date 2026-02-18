package hybrid.tests;

import api.client.OrdersClient;
import config.TestConfig;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import stubs.WireMockServerExtension;
import support.AllureAttachments;
import support.DriverFactory;
import support.TestDataFactory;
import ui.pages.OrdersPage;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(WireMockServerExtension.class)
@Tag("hybrid")
@Epic("Orders")
@Feature("Hybrid E2E")
public class OrdersHybridTest {

  private final OrdersClient api = new OrdersClient();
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
  @Story("Create order via API and validate in UI")
  void shouldCreateOrderAndSeeItInUi() {
    String orderId = api.createOrder(TestDataFactory.newOrderPayload());
    Allure.step("Created order via API: " + orderId);

    driver.get(TestConfig.uiBaseUrl());
    OrdersPage page = new OrdersPage(driver);

    String uiId = page.firstOrderId();
    AllureAttachments.attachText("api-order-id", orderId);
    AllureAttachments.attachText("ui-order-id", uiId);

    if (!orderId.equals(uiId)) {
      AllureAttachments.attachScreenshot(driver, "mismatch-screenshot");
    }

    assertEquals(orderId, uiId, "UI should show the created order id");
  }
}
