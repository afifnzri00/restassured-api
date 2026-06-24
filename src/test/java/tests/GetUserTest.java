package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetUserTest extends BaseTest {

    @Test
    public void testGetSingleUser() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .get("/users/2")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        System.out.println("Get User Response: " + response.asPrettyString());
    }

    @Test
    public void testGetUserNotFound() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .get("/users/999")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 404);
        System.out.println("User not found response: " + response.asPrettyString());
    }

    @Test
    public void testGetUsersList() {
        Response response = given()
                .spec(requestSpec)
                .queryParam("page", 1)
                .when()
                .get("/users")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getList("data").size() > 0);
        System.out.println("Users list response: " + response.asPrettyString());
    }
}