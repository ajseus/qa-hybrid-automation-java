package api.client;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OrdersClient extends ApiBase {

  public String createOrder(String payloadJson) {
    return spec()
      .contentType(ContentType.JSON)
      .body(payloadJson)
    .when()
      .post("/orders")
    .then()
      .statusCode(201)
      .extract().path("id");
  }

  public Response getOrder(String orderId) {
    return spec()
    .when()
      .get("/orders/" + orderId)
    .then()
      .statusCode(200)
      .extract().response();
  }
}
