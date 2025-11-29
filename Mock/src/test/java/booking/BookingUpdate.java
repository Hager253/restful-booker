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

public class BookingUpdate extends BaseTest {

    @Test(dependsOnMethods = {"booking.BookingCreate.createBooking", "booking.AuthCreateToken.createToken"})

    public void updateBooking() {

        //create object from pojo class
        PojoCreate body = new PojoCreate("Hager", "Ali", 130, false, "2025-10-10", "2025-10-15", "Dinner");

        Headers headers = new Headers(
                new Header("Content-Type", "application/json"),
                new Header("Accept", "application/json"),
                new Header("Cookie", "token=" + AuthCreateToken.token));


        Response response = RestAssured.given()
                .headers(headers)
                .body(body)
                .when()
                .put("/booking/" + BookingCreate.bookingId);


        response.then().log().all()
                .statusCode(200);     //status code
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);   //response time
        System.out.println(" response time is = " + responseTime);

        JsonPath path = response.jsonPath();
        // validate values
        assertThat(path.getString("firstname"), equalTo("Hager"));
        assertThat(path.getString("lastname"), equalTo("Ali"));
        assertThat(path.getInt("totalprice"), equalTo(130));
        assertThat(path.getBoolean("depositpaid"), equalTo(false));
        assertThat(path.getString("bookingdates.checkin"), notNullValue());

        assertThat(path.getString("bookingdates.checkout"), notNullValue());
//validate DataTypes
        assertThat(path.getInt("totalprice"), instanceOf(Integer.class));
        assertThat(path.getString("additionalneeds"), instanceOf(String.class));


    }
}
