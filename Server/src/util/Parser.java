package util;

public class Parser {

	public String[] MyParser(String receiveStr) {
		String splt[] = receiveStr.split(":");
		String oper = splt[0];
		String attr = splt[1];
		switch (oper) {
		case "addbook": {
			String attrs[] = attr.split(",");
			String[] parsedStr = { "addbook", attrs[0], attrs[1], attrs[2] };
			return parsedStr;
		}
		case "delbybookname": {
			String[] parsedStr = { "delbybookname", attr.split(",")[0] };
			return parsedStr;
		}
		case "delbyauthor": {
			String[] parsedStr = { "delbyauthor", attr.split(",")[0] };
			return parsedStr;
		}
		case "fndbybookname": {
			String[] parsedStr = { "fndbybookname", attr.split(",")[0] };
			return parsedStr;
		}
		case "fndbyauthor": {
			String[] parsedStr = { "fndbyauthor", attr.split(",")[0] };
			return parsedStr;
		}
		case "fndbyprice": {
			String attrs[] = attr.split(",");
			String[] parsedStr = { "fndbyprice", attrs[0], attrs[1] };
			return parsedStr;
		}
		case "altbook": {
			String attrs[] = attr.split(",");
			String[] parsedStr = { "altbook", attrs[0], attrs[1], attrs[2], attrs[3] };
			return parsedStr;
		}
		case "prtallbook": {
			String[] parsedStr = { "prtallbook" };
			return parsedStr;
		}
		default:
			return null;
		}
	}
}
