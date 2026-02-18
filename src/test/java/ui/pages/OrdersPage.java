package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrdersPage {
  private final WebDriver driver;
  private final WebDriverWait wait;

  private final By orderId = By.cssSelector("[data-testid='order-id']");

  public OrdersPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
  }

  public String firstOrderId() {
  return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
      .until(d -> d.findElement(orderId))
      .getText().trim();
}

}
