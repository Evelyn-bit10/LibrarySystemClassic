package control;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import database.DBConnection;
import model.Book;
import util.Parser;
import util.Protocol;

public class Operator {

	public String doOper(String receiveStr) {
		Parser parser = new Parser();
		String[] parsedStr = parser.MyParser(receiveStr);
		String oper = parsedStr[0];
		boolean isSuccess = false;
		switch (oper) {
		case "addbook": {
			isSuccess = addbook(parsedStr[1], parsedStr[2], Double.parseDouble(parsedStr[3]));
			return String.valueOf(isSuccess);
		}
		case "delbybookname": {
			isSuccess = delbybookname(parsedStr[1]);
			return String.valueOf(isSuccess);
		}
		case "delbyauthor": {
			isSuccess = delbyauthor(parsedStr[1]);
			return String.valueOf(isSuccess);
		}
		case "fndbybookname": {
			ArrayList<Book> booklist = fndbybookname(parsedStr[1]);
			Protocol protocol = new Protocol();
			return protocol.getFndMsg(booklist);
		}
		case "fndbyauthor": {
			ArrayList<Book> booklist = fndbyauthor(parsedStr[1]);
			Protocol protocol = new Protocol();
			return protocol.getFndMsg(booklist);
		}
		case "fndbyprice": {
			ArrayList<Book> booklist = fndbyprice(Double.parseDouble(parsedStr[1]), Double.parseDouble(parsedStr[2]));
			Protocol protocol = new Protocol();
			return protocol.getFndMsg(booklist);
		}
		case "altbook": {
			isSuccess = altbook(parsedStr[1], parsedStr[2], parsedStr[3], Double.parseDouble(parsedStr[4]));
			return String.valueOf(isSuccess);
		}
		case "prtallbook": {
			ArrayList<Book> booklist = BookList();
			Protocol protocol = new Protocol();
			return protocol.getFndMsg(booklist);
		}
		default:
			return "false";
		}
	}

	public ArrayList<Book> BookList() {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "select * from booklist;";
			ResultSet rs = sta.executeQuery(sql);
			ArrayList<Book> booklist = new ArrayList<Book>();
			while (rs.next()) {
				booklist.add(new Book(rs.getString("name"), rs.getString("author"), rs.getDouble("price")));
			}
			return booklist;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public boolean addbook(String bookname, String author, double price) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "insert into booklist (name, author, price) values('" + bookname + "','" + author + "'," + price + ");";
			int rs = sta.executeUpdate(sql);
			return rs != 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public boolean delbybookname(String bookname) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "delete from booklist where name = '" + bookname + "';";
			return sta.executeUpdate(sql) != 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public boolean delbyauthor(String author) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "delete from booklist where author = '" + author + "';";
			return sta.executeUpdate(sql) != 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public ArrayList<Book> fndbybookname(String bknm) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "select * from booklist where(name ='" + bknm + "');";
			ResultSet rs = sta.executeQuery(sql);
			ArrayList<Book> booklist = new ArrayList<Book>();
			while (rs.next()) {
				booklist.add(new Book(rs.getString("name"), rs.getString("author"), rs.getDouble("price")));
			}
			return booklist;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public ArrayList<Book> fndbyauthor(String autr) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "select * from booklist where(author ='" + autr + "')";
			ResultSet rs = sta.executeQuery(sql);
			ArrayList<Book> booklist = new ArrayList<Book>();
			while (rs.next()) {
				booklist.add(new Book(rs.getString("name"), rs.getString("author"), rs.getDouble("price")));
			}
			return booklist;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public ArrayList<Book> fndbyprice(double lowbound, double upbound) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "select * from booklist where(price between " + lowbound + " and " + upbound + ");";
			ResultSet rs = sta.executeQuery(sql);
			ArrayList<Book> booklist = new ArrayList<Book>();
			while (rs.next()) {
				booklist.add(new Book(rs.getString("name"), rs.getString("author"), rs.getDouble("price")));
			}
			return booklist;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}

	public boolean altbook(String cursorbookname, String bookname, String author, double price) {
		Connection conn = null;
		Statement sta = null;
		try {
			conn = DBConnection.getConnection();
			sta = conn.createStatement();
			String sql = "update booklist set name='" + bookname + "',author='" + author + "',price=" + price
					+ " where(name='" + cursorbookname + "');";
			return sta.executeUpdate(sql) != 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} finally {
			DBConnection.close(null, sta, conn);
		}
	}
}
