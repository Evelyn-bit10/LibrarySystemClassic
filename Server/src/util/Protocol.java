package util;

import java.util.ArrayList;
import model.Book;

public class Protocol {

	public String getFndMsg(ArrayList<Book> booklist) {
		if (booklist == null || booklist.isEmpty()) {
			return "";
		}
		String returnStr = "";
		for (int i = 0; i < booklist.size(); i++) {
			String bookname = booklist.get(i).getBookname();
			String author = booklist.get(i).getAuthor();
			String price = Double.toString(booklist.get(i).getPrice());
			returnStr = returnStr + bookname + "," + author + "," + price + "|";
		}
		return returnStr.substring(0, returnStr.length() - 1);
	}
}
