package api.tests;

import api.client.OrdersClient;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import stubs.WireMockServerExtension;
import support.TestDataFactory;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(WireMockServerExtension.class)
@Tag("api")
@Epic("Orders")
@Feature("API")
@Owner("Andressa")
@Severity(SeverityLevel.CRITICAL)
public class OrdersApiTest {

  private final OrdersClient client = new OrdersClient();

  @Test
  @Story("Create and read order")
  @Description("Documentação viva do endpoint: cria pedido (POST /orders) e valida consulta (GET /orders/{id}).")
  void shouldCreateAndGetOrder() {

    String payload = TestDataFactory.newOrderPayload();

    String orderId = Allure.step("POST /orders - criar pedido", () ->
        client.createOrder(payload)
    );

    var response = Allure.step("GET /orders/{id} - consultar pedido", () ->
        client.getOrder(orderId)
    );

    assertEquals(orderId, response.path("id"));
    assertEquals("CREATED", response.path("status"));
  }
}
