package com.api.libraryApi.tests;

import com.api.common.ReusableMethods;
import com.api.libraryApi.files.BooksData;
import com.api.libraryApi.httpMethods.AddBookApi;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AddBook {

    @Test(dataProvider = "BooksData")
    public void addBook(String name, String isbn, String aisle, String authorName) throws InterruptedException {
        String addBookResponse = AddBookApi.addBook(name, isbn, aisle, authorName);
        String bookId = ReusableMethods.rawToJson(addBookResponse).getString("ID");
        String msg = ReusableMethods.rawToJson(addBookResponse).getString("Msg");
        Thread.sleep(1500);
        BooksData.addBookId(bookId);
        System.out.println("ID: "+bookId);
        Assert.assertEquals(msg, "successfully added");
    }

    @DataProvider(name = "BooksData")
    public Object [][] getBooksData(){
        return new Object[][] {
                {"Learn C++","ewdfned", "32423", "Jack"},
                {"Learn C#", "fdvsdf", "2342", "Mack"},
                {"Learn Angular", "csvsdf", "232143", "Henry"}
        };
    }
}