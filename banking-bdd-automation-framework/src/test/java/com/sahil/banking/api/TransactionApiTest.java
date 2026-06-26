package com.sahil.banking.api;

import com.sahil.banking.utils.ConfigReader;
import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.Matchers.*;

public class TransactionApiTest {

    private final TransactionApiClient api = new TransactionApiClient();
    private final long sla = Long.parseLong(ConfigReader.get("api.sla.ms"));

    @Test(description = "Transaction API responds within 500ms SLA")
    public void shouldFetchUserWithinSla() {
        api.getTransactionUsers()
                .then()
                .statusCode(200)
                .body("data.id", equalTo(2))
                .body("data.email", notNullValue())
                .time(lessThan(sla));
    }

    @Test(description = "Create transaction record via API")
    public void shouldCreateTransaction() {
        api.createTransaction(Map.of(
                        "name", "Fund Transfer",
                        "job", "Transaction Service"
                ))
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .time(lessThan(sla));
    }
}
