package booking;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import models.PojoCreate;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class BookingCreate extends BaseTest {
    public static int bookingId;

    @Test
    public void createBooking() {

        PojoCreate body = new PojoCreate("Hager", "Ahmed", 150, true, "2025-11-10", "2025-11-15", "Breakfast");

        Headers headers = new Headers(
                new Header("Content-Type", "application/json"),
                new Header("Accept", "application/json"));


        Response response = RestAssured.given()
                .headers(headers)
                .body(body)
                .when()
                .post("/booking");
        response.then().log().all()
                // ststus code
                .statusCode(200);
        // response time
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);
        System.out.println(" response time is = " + responseTime);

        JsonPath path = response.jsonPath();
        bookingId = path.getInt("bookingid");     // dynamic id
        System.out.println(" booking id = " + bookingId);
        //validate values
        assertThat(path.getString("booking.firstname"), equalTo("Hager"));
        assertThat(path.getString("booking.lastname"), equalTo("Ahmed"));
        assertThat(path.getString("booking.bookingdates.checkin"), notNullValue());

        assertThat(path.getString("booking.bookingdates.checkout"), notNullValue());
        assertThat(path.getInt("bookingid"), notNullValue());
//validate DataTypes
        assertThat(path.getInt("bookingid"), instanceOf(Integer.class));
        assertThat(path.getString("booking.additionalneeds"), instanceOf(String.class));


    }


}

