import java.util.ArrayList;
import java.util.Scanner;

// Online Bookstore Management System (Novelle) - simple console version

// A Book stores the details of one book
class Book {
    String title;
    String author;
    String genre;
    double price;
    int stock;

    Book(String title, String author, String genre, double price, int stock) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
        this.stock = stock;
    }

    void show(int number) {
        System.out.println(number + ". " + title + " by " + author
                + " [" + genre + "] Rs." + price + " (in stock: " + stock + ")");
    }
}

public class BookStore {

    // Reads a number safely (no crash if the user types letters)
    static int readNumber(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void showBooks(ArrayList<Book> list) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).show(i + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();   // all books in the store
        ArrayList<Book> cart = new ArrayList<>();    // books the customer picked
        int orderNumber = 1;

        // Sample catalogue
        books.add(new Book("Alice's Adventures in Wonderland", "Lewis Carroll", "Fantasy", 199, 5));
        books.add(new Book("The Adventures of Sherlock Holmes", "Arthur Conan Doyle", "Mystery", 249, 3));
        books.add(new Book("Pride and Prejudice", "Jane Austen", "Romance", 229, 4));
        books.add(new Book("Frankenstein", "Mary Shelley", "Sci-Fi", 219, 2));
        books.add(new Book("Dracula", "Bram Stoker", "Horror", 239, 3));
        books.add(new Book("Meditations", "Marcus Aurelius", "Self-Help", 179, 6));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Welcome to Novelle, " + name + "!");

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Show all books");
            System.out.println("2. Search by genre");
            System.out.println("3. Add a book to cart");
            System.out.println("4. View cart");
            System.out.println("5. Place order");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = readNumber(sc);

            if (choice == 1) {
                showBooks(books);

            } else if (choice == 2) {
                System.out.print("Enter genre: ");
                String genre = sc.nextLine().trim();
                boolean found = false;
                for (int i = 0; i < books.size(); i++) {
                    if (books.get(i).genre.equalsIgnoreCase(genre)) {
                        books.get(i).show(i + 1);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("No books found for that genre.");
                }

            } else if (choice == 3) {
                showBooks(books);
                System.out.print("Enter book number to add: ");
                int no = readNumber(sc);
                if (no < 1 || no > books.size()) {
                    System.out.println("Invalid book number.");
                } else {
                    Book b = books.get(no - 1);
                    int alreadyInCart = 0;
                    for (Book c : cart) {
                        if (c == b) {
                            alreadyInCart++;
                        }
                    }
                    if (alreadyInCart >= b.stock) {
                        System.out.println("Sorry, no more copies available.");
                    } else {
                        cart.add(b);
                        System.out.println("Added: " + b.title);
                    }
                }

            } else if (choice == 4) {
                if (cart.isEmpty()) {
                    System.out.println("Your cart is empty.");
                } else {
                    double total = 0;
                    for (Book b : cart) {
                        System.out.println("- " + b.title + " Rs." + b.price);
                        total = total + b.price;
                    }
                    System.out.println("Total: Rs." + total);
                }

            } else if (choice == 5) {
                if (cart.isEmpty()) {
                    System.out.println("Add some books to the cart first.");
                } else {
                    double total = 0;
                    for (Book b : cart) {
                        total = total + b.price;
                        b.stock = b.stock - 1;   // reduce stock after ordering
                    }
                    System.out.println("Order #" + orderNumber + " placed! Total: Rs." + total);
                    System.out.println("Thank you for shopping, " + name + "!");
                    orderNumber++;
                    cart.clear();
                }

            } else if (choice != 0) {
                System.out.println("Please choose a number from the menu.");
            }
        }
        System.out.println("Goodbye!");
    }
}
