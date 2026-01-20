package com.framework.api;

import com.framework.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

/**
 * API Client using RestAssured
 * Provides fluent interface for API testing
 */
public class ApiClient {
    private RequestSpecification requestSpec;
    private final ConfigReader config;

    public ApiClient() {
        this.config = ConfigReader.getInstance();
        RestAssured.baseURI = config.getProperty("api.base.url");
        this.requestSpec = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public ApiClient withHeader(String key, String value) {
        requestSpec = requestSpec.header(key, value);
        return this;
    }

    public ApiClient withHeaders(Map<String, String> headers) {
        requestSpec = requestSpec.headers(headers);
        return this;
    }

    public ApiClient withQueryParam(String key, String value) {
        requestSpec = requestSpec.queryParam(key, value);
        return this;
    }

    public ApiClient withBody(Object body) {
        requestSpec = requestSpec.body(body);
        return this;
    }

    public Response get(String endpoint) {
        return requestSpec.when().get(endpoint).then().extract().response();
    }

    public Response post(String endpoint) {
        return requestSpec.when().post(endpoint).then().extract().response();
    }

    public Response put(String endpoint) {
        return requestSpec.when().put(endpoint).then().extract().response();
    }

    public Response delete(String endpoint) {
        return requestSpec.when().delete(endpoint).then().extract().response();
    }

    public Response patch(String endpoint) {
        return requestSpec.when().patch(endpoint).then().extract().response();
    }
}
