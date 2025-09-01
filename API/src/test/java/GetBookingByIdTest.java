import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

public class GetBookingByIdTest {

    @Test
    public void getBookingByIdTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        Response response = RestAssured.given().pathParam("id", "67")
                .when().get("/booking/{id}");

        response.then().assertThat().statusCode(200);
        response.then().log().body();

        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("firstname"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("lastname"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("totalprice"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("depositpaid"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("bookingdates"));
        response.then().assertThat().body("bookingdates", org.hamcrest.Matchers.hasKey("checkin"));
        response.then().assertThat().body("bookingdates", org.hamcrest.Matchers.hasKey("checkout"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("additionalneeds"));
    }

    @Test
    public void getBookingByIdDynamicTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        Response allBookingsResponse = RestAssured.when().get("/booking");
        allBookingsResponse.then().assertThat().statusCode(200);

        int validBookingId = allBookingsResponse.jsonPath().getInt("[0].bookingid");

        Response response = RestAssured.given().pathParam("id", validBookingId)
                .when().get("/booking/{id}");

        response.then().assertThat().statusCode(200);
        response.then().log().body();

        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("firstname"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("lastname"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("totalprice"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("depositpaid"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("bookingdates"));
        response.then().assertThat().body("bookingdates", org.hamcrest.Matchers.hasKey("checkin"));
        response.then().assertThat().body("bookingdates", org.hamcrest.Matchers.hasKey("checkout"));
        response.then().assertThat().body("$", org.hamcrest.Matchers.hasKey("additionalneeds"));
    }

    @Test
    public void getBookingByIdNotFoundTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Response response = RestAssured.given().pathParam("id", "99999")
                .when().get("/booking/{id}");

        response.then().assertThat().statusCode(404);

        response.then().log().body();
        response.then().assertThat().body(equalTo("Not Found"));
    }

    @Test
    public void getBookingByInvalidIdFormatTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Response response = RestAssured.given().pathParam("id", "a-c")
                .when().get("/booking/{id}");

        response.then().assertThat().statusCode(404);

        response.then().log().body();
        response.then().assertThat().body(equalTo("Not Found"));
    }

}
