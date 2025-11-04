package com.api.jiraApi.httpMethods;

import com.api.jiraApi.files.IssueData;
import com.api.jiraApi.files.Payload;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class CreateIssueApi {

    public static String createIssue(){
        RestAssured.baseURI = "https://thomasukuttybenny2709.atlassian.net";

        String createIssueResponse = given()
                .header("Content-Type","application/json")
                .header("Authorization", IssueData.token)
                .body(Payload.createIssue())
                .when().post("rest/api/3/issue")
                .then().assertThat().statusCode(201)
                .extract().response().asString();
        return  createIssueResponse;
    }
}
