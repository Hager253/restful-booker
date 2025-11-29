package booking;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class BookingGet extends BaseTest {
    @Test(dependsOnMethods = "booking.BookingCreate.createBooking")

    public void getBooking() {

        int id = BookingCreate.bookingId;
        Response response = RestAssured.given()
                .contentType("application/json")
                .when()
                .get("/booking/" + id);
        response.then().log().all()
                .statusCode(200);     //status code
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);   //response time

        System.out.println(" response time is = " + responseTime);
        JsonPath path = response.jsonPath();
        assertThat(path.getString("firstname"), equalTo("Hager"));
        assertThat(path.getString("lastname"), equalTo("Ahmed"));
        assertThat(path.getString("additionalneeds"), instanceOf(String.class));
        assertThat(path.getString("bookingdates.checkin"), notNullValue());
        assertThat(path.getString("bookingdates.checkout"), notNullValue());


    }


}
