package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class ApiTests {

    @Test
    public void testGetPet() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        String requestBody = """
        {
          "id": 123456,
          "category": {
            "id": 1,
            "name": "dog"
          },
          "name": "snoopie",
          "photoUrls": [
            "string"
          ],
          "tags": [
            {
              "id": 0,
              "name": "string"
            }
          ],
          "status": "pending"
        }
        """;

        // Send POST request
        RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/pet")
                .then()
                .statusCode(200);

        // Send GET request and get response
        RestAssured
                .given()
                .when()
                .get("/pet/123456")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("category.name", equalTo("dog"))
                .body("name", equalTo("snoopie"))
                .body("status", equalTo("pending"));
    }

    @Test
    public void testJsonPlaceHolder() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        RestAssured
                .given()
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(3))
                .body("name", hasItem("Ervin Howell"));
    }
}