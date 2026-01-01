package com.example.Books;

import java.util.List;

public class Application {
  public static void main(String[] args) {
        System.out.println("Starting the book management system...");
        
        BookManagementImpl bookManager = BookManagementImpl.getInstance();
        bookManager.showMenu();

        System.out.println("The system has exited.");
    }
}
