package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateUserTest extends BaseTest {

    @Test
    public void testUpdateUserPut() {
        String body = """
                {
                    "name": "Afif Updated",
                    "job": "Senior QA Engineer"
                }
                """;

        Response response = given()
                .spec(requestSpec)
                .body(body)
                .when()
                .put("/users/2")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("name"), "Afif Updated");
        System.out.println("PUT Update Response: " + response.asPrettyString());
    }

    @Test
    public void testUpdateUserPatch() {
        String body = """
                {
                    "job": "Automation Tester"
                }
                """;

        Response response = given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch("/users/2")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("job"), "Automation Tester");
        System.out.println("PATCH Update Response: " + response.asPrettyString());
    }
}
