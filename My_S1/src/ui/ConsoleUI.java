package ui;

import java.util.List;
import java.util.Scanner;

import control.BookController;
import model.Book;

/**
 * 控制台界面（旧版）— 可通过 java MainClass --console 启动
 */
public class ConsoleUI {

	private final BookController controller = new BookController();

	public ConsoleUI() {
		controller.loadData();

		Scanner sc = new Scanner(System.in);

		System.out.println("====================================");
		System.out.println("    欢迎来到我的图书管理系统");
		System.out.println("====================================");

		while (true) {
			System.out.println("  增加图书==============1");
			System.out.println("  删除图书==============2");
			System.out.println("  修改图书==============3");
			System.out.println("  查询图书==============4");
			System.out.println("  显示所有图书==========5");
			System.out.println("  退出系统==============0");
			System.out.println("-----------------------------");
			System.out.print("请输入你的选择：");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1 -> addBook(sc);
				case 2 -> deleteBook(sc);
				case 3 -> updateBook(sc);
				case 4 -> searchBook(sc);
				case 5 -> printAllBook();
				case 0 -> {
					System.out.println("感谢使用，再见！");
					sc.close();
					return;
				}
				default -> System.out.println("输入有误,请重新选择(0~5)");
			}
		}
	}

	// ==================== 增 ====================

	public void addBook(Scanner sc) {
		System.out.print("请输入你要增加的图书名：");
		String bookName = sc.nextLine();
		System.out.print("请输入你要增加的图书作者：");
		String author = sc.nextLine();
		System.out.print("请输入你要增加的图书价格：");
		double price = sc.nextDouble();
		sc.nextLine();

		Book book = new Book(bookName, author, price);
		if (controller.addBook(book)) {
			System.out.println("增加成功！当前共 " + controller.size() + " 本书");
		} else {
			System.out.println("增加图书失败！");
		}
		printAllBook();
	}

	// ==================== 删 ====================

	public void deleteBook(Scanner sc) {
		if (controller.size() == 0) {
			System.out.println("当前没有图书可删除");
			return;
		}
		System.out.print("请输入要删除的图书名：");
		String name = sc.nextLine();

		Book target = null;
		for (Book b : controller.getAllBooks()) {
			if (b.getName().equals(name)) {
				target = b;
				break;
			}
		}
		if (target == null) {
			System.out.println("未找到该书");
			return;
		}

		if (controller.deleteBook(target.getId())) {
			System.out.println("删除成功！当前共 " + controller.size() + " 本书");
		} else {
			System.out.println("删除失败！");
		}
	}

	// ==================== 改 ====================

	public void updateBook(Scanner sc) {
		if (controller.size() == 0) {
			System.out.println("当前没有图书可修改");
			return;
		}
		System.out.print("请输入要修改的图书原名：");
		String oldName = sc.nextLine();

		Book target = null;
		for (Book b : controller.getAllBooks()) {
			if (b.getName().equals(oldName)) {
				target = b;
				break;
			}
		}
		if (target == null) {
			System.out.println("未找到该书");
			return;
		}

		System.out.print("请输入新的图书名：");
		String newName = sc.nextLine();
		System.out.print("请输入新的作者：");
		String newAuthor = sc.nextLine();
		System.out.print("请输入新的价格：");
		double newPrice = sc.nextDouble();
		sc.nextLine();

		Book updated = new Book(target.getId(), newName, newAuthor, newPrice);
		if (controller.updateBook(updated)) {
			System.out.println("修改成功！");
		} else {
			System.out.println("修改失败！");
		}
	}

	// ==================== 查（模糊搜索） ====================

	public void searchBook(Scanner sc) {
		if (controller.size() == 0) {
			System.out.println("当前没有图书");
			return;
		}
		System.out.print("请输入要查询的书名（支持模糊搜索）：");
		String keyword = sc.nextLine();

		List<Book> result = controller.searchByName(keyword);
		if (result.isEmpty()) {
			System.out.println("未找到匹配的图书");
		} else {
			System.out.println("共找到 " + result.size() + " 本匹配的图书：");
			for (int i = 0; i < result.size(); i++) {
				System.out.println("  第" + (i + 1) + "本：" + result.get(i));
			}
		}
	}

	// ==================== 显示所有 ====================

	public void printAllBook() {
		List<Book> books = controller.getAllBooks();
		if (books.isEmpty()) {
			System.out.println("当前没有图书");
			return;
		}
		System.out.println("当前一共 " + books.size() + " 本书，分别是：");
		for (int i = 0; i < books.size(); i++) {
			System.out.println("  第" + (i + 1) + "本：" + books.get(i));
		}
	}
}