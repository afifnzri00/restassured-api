package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserTest extends BaseTest {

    @Test
    public void testCreateUser() {
        String body = """
                {
                    "name": "Afif",
                    "job": "QA Engineer"
                }
                """;

        Response response = given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("/users")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getString("name"), "Afif");
        Assert.assertEquals(response.jsonPath().getString("job"), "QA Engineer");
        Assert.assertNotNull(response.jsonPath().getString("id"));
        System.out.println("Create User Response: " + response.asPrettyString());
    }
}