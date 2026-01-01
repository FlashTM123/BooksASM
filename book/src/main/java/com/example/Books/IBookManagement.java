package com.example.Books;

import java.util.List;

public interface IBookManagement {
    public List<Book> getBooks();
    public Book getBook(int id);
    public Book updateBook(Book book);
    public boolean deleteBook(int bookId);
    public Book searchBookByTitle(String title);
}
