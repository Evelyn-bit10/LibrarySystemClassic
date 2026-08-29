package util;

public class Protocol {

	public String getAddBookMsg(String bookname, String author, float price) {
		return "addbook:" + bookname + "," + author + "," + price + "\n";
	}

	public String getDelByBooknameMsg(String bookname) {
		return "delbybookname:" + bookname + "\n";
	}

	public String getDelByAuthorMsg(String author) {
		return "delbyauthor:" + author + "\n";
	}

	public String getDelByPriceMsg(float lowbound, float upbound) {
		return "delbyprice:" + lowbound + "," + upbound + "\n";
	}

	public String getFndByBooknameMsg(String bookname) {
		return "fndbybookname:" + bookname + "\n";
	}

	public String getFndByAuthorMsg(String author) {
		return "fndbyauthor:" + author + "\n";
	}

	public String getFndByPriceMsg(float lowbound, float upbound) {
		return "fndbyprice:" + lowbound + "," + upbound + "\n";
	}

	public String getAltBookMsg(String cursorbookname, String bookname, String author, float price) {
		return "altbook:" + cursorbookname + "," + bookname + "," + author + "," + price + "\n";
	}

	public String getPrtAllBookMsg() {
		return "prtallbook:null\n";
	}
}