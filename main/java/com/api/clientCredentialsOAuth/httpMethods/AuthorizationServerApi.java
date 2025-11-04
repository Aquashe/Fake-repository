package com.api.clientCredentialsOAuth.httpMethods;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class AuthorizationServerApi {

    public static  String authorizationServerEndpoint(){
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String authorizationServerResponse = given()
                .formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParam("grant_type", "client_credentials")
                .formParam("scope", "trust")
                .when().post("oauthapi/oauth2/resourceOwner/token")
                .then().assertThat().statusCode(200)
                .extract().response().asString();
        return authorizationServerResponse;
    }
}
