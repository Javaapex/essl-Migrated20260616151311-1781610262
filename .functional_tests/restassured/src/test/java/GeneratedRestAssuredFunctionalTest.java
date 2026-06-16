import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;

class GeneratedRestAssuredFunctionalTest {
    private static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "http://localhost:59029");

    @Test
    void GET__api_attendance_fetch_returns_success_AttendanceController() {
        // Tests: AttendanceController → GET /api/attendance/fetch
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/attendance/fetch")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void GET__api_attendance__returns_success_AttendanceController() {
        // Tests: AttendanceController → GET /api/attendance/
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/attendance/")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void POST__api_attendance_sendemail_returns_success_AttendanceController() {
        // Tests: AttendanceController → POST /api/attendance/send-email
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/api/attendance/send-email")
        .then()
            .statusCode(200);
    }

    @Test
    void GET__api_attendance_history_returns_success_AttendanceController() {
        // Tests: AttendanceController → GET /api/attendance/history
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/attendance/history")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void GET__api_attendance_sendemailhtml_returns_success_AttendanceController() {
        // Tests: AttendanceController → GET /api/attendance/send-email-html
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/attendance/send-email-html")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void GET__api_attendance_sendweeklyemailhtml_returns_success_AttendanceController() {
        // Tests: AttendanceController → GET /api/attendance/send-weekly-email-html
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/attendance/send-weekly-email-html")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void GET__api_attendance_weeklypreview_returns_success_AttendanceController() {
        // Tests: AttendanceController → GET /api/attendance/weekly-preview
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/attendance/weekly-preview")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void Spring_Boot_actuator_health_endpoint_responds() {
        // Tests: SpringBootActuator → GET /actuator/health
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/actuator/health")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }
}
