package com.sahil.banking.api;

import com.sahil.banking.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

public class TransactionApiClient {

    static {
        RestAssured.baseURI = ConfigReader.get("base.api.url");
    }

    public Response getTransactionUsers() {
        return given()
                .when()
                .get("/users/2")
                .then()
                .extract()
                .response();
    }

    public Response createTransaction(Map<String, Object> payload) {
        return given()
                .contentType("application/json")
                .body(payload)
                .when()
                .post("/users")
                .then()
                .extract()
                .response();
    }
}
