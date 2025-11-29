package booking;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

import static org.hamcrest.Matchers.equalTo;

public class DeleteBooking extends BaseTest {

    @Test(dependsOnMethods = {"booking.BookingCreate.createBooking", "booking.AuthCreateToken.createToken"})


    public void deleteBooking() {

        Headers headers = new Headers(
                new Header("Content-Type", "application/json"),
                new Header("Accept", "application/json"),
                new Header("Cookie", "token=" + AuthCreateToken.token));
        Response response = RestAssured.given()
                .headers(headers)
                .when()
                .delete("/booking/" + BookingCreate.bookingId);

        response.then().log().all()
                .statusCode(201)                   //status code
                .body(equalTo("Created"));
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);   //response time
        System.out.println(" response time is = " + responseTime);


    }
}
