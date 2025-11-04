package com.api.libraryApi.files;

public class Payload {

    public static String addBook(String name, String isbn, String aisle, String authorName){
        return "{\n" +
                " \"name\":\""+name+"\",\n" +
                " \"isbn\":\""+isbn+"\",\n" +
                " \"aisle\":\""+aisle+"\",\n" +
                " \"author\":\""+authorName+"\"\n" +
                "}\n";
    }

    public static String deleteBook(String bookId){
        return "{\n" +
                "  \"ID\" : \""+bookId+"\"\n" +
                "} \n";
    }
}
