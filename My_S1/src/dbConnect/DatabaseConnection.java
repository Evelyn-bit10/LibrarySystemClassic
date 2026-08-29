package dbConnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接类 — 集中管理 MySQL 连接配置
 */
public class DatabaseConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/library_system"
			+ "?characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";
	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "your_password";

	private static DatabaseConnection instance;

	private DatabaseConnection() {
		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("JDBC 驱动加载失败，请检查 MySQL Connector/J 是否已引入", e);
		}
	}

	/**
	 * 获取单例实例
	 */
	public static synchronized DatabaseConnection getInstance() {
		if (instance == null) {
			instance = new DatabaseConnection();
		}
		return instance;
	}

	/**
	 * 获取一个新的数据库连接
	 */
	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}
}