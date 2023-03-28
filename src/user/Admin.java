package user;

import java.io.FileWriter; // for writing to files
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import book.Book.Genre;
import book.Book.Lang;
import main.BookshopManagementSystem;

public class Admin extends User {
    public Admin(String id, String username, String surname, Address address) {
        super(id, username, surname, address);
    }

    public void addBook (String barcode, String type, String title, Lang language, Genre genre, LocalDate releaseDate, int quantity, BigDecimal retailPrice, String additionalInfo1, String additionalInfo2, BookshopManagementSystem bms) throws IOException {
        FileWriter fw = new FileWriter("resources/Stock.txt", true);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // add to stock list
        bms.addBook(barcode, type, title, language, genre, releaseDate, quantity, retailPrice, additionalInfo1, additionalInfo2);

        // write to file
        fw.write(barcode + ", " + type + ", " + title + ", " + language.dname() + ", " + genre.dname() + ", " + releaseDate.format(formatter) + ", " + quantity + ", " + retailPrice + ", " + additionalInfo1 + ", " + additionalInfo2 + "\n");
        fw.close();
    }
}
