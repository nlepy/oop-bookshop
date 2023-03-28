package book;

import java.math.BigDecimal; // for monetary values
import java.math.RoundingMode; // for monetary values
import java.time.LocalDate; // for releaseDate
import java.time.format.DateTimeFormatter; // for releaseDate

/**
 * Represents an abstract Book.
 * @param barcode     a unique 8-digit number that identifies the book
 * @param title       the title of the book
 * @param lang        the language the book is written in (English or French)
 * @param genre       the genre of the book (Politics, Business, Computer Science, or Biography)
 * @param releaseDate the date the book was released, in the format dd-mm-yyyy
 * @param quantity    the quantity of the book in stock
 * @param rrp         the retail price of the book
 * @param pages       the number of pages in the book (short for paged Books, otherwise null)
 */
public abstract class Book {
    public enum Genre {
        BIOGRAPHY("Biography"),
        BUSINESS("Business"),
        COMPUTER_SCIENCE("Computer Science"),
        POLITICS("Politics");

        private String dname;

        Genre(String dname) {
            this.dname = dname;
        }

        public String dname() {
            return dname;
        }

        public static Genre fromString(String str) {
        	for (Genre genre : Genre.values()) {
                if (genre.dname.equalsIgnoreCase(str)) {
                    return genre;
                }
            }
            throw new IllegalArgumentException("Invalid genre \"" + str + "\"");
        }
    }
    public enum Lang {
        ENGLISH("English"),
        FRENCH("French");

        private String dname;

        Lang(String dname) {
            this.dname = dname;
        }

        public String dname() {
            return dname;
        }
    }
    private final String barcode;
    private final String title;
    private Genre genre;
    private final Lang lang;
    private Short pages; // Still read-only, but not final as it needs to change from null to a value in the constructor.
    private int quantity;
    private final LocalDate releaseDate;
    private BigDecimal rrp;


    // constructor(s)
    Book(String barcode, String title, Lang lang, Genre genre, LocalDate releaseDate, int quantity, BigDecimal rrp) {
        if (barcode.length() != 8) { // check if barcode is 8 digits long
            throw new IllegalArgumentException("Barcode must be an 8-digit number");
        }
        this.barcode = barcode;

        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;

        if (lang == null) {
            throw new IllegalArgumentException("Language cannot be null");
        }
        this.lang = lang;

        // errors caught by setter
        this.genre = genre;

        if (releaseDate == null) {
            throw new IllegalArgumentException("Release date cannot be null");
        }
        if (releaseDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Release date cannot be in the future");
        }
        this.releaseDate = releaseDate;

        // errors caught by setter
        this.quantity = quantity;

        // errors caught by setter
        this.rrp = rrp.setScale(2, RoundingMode.HALF_UP); // round to 2 decimal places

        pages = null;
    }
    Book(String barcode, String title, Lang lang, Genre genre, LocalDate releaseDate, int quantity, BigDecimal rrp, Short pages) { // for paged Books
        this(barcode, title, lang, genre, releaseDate, quantity, rrp);

        if (pages == null || pages < 1) {
            throw new IllegalArgumentException("Book must have at least 1 page");
        }
        this.pages = pages;
    }

    // getter for barcode
    public String getBarcode() {
        return barcode;
    }

    // getter/setter for genre
    public Genre getGenre() {
        return genre;
    }

    // getter for lang
    public Lang getLang() {
        return lang;
    }

    // getter for pages
    public short getPages() {
        return pages;
    }
    // getter/setter for quantity
    public int getQuantity() {
        return quantity;
    }

    // getter for releaseDate
    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    // getter/setter for rrp
    public BigDecimal getRrp() {
        return rrp;
    }
    // getter for title
    public String getTitle() {
        return title;
    }

    public void setGenre(Genre genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Genre cannot be null");
        }
        this.genre = genre;
    }
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    public void setRrp(BigDecimal rrp) {
        if (rrp == null) {
            throw new IllegalArgumentException("Retail price cannot be null");
        }
        if (rrp.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Retail price cannot be negative");
        }
        this.rrp = rrp;
    }

    @Override
	public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return "Title: " + title + "\n" +
                "Barcode: " + barcode + "\n" +
                "Language: " + lang.dname() + "\n" +
                "Genre: " + genre.dname() + "\n" +
                "Release date: " + releaseDate.format(formatter) + "\n" + // formatted to dd-mm-yyyy
                "Quantity: " + quantity + "\n" +
                "Retail price: £" + rrp;
                // pages not included for sake of Audiobooks
    }
}