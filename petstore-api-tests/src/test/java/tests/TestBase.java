package tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;

public class TestBase {
    
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
        RestAssured.basePath = "";
        RestAssured.requestSpecification = RestAssured.given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON);
    }
}
