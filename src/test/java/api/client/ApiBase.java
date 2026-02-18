package api.client;

import config.TestConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class ApiBase {

  protected RequestSpecification spec() {
    return given()
      .baseUri(TestConfig.apiBaseUrl())
      .filter(new AllureRestAssured()); // <-- isso anexa request/response no Allure
  }
}
