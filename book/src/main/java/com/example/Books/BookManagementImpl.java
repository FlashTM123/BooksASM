package com.example.Books;

import com.example.MySQLDatabase.MySQLDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookManagementImpl implements IBookManagement {
    private Scanner scanner;
    private BookManagementImpl bookManager;
    private static BookManagementImpl instance;

    public BookManagementImpl() {
        scanner = new Scanner(System.in);
        bookManager = this; 
    }


    public void showMenu() {
        int choice;
        do {
            System.out.println("\n========== Book Management ==========");
            System.out.println("1. Show all books");
            System.out.println("2. Find book by ID");
            System.out.println("3. Find book by title");
            System.out.println("4. Add new book");
            System.out.println("5. Update book");
            System.out.println("6. Delete book");
            System.out.println("0. Exit");
            System.out.print("Select function: ");

            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    showAllBooks();
                    break;
                case 2:
                    findBookById();
                    break;
                case 3:
                    searchBookByTitle();
                    break;
                case 4:
                    addNewBook();
                    break;
                case 5:
                    updateBook();
                    break;
                case 6:
                    deleteBook();
                    break;
                case 0:
                    System.out.println("End!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private void showAllBooks() {
        System.out.println("\n========== Book List ==========");
        List<Book> books = bookManager.getBooks();
        if (books.isEmpty()) {  
            System.out.println("No books found in the database.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    private void findBookById() {
        System.out.print("Enter book ID to find: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Book book = bookManager.getBook(id);
        if (book != null) {
            System.out.println("Found book: " + book);
        } else {
            System.out.println("No book found with ID: " + id);
        }
    }

    private void searchBookByTitle() {
        System.out.print("Enter book title to search: ");
        String title = scanner.nextLine();

        Book book = bookManager.searchBookByTitle(title);
        if (book != null) {
            System.out.println("Found book: " + book);
        } else {
            System.out.println("No book found with title: " + title);
        }
    }

    private void addNewBook() {
        System.out.println("\n========== Add New Book ==========");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter publisher: ");
        String publisher = scanner.nextLine();

        System.out.print("Enter publish year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter price: ");
        float price = scanner.nextFloat();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        Book newBook = new Book(0, title, isbn, author, publisher, year, genre, price, quantity);
        Book savedBook = bookManager.updateBook(newBook);
        
        if (savedBook != null) {
            System.out.println("Add book successfully!");
        } else {
            System.out.println("Add book failed!");
        }
    }

    private void updateBook() {
        System.out.print("Enter book ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Book existingBook = bookManager.getBook(id);
        if (existingBook == null) {
            System.out.println("No book found with ID: " + id);
            return;
        }

        System.out.println("Current book information: " + existingBook);
        System.out.println("\n========== Update Book ==========");

        System.out.print("Enter new book title (current: " + existingBook.getTitle() + "): ");
        String title = scanner.nextLine();

        System.out.print("Enter new ISBN (current: " + existingBook.getIsbn() + "): ");
        String isbn = scanner.nextLine();

        System.out.print("Enter new author (current: " + existingBook.getAuthor() + "): ");
        String author = scanner.nextLine();

        System.out.print("Enter new publisher (current: " + existingBook.getPublisher() + "): ");
        String publisher = scanner.nextLine();

        System.out.print("Enter new publish year (current: " + existingBook.getPublishYear() + "): ");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new genre (current: " + existingBook.getGenre() + "): ");
        String genre = scanner.nextLine();

        System.out.print("Enter new price (current: " + existingBook.getPrice() + "): ");
        float price = scanner.nextFloat();

        System.out.print("Enter new quantity (current: " + existingBook.getQuantity() + "): ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        Book updatedBook = new Book(id, title, isbn, author, publisher, year, genre, price, quantity);
        Book result = bookManager.updateBook(updatedBook);
        
        if (result != null) {
            System.out.println("Update successful!");
        } else {
            System.out.println("Update failed!");
        }
    }

    private void deleteBook() {
        System.out.print("Enter book ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Book book = bookManager.getBook(id);
        if (book == null) {
            System.out.println("No book found with ID: " + id);
            return;
        }

        System.out.println("Book to be deleted: " + book);
        System.out.print("Are you sure you want to delete? (y/n): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            boolean deleted = bookManager.deleteBook(id);
            if (deleted) {
                System.out.println("Delete successful!");
            } else {
                System.out.println("Delete failed!");
            }
        } else {
            System.out.println("Delete operation canceled.");
        }
    }
    
    public static BookManagementImpl getInstance() {
        if (instance == null) {
            instance = new BookManagementImpl();
        }
        return instance;
    }

    public void closeScanner() {
        scanner.close();
    }

 
    @Override
    public List<Book> getBooks() {
        List<Book> bookList = new ArrayList<>();
        MySQLDatabase database = new MySQLDatabase();
        final String SQL = "SELECT * FROM books";

        try (Connection connection = database.connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(SQL)) {

            while (resultSet.next()) {
                Book book = new Book(
                    resultSet.getInt("bookId"),
                    resultSet.getString("title"),
                    resultSet.getString("isbn"),
                    resultSet.getString("author"),
                    resultSet.getString("publisher"),
                    resultSet.getInt("publishYear"),
                    resultSet.getString("genre"),
                    resultSet.getFloat("price"),
                    resultSet.getInt("quantity")
                );
                bookList.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bookList;
    }

    @Override
    public Book getBook(int id) {
        MySQLDatabase database = new MySQLDatabase();
        final String QUERY = "SELECT * FROM books WHERE bookId = ?";
        
        try (Connection connection = database.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(QUERY)) {
            
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Book(
                        resultSet.getInt("bookId"),
                        resultSet.getString("title"),
                        resultSet.getString("isbn"),
                        resultSet.getString("author"),
                        resultSet.getString("publisher"),
                        resultSet.getInt("publishYear"),
                        resultSet.getString("genre"),
                        resultSet.getFloat("price"),
                        resultSet.getInt("quantity")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Book updateBook(Book book) {
        MySQLDatabase database = new MySQLDatabase();
        
        if (book.getBookId() == 0) {
            // Thêm sách mới
            final String INSERT_QUERY = "INSERT INTO books (title, isbn, author, publisher, publishYear, genre, price, quantity) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
            try (Connection connection = database.connect();
                 PreparedStatement preparedStatement = connection.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)) {
                
                preparedStatement.setString(1, book.getTitle());
                preparedStatement.setString(2, book.getIsbn());
                preparedStatement.setString(3, book.getAuthor());
                preparedStatement.setString(4, book.getPublisher());
                preparedStatement.setInt(5, book.getPublishYear());
                preparedStatement.setString(6, book.getGenre());
                preparedStatement.setFloat(7, book.getPrice());
                preparedStatement.setInt(8, book.getQuantity());

                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            book.setBookId(generatedKeys.getInt(1));
                        }
                    }
                    return book;
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
           
            final String UPDATE_QUERY = "UPDATE books SET title = ?, isbn = ?, author = ?, publisher = ?, publishYear = ?, genre = ?, price = ?, quantity = ? WHERE bookId = ?";
            
            try (Connection connection = database.connect();
                 PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_QUERY)) {
                
                preparedStatement.setString(1, book.getTitle());
                preparedStatement.setString(2, book.getIsbn());
                preparedStatement.setString(3, book.getAuthor());
                preparedStatement.setString(4, book.getPublisher());
                preparedStatement.setInt(5, book.getPublishYear());
                preparedStatement.setString(6, book.getGenre());
                preparedStatement.setFloat(7, book.getPrice());
                preparedStatement.setInt(8, book.getQuantity());
                preparedStatement.setInt(9, book.getBookId());

                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    return book;
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override
    public boolean deleteBook(int bookId) {
        MySQLDatabase database = new MySQLDatabase();
        final String DELETE_QUERY = "DELETE FROM books WHERE bookId = ?";
        
        try (Connection connection = database.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_QUERY)) {

            preparedStatement.setInt(1, bookId);
            int rowsAffected = preparedStatement.executeUpdate();
            
            System.out.println("Rows affected by delete: " + rowsAffected);
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting book with ID " + bookId + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Book searchBookByTitle(String title) {
        MySQLDatabase database = new MySQLDatabase();
        final String SEARCH_QUERY = "SELECT * FROM books WHERE title LIKE ?";
        
        try (Connection connection = database.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(SEARCH_QUERY)) {
            
            preparedStatement.setString(1, "%" + title + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Book(
                        resultSet.getInt("bookId"),
                        resultSet.getString("title"),
                        resultSet.getString("isbn"),
                        resultSet.getString("author"),
                        resultSet.getString("publisher"),
                        resultSet.getInt("publishYear"),
                        resultSet.getString("genre"),
                        resultSet.getFloat("price"),
                        resultSet.getInt("quantity")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


   
    
}