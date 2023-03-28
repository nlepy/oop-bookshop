package book;

import java.math.BigDecimal; // for monetary values
import java.time.LocalDate; // for releaseDate

/**
 * Represents an audiobook.
 * @param barcode         a unique 8-digit number that identifies the book
 * @param title           the title of the book
 * @param lang            the language the book is written in (English or French)
 * @param genre           the genre of the book (Politics, Business, Computer Science, or Biography)
 * @param releaseDate     the date the book was released, in the format dd-mm-yyyy
 * @param quantity        the quantity of the book in stock
 * @param rrp             the retail price of the book
 * @param format          the format of the audiobook (MP3, WMA, or AAC)
 * @param listeningLength the length of the audiobook in hours
 */
public class Audiobook extends Book {
    public enum Format {
        AAC, MP3, WMA
    }
    // *** TESTING *** //
    public static void main(String[] args) {
        Audiobook test = new Audiobook("50156496", "Java for Dummies", Lang.ENGLISH, Genre.COMPUTER_SCIENCE, LocalDate.of(2023, 3, 11), 1, new BigDecimal("14.00"), 0.53, Format.MP3);
        System.out.println(test);
    }

    private Format format;

    private final double listeningLength;

    // constructor(s)
    public Audiobook(String barcode, String title, Lang lang, Genre genre, LocalDate releaseDate, int quantity, BigDecimal rrp, double listeningLength, Format format) {
        super(barcode, title, lang, genre, releaseDate, quantity, rrp);

        if (format == null) {
            throw new IllegalArgumentException("Format cannot be null");
        }
        this.format = format;

        if (listeningLength < 0) {
            throw new IllegalArgumentException("Listening length cannot be negative");
        }
        this.listeningLength = listeningLength;
    }

    // getter for format
    public Format getFormat() {
        return format;
    }

    // getter for listeningLength
    public double getListeningLength() {
        return listeningLength;
    }

    @Override
    public String toString() {
        return "Type: Audiobook\n" + super.toString() + "\nFormat: " + format + "\nListening Length: " + listeningLength + "h";
    }
}