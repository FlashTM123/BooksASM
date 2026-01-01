package com.example.Books;

public class Book {
    private int bookId;
    private String title;
    private String isbn;
    private String author;
    private String publisher;
    private int publishYear;
    private String genre;
    private float price;
    private int quantity;
    

    public Book() {
    }
    
    public Book(int bookId, String title, String isbn, String author, String publisher, int publishYear, String genre,
            float price, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publisher = publisher;
        this.publishYear = publishYear;
        this.genre = genre;
        this.price = price;
        this.quantity = quantity;
    }
    public int getBookId() {
        return bookId;
    }
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    
   
    public int getId() {
        return bookId;
    }
    public void setId(int id) {
        this.bookId = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public int getPublishYear() {
        return publishYear;
    }
    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public float getPrice() {
        return price;
    }
    public void setPrice(float price) {
        this.price = price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    @Override
    public String toString() {
        return "Book [bookId=" + bookId + ", title=" + title + ", isbn=" + isbn + ", author=" + author + ", publisher="
                + publisher + ", publishYear=" + publishYear + ", genre=" + genre + ", price=" + price + ", quantity="
                + quantity + "]";
    }

   
 
    
    
}
