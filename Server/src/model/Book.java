package model;

public class Book {
	String bookname;
	String author;
	double price;

	public Book(String bookname, String author, double price) {
		this.bookname = bookname;
		this.author = author;
		this.price = price;
	}

	public String getBookname() { return bookname; }
	public void setBookname(String bookname) { this.bookname = bookname; }
	public String getAuthor() { return author; }
	public void setAuthor(String author) { this.author = author; }
	public double getPrice() { return price; }
	public void setPrice(double price) { this.price = price; }
}
