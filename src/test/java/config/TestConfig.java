package config;

import java.nio.file.Paths;

public final class TestConfig {
  private TestConfig() {}

  public static String apiBaseUrl() {
    return System.getProperty("api.baseUrl", "http://localhost:8089");
  }

  public static String uiBaseUrl() {
    var p = Paths.get("src/test/resources/web/orders.html")
        .toAbsolutePath()
        .normalize();
    return p.toUri().toString(); // file:///C:/...
  }

  public static boolean headless() {
    return Boolean.parseBoolean(System.getProperty("headless", "true"));
  }
}
