import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class PostCreatebookingTest {

    @Test
    public void createBookingWithValidDataTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // body del request
        String requestBody = """
            {
                "firstname" : "Jim",
                "lastname" : "Brown",
                "totalprice" : 111,
                "depositpaid" : true,
                "bookingdates" : {
                    "checkin" : "2018-01-01",
                    "checkout" : "2019-01-01"
                },
                "additionalneeds" : "Breakfast"
            }""";

        // POST para crear booking
        Response postResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post("/booking");

        postResponse.then().assertThat().statusCode(200);
        postResponse.then().log().body();

        int bookingId = postResponse.jsonPath().getInt("bookingid");

        // Validacion
        postResponse.then().assertThat()
                .body("booking.firstname", equalTo("Jim"))
                .body("booking.lastname", equalTo("Brown"))
                .body("booking.totalprice", equalTo(111))
                .body("booking.depositpaid", equalTo(true))
                .body("booking.bookingdates.checkin", equalTo("2018-01-01"))
                .body("booking.bookingdates.checkout", equalTo("2019-01-01"))
                .body("booking.additionalneeds", equalTo("Breakfast"));


        Response getResponse = RestAssured.given()
                .pathParam("id", bookingId)
                .when().get("/booking/{id}");

        getResponse.then().assertThat().statusCode(200);
        getResponse.then().log().body();

        getResponse.then().assertThat()
                .body("firstname", equalTo("Jim"))
                .body("lastname", equalTo("Brown"))
                .body("totalprice", equalTo(111))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2018-01-01"))
                .body("bookingdates.checkout", equalTo("2019-01-01"))
                .body("additionalneeds", equalTo("Breakfast"));
    }

}
