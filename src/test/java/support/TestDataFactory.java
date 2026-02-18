package support;

import org.json.JSONObject;

public final class TestDataFactory {
  private TestDataFactory() {}

  public static String newOrderPayload() {
    return new JSONObject()
      .put("customerName", "Cleide QA")
      .put("item", "Camiseta")
      .put("qty", 1)
      .put("price", 199.90)
      .toString();
  }
}
