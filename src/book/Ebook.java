package book;

import java.math.BigDecimal; // for monetary values
import java.time.LocalDate; // for releaseDate

/**
 * Represents an eBook.
 * @param barcode     a unique 8-digit number that identifies the book
 * @param title       the title of the book
 * @param lang        the language the book is written in (English or French)
 * @param genre       the genre of the book (Politics, Business, Computer Science, or Biography)
 * @param releaseDate the date the book was released, in the format dd-mm-yyyy
 * @param quantity    the quantity of the book in stock
 * @param rrp         the retail price of the book
 * @param pages       the number of pages in the book
 * @param format      the format of the eBook (EPUB, MOBI, or PDF)
 */
public class Ebook extends Book {
    public enum Format {
        EPUB, MOBI, PDF
    }

    // *** TESTING *** //
    public static void main(String[] args) {
        Ebook test = new Ebook("00001011", "Java for Dummies", Lang.ENGLISH, Genre.COMPUTER_SCIENCE, LocalDate.of(2023, 3, 11), 1, new BigDecimal("8.00"), (short) 7, Format.EPUB);
        System.out.println(test);
    }

    private Format format;

    // constructor(s)
    public Ebook(String barcode, String title, Lang lang, Genre genre, LocalDate releaseDate, int quantity, BigDecimal rrp, Short pages, Format format) {
        super(barcode, title, lang, genre, releaseDate, quantity, rrp, pages);

        if (format == null) {
            throw new IllegalArgumentException("Format cannot be null");
        }
        this.format = format;
    }

    // getter for format
    public Format getFormat() {
        return format;
    }

    @Override
    public String toString() {
        return "Type: eBook\n" + super.toString() + "\nPages: " + getPages() + "\nFormat: " + format;
    }
}