package API.ReqResTest;

import GUISearchTests.Pages.ConfigManager;
import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.apache.commons.io.FileUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.*;

public class ReqResAPITest {

    String RegistrationBody = getReuestBodyFilePath("RegisterClientBody.json");
    String SubmitOrderBody = getReuestBodyFilePath("SubmitOrderBody.json");
    String UpdateOrderBody = getReuestBodyFilePath("UpdateOrderBody.json");
    ConfigManager configManager;

    @BeforeClass
    public void setUp() throws IOException {
        configManager = new ConfigManager();
    }


    @Test
    public void testRegisterClient() throws IOException {
        File body = new File(RegistrationBody);

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(body)
                        .when()
                        .post(configManager.getRegisterClientURL());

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
        String token = getToken();
        System.out.println("Submitting order with token: " + token);

        Response response =
                given()
                        .header("Authorization", "Bearer " + token)
                        .contentType(ContentType.JSON)
                        .body(body)
                        .when()
                        .post(configManager.getSubmitOrderURL());
        saveResponse(response, "submit-order");
        response.then()
                .assertThat()
                .statusCode(201)
                .body("$", hasKey("created"));
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body().asString());

    }

    @Test(dependsOnMethods = {"submitOrder"})
    public void updateOrder() throws IOException {
        File body = new File(UpdateOrderBody);
        String orderId = getOrderId();

        Response response =
                given()
                        .header("Authorization", "Bearer " + getToken())
                        .contentType(ContentType.JSON)
                        .pathParam("orderId", orderId)
                        .body(body)
                        .when()
                        .patch(configManager.getUpdateOrderURL());

        saveResponse(response, "update-order");
        response.then()
                .assertThat()
                .statusCode(204)
                .body("orderId", equalTo(orderId))
                .body("customerName", equalTo("new USER"));
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body().asString());
    }

    @Test(dependsOnMethods = {"updateOrder"})
    public void deleteOrder() throws IOException {
        String orderId = getOrderId();

        Response response =
                given()
                        .header("Authorization", "Bearer " + getToken())
                        .pathParam("orderId", orderId)
                        .when()
                        .delete(configManager.getDeleteOrderURL());

        saveResponse(response, "delete-order");
        response.then()
                .assertThat()
                .statusCode(204);
        System.out.println("Status Code: " + response.statusCode());
        Allure.step("Status Code: " + response.statusCode());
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

    public String getToken() {
        String token = JsonPath.from(new File("target/responses/register-client.json"))
                .getString("accessToken");
        return token;
    }

    public String getOrderId() {
        return JsonPath.from(new File("target/responses/submit-order.json"))
                .getString("bookId");
    }

}
