package com.api.libraryApi.tests;

import com.api.common.ReusableMethods;
import com.api.libraryApi.files.BooksData;
import com.api.libraryApi.httpMethods.DeleteBookApi;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class DeleteBook {

    @Test(dataProvider = "BooksId")
    public void deleteBook(String bookId) throws InterruptedException {

        Thread.sleep(1500);
        String deleteBookResponse = DeleteBookApi.deleteBook(bookId);

        String msg = ReusableMethods.rawToJson(deleteBookResponse).getString("msg");
        Assert.assertEquals(msg, "book is successfully deleted");

        System.out.println("Book with ID : "+bookId+" has successfully deleted.");
        BooksData.removeBookId(bookId);
    }

    @DataProvider(name = "BooksId")
    public Object [][] getBookId(){
        ArrayList<String> bookIds = BooksData.getAllBookIds();
        Object [][] data = new Object[bookIds.size()][1];

        for(int i=0; i< bookIds.size();i++)
            data[i][0] = bookIds.get(i);
        return data;
    }

    @AfterTest
    public void cleanUp(){
        BooksData.clearAll();
    }
}
