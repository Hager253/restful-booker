package booking;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.notNullValue;

public class AuthCreateToken extends BaseTest {
    public static String token;

    @Test

    public void createToken() {
        // HashMap to set body data
        HashMap<String, String> body = new HashMap<>();
        body.put("username", "admin");
        body.put("password", "password123");

        Response response = RestAssured.given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/auth");
        response.then().log().all()
                // status code
                .statusCode(200);
        // response time
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);
        System.out.println(" response time is = " + responseTime);

        JsonPath path = response.jsonPath();
        token = path.getString("token");      //dynamic token
        assertThat(path.getString("token"), instanceOf(String.class)); //dataType
        assertThat(path.getString("token"), notNullValue());       // not empty token


    }


}
