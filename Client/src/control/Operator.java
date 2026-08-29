package control;

import connect.TCPClient;
import util.Parser;
import util.Protocol;

public class Operator {

	public boolean addBook(String bookname, String author, float price) {
		Protocol protocol = new Protocol();
		String msg = protocol.getAddBookMsg(bookname, author, price);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.getIsSuccess(returnStr);
	}

	public boolean delBookByBookname(String bookname) {
		Protocol protocol = new Protocol();
		String msg = protocol.getDelByBooknameMsg(bookname);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.getIsSuccess(returnStr);
	}

	public boolean delBookByAuthor(String author) {
		Protocol protocol = new Protocol();
		String msg = protocol.getDelByAuthorMsg(author);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.getIsSuccess(returnStr);
	}

	public String[][] fndByBookname(String bookname) {
		Protocol protocol = new Protocol();
		String msg = protocol.getFndByBooknameMsg(bookname);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.fndBookParser(returnStr);
	}

	public String[][] fndByAuthor(String author) {
		Protocol protocol = new Protocol();
		String msg = protocol.getFndByAuthorMsg(author);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.fndBookParser(returnStr);
	}

	public String[][] fndByPrice(float lowbound, float upbound) {
		Protocol protocol = new Protocol();
		String msg = protocol.getFndByPriceMsg(lowbound, upbound);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.fndBookParser(returnStr);
	}

	public boolean altBook(String bookname, String altbookname, String altauthor, float altprice) {
		Protocol protocol = new Protocol();
		String msg = protocol.getAltBookMsg(bookname, altbookname, altauthor, altprice);
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.getIsSuccess(returnStr);
	}

	public String[][] prtAllBook() {
		Protocol protocol = new Protocol();
		String msg = protocol.getPrtAllBookMsg();
		TCPClient.write(msg);
		String returnStr = TCPClient.read();
		Parser parser = new Parser();
		return parser.fndBookParser(returnStr);
	}
}