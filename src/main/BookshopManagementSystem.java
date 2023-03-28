package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal; // for monetary values
import java.time.LocalDate; // for releaseDate
import java.time.format.DateTimeFormatter; // for parsing releaseDate
import java.util.HashMap; // map implementation
import java.util.Map; // storing stock and users
import java.util.Scanner; // for reading from files

import book.Audiobook;
import book.Book; // book imports
import book.Ebook;
import book.Paperback;
import user.Address;
import user.Admin;
import user.Customer;
// user imports
import user.User;

public class BookshopManagementSystem {
    private Map<String, User> users = new HashMap<>(); // key: username (rather than uid), as it is unique and more useful for login
    private Map<String, Book> stock = new HashMap<>();

    public Map<String, Book> getStock() {
		return stock;
	}

    public Map<String, User> getUsers() {
		return users;
	}

    public BookshopManagementSystem() throws FileNotFoundException {
        Scanner usc = new Scanner(new File("resources/UserAccounts.txt"));
        Scanner bsc = new Scanner(new File("resources/Stock.txt"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy"); // for parsing releaseDate

        // load users from file
        while (usc.hasNextLine()) {
            String[] info = usc.nextLine().split(", ");
            // user ID, username, surname, house number, street, postcode, city, credit balance, role

            addUser(info[0], info[1], info[2], new Address(Short.valueOf(info[3]), info[4], info[5], info[6]),
            info[7].isEmpty() ? BigDecimal.ZERO : new BigDecimal(info[7]), // ternary operator to check if credit balance is empty
            info[8]);
        }
        usc.close();

        // load books from file
        while (bsc.hasNextLine()) {
            String[] info = bsc.nextLine().split(", ");
            // barcode, book type, title, language, genre, release date, quantity in stock, retail price, additional information 1, additional information 2

            addBook(info[0], info[1], info[2], Book.Lang.valueOf(info[3].toUpperCase()), Book.Genre.valueOf(info[4].toUpperCase().replace(" ", "_")),
            LocalDate.parse(info[5], formatter), Integer.valueOf(info[6]), new BigDecimal(info[7]), info[8], info[9]);
        }
        bsc.close();
    }

    private void addUser(String uid, String username, String surname, Address address, BigDecimal creditBalance, String role) {
        if (role.equals("customer")) {
            users.put(username, new Customer(uid, username, surname, address, creditBalance));
        }
        else if (role.equals("admin")) {
            users.put(username, new Admin(uid, username, surname, address));
        }
    }

    public void addBook(String barcode, String type, String title, Book.Lang language, Book.Genre genre, LocalDate releaseDate, int quantity, BigDecimal retailPrice, String additionalInfo1, String additionalInfo2) {
    	if (stock.containsKey(barcode)) throw new IllegalArgumentException("A book with this barcode already exists");
        else if (type.equals("paperback")) {
            stock.put(barcode, new Paperback(barcode, title, language, genre, releaseDate, quantity, retailPrice, Short.valueOf(additionalInfo1), Paperback.Condition.valueOf(additionalInfo2.toUpperCase())));
        }
        else if (type.equals("ebook")) {
            stock.put(barcode, new Ebook(barcode, title, language, genre, releaseDate, quantity, retailPrice, Short.valueOf(additionalInfo1), Ebook.Format.valueOf(additionalInfo2.toUpperCase())));
        }
        else if (type.equals("audiobook")) {
            stock.put(barcode, new Audiobook(barcode, title, language, genre, releaseDate, quantity, retailPrice, Double.parseDouble(additionalInfo1), Audiobook.Format.valueOf(additionalInfo2.toUpperCase())));
        }
    }
}