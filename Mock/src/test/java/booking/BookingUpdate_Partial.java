package booking;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class BookingUpdate_Partial extends BaseTest {

    @Test(dependsOnMethods = {"booking.BookingCreate.createBooking", "booking.AuthCreateToken.createToken"})

    public void partialUpdate() {
        // using HashMap to set body data
        HashMap<String, String> body = new HashMap<>();
        body.put("firstname", "James");
        body.put("lastname", "Brown");


        Headers headers = new Headers(
                new Header("Content-Type", "application/json"),
                new Header("Accept", "application/json"),
                new Header("Cookie", "token=" + AuthCreateToken.token));

        Response response = RestAssured.given()
                .headers(headers)
                .body(body)
                .when()
                .patch("/booking/" + BookingCreate.bookingId);

        response.then().log().all()
                .statusCode(200);     //status code
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);   //response time
        System.out.println(" response time is = " + responseTime);

        JsonPath path = response.jsonPath();
        assertThat(path.getString("firstname"), equalTo("James"));
        assertThat(path.getString("lastname"), equalTo("Brown"));
        assertThat(path.getString("additionalneeds"), instanceOf(String.class));
        assertThat(path.getString("bookingdates.checkin"), notNullValue());
        assertThat(path.getString("bookingdates.checkout"), notNullValue());


    }
}
