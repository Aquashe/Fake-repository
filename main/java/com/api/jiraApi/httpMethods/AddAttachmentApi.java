package com.api.jiraApi.httpMethods;

import com.api.jiraApi.files.IssueData;

import java.io.File;

import static io.restassured.RestAssured.given;

public class AddAttachmentApi {

    public static String addAttachment(){
        String addAttachmentResponse = given()
                .pathParam("key",IssueData.issueId)
                .header("Authorization", IssueData.token)
                .header("X-Atlassian-Token", "no-check")
                .multiPart("file", new File("C:\\Users\\Wonder\\OneDrive\\Desktop\\Api_google_maps\\src\\main\\resources\\data\\Image.png"))
                .when().post("rest/api/3/issue/{key}/attachments")
                .then().assertThat().statusCode(200)
                .extract().response().asString();
        return addAttachmentResponse;
    }
}
