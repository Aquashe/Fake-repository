package com.api.libraryApi.httpMethods;

import com.api.libraryApi.files.Payload;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class AddBookApi {

    public static String addBook(String name, String isbn, String aisle, String authorName){
        RestAssured.baseURI = "http://216.10.245.166";
        return given()
                .header("Content-Type", "application/json")
                .body(Payload.addBook(name, isbn, aisle, authorName))
                .when().post("Library/Addbook.php")
                .then().assertThat().statusCode(200)
                .extract().response().asString();
    }
}
