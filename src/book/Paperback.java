package book;

import java.math.BigDecimal; // for monetary values
import java.time.LocalDate; // for releaseDate

/**
 * Represents a Paperback.
 * @param barcode     a unique 8-digit number that identifies the book
 * @param title       the title of the book
 * @param lang        the language the book is written in (English or French)
 * @param genre       the genre of the book (Politics, Business, Computer Science, or Biography)
 * @param releaseDate the date the book was released, in the format dd-mm-yyyy
 * @param quantity    the quantity of the book in stock
 * @param rrp         the retail price of the book
 * @param pages       the number of pages in the book
 * @param condition   the condition of the book (New or Used)
 */
public class Paperback extends Book {
    public enum Condition {
        NEW("New"),
        USED("Used");

        private String dname;

        Condition(String dname) {
            this.dname = dname;
        }

        public String dname() {
            return dname;
        }
    }

    // *** TESTING *** //
    public static void main(String[] args) {
        Paperback test = new Paperback("01193131", "Java for Dummies", Lang.ENGLISH, Genre.COMPUTER_SCIENCE, LocalDate.of(2023, 3, 11), 1, new BigDecimal("10.00"), (short) 7, Condition.NEW);
        System.out.println(test);
    }

    private Condition condition;

    // constructor(s)
    public Paperback(String barcode, String title, Lang lang, Genre genre, LocalDate releaseDate, int quantity, BigDecimal rrp, Short pages, Condition condition) {
        super(barcode, title, lang, genre, releaseDate, quantity, rrp, pages);

        // errors caught by setter
        this.condition = condition;
    }
    // getter/setter for condition
    public Condition getCondition() {
        return condition;
    }

    public void setCondition(Condition condition) {
        if (condition == null) {
            throw new IllegalArgumentException("Condition cannot be null");
        }
        this.condition = condition;
    }


    @Override
    public String toString() {
        return "Type: Paperback\n" + super.toString() + "\nPages: " + getPages() + "\nCondition: " + condition.dname();
    }
}