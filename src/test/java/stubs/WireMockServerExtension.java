package stubs;

import config.TestConfig;
import org.junit.jupiter.api.extension.*;
import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class WireMockServerExtension implements BeforeAllCallback, AfterAllCallback {

  private static WireMockServer server;

  @Override
  public void beforeAll(ExtensionContext context) {
    if (server == null) {
      server = new WireMockServer(
        options()
          .port(8089)
          .usingFilesUnderDirectory("src/test/resources/wiremock")
      );
      server.start();
      System.setProperty("api.baseUrl", TestConfig.apiBaseUrl());
    }
  }

  @Override
  public void afterAll(ExtensionContext context) {
    if (server != null) {
      server.stop();
      server = null;
    }
  }
}
