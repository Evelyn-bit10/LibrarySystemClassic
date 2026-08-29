package model;

public class Book {

	private int id;
	private String name;
	private String author;
	private double price;

	public Book() {
	}

	public Book(String name, String author, double price) {
		this.name = name;
		this.author = author;
		setPrice(price);
	}

	public Book(int id, String name, String author, double price) {
		this.id = id;
		this.name = name;
		this.author = author;
		setPrice(price);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		if (price < 0) {
			System.out.println("价格不能为负数，已设置为0");
			this.price = 0;
		} else {
			this.price = price;
		}
	}

	/**
	 * 判断书名是否包含关键字（用于模糊搜索）
	 */
	public boolean nameContains(String keyword) {
		return name != null && name.contains(keyword);
	}

	@Override
	public String toString() {
		return name + ", " + author + ", " + price;
	}

}