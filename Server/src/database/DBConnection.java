package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

	static String url = "jdbc:mysql://127.0.0.1:3306/library_system?&useSSL=false&serverTimezone=UTC";
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(url, "root", "your_password");
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public static void close(ResultSet rs, Statement sta, Connection conn) {
		if (rs != null) try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
		if (sta != null) try { sta.close(); } catch (SQLException e) { e.printStackTrace(); }
		if (conn != null) try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
	}

	public static void close(ResultSet rs, Statement sta) {
		close(rs, sta, null);
	}
}
