package com.cmr.Registration;



import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
class RegistrationApplicationTests {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;
    }

    @Test
    void testRegisterUser() {

        String jsonBody = "{ \"name\": \"vkk User\", \"email\": \"Devopstest@gmail.com\", \"fname\": \"Anjaneyulu\" }";

        given()
            .contentType(ContentType.JSON)
            .body(jsonBody)
        .when()
            .post("/api/registration")
        .then()
            .statusCode(200)
            .body("id", notNullValue());
    }
}
