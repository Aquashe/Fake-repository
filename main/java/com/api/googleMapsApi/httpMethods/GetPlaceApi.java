package com.api.googleMapsApi.httpMethods;

import com.api.googleMapsApi.files.SpecBuilder;

import static io.restassured.RestAssured.given;

public class GetPlaceApi {

    public static String getPlace(String placeId){
        String getPlaceResponse = given()
                .spec(SpecBuilder.requestSpecification())
                .queryParam("place_id",placeId)
                .when().get("maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .extract().response().asString();
        return  getPlaceResponse;
    }
}
