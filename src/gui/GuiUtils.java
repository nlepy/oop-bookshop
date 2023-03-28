package gui;

import book.Audiobook;
import book.Book;
import book.Ebook;
import book.Paperback;

public class GuiUtils {
	public static Object[] getBookInfoForModel(Book book) {
		String type = book.getClass().getSimpleName();
	    Object[] row = new Object[10];

	    row[0] = book.getBarcode();
	    row[1] = type;
	    row[2] = book.getTitle();
	    row[3] = book.getLang().dname();
	    row[4] = book.getGenre().dname();
	    row[5] = book.getReleaseDate();
	    row[6] = book.getQuantity();
	    row[7] = "£"+book.getRrp();

	    switch (type) {
	        case "Paperback":
	            row[8] = ((Paperback) book).getPages();
	            row[9] = ((Paperback) book).getCondition().dname();
	            break;
	        case "Ebook":
	            row[8] = ((Ebook) book).getPages();
	            row[9] = ((Ebook) book).getFormat();
	            break;
	        case "Audiobook":
	            row[8] = ((Audiobook) book).getListeningLength();
	            row[9] = ((Audiobook) book).getFormat();
	            break;
	        default:
	            row[8] = "N/A";
	            row[9] = "N/A";
	            break;
	    }
	    return row;
	}
}
