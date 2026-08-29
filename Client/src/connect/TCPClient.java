package connect;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;
import ui.FirstUI;

public class TCPClient {

	public static Socket tcpConn = null;
	public static Scanner in;
	public static OutputStream out;

	static {
		try {
			tcpConn = new Socket("127.0.0.1", 1234);
			in = new Scanner(tcpConn.getInputStream());
			out = tcpConn.getOutputStream();
		} catch (UnknownHostException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void write(String msg) {
		try {
			out.write(msg.getBytes());
			out.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static String read() {
		return in.nextLine();
	}

	public static void close() {
		try {
			write("0\n");
			in.close();
			out.close();
			tcpConn.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		// 启动图形界面入口
		FirstUI.main(args);
	}
}