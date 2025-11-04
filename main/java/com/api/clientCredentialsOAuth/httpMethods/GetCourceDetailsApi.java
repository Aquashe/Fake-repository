package com.api.clientCredentialsOAuth.httpMethods;

import com.api.clientCredentialsOAuth.files.TokenData;
import com.api.clientCredentialsOAuth.pojo.GetCourseDetails;

import static io.restassured.RestAssured.given;

public class GetCourceDetailsApi {

    public static GetCourseDetails getCourseDetails(){
        GetCourseDetails getCourseDetailsResponse = given()
                .queryParam("access_token", TokenData.accessToken)
                .when().get("oauthapi/getCourseDetails")
                .then().assertThat().statusCode(401)
                .extract().response().as(GetCourseDetails.class);
        return getCourseDetailsResponse;
    }
}
