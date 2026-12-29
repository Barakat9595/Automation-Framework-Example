package API.ReqResTest;

import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.*;

public class ReqResAPITest {

    String RegistrationBody = getReuestBodyFilePath("RegisterClientBody.json");
    String SubmitOrderBody = getReuestBodyFilePath("SubmitOrderBody.json");
    String token = getToken("register-client.json");


//    @Test
//    public void testAPICall()
//    {
//
//        given().
//                header("x-api-key", "reqres-free-v1")
//
//            .when()
//                .get("https://reqres.in/api/users/2")
//            .then()
//                .assertThat()
//                    .statusCode(200)
//                    .body("data.first_name", equalTo("Janet"));
//
//    }
//
//
//    // another format for the previous test using Response class
//    @Test
//    public void testAPICallWithResponse()
//    {
//        Response response =
//            given().
//                header("x-api-key", "reqres-free-v1")
//            .when()
//                .get("https://reqres.in/api/users/2");
//
//
//        System.out.println("Status Code: " + response.statusCode());
//        System.out.println("Response Body: " + response.body().asString());
//        response.
//                then().
//                assertThat().
//                statusCode(200).
//                body("data.first_name", equalTo("Janet"));
//
//    }

    @Test
    public void testRegisterClient() throws IOException {
        File body = new File(RegistrationBody);

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(body)
                        .when()
                        .post("https://simple-books-api.click/api-clients/");

        saveResponse(response, "register-client");
        response.then()
                .assertThat()
                .statusCode(201)
                .body("$", hasKey("accessToken"));
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body().asString());
        Allure.step("Status Code: " + response.statusCode());
        Allure.step("Response Body: " + response.body().asString());
    }

    @Test(
            dependsOnMethods = {"testRegisterClient"}
    )
    public void submitOrder() throws IOException {
        File body = new File(SubmitOrderBody);
        System.out.println("Submitting order with toke: " + token);

        Response response =
                given()
                        .header("Authorization", "Bearer " + token)
                        .contentType(ContentType.JSON)
                        .body(body)
                        .when()
                        .post("https://simple-books-api.click/orders");
        saveResponse(response, "submit-order");
        response.then()
                .assertThat()
                .statusCode(200)
                .body("$", hasKey("bookId"));
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body().asString());

    }






    //==========================Helper Methods==========================
    public String getReuestBodyFilePath(String jsonFileName) {
        String jsonFilePath = System.getProperty("user.dir") + "/src/test/resources/RequestBodies/" + jsonFileName;
        return jsonFilePath;
    }

    private void saveResponse(Response response, String requestName) throws IOException {
        File file = new File("target/responses/" + requestName + ".json");

        // creates the file and folders if missing, otherwise overwrites
        FileUtils.writeStringToFile(file, response.asPrettyString(), StandardCharsets.UTF_8);
    }

    public String getToken(String jsonFileName) {
        String jsonFilePath = System.getProperty("user.dir") + "/src/target/responses/" + jsonFileName;
        return jsonFilePath;
    }

}
