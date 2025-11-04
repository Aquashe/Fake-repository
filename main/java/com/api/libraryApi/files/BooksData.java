package com.api.libraryApi.files;

import java.util.ArrayList;

public class BooksData {

    public static final ArrayList<String> bookIds = new ArrayList<>();

    public static synchronized void addBookId(String bookId){
        bookIds.add(bookId);
    }

    public static synchronized void removeBookId(String bookId){
        bookIds.remove(bookId);
    }

    public static synchronized ArrayList<String> getAllBookIds() {
        return new ArrayList<>(bookIds);
    }

    public static synchronized void clearAll() {
        bookIds.clear();
    }
}
