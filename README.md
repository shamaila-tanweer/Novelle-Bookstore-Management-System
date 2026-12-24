# Novelle - Bookstore Management System

A menu-driven Java console application for a small bookstore. It was built as a university micro project (team of three).

## Features
- Show all books with author, genre, price and stock
- Search books by genre
- Add books to a cart, limited by available stock
- View the cart and total price
- Place an order, which reduces stock

## Concepts used
Java, classes and objects, ArrayList, exception handling

## How to run
Requires JDK 11 or newer.

    javac BookStore.java
    java BookStore

## Limitations
Data is kept in memory, so it resets when the program closes.

## Planned improvements
- Store books and orders in MySQL using JDBC
- Add, update and delete books
