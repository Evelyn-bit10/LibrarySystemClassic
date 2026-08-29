package control;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dbConnect.DatabaseConnection;
import model.Book;

/**
 * 图书业务控制器 — 封装所有 CRUD 操作
 * UI 层通过此类访问数据，不直接操作数据库
 */
public class BookController {

	private final DatabaseConnection db;
	private List<Book> bookList = new ArrayList<>();

	public BookController() {
		this.db = DatabaseConnection.getInstance();
		loadData();
	}

	// ================================================================
	//  加载
	// ================================================================

	/**
	 * 从数据库重新加载全部图书（按 id 排序）
	 */
	public boolean loadData() {
		bookList.clear();
		String sql = "SELECT * FROM booklist ORDER BY id";
		try (Connection con = db.getConnection();
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				bookList.add(new Book(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getString("author"),
						rs.getDouble("price")));
			}
			return true;
			
		} catch (SQLException e) {
			System.err.println("加载数据失败：" + e.getMessage());
			return false;
		}
	}

	// ================================================================
	//  查询
	// ================================================================

	
	/**
	 * 返回当前内存中的所有图书（外部不可修改）
	 */
	public List<Book> getAllBooks() {
		return new ArrayList<>(bookList);
	}

	/**
	 * 根据 id 查找图书
	 */
	public Book findById(int id) {
		for (Book b : bookList) {
			if (b.getId() == id) return b;
		}
		return null;
	}

	/**
	 * 根据书名模糊搜索（不区分大小写）
	 */
	public List<Book> searchByName(String keyword) {
		String kw = keyword.toLowerCase();
		return bookList.stream()
				.filter(b -> b.getName().toLowerCase().contains(kw))
				.collect(Collectors.toList());
	}

	/**
	 * 获取当前图书总数
	 */
	public int size() {
		return bookList.size();
	}

	// ================================================================
	//  增
	// ================================================================

	/**
	 * 添加一本新图书到数据库，并更新内存列表
	 * @return 添加成功返回 true
	 */
	public boolean addBook(Book book) {
		String sql = "INSERT INTO booklist (name, author, price) VALUES (?, ?, ?)";
		try (Connection con = db.getConnection();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			ps.setString(1, book.getName());
			ps.setString(2, book.getAuthor());
			ps.setDouble(3, book.getPrice());
			ps.executeUpdate();

			ResultSet keys = ps.getGeneratedKeys();
			if (keys.next()) {
				book.setId(keys.getInt(1));
			}
			bookList.add(book);
			return true;

		} catch (SQLException e) {
			System.err.println("添加图书失败：" + e.getMessage());
			return false;
		}
	}

	// ================================================================
	//  删
	// ================================================================

	/**
	 * 根据 id 删除图书
	 * @return 删除成功返回 true
	 */
	public boolean deleteBook(int id) {
		String sql = "DELETE FROM booklist WHERE id = ?";
		try (Connection con = db.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			int affected = ps.executeUpdate();
			if (affected > 0) {
				bookList.removeIf(b -> b.getId() == id);
				return true;
			}
			return false;
		} catch (SQLException e) {
			System.err.println("删除图书失败：" + e.getMessage());
			return false;
		}
	}

	// ================================================================
	//  改
	// ================================================================

	/**
	 * 更新图书信息
	 * @return 更新成功返回 true
	 */
	public boolean updateBook(Book book) {
		String sql = "UPDATE booklist SET name = ?, author = ?, price = ? WHERE id = ?";
		try (Connection con = db.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, book.getName());
			ps.setString(2, book.getAuthor());
			ps.setDouble(3, book.getPrice());
			ps.setInt(4, book.getId());

			int affected = ps.executeUpdate();
			if (affected > 0) {
				// 更新内存中的对象
				for (int i = 0; i < bookList.size(); i++) {
					if (bookList.get(i).getId() == book.getId()) {
						bookList.set(i, book);
						break;
					}
				}
				return true;
			}
			return false;
		} catch (SQLException e) {
			System.err.println("修改图书失败：" + e.getMessage());
			return false;
		}
	}
}