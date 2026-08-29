package net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import control.Operator;

public class ServerThread extends Thread {

	Socket tcpConnection;

	public ServerThread(Socket tcpConnection) {
		this.tcpConnection = tcpConnection;
	}

	public void run() {
		try {
			System.out.println("收到客户端连接，客户端IP：" + tcpConnection.getInetAddress()
				+ " 端口：" + tcpConnection.getPort());
			InputStream is = tcpConnection.getInputStream();
			BufferedReader netIn = new BufferedReader(new InputStreamReader(is));
			OutputStream os = tcpConnection.getOutputStream();

			while (true) {
				String receiveStr = netIn.readLine();
				System.out.println("收到客户端数据：" + receiveStr);
				if (receiveStr.equals("0"))
					break;
				Operator operator = new Operator();
				String returnStr = operator.doOper(receiveStr);
				os.write((returnStr + "\n").getBytes());
				os.flush();
			}

			is.close();
			os.close();
			tcpConnection.close();
			System.out.println("客户端已断开");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
