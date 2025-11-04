package com.api.googleMapsApi.httpMethods;

import com.api.googleMapsApi.files.Payload;
import com.api.googleMapsApi.files.SpecBuilder;
import com.api.googleMapsApi.pojo.AddPlace;
import com.api.googleMapsApi.pojo.LoacationDetails;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class AddPlaceApi {


    public static  Object settingAddPlaceBody(){
        AddPlace addPlaceBody = new AddPlace();
        addPlaceBody.setLocation(LoacationDetails.builder().lat(-38.383494).lng(33.427362).build());
        addPlaceBody.setAccuracy(50);
        addPlaceBody.setName("Frontline house");
        addPlaceBody.setPhone_number("(+91) 983 893 3937");
        addPlaceBody.setAddress("29, side layout, cohen 09");
        addPlaceBody.setWebsite("http://google.com");
        addPlaceBody.setTypes(new ArrayList<>(List.of("shoe park", "shop")));
        addPlaceBody.setLanguage("French-IN");

        return addPlaceBody;
    }



    public  static String addPlace(){
        String path = System.getProperty("user.dir") + "/src/main/resources/data/AddPlacePayload.json";
        try{
        String bodyTypeFile = new String(Files.readAllBytes(Paths.get(path)));
        }catch (Exception e) {
            throw new RuntimeException(e);
        }

        RequestSpecification request =     given().spec(SpecBuilder.requestSpecification())
                .body(settingAddPlaceBody());

        Response response = request.post("maps/api/place/add/json")
                .then().spec(SpecBuilder.responseSpecification())
                .body("scope",equalTo("APP"))
                .header("Server","Apache/2.4.52 (Ubuntu)")
                .extract().response();

        return response.asString();
    }
}
