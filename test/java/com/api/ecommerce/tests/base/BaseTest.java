package com.api.ecommerce.tests.base;

import com.api.ecommerce.files.SpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class BaseTest {

    protected RequestSpecification requestJsonPart;
    protected RequestSpecification requestMultiPart;
    protected RequestSpecification requestNoBodyPart;

    @BeforeClass
    public void setupJsonPart(){
        requestJsonPart = given().spec(SpecBuilder.jsonPartRequestSpecification());
        requestMultiPart = given().spec(SpecBuilder.multiPartRequestSpecification());
        requestNoBodyPart = given().spec(SpecBuilder.noBodyPartRequestSpecification());
    }
}
