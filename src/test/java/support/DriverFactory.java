package support;

import config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
  private DriverFactory() {}

  public static WebDriver newChrome() {
    WebDriverManager.chromedriver().setup();

    ChromeOptions options = new ChromeOptions();
    if (TestConfig.headless()) {
      options.addArguments("--headless=new");
    }
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--window-size=1365,768");

    return new ChromeDriver(options);
  }
}
