package com.api.libraryApi.httpMethods;

import com.api.libraryApi.files.Payload;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DeleteBookApi {

    public static String deleteBook(String bookId){
        RestAssured.baseURI = "http://216.10.245.166";

        return given()
                .header("Content-Type", "application/json")
                .body(Payload.deleteBook(bookId))
                .when().delete("Library/DeleteBook.php")
                .then().assertThat().statusCode(200)
                .extract().response().asString();
    }
}
