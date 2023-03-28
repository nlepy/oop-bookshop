package user;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal; // for monetary values
import java.util.ArrayList; // for the basket
import java.util.Collections;
import java.util.List; // for the basket
import java.util.Scanner;

import book.Book;

public class Customer extends User {
    private BigDecimal balance;
    private List<Book> basket;

    // constructor(s)
    public Customer (String uid, String username, String surname, Address address, BigDecimal balance) {
        super(uid, username, surname, address);
        if (balance == null) {
            throw new IllegalArgumentException("Balance cannot be null");
        }
        this.balance = balance;
        this.basket = new ArrayList<>();
    }

    // getters and setters
    public BigDecimal getBalance() {
        return balance;
    }
    public void addBalance(BigDecimal balance) {
        this.balance = this.balance.add(balance);
    }
    public void subtractBalance(BigDecimal balance) {
        this.balance = this.balance.subtract(balance);
    }

    public List<Book> getBasket() {
        return basket;
    }
    public void addToBasket(Book book) {
        basket.add(book);
    }
    public void clearBasket() {
        basket.clear();
    }

    public BigDecimal getBasketTotal() {
        BigDecimal total = new BigDecimal(0);
        for (Book book : basket) {
            total = total.add(book.getRrp());
        }
        return total;
    }

    public BigDecimal checkout() throws IOException {
    	// check stock and get list of barcodes
    	List<String> barcodes = new ArrayList<>();
    	for (Book book : basket) {
    		if (book.getQuantity() <= 0) throw new IllegalStateException("Book " + book.getBarcode() + " is out of stock");
    		barcodes.add(book.getBarcode());
    	}

        // check balance
    	BigDecimal total = getBasketTotal();
        if (balance.compareTo(total) >= 0) {
            subtractBalance(total); // subtract paid amount
            for (Book book : basket) {
            	book.setQuantity(book.getQuantity() - 1); // subtract quantity
            }

            // reflect changes in files
            // stock file
            File bookFile = new File("resources/Stock.txt");
            File tempBookFile = new File("resources/TempStock.txt");
            try (Scanner sc = new Scanner(bookFile); FileWriter fw = new FileWriter(tempBookFile);) {
				while (sc.hasNextLine()) {
					// go through each line
					String[] splitLine = sc.nextLine().split(", ");
					int occurrences = Collections.frequency(barcodes, splitLine[0]);
					if (occurrences > 0) {
						// if barcode matches one of the purchased books
						// check if occurrences > stock
						int stock = Integer.parseInt(splitLine[6]);
						if (occurrences > stock) throw new IllegalStateException("Insufficient stock of book " + splitLine[0] + ": only " + stock + " in stock");
						splitLine[6] = String.valueOf(stock-occurrences); // subtract number of occurrences from stock
					}

					// concat results
					StringBuilder sb = new StringBuilder();
					String delim = ", ";
					for (String item : splitLine) {
						sb.append(item).append(delim);
					}
					sb.setLength(sb.length()-delim.length()); // remove end delimiter

					fw.write(sb.toString()+"\n"); // write line
				}
				sc.close();
				fw.close();
			}
            // overwrite stock file
            bookFile.delete();
            tempBookFile.renameTo(bookFile);

            // now user file
            File userFile = new File("resources/UserAccounts.txt");
            File tempUserFile = new File("resources/TempUserAccounts.txt");
            Scanner sc2 = new Scanner(userFile);
            FileWriter fw2 = new FileWriter(tempUserFile);
            while (sc2.hasNextLine()) {
            	// go through each line
            	String[] splitLine2 = sc2.nextLine().split(", ");
            	if (getUid().equals(splitLine2[0])) {
            		// if uid matches
            		splitLine2[7] = balance.toString(); // update balance
            	}
            	// concat results

            	StringBuilder sb = new StringBuilder();
            	String delim = ", ";
            	for (String item : splitLine2) {
            		sb.append(item).append(delim);
            	}
            	sb.setLength(sb.length()-delim.length()); // remove end delimiter

            	fw2.write(sb.toString()+"\n"); // write line
            }
            sc2.close();
            fw2.close();

            // overwrite stock file
            userFile.delete();
            tempUserFile.renameTo(userFile);

            clearBasket();
            return total; // return the paid amount
        }
        else {
            throw new IllegalArgumentException("Insufficient funds");
        }
    }
}
