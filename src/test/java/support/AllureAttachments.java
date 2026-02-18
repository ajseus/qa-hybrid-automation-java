package support;

import io.qameta.allure.Allure;
import org.openqa.selenium.*;

import java.nio.charset.StandardCharsets;

public final class AllureAttachments {
  private AllureAttachments() {}

  public static void attachScreenshot(WebDriver driver, String name) {
    try {
      byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
      Allure.getLifecycle().addAttachment(name, "image/png", "png", bytes);
    } catch (Exception ignored) {}
  }

  public static void attachText(String name, String content) {
    Allure.getLifecycle().addAttachment(
      name, "text/plain", "txt", content.getBytes(StandardCharsets.UTF_8)
    );
  }
}
