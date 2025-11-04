package com.api.googleMapsApi.httpMethods;

import com.api.googleMapsApi.files.SpecBuilder;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class UpdatePlaceApi {

    public static String updatePlace(String placeId, String address){
        String updatePlaceResponse = given().spec(SpecBuilder.requestSpecification())
                .body("{\n" +
                        "\"place_id\":\"" + placeId + "\",\n" +
                        "\"address\":\""+address+"\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}")
                .when().put("maps/api/place/update/json")
                .then().assertThat().statusCode(200)
                .body("msg",equalTo("Address successfully updated"))
                .extract().response().asString();
        return  updatePlaceResponse;
    }
}
