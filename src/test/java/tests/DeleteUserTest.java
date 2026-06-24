package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest extends BaseTest {

    @Test
    public void testDeleteUser() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .delete("/users/2")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 204);
        System.out.println("Delete successful - Status: " + response.getStatusCode());
    }
}