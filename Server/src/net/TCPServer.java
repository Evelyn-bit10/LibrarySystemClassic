package net;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {

	public TCPServer() {
		try (ServerSocket ss = new ServerSocket(1234)) {
			System.out.println("服务器已启动，等待客户端连接...");

			while (true) {
				Socket tcpConnection = ss.accept();
				System.out.println("客户端已连接，来自" + tcpConnection.getInetAddress()
					+ ":" + tcpConnection.getPort());
				ServerThread st = new ServerThread(tcpConnection);
				st.start();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		new TCPServer();
	}
}