package ui;

import javax.swing.*;

/**
 * 图书管理系统 — 入口
 * 默认启动图形界面（GUI），添加 --console 参数使用控制台界面
 */
public class MainClass {

	public static void main(String[] args) {
		boolean useConsole = false;
		for (String arg : args) {
			if ("--console".equalsIgnoreCase(arg)) {
				useConsole = true;
				break;
			}
		}

		if (useConsole) {
			new ConsoleUI();
		} else {
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			} catch (Exception ignored) {
			}
			SwingUtilities.invokeLater(BookManagementUI::new);
		}
	}
}
