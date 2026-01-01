package com.example;

import static org.junit.Assert.*;
import org.junit.Test;

import com.example.Books.Book;
import com.example.Books.BookManagementImpl;


public class BookManagementTest {
    @Test
    public void test() {
        BookManagementImpl bookManager = new BookManagementImpl();
        
    }
    
    @Test
    public void testBookCreation() {
        Book book = new Book(1, "Java Programming", "978-0-13-468599-1", 
                "John Doe", "Publisher A", 2023, "Technology", 29.99f, 10);

        assertEquals(1, book.getBookId());
        assertEquals("Java Programming", book.getTitle());
        assertEquals("978-0-13-468599-1", book.getIsbn());
        assertEquals("John Doe", book.getAuthor());
        assertEquals("Publisher A", book.getPublisher());
        assertEquals(2023, book.getPublishYear());
        assertEquals("Technology", book.getGenre());
        assertEquals(29.99f, book.getPrice(), 0.01);
        assertEquals(10, book.getQuantity());
    }
}
