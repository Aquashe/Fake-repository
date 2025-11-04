package com.api.ecommerce.files;

import com.api.ecommerce.utils.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder {

    public static RequestSpecification jsonPartRequestSpecification(){
        return new RequestSpecBuilder().setBaseUri(ConfigReader.get("baseUrl"))
                .setContentType(ContentType.JSON)
                .build();
    }

    public static RequestSpecification multiPartRequestSpecification(){
        return new RequestSpecBuilder().setBaseUri(ConfigReader.get("baseUrl"))
                .setContentType("multipart/form-data")
                .build();
    }

    public static RequestSpecification noBodyPartRequestSpecification(){
        return new RequestSpecBuilder().setBaseUri(ConfigReader.get("baseUrl"))
                .build();
    }

    public static ResponseSpecification responseSpecification(){
        return new ResponseSpecBuilder().expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
    }
}
