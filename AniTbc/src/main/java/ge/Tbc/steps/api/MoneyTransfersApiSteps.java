package ge.Tbc.steps.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ge.Tbc.data.Constants;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.MoneyTrasferSegment;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class MoneyTransfersApiSteps {
    private final ObjectMapper mapper = new ObjectMapper();
    private Response cachedResponse;

    public Response getSystem() {
        if (cachedResponse == null) {
            RestAssured.baseURI = Constants.API_URL;
            cachedResponse = given()
                    .queryParam("locale", "ka-GE")
                    .header("Accept", "application/json")
                    .when()
                    .get("/api/v1/moneyTransfer/systems");
        }
        return cachedResponse;
    }

    public MoneyTrasferSegment[] deserializeResponse() throws JsonProcessingException {
        return mapper.readValue(getSystem().asString(), MoneyTrasferSegment[].class);
    }

    public MoneyTransfersApiSteps checkStatusCode() {
        getSystem()
                .then()
                .statusCode(200);
        return this;
    }

    public MoneyTransfersApiSteps assertResponseFields() {
        getSystem()
                .then()
                .body("[0].imageUrl", notNullValue())
                .body("[0].currencies", notNullValue())
                .body("[0].mtSystem", notNullValue())
                .body("[0].name", notNullValue());
        return this;
    }

    public void clearCache() {
        this.cachedResponse = null;
    }
}
